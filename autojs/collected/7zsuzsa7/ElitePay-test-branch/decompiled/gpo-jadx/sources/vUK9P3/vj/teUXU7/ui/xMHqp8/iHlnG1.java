package vUK9P3.vj.teUXU7.ui.xMHqp8;

import android.app.DialogFragment;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class iHlnG1 extends DialogFragment implements CompoundButton.OnCheckedChangeListener, View.OnClickListener {
    private TextView btnFilter;
    private String filter;
    private RadioButton rb_all;
    private RadioButton rb_cash;
    private RadioButton rb_loan;
    private RadioButton rb_paid;
    private RadioButton rb_past;
    private RadioButton rb_unpaid;
    private RadioGroup rg_one;
    private RadioGroup rg_two;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public iHlnG1() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.iHlnG1.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void dzBDh8(android.app.Dialog r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2131297267(0x7f0903f3, float:1.8212474E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.RadioButton r0 = (android.widget.RadioButton) r0
            r1.rb_all = r0
            r0 = 2131297268(0x7f0903f4, float:1.8212476E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.RadioButton r0 = (android.widget.RadioButton) r0
            r1.rb_cash = r0
            r0 = 2131297276(0x7f0903fc, float:1.8212492E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.RadioButton r0 = (android.widget.RadioButton) r0
            r1.rb_loan = r0
            r0 = 2131297284(0x7f090404, float:1.8212509E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.RadioButton r0 = (android.widget.RadioButton) r0
            r1.rb_unpaid = r0
            r0 = 2131297280(0x7f090400, float:1.82125E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.RadioButton r0 = (android.widget.RadioButton) r0
            r1.rb_past = r0
            r0 = 2131297279(0x7f0903ff, float:1.8212498E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.RadioButton r0 = (android.widget.RadioButton) r0
            r1.rb_paid = r0
            r0 = 2131297307(0x7f09041b, float:1.8212555E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.RadioGroup r0 = (android.widget.RadioGroup) r0
            r1.rg_one = r0
            r0 = 2131297309(0x7f09041d, float:1.821256E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.RadioGroup r0 = (android.widget.RadioGroup) r0
            r1.rg_two = r0
            r0 = 2131296410(0x7f09009a, float:1.8210736E38)
            android.view.View r2 = r2.findViewById(r0)
            android.widget.TextView r2 = (android.widget.TextView) r2
            r1.btnFilter = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.iHlnG1.dzBDh8(android.app.Dialog):void");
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
            android.widget.RadioButton r0 = r1.rb_all
            r0.setOnCheckedChangeListener(r1)
            android.widget.RadioButton r0 = r1.rb_cash
            r0.setOnCheckedChangeListener(r1)
            android.widget.RadioButton r0 = r1.rb_unpaid
            r0.setOnCheckedChangeListener(r1)
            android.widget.RadioButton r0 = r1.rb_loan
            r0.setOnCheckedChangeListener(r1)
            android.widget.RadioButton r0 = r1.rb_past
            r0.setOnCheckedChangeListener(r1)
            android.widget.RadioButton r0 = r1.rb_paid
            r0.setOnCheckedChangeListener(r1)
            android.widget.RadioButton r0 = r1.rb_all
            r0.setOnClickListener(r1)
            android.widget.RadioButton r0 = r1.rb_cash
            r0.setOnClickListener(r1)
            android.widget.RadioButton r0 = r1.rb_unpaid
            r0.setOnClickListener(r1)
            android.widget.RadioButton r0 = r1.rb_loan
            r0.setOnClickListener(r1)
            android.widget.RadioButton r0 = r1.rb_past
            r0.setOnClickListener(r1)
            android.widget.RadioButton r0 = r1.rb_paid
            r0.setOnClickListener(r1)
            android.widget.TextView r0 = r1.btnFilter
            r0.setOnClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.iHlnG1.lNRRb5():void");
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
                case 2131297267: goto L16;
                case 2131297268: goto L16;
                case 2131297276: goto L16;
                case 2131297279: goto Le;
                case 2131297280: goto Le;
                case 2131297284: goto Le;
                default: goto Ld;
            }
        Ld:
            goto L1d
        Le:
            if (r3 == 0) goto L1d
            android.widget.RadioGroup r2 = r1.rg_one
            r2.check(r0)
            goto L1d
        L16:
            if (r3 == 0) goto L1d
            android.widget.RadioGroup r2 = r1.rg_two
            r2.check(r0)
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.iHlnG1.onCheckedChanged(android.widget.CompoundButton, boolean):void");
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
            switch(r3) {
                case 2131296410: goto L43;
                case 2131297267: goto L3a;
                case 2131297268: goto L31;
                case 2131297276: goto L28;
                case 2131297279: goto L1f;
                case 2131297280: goto L16;
                case 2131297284: goto Ld;
                default: goto Lc;
            }
        Lc:
            goto L54
        Ld:
            java.lang.String r3 = "DDmDa"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r2.filter = r3
            goto L54
        L16:
            java.lang.String r3 = "DDmDS"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r2.filter = r3
            goto L54
        L1f:
            java.lang.String r3 = "DDmDu"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r2.filter = r3
            goto L54
        L28:
            java.lang.String r3 = "DDmDc"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r2.filter = r3
            goto L54
        L31:
            java.lang.String r3 = "DDmDO"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r2.filter = r3
            goto L54
        L3a:
            java.lang.String r3 = "DDmDo"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r2.filter = r3
            goto L54
        L43:
            org.greenrobot.eventbus.EventBus r3 = org.greenrobot.eventbus.EventBus.getDefault()
            vUK9P3.vj.teUXU7.jb6uj2.ao26E2 r0 = new vUK9P3.vj.teUXU7.jb6uj2.ao26E2
            java.lang.String r1 = r2.filter
            r0.<init>(r1)
            r3.post(r0)
            r2.dismiss()
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.iHlnG1.onClick(android.view.View):void");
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
    public android.app.Dialog onCreateDialog(android.os.Bundle r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.app.Dialog r4 = new android.app.Dialog
            android.app.Activity r0 = r3.getActivity()
            r1 = 2131886355(0x7f120113, float:1.9407287E38)
            r4.<init>(r0, r1)
            r0 = 1
            r4.requestWindowFeature(r0)
            r1 = 2131493116(0x7f0c00fc, float:1.8609703E38)
            r4.setContentView(r1)
            r4.setCanceledOnTouchOutside(r0)
            android.view.Window r0 = r4.getWindow()
            r1 = 2131886083(0x7f120003, float:1.9406735E38)
            r0.setWindowAnimations(r1)
            android.graphics.drawable.ColorDrawable r1 = new android.graphics.drawable.ColorDrawable
            r2 = 0
            r1.<init>(r2)
            r0.setBackgroundDrawable(r1)
            android.view.WindowManager$LayoutParams r1 = r0.getAttributes()
            r2 = -1
            r1.width = r2
            r2 = 1133903872(0x43960000, float:300.0)
            int r2 = vUK9P3.x7n5I1.bWqvP0.zQOAa7.aOLNT6.z8qBx0(r2)
            r1.height = r2
            r2 = 80
            r1.gravity = r2
            r0.setAttributes(r1)
            r3.dzBDh8(r4)
            r3.lNRRb5()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.iHlnG1.onCreateDialog(android.os.Bundle):android.app.Dialog");
    }
}
