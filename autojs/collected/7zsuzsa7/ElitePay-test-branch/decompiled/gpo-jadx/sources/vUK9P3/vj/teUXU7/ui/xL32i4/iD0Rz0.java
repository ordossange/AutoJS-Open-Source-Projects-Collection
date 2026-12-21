package vUK9P3.vj.teUXU7.ui.xL32i4;

import android.view.MotionEvent;
import ucu082.bbvhp7.ptVfJ6.yUUEw2;
import ucu082.yVE3a9.jcUT21;
import vUK9P3.cpB543.pWL1t3.goLTf9.sz3kN1;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vusEs8;
import vUK9P3.vj.teUXU7.uGmoy8.kiZGW9;
import vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4;

/* JADX INFO: loaded from: classes2.dex */
public class iD0Rz0 extends sz3kN1<kfMxM4> implements vusEs8.vU33J5 {
    private vusEs8 checkCustomStatusModel;
    private String orderNum;
    private kiZGW9.bBf6I4 ordersBean;
    private String phone;
    private boolean refreshOrderList;
    private String serviceType;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public iD0Rz0() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void aTFIi6(vUK9P3.vj.teUXU7.uGmoy8.kiZGW9.bBf6I4 r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DDet6"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r6.getType()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L8f
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.LinearLayout r0 = r0.llAccountNumber
            r1 = 0
            r0.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.accountNumber
            java.lang.String r2 = "DDet5"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0.setText(r2)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.tvAccountNumber
            java.lang.String r2 = r6.getAccountName()
            r0.setText(r2)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.LinearLayout r0 = r0.llTransactionAmount
            r0.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.LinearLayout r0 = r0.llConvenienceFee
            r0.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.tvTransactionAmount
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "DDet9"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.<init>(r2)
            double r3 = r6.getTransAmount()
            java.lang.String r3 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.bdyqi4(r3)
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.setText(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.tvConvenienceFee
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r2)
            double r2 = r6.getConvenienceFee()
            java.lang.String r6 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.bdyqi4(r2)
            java.lang.StringBuilder r6 = r1.append(r6)
            java.lang.String r6 = r6.toString()
            r0.setText(r6)
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.aTFIi6(vUK9P3.vj.teUXU7.uGmoy8.kiZGW9$bBf6I4):void");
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
            java.lang.String r0 = "DDete"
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
            java.lang.String r2 = "DDetm"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1[r0] = r2
            java.lang.String r0 = "DDetI"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r2 = 2
            r1[r2] = r0
            r0 = 3
            java.lang.String r3 = "DDet0"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r1[r0] = r3
            androidx.core.app.ActivityCompat.requestPermissions(r4, r1, r2)
            return
        L3d:
            android.content.Context r0 = r4.mContext
            T extends androidx.databinding.ViewDataBinding r1 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r1 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r1
            android.widget.LinearLayout r1 = r1.llRoot
            vUK9P3.vj.teUXU7.kGX9x2.z0TE32.pbh6o0(r0, r1)
        L48:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.checkPermission():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void getServiceType() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r3.serviceType
            r0.hashCode()
            int r1 = r0.hashCode()
            r2 = -1
            switch(r1) {
                case 50: goto L40;
                case 51: goto L31;
                case 52: goto L22;
                case 53: goto L12;
                case 54: goto L13;
                default: goto L12;
            }
        L12:
            goto L4e
        L13:
            java.lang.String r1 = "DDetr"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L20
            goto L4e
        L20:
            r2 = 3
            goto L4e
        L22:
            java.lang.String r1 = "DDetX"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L2f
            goto L4e
        L2f:
            r2 = 2
            goto L4e
        L31:
            java.lang.String r1 = "DDetH"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3e
            goto L4e
        L3e:
            r2 = 1
            goto L4e
        L40:
            java.lang.String r1 = "DDetK"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4d
            goto L4e
        L4d:
            r2 = 0
        L4e:
            java.lang.String r0 = "DDetJ"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            switch(r2) {
                case 0: goto L82;
                case 1: goto L74;
                case 2: goto L66;
                case 3: goto L58;
                default: goto L57;
            }
        L57:
            goto L8f
        L58:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r1 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r2 = "DDet4"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.put(r0, r2)
            goto L8f
        L66:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r1 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r2 = "DDetw"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.put(r0, r2)
            goto L8f
        L74:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r1 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r2 = "DDet1"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.put(r0, r2)
            goto L8f
        L82:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r1 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r2 = "DDetR"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.put(r0, r2)
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.getServiceType():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void iD8gM8(vUK9P3.vj.teUXU7.uGmoy8.kiZGW9.bBf6I4 r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DDetz"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r3.getType()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L7b
            java.lang.String r0 = r3.getProductName()
            java.lang.String r1 = "DDeth"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 == 0) goto L7b
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.ImageView r0 = r0.ivHeader
            r1 = 8
            r0.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.LinearLayout r0 = r0.llTransactionAmount
            r1 = 0
            r0.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.LinearLayout r0 = r0.paidWithVoucher
            r0.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.customDetail
            java.lang.String r1 = "DDetp"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.setText(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.tvPhone
            java.lang.String r1 = r3.getVoucherCode()
            r0.setText(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.transactionAmount
            java.lang.String r1 = "DDety"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.setText(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.tvTransactionAmount
            java.lang.String r3 = r3.getValueItem()
            r0.setText(r3)
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.iD8gM8(vUK9P3.vj.teUXU7.uGmoy8.kiZGW9$bBf6I4):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void kCCZF7(vUK9P3.vj.teUXU7.uGmoy8.kiZGW9.bBf6I4 r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r4.getCustomerName()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r1 = 0
            if (r0 != 0) goto L34
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.tvPhone
            java.lang.String r2 = r4.getCustomerName()
            r0.setText(r2)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.tvName
            r0.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.tvName
            java.lang.String r4 = r4.getCustomerPlaintextMobile()
            r0.setText(r4)
            goto L5e
        L34:
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.tvSaveProfile
            r0.setVisibility(r1)
            boolean r0 = r4.isDap()
            if (r0 == 0) goto L51
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.tvPhone
            java.lang.String r4 = r4.getCustomerPlaintextMobile()
            r0.setText(r4)
            goto L5e
        L51:
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.tvPhone
            java.lang.String r4 = r4.getCustomerMobile()
            r0.setText(r4)
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.kCCZF7(vUK9P3.vj.teUXU7.uGmoy8.kiZGW9$bBf6I4):void");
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
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.kxllm1(int, int):void");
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
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vusEs8 r0 = r2.checkCustomStatusModel
            r0.setCustomStatusListener(r2)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.close
            vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0$$w5EQ72 r1 = new vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0$$w5EQ72
            r1.<init>(r2)
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.sava
            vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0$$iBdHN6 r1 = new vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0$$iBdHN6
            r1.<init>(r2)
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.tvSaveProfile
            vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0$$nWgOj8 r1 = new vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0$$nWgOj8
            r1.<init>(r2)
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.print
            vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0$$tYqgC5 r1 = new vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0$$tYqgC5
            r1.<init>(r2)
            r0.setOnClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.lNRRb5():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void nfB1f3(vUK9P3.vj.teUXU7.uGmoy8.kiZGW9.bBf6I4 r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DDetY"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r4.getType()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto La0
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.LinearLayout r0 = r0.llVariant
            r1 = 0
            r0.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.variant
            java.lang.String r2 = r4.getType()
            java.lang.String r2 = vUK9P3.vj.teUXU7.zQOAa7.pDJ5w6.hXC5a9(r2)
            r0.setText(r2)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.tvVariant
            java.lang.String r2 = r4.getType()
            java.lang.String r2 = vUK9P3.vj.teUXU7.zQOAa7.pDJ5w6.lY75p2(r2, r4)
            r0.setText(r2)
            java.lang.String r0 = r4.getFirstField()
            java.lang.String r2 = r4.getCustomerPlaintextMobile()
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L5b
            T extends androidx.databinding.ViewDataBinding r4 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r4 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r4
            android.widget.LinearLayout r4 = r4.llAccountNumber
            r0 = 8
            r4.setVisibility(r0)
            goto La0
        L5b:
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.LinearLayout r0 = r0.llAccountNumber
            r0.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.accountNumber
            java.lang.String r1 = "DDetE"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.setText(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.tvAccountNumber
            java.lang.String r1 = r4.getFirstField()
            r0.setText(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.tvServiceName
            java.lang.String r1 = "DDetA"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r1 = vUK9P3.vj.teUXU7.zQOAa7.pDJ5w6.iLi4b6(r1, r3)
            r0.setText(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.tvDesc
            java.lang.String r4 = r4.eOTc23()
            r0.setText(r4)
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.nfB1f3(vUK9P3.vj.teUXU7.uGmoy8.kiZGW9$bBf6I4):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void oaP6E7(java.lang.String r14) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.oaP6E7(java.lang.String):void");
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
            java.lang.String r1 = "DDets"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r2 = "DDetn"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0.putExtra(r1, r2)
            java.lang.String r1 = "DDetD"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.putExtra(r1, r2)
            java.lang.String r1 = "DDet7"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.putExtra(r1, r4)
            java.lang.String r4 = "DDet8"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            r1 = 1
            r0.putExtra(r4, r1)
            r3.startActivity(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.qixov3(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void sWWt32(java.lang.String r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r0 = new vUK9P3.vj.teUXU7.uGmoy8.vimbV9
            r0.<init>()
            r0.setMobile(r5)
            android.content.Intent r1 = new android.content.Intent
            android.content.Context r2 = r4.mContext
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.pidTD4> r3 = vUK9P3.vj.teUXU7.ui.xL32i4.pidTD4.class
            r1.<init>(r2, r3)
            java.lang.String r2 = "DDetW"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.putExtra(r2, r5)
            java.lang.String r5 = "DDetU"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            r1.putExtra(r5, r0)
            java.lang.String r5 = "DDetf"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            java.lang.String r0 = "DDetG"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r1.putExtra(r5, r0)
            java.lang.String r5 = "DDetZ"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            java.lang.String r0 = r4.serviceType
            r1.putExtra(r5, r0)
            r4.startActivity(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.sWWt32(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setStatus(java.lang.String r2, int r3, int r4, int r5, java.lang.String r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.status
            r0.setText(r2)
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r2
            android.widget.TextView r2 = r2.status
            r2.setBackgroundResource(r3)
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r2
            android.widget.TextView r2 = r2.status
            android.content.res.Resources r3 = r1.getResources()
            int r3 = r3.getColor(r4)
            r2.setTextColor(r3)
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r2
            android.widget.ImageView r2 = r2.ivStatus
            r2.setImageResource(r5)
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r2
            android.widget.TextView r2 = r2.tvTransactionSpiel
            r2.setText(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.setStatus(java.lang.String, int, int, int, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void t0mS60(vUK9P3.vj.teUXU7.uGmoy8.kiZGW9.bBf6I4 r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DDetx"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r6.getType()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lb2
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.LinearLayout r0 = r0.llAccountNumber
            r1 = 0
            r0.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.accountNumber
            java.lang.String r2 = r6.getFirstFieldName()
            r0.setText(r2)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.tvAccountNumber
            java.lang.String r2 = r6.getFirstField()
            r0.setText(r2)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.LinearLayout r0 = r0.llVariant
            r0.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.variant
            java.lang.String r2 = "DDet2"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0.setText(r2)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.tvVariant
            java.lang.String r2 = r6.getSecondField()
            r0.setText(r2)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.LinearLayout r0 = r0.llTransactionAmount
            r0.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.LinearLayout r0 = r0.llConvenienceFee
            r0.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.tvTransactionAmount
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "DDetT"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.<init>(r2)
            double r3 = r6.getTransAmount()
            java.lang.String r3 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.bdyqi4(r3)
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.setText(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.tvConvenienceFee
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r2)
            double r2 = r6.getConvenienceFee()
            java.lang.String r6 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.bdyqi4(r2)
            java.lang.StringBuilder r6 = r1.append(r6)
            java.lang.String r6 = r6.toString()
            r0.setText(r6)
        Lb2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.t0mS60(vUK9P3.vj.teUXU7.uGmoy8.kiZGW9$bBf6I4):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void tCtXq3(vUK9P3.vj.teUXU7.uGmoy8.kiZGW9.bBf6I4 r10) {
        /*
            Method dump skipped, instruction units count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.tCtXq3(vUK9P3.vj.teUXU7.uGmoy8.kiZGW9$bBf6I4):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void yYYFF1(vUK9P3.vj.teUXU7.uGmoy8.kiZGW9.bBf6I4 r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DDetL"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r6.getType()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lb0
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.LinearLayout r0 = r0.llAccountNumber
            r1 = 0
            r0.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.accountNumber
            java.lang.String r2 = r6.getFirstFieldName()
            r0.setText(r2)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.tvAccountNumber
            java.lang.String r2 = r6.getFirstField()
            r0.setText(r2)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.LinearLayout r0 = r0.llVariant
            r0.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.variant
            java.lang.String r2 = r6.getSecondFieldName()
            r0.setText(r2)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.tvVariant
            java.lang.String r2 = r6.getSecondField()
            r0.setText(r2)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.LinearLayout r0 = r0.llTransactionAmount
            r0.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.LinearLayout r0 = r0.llConvenienceFee
            r0.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.tvTransactionAmount
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "DDett"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.<init>(r2)
            double r3 = r6.getTransAmount()
            java.lang.String r3 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.bdyqi4(r3)
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.setText(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.tvConvenienceFee
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r2)
            double r2 = r6.getConvenienceFee()
            java.lang.String r6 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.bdyqi4(r2)
            java.lang.StringBuilder r6 = r1.append(r6)
            java.lang.String r6 = r6.toString()
            r0.setText(r6)
        Lb0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.yYYFF1(vUK9P3.vj.teUXU7.uGmoy8.kiZGW9$bBf6I4):void");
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
            java.lang.String r0 = "DDeta"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r3.getCustomerStatus()
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L67
            java.lang.String r0 = "DDetS"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r3.getCustomerStatus()
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L67
            java.lang.String r0 = "DDetu"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r3 = r3.getCustomerStatus()
            boolean r3 = r0.equalsIgnoreCase(r3)
            if (r3 == 0) goto L36
            goto L67
        L36:
            android.content.Intent r3 = new android.content.Intent
            android.content.Context r0 = r2.mContext
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2> r1 = vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.class
            r3.<init>(r0, r1)
            java.lang.String r0 = "DDetc"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = "DDetO"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r3.putExtra(r0, r1)
            java.lang.String r0 = "DDeto"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r2.phone
            r3.putExtra(r0, r1)
            java.lang.String r0 = "DDeti"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r1 = 1
            r3.putExtra(r0, r1)
            r2.startActivity(r3)
            goto L6c
        L67:
            java.lang.String r3 = r2.phone
            r2.sWWt32(r3)
        L6c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.checkCustomStatusSuccessful(vUK9P3.vj.teUXU7.uGmoy8.vVAZC0):void");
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
            r0 = 2131493048(0x7f0c00b8, float:1.8609565E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.getLayoutId():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initListener$0$com-vj-gcashperaoutlet-ui-activity-NotCustomTransactionsDetailActivity, reason: not valid java name */
    /* synthetic */ void m1812x37a0b03c(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r2 = r1.refreshOrderList
            if (r2 == 0) goto L15
            org.greenrobot.eventbus.EventBus r2 = org.greenrobot.eventbus.EventBus.getDefault()
            vUK9P3.vj.teUXU7.jb6uj2.e9KMf8 r0 = new vUK9P3.vj.teUXU7.jb6uj2.e9KMf8
            r0.<init>()
            r2.post(r0)
        L15:
            r1.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.m1812x37a0b03c(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initListener$1$com-vj-gcashperaoutlet-ui-activity-NotCustomTransactionsDetailActivity, reason: not valid java name */
    /* synthetic */ void m1813xb9eb651b(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r2
            android.widget.RelativeLayout r2 = r2.rlRoot
            vUK9P3.vj.teUXU7.zQOAa7.hTSOg1.cBZrl1(r1, r2)
            java.lang.String r2 = "DDetC"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0 = 1
            r1.sF5qg6(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.m1813xb9eb651b(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initListener$2$com-vj-gcashperaoutlet-ui-activity-NotCustomTransactionsDetailActivity, reason: not valid java name */
    /* synthetic */ void m1814x3c3619fa(android.view.View r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r3 = vUK9P3.cpB543.pWL1t3.zQOAa7.pGLpo5.h4JBJ1()
            if (r3 != 0) goto L18
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vusEs8 r3 = r2.checkCustomStatusModel
            java.lang.String r0 = r2.phone
            java.lang.String r1 = "DDet3"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r3.checkCustomStatus(r0, r1)
        L18:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.m1814x3c3619fa(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initListener$3$com-vj-gcashperaoutlet-ui-activity-NotCustomTransactionsDetailActivity, reason: not valid java name */
    /* synthetic */ void m1815xbe80ced9(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 2131034161(0x7f050031, float:1.7678832E38)
            r1.kxllm1(r2, r2)
            int r2 = android.os.Build.VERSION.SDK_INT
            r0 = 31
            if (r2 < r0) goto L15
            r1.checkPermission()
            goto L20
        L15:
            android.content.Context r2 = r1.mContext
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.LinearLayout r0 = r0.llRoot
            vUK9P3.vj.teUXU7.kGX9x2.z0TE32.pbh6o0(r2, r0)
        L20:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.m1815xbe80ced9(android.view.View):void");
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
            java.lang.String r1 = "DDetQ"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.io.Serializable r0 = r0.getSerializableExtra(r1)
            vUK9P3.vj.teUXU7.uGmoy8.kiZGW9$bBf6I4 r0 = (vUK9P3.vj.teUXU7.uGmoy8.kiZGW9.bBf6I4) r0
            r2.ordersBean = r0
            super.onCreate(r3)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vusEs8 r3 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vusEs8
            r3.<init>(r2)
            r2.checkCustomStatusModel = r3
            r2.lNRRb5()
            vUK9P3.vj.teUXU7.uGmoy8.kiZGW9$bBf6I4 r3 = r2.ordersBean
            if (r3 == 0) goto L31
            r2.tCtXq3(r3)
            r2.getServiceType()
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.onCreate(android.os.Bundle):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.onDestroy():void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.onEasyPermissionDenied(int, java.lang.String[]):void");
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
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r3 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r3
            android.widget.LinearLayout r3 = r3.llRoot
            vUK9P3.vj.teUXU7.kGX9x2.z0TE32.pbh6o0(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.onEasyPermissionGranted(int, java.lang.String[]):void");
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
    public void onEvent(vUK9P3.vj.teUXU7.jb6uj2.qZPyP4 r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.getEventType()
            r1 = 10006(0x2716, float:1.4021E-41)
            if (r0 == r1) goto Le
            goto L80
        Le:
            r0 = 1
            r3.refreshOrderList = r0
            vUK9P3.vj.teUXU7.jb6uj2.he3W08 r4 = (vUK9P3.vj.teUXU7.jb6uj2.he3W08) r4
            java.lang.String r0 = r4.getName()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L49
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.tvPhone
            java.lang.String r1 = r4.getName()
            r0.setText(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.tvSaveProfile
            java.lang.String r1 = r3.phone
            r0.setText(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.tvSaveProfile
            android.content.res.Resources r1 = r3.getResources()
            r2 = 2131034161(0x7f050031, float:1.7678832E38)
            int r1 = r1.getColor(r2)
            r0.setTextColor(r1)
        L49:
            java.lang.String r4 = r4.getName()
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L80
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.tvSaveProfile
            r1 = 8
            r0.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r0
            android.widget.TextView r0 = r0.tvPhone
            r0.setText(r4)
            T extends androidx.databinding.ViewDataBinding r4 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r4 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r4
            android.widget.TextView r4 = r4.tvName
            r0 = 0
            r4.setVisibility(r0)
            T extends androidx.databinding.ViewDataBinding r4 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4 r4 = (vUK9P3.vj.teUXU7.yU6WQ2.kfMxM4) r4
            android.widget.TextView r4 = r4.tvName
            vUK9P3.vj.teUXU7.uGmoy8.kiZGW9$bBf6I4 r0 = r3.ordersBean
            java.lang.String r0 = r0.getCustomerPlaintextMobile()
            r4.setText(r0)
        L80:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.onEvent(vUK9P3.vj.teUXU7.jb6uj2.qZPyP4):void");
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
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onRestart()
            r0 = 2131034149(0x7f050025, float:1.7678807E38)
            r1 = 2131034866(0x7f0502f2, float:1.7680262E38)
            r2.kxllm1(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.onRestart():void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.onStart():void");
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zDBRgU4 = jcUT21.dBRgU4(motionEvent);
        return !zDBRgU4 ? super.onTouchEvent(motionEvent) : zDBRgU4;
    }
}
