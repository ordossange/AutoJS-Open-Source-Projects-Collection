package vUK9P3.vj.teUXU7.ui.xMHqp8;

import android.text.TextWatcher;
import android.view.View;
import android.widget.CompoundButton;
import java.util.List;
import vUK9P3.cpB543.pWL1t3.goLTf9.sPTVn4;
import vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1;
import vUK9P3.vj.teUXU7.nrbxh9.jJCQI7;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sjeWq8;
import vUK9P3.vj.teUXU7.uGmoy8.fAHcM0;
import vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9;

/* JADX INFO: loaded from: classes2.dex */
public class uBwgS1 extends sPTVn4<uvrKg9> implements View.OnClickListener, CompoundButton.OnCheckedChangeListener, sjeWq8.xRT3r2, zvvOD1.h6Xwi8 {
    private String amount;
    private int clickPos;
    boolean isList;
    private final TextWatcher mTextWatcher;
    private double maxAmount;
    private List<fAHcM0.iClAe9.tLHcX1> providersList;
    private boolean showCustom;
    private jJCQI7 skuAdapter;
    private jJCQI7 skuAdapterList;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public uBwgS1() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.providersList = r0
            vUK9P3.vj.teUXU7.ui.xMHqp8.uBwgS1$2 r0 = new vUK9P3.vj.teUXU7.ui.xMHqp8.uBwgS1$2
            r0.<init>(r1)
            r1.mTextWatcher = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.uBwgS1.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void dDbC23(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1 r5, int r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r0
        L7:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.fAHcM0$iClAe9$tLHcX1> r2 = r4.providersList
            int r2 = r2.size()
            if (r1 >= r2) goto L2c
            if (r1 != r6) goto L1e
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.fAHcM0$iClAe9$tLHcX1> r2 = r4.providersList
            java.lang.Object r2 = r2.get(r1)
            vUK9P3.vj.teUXU7.uGmoy8.fAHcM0$iClAe9$tLHcX1 r2 = (vUK9P3.vj.teUXU7.uGmoy8.fAHcM0.iClAe9.tLHcX1) r2
            r3 = 1
            r2.setCheck(r3)
            goto L29
        L1e:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.fAHcM0$iClAe9$tLHcX1> r2 = r4.providersList
            java.lang.Object r2 = r2.get(r1)
            vUK9P3.vj.teUXU7.uGmoy8.fAHcM0$iClAe9$tLHcX1 r2 = (vUK9P3.vj.teUXU7.uGmoy8.fAHcM0.iClAe9.tLHcX1) r2
            r2.setCheck(r0)
        L29:
            int r1 = r1 + 1
            goto L7
        L2c:
            r5.notifyDataSetChanged()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.uBwgS1.dDbC23(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void ddly53() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Bundle r0 = r2.getArguments()
            java.lang.String r1 = "DDmDC"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r1 = r0.getBoolean(r1)
            r2.isList = r1
            java.lang.String r1 = "DDmD3"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            double r0 = r0.getDouble(r1)
            r2.maxAmount = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.uBwgS1.ddly53():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void eENyU0() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r0
            android.widget.TextView r0 = r0.tvMaxAmount
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "DDmDi"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.<init>(r2)
            double r2 = r4.maxAmount
            java.lang.String r2 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.bdyqi4(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.setText(r1)
            r0 = 1
            android.text.InputFilter[] r0 = new android.text.InputFilter[r0]
            vUK9P3.vj.teUXU7.zQOAa7.vtrUj9 r1 = new vUK9P3.vj.teUXU7.zQOAa7.vtrUj9
            r1.<init>()
            double r2 = r4.maxAmount
            float r2 = (float) r2
            vUK9P3.vj.teUXU7.zQOAa7.vtrUj9 r1 = r1.setMAX_VALUE(r2)
            r2 = 0
            r0[r2] = r1
            T extends androidx.databinding.ViewDataBinding r1 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r1 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r1
            android.widget.EditText r1 = r1.inputAmount
            r1.setFilters(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.uBwgS1.eENyU0():void");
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
            Method dump skipped, instruction units count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.uBwgS1.lNRRb5():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void levez2(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L1b
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r2
            android.widget.TextView r2 = r2.tvMaxAmount
            r0 = 0
            r2.setVisibility(r0)
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r2
            android.widget.RelativeLayout r2 = r2.rlCustomAmout
            r2.setVisibility(r0)
            goto L2f
        L1b:
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r2
            android.widget.TextView r2 = r2.tvMaxAmount
            r0 = 8
            r2.setVisibility(r0)
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r2
            android.widget.RelativeLayout r2 = r2.rlCustomAmout
            r2.setVisibility(r0)
        L2f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.uBwgS1.levez2(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void nSMXH2() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.nrbxh9.jJCQI7 r0 = new vUK9P3.vj.teUXU7.nrbxh9.jJCQI7
            r1 = 2131493156(0x7f0c0124, float:1.8609784E38)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.fAHcM0$iClAe9$tLHcX1> r2 = r3.providersList
            r0.<init>(r1, r2)
            r3.skuAdapter = r0
            vUK9P3.vj.teUXU7.nrbxh9.jJCQI7 r0 = new vUK9P3.vj.teUXU7.nrbxh9.jJCQI7
            r1 = 2131493157(0x7f0c0125, float:1.8609786E38)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.fAHcM0$iClAe9$tLHcX1> r2 = r3.providersList
            r0.<init>(r1, r2)
            r3.skuAdapterList = r0
            boolean r0 = r3.isList
            if (r0 == 0) goto L3f
            androidx.recyclerview.widget.LinearLayoutManager r0 = new androidx.recyclerview.widget.LinearLayoutManager
            android.content.Context r1 = r3.getContext()
            r0.<init>(r1)
            T extends androidx.databinding.ViewDataBinding r1 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r1 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r1
            androidx.recyclerview.widget.RecyclerView r1 = r1.skuRecyclerview
            r1.setLayoutManager(r0)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.skuRecyclerview
            vUK9P3.vj.teUXU7.nrbxh9.jJCQI7 r1 = r3.skuAdapterList
            r0.setAdapter(r1)
            goto L5d
        L3f:
            vUK9P3.vj.teUXU7.ui.xMHqp8.uBwgS1$1 r0 = new vUK9P3.vj.teUXU7.ui.xMHqp8.uBwgS1$1
            android.content.Context r1 = r3.getContext()
            r2 = 3
            r0.<init>(r3, r1, r2)
            T extends androidx.databinding.ViewDataBinding r1 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r1 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r1
            androidx.recyclerview.widget.RecyclerView r1 = r1.skuRecyclerview
            r1.setLayoutManager(r0)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.skuRecyclerview
            vUK9P3.vj.teUXU7.nrbxh9.jJCQI7 r1 = r3.skuAdapter
            r0.setAdapter(r1)
        L5d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.uBwgS1.nSMXH2():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void vWi0g9(int r5, boolean r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.fAHcM0$iClAe9$tLHcX1> r1 = r4.providersList
            java.lang.Object r5 = r1.get(r5)
            vUK9P3.vj.teUXU7.uGmoy8.fAHcM0$iClAe9$tLHcX1 r5 = (vUK9P3.vj.teUXU7.uGmoy8.fAHcM0.iClAe9.tLHcX1) r5
            int r5 = r5.getAmount()
            java.lang.StringBuilder r5 = r0.append(r5)
            java.lang.String r0 = "DDmDQ"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r5 = r5.toString()
            r4.amount = r5
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "DDmDF"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r5.<init>(r0)
            java.lang.String r0 = r4.amount
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r0 = "DDmDP"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.StringBuilder r5 = r5.append(r0)
            double r0 = r4.maxAmount
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r5 = r5.toString()
            java.lang.String r0 = "DDmDB"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            android.util.Log.e(r0, r5)
            java.lang.String r5 = r4.amount
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 != 0) goto La8
            java.lang.String r5 = r4.amount
            double r0 = java.lang.Double.parseDouble(r5)
            double r2 = r4.maxAmount
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 > 0) goto L92
            T extends androidx.databinding.ViewDataBinding r5 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r5 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r5
            android.widget.EditText r5 = r5.inputAmount
            java.lang.String r6 = r4.amount
            r5.setText(r6)
            T extends androidx.databinding.ViewDataBinding r5 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r5 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r5
            android.widget.EditText r5 = r5.inputAmount
            java.lang.String r6 = r4.amount
            int r6 = r6.length()
            r5.setSelection(r6)
            T extends androidx.databinding.ViewDataBinding r5 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r5 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r5
            android.widget.TextView r5 = r5.errorTip
            r6 = 8
            r5.setVisibility(r6)
            goto La8
        L92:
            if (r6 == 0) goto L9f
            T extends androidx.databinding.ViewDataBinding r5 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r5 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r5
            android.widget.TextView r5 = r5.errorTip
            r6 = 0
            r5.setVisibility(r6)
            goto La8
        L9f:
            java.lang.String r5 = "DDmDj"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            r4.sF5qg6(r5)
        La8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.uBwgS1.vWi0g9(int, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.sPTVn4
    protected boolean disableTitleBar() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.uBwgS1.disableTitleBar():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String getAmount() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r0
            android.widget.EditText r0 = r0.inputAmount
            android.text.Editable r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.uBwgS1.getAmount():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.sPTVn4
    protected int getLayoutId() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2131493119(0x7f0c00ff, float:1.860971E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.uBwgS1.getLayoutId():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String itemCode() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.showCustom
            if (r0 == 0) goto L2b
            int r0 = r2.clickPos
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.fAHcM0$iClAe9$tLHcX1> r1 = r2.providersList
            int r1 = r1.size()
            int r1 = r1 + (-1)
            if (r0 != r1) goto L1c
            java.lang.String r0 = "DDmDb"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            return r0
        L1c:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.fAHcM0$iClAe9$tLHcX1> r0 = r2.providersList
            int r1 = r2.clickPos
            java.lang.Object r0 = r0.get(r1)
            vUK9P3.vj.teUXU7.uGmoy8.fAHcM0$iClAe9$tLHcX1 r0 = (vUK9P3.vj.teUXU7.uGmoy8.fAHcM0.iClAe9.tLHcX1) r0
            java.lang.String r0 = r0.getItemCode()
            return r0
        L2b:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.fAHcM0$iClAe9$tLHcX1> r0 = r2.providersList
            int r1 = r2.clickPos
            java.lang.Object r0 = r0.get(r1)
            vUK9P3.vj.teUXU7.uGmoy8.fAHcM0$iClAe9$tLHcX1 r0 = (vUK9P3.vj.teUXU7.uGmoy8.fAHcM0.iClAe9.tLHcX1) r0
            java.lang.String r0 = r0.getItemCode()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.uBwgS1.itemCode():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initListener$0$com-vj-gcashperaoutlet-ui-fragment-SkuFragment, reason: not valid java name */
    /* synthetic */ void m1942xb81adb11(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r2
            android.widget.RadioGroup r2 = r2.rgOne
            r0 = -1
            r2.check(r0)
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r2
            android.widget.RadioGroup r2 = r2.rgTwo
            r2.check(r0)
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r2
            android.widget.RadioGroup r2 = r2.rgThree
            r2.check(r0)
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r2
            android.widget.RadioButton r2 = r2.rb350
            r0 = 0
            r2.setChecked(r0)
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r2
            android.widget.RadioButton r2 = r2.rb500
            r2.setChecked(r0)
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r2
            android.widget.EditText r2 = r2.inputAmount
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r0
            android.widget.EditText r0 = r0.inputAmount
            android.text.Editable r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            int r0 = r0.length()
            r2.setSelection(r0)
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r2
            android.widget.EditText r2 = r2.inputAmount
            android.content.Context r0 = r1.mContext
            vUK9P3.vj.teUXU7.zQOAa7.zf69Q3.showSoftInput(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.uBwgS1.m1942xb81adb11(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(android.widget.CompoundButton r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2.getId()
            r0 = -1
            switch(r2) {
                case 2131297254: goto L69;
                case 2131297255: goto Ld;
                case 2131297256: goto L4b;
                case 2131297257: goto L69;
                case 2131297258: goto L4b;
                case 2131297259: goto Ld;
                case 2131297260: goto L4b;
                case 2131297261: goto L2d;
                case 2131297262: goto L69;
                case 2131297263: goto Lf;
                case 2131297264: goto L2d;
                case 2131297265: goto Lf;
                case 2131297266: goto L2d;
                default: goto Ld;
            }
        Ld:
            goto L86
        Lf:
            if (r3 == 0) goto L86
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r2
            android.widget.RadioGroup r2 = r2.rgOne
            r2.check(r0)
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r2
            android.widget.RadioGroup r2 = r2.rgTwo
            r2.check(r0)
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r2
            android.widget.RadioGroup r2 = r2.rgThree
            r2.check(r0)
            goto L86
        L2d:
            if (r3 == 0) goto L86
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r2
            android.widget.RadioGroup r2 = r2.rgOne
            r2.check(r0)
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r2
            android.widget.RadioGroup r2 = r2.rgThree
            r2.check(r0)
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r2
            android.widget.RadioGroup r2 = r2.rgFour
            r2.check(r0)
            goto L86
        L4b:
            if (r3 == 0) goto L86
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r2
            android.widget.RadioGroup r2 = r2.rgTwo
            r2.check(r0)
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r2
            android.widget.RadioGroup r2 = r2.rgThree
            r2.check(r0)
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r2
            android.widget.RadioGroup r2 = r2.rgFour
            r2.check(r0)
            goto L86
        L69:
            if (r3 == 0) goto L86
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r2
            android.widget.RadioGroup r2 = r2.rgOne
            r2.check(r0)
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r2
            android.widget.RadioGroup r2 = r2.rgTwo
            r2.check(r0)
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r2
            android.widget.RadioGroup r2 = r2.rgFour
            r2.check(r0)
        L86:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.uBwgS1.onCheckedChanged(android.widget.CompoundButton, boolean):void");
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
            switch(r5) {
                case 2131297254: goto L67;
                case 2131297255: goto Lc;
                case 2131297256: goto L5e;
                case 2131297257: goto L55;
                case 2131297258: goto L4c;
                case 2131297259: goto Lc;
                case 2131297260: goto L43;
                case 2131297261: goto L3a;
                case 2131297262: goto L31;
                case 2131297263: goto L28;
                case 2131297264: goto L1f;
                case 2131297265: goto L16;
                case 2131297266: goto Ld;
                default: goto Lc;
            }
        Lc:
            goto L6f
        Ld:
            java.lang.String r5 = "DDmDN"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            r4.amount = r5
            goto L6f
        L16:
            java.lang.String r5 = "DDm7s"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            r4.amount = r5
            goto L6f
        L1f:
            java.lang.String r5 = "DDm7n"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            r4.amount = r5
            goto L6f
        L28:
            java.lang.String r5 = "DDm7D"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            r4.amount = r5
            goto L6f
        L31:
            java.lang.String r5 = "DDm77"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            r4.amount = r5
            goto L6f
        L3a:
            java.lang.String r5 = "DDm78"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            r4.amount = r5
            goto L6f
        L43:
            java.lang.String r5 = "DDm7e"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            r4.amount = r5
            goto L6f
        L4c:
            java.lang.String r5 = "DDm7m"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            r4.amount = r5
            goto L6f
        L55:
            java.lang.String r5 = "DDm7I"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            r4.amount = r5
            goto L6f
        L5e:
            java.lang.String r5 = "DDm70"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            r4.amount = r5
            goto L6f
        L67:
            java.lang.String r5 = "DDm7L"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            r4.amount = r5
        L6f:
            java.lang.String r5 = r4.amount
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 != 0) goto La7
            java.lang.String r5 = r4.amount
            double r0 = java.lang.Double.parseDouble(r5)
            double r2 = r4.maxAmount
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 > 0) goto L9e
            T extends androidx.databinding.ViewDataBinding r5 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r5 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r5
            android.widget.EditText r5 = r5.inputAmount
            java.lang.String r0 = r4.amount
            r5.setText(r0)
            T extends androidx.databinding.ViewDataBinding r5 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r5 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r5
            android.widget.EditText r5 = r5.inputAmount
            java.lang.String r0 = r4.amount
            int r0 = r0.length()
            r5.setSelection(r0)
            goto La7
        L9e:
            java.lang.String r5 = "DDm7t"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            r4.sF5qg6(r5)
        La7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.uBwgS1.onClick(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.h6Xwi8
    public void onItemClick(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1 r2, android.view.View r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.clickPos = r4
            r1.dDbC23(r2, r4)
            boolean r3 = r1.showCustom
            r0 = 1
            if (r3 == 0) goto L27
            int r2 = r2.getItemCount()
            int r2 = r2 - r0
            if (r4 != r2) goto L22
            T extends androidx.databinding.ViewDataBinding r2 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r2
            android.widget.EditText r2 = r2.inputAmount
            android.content.Context r3 = r1.mContext
            vUK9P3.vj.teUXU7.zQOAa7.zf69Q3.showSoftInput(r2, r3)
            goto L2a
        L22:
            r2 = 0
            r1.vWi0g9(r4, r2)
            goto L2a
        L27:
            r1.vWi0g9(r4, r0)
        L2a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.uBwgS1.onItemClick(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1, android.view.View, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.sPTVn4, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(android.view.View r2, android.os.Bundle r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.ddly53()
            r1.eENyU0()
            r1.nSMXH2()
            r1.lNRRb5()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.uBwgS1.onViewCreated(android.view.View, android.os.Bundle):void");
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
            double r0 = r5.getCreditsBalance()
            r4.maxAmount = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DDm7x"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.<init>(r1)
            double r1 = r4.maxAmount
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "DDm72"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            android.util.Log.e(r1, r0)
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r0
            android.widget.TextView r0 = r0.tvMaxAmount
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "DDm7T"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.<init>(r2)
            double r2 = r4.maxAmount
            java.lang.String r2 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.bdyqi4(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.setText(r1)
            r0 = 1
            android.text.InputFilter[] r0 = new android.text.InputFilter[r0]
            vUK9P3.vj.teUXU7.zQOAa7.vtrUj9 r1 = new vUK9P3.vj.teUXU7.zQOAa7.vtrUj9
            r1.<init>()
            double r2 = r5.getCreditsBalance()
            float r5 = (float) r2
            vUK9P3.vj.teUXU7.zQOAa7.vtrUj9 r5 = r1.setMAX_VALUE(r5)
            r1 = 0
            r0[r1] = r5
            T extends androidx.databinding.ViewDataBinding r5 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r5 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r5
            android.widget.EditText r5 = r5.inputAmount
            r5.setFilters(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.uBwgS1.searchCreditSuccessful(vUK9P3.vj.teUXU7.uGmoy8.zH6Il1):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.uBwgS1.searchCreditfail():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setData(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.fAHcM0.iClAe9.tLHcX1> r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.showCustom = r3
            r1.levez2(r3)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.fAHcM0$iClAe9$tLHcX1> r0 = r1.providersList
            r0.clear()
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.fAHcM0$iClAe9$tLHcX1> r0 = r1.providersList
            r0.addAll(r2)
            r1.setInit()
            vUK9P3.vj.teUXU7.nrbxh9.jJCQI7 r0 = r1.skuAdapter
            r0.isShowCutom(r3)
            vUK9P3.vj.teUXU7.nrbxh9.jJCQI7 r3 = r1.skuAdapterList
            r0 = 0
            java.lang.Object r2 = r2.get(r0)
            vUK9P3.vj.teUXU7.uGmoy8.fAHcM0$iClAe9$tLHcX1 r2 = (vUK9P3.vj.teUXU7.uGmoy8.fAHcM0.iClAe9.tLHcX1) r2
            boolean r2 = r2.isDisplaySKUDescription()
            r3.isList(r2)
            vUK9P3.vj.teUXU7.nrbxh9.jJCQI7 r2 = r1.skuAdapterList
            r2.notifyDataSetChanged()
            vUK9P3.vj.teUXU7.nrbxh9.jJCQI7 r2 = r1.skuAdapter
            r2.notifyDataSetChanged()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.uBwgS1.setData(java.util.List, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setInit() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r0
            android.widget.TextView r0 = r0.errorTip
            r1 = 8
            r0.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.uvrKg9) r0
            android.widget.EditText r0 = r0.inputAmount
            java.lang.String r1 = "DDm7Y"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.setText(r1)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.fAHcM0$iClAe9$tLHcX1> r0 = r3.providersList
            java.util.Iterator r0 = r0.iterator()
        L25:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L36
            java.lang.Object r1 = r0.next()
            vUK9P3.vj.teUXU7.uGmoy8.fAHcM0$iClAe9$tLHcX1 r1 = (vUK9P3.vj.teUXU7.uGmoy8.fAHcM0.iClAe9.tLHcX1) r1
            r2 = 0
            r1.setCheck(r2)
            goto L25
        L36:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.uBwgS1.setInit():void");
    }
}
