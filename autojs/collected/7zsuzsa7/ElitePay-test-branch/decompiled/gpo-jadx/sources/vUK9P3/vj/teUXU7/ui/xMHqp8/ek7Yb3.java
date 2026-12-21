package vUK9P3.vj.teUXU7.ui.xMHqp8;

import android.app.DialogFragment;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1;
import vUK9P3.vj.teUXU7.nrbxh9.uUPaS7;
import vUK9P3.vj.teUXU7.uGmoy8.vimbV9;

/* JADX INFO: loaded from: classes2.dex */
public class ek7Yb3 extends DialogFragment implements zvvOD1.h6Xwi8, View.OnClickListener {
    private uUPaS7 adapter;
    private TextView cancel;
    private List<vimbV9> customersList;
    private boolean flag;
    private String keyFrom;
    private TextView next;
    private RecyclerView recyclerView;
    private TextView tvPhoneFrom;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ek7Yb3() {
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
            r1.flag = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.ek7Yb3.<init>():void");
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
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Bundle r0 = r3.getArguments()
            java.lang.String r1 = "DDm71"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.io.Serializable r0 = r0.getSerializable(r1)
            java.util.List r0 = (java.util.List) r0
            r3.customersList = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r0 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r1 = "DDm7R"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = r0.getString(r1)
            r3.keyFrom = r0
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.vimbV9> r0 = r3.customersList
            if (r0 == 0) goto L43
            r0 = 0
            r1 = r0
        L2d:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.vimbV9> r2 = r3.customersList
            int r2 = r2.size()
            if (r1 >= r2) goto L43
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.vimbV9> r2 = r3.customersList
            java.lang.Object r2 = r2.get(r1)
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r2 = (vUK9P3.vj.teUXU7.uGmoy8.vimbV9) r2
            r2.setCheck(r0)
            int r1 = r1 + 1
            goto L2d
        L43:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.ek7Yb3.ddly53():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void dzBDh8(android.app.Dialog r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2131297218(0x7f0903c2, float:1.8212375E38)
            android.view.View r0 = r4.findViewById(r0)
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            r3.recyclerView = r0
            r0 = 2131297147(0x7f09037b, float:1.821223E38)
            android.view.View r0 = r4.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r3.next = r0
            r0 = 2131296425(0x7f0900a9, float:1.8210766E38)
            android.view.View r0 = r4.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r3.cancel = r0
            r0 = 2131297807(0x7f09060f, float:1.821357E38)
            android.view.View r4 = r4.findViewById(r0)
            android.widget.TextView r4 = (android.widget.TextView) r4
            r3.tvPhoneFrom = r4
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.vimbV9> r4 = r3.customersList
            if (r4 == 0) goto L79
            int r4 = r4.size()
            if (r4 <= 0) goto L79
            android.widget.TextView r4 = r3.tvPhoneFrom
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 2131821168(0x7f110270, float:1.9275072E38)
            java.lang.String r1 = r3.getString(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "DDm7W"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.vimbV9> r1 = r3.customersList
            r2 = 0
            java.lang.Object r1 = r1.get(r2)
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r1 = (vUK9P3.vj.teUXU7.uGmoy8.vimbV9) r1
            java.lang.String r1 = r1.getCustomerName()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "DDm7U"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r4.setText(r0)
        L79:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.ek7Yb3.dzBDh8(android.app.Dialog):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void kbRkI5(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.getDefault()
            vUK9P3.vj.teUXU7.jb6uj2.rLuYO9 r1 = new vUK9P3.vj.teUXU7.jb6uj2.rLuYO9
            r1.<init>(r3)
            r0.post(r1)
            r2.dismiss()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.ek7Yb3.kbRkI5(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void l8JRc2(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1 r6, int r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r0
        L7:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.vimbV9> r2 = r5.customersList
            int r2 = r2.size()
            r3 = 1
            if (r1 >= r2) goto L69
            if (r1 != r7) goto L5b
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.vimbV9> r2 = r5.customersList
            java.lang.Object r2 = r2.get(r1)
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r2 = (vUK9P3.vj.teUXU7.uGmoy8.vimbV9) r2
            r2.setCheck(r3)
            android.widget.TextView r2 = r5.tvPhoneFrom
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r4 = 2131821168(0x7f110270, float:1.9275072E38)
            java.lang.String r4 = r5.getString(r4)
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = "DDm79"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            java.lang.StringBuilder r3 = r3.append(r4)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.vimbV9> r4 = r5.customersList
            java.lang.Object r4 = r4.get(r1)
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r4 = (vUK9P3.vj.teUXU7.uGmoy8.vimbV9) r4
            java.lang.String r4 = r4.getCustomerName()
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = "DDm7r"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.setText(r3)
            goto L66
        L5b:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.vimbV9> r2 = r5.customersList
            java.lang.Object r2 = r2.get(r1)
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r2 = (vUK9P3.vj.teUXU7.uGmoy8.vimbV9) r2
            r2.setCheck(r0)
        L66:
            int r1 = r1 + 1
            goto L7
        L69:
            r5.flag = r3
            r6.notifyDataSetChanged()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.ek7Yb3.l8JRc2(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void lV1wY7(android.app.Dialog r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r3.requestWindowFeature(r0)
            r1 = 2131493121(0x7f0c0101, float:1.8609713E38)
            r3.setContentView(r1)
            r3.setCanceledOnTouchOutside(r0)
            android.view.Window r3 = r3.getWindow()
            r0 = 2131886083(0x7f120003, float:1.9406735E38)
            r3.setWindowAnimations(r0)
            android.graphics.drawable.ColorDrawable r0 = new android.graphics.drawable.ColorDrawable
            r1 = 0
            r0.<init>(r1)
            r3.setBackgroundDrawable(r0)
            android.view.WindowManager$LayoutParams r0 = r3.getAttributes()
            r1 = 1136984064(0x43c50000, float:394.0)
            int r1 = vUK9P3.x7n5I1.bWqvP0.zQOAa7.aOLNT6.z8qBx0(r1)
            r0.height = r1
            r1 = 17
            r0.gravity = r1
            r3.setAttributes(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.ek7Yb3.lV1wY7(android.app.Dialog):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void nc4YC4(java.lang.String r4, vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DDm7X"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L17
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.ujtsv0> r4 = vUK9P3.vj.teUXU7.ui.xL32i4.ujtsv0.class
            r3.wlknY8(r4, r5)
            return
        L17:
            java.lang.String r0 = "DDm7H"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r0 = r0.equals(r4)
            java.lang.String r1 = "DDm7K"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            if (r0 == 0) goto L3e
            android.content.Intent r4 = new android.content.Intent
            android.app.Activity r0 = r3.getActivity()
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.rnKif2> r2 = vUK9P3.vj.teUXU7.ui.xL32i4.rnKif2.class
            r4.<init>(r0, r2)
            r4.putExtra(r1, r5)
            r3.startActivity(r4)
            r3.dismiss()
            return
        L3e:
            java.lang.String r0 = "DDm7J"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L5f
            android.content.Intent r4 = new android.content.Intent
            android.app.Activity r0 = r3.getActivity()
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.gudJi0> r2 = vUK9P3.vj.teUXU7.ui.xL32i4.gudJi0.class
            r4.<init>(r0, r2)
            r4.putExtra(r1, r5)
            r3.startActivity(r4)
            r3.dismiss()
            return
        L5f:
            java.lang.String r0 = "DDm74"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto L7f
            android.content.Intent r4 = new android.content.Intent
            android.app.Activity r0 = r3.getActivity()
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.p9rRo7> r2 = vUK9P3.vj.teUXU7.ui.xL32i4.p9rRo7.class
            r4.<init>(r0, r2)
            r4.putExtra(r1, r5)
            r3.startActivity(r4)
            r3.dismiss()
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.ek7Yb3.nc4YC4(java.lang.String, vUK9P3.vj.teUXU7.uGmoy8.vimbV9):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void next() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.flag
            if (r0 == 0) goto L32
            r0 = 0
        La:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.vimbV9> r1 = r2.customersList
            int r1 = r1.size()
            if (r0 >= r1) goto L3b
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.vimbV9> r1 = r2.customersList
            java.lang.Object r1 = r1.get(r0)
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r1 = (vUK9P3.vj.teUXU7.uGmoy8.vimbV9) r1
            boolean r1 = r1.isCheck()
            if (r1 == 0) goto L2f
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.vimbV9> r1 = r2.customersList
            java.lang.Object r1 = r1.get(r0)
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r1 = (vUK9P3.vj.teUXU7.uGmoy8.vimbV9) r1
            java.lang.String r1 = r1.getMobile()
            r2.kbRkI5(r1)
        L2f:
            int r0 = r0 + 1
            goto La
        L32:
            java.lang.String r0 = "DDm7f"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r2.sF5qg6(r0)
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.ek7Yb3.next():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void ql56Q8() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.nrbxh9.uUPaS7 r0 = new vUK9P3.vj.teUXU7.nrbxh9.uUPaS7
            r1 = 2131493149(0x7f0c011d, float:1.860977E38)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.vimbV9> r2 = r3.customersList
            r0.<init>(r1, r2)
            r3.adapter = r0
            androidx.recyclerview.widget.RecyclerView r0 = r3.recyclerView
            androidx.recyclerview.widget.LinearLayoutManager r1 = new androidx.recyclerview.widget.LinearLayoutManager
            android.app.Activity r2 = r3.getActivity()
            r1.<init>(r2)
            r0.setLayoutManager(r1)
            androidx.recyclerview.widget.RecyclerView r0 = r3.recyclerView
            vUK9P3.vj.teUXU7.nrbxh9.uUPaS7 r1 = r3.adapter
            r0.setAdapter(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.ek7Yb3.ql56Q8():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void uPpBQ1() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.nrbxh9.uUPaS7 r0 = r1.adapter
            r0.setOnItemClickListener(r1)
            android.widget.TextView r0 = r1.next
            r0.setOnClickListener(r1)
            android.widget.TextView r0 = r1.cancel
            r0.setOnClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.ek7Yb3.uPpBQ1():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void wlknY8(java.lang.Class r3, vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Intent r0 = new android.content.Intent
            android.app.Activity r1 = r2.getActivity()
            r0.<init>(r1, r3)
            java.lang.String r3 = "DDm7w"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r0.putExtra(r3, r4)
            r2.startActivity(r0)
            r2.dismiss()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.ek7Yb3.wlknY8(java.lang.Class, vUK9P3.vj.teUXU7.uGmoy8.vimbV9):void");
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
            int r0 = r3.getId()
            r1 = 2131297147(0x7f09037b, float:1.821223E38)
            if (r0 != r1) goto L12
            r2.next()
            goto L1e
        L12:
            int r3 = r3.getId()
            r0 = 2131296425(0x7f0900a9, float:1.8210766E38)
            if (r3 != r0) goto L1e
            r2.dismiss()
        L1e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.ek7Yb3.onClick(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.app.DialogFragment
    public android.app.Dialog onCreateDialog(android.os.Bundle r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.ddly53()
            android.app.Dialog r3 = new android.app.Dialog
            android.app.Activity r0 = r2.getActivity()
            r1 = 2131886355(0x7f120113, float:1.9407287E38)
            r3.<init>(r0, r1)
            r2.lV1wY7(r3)
            r2.dzBDh8(r3)
            r2.ql56Q8()
            r2.uPpBQ1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.ek7Yb3.onCreateDialog(android.os.Bundle):android.app.Dialog");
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
            r1.l8JRc2(r2, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.ek7Yb3.onItemClick(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1, android.view.View, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void sF5qg6(java.lang.String r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.Toast r0 = new android.widget.Toast
            android.app.Activity r1 = r4.getActivity()
            r0.<init>(r1)
            android.app.Activity r1 = r4.getActivity()
            r2 = 2131493264(0x7f0c0190, float:1.8610003E38)
            r3 = 0
            android.view.View r1 = android.view.View.inflate(r1, r2, r3)
            r0.setView(r1)
            r2 = 2131297596(0x7f09053c, float:1.8213141E38)
            android.view.View r1 = r1.findViewById(r2)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r1.setText(r5)
            r5 = 0
            r0.setDuration(r5)
            r0.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.ek7Yb3.sF5qg6(java.lang.String):void");
    }
}
