package vUK9P3.vj.teUXU7.ui.xL32i4;

import android.view.MotionEvent;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Date;
import ucu082.bbvhp7.ptVfJ6.yUUEw2;
import ucu082.yVE3a9.jcUT21;
import vUK9P3.v6Lhm3.qp12q6.mUdVZ1.wJfbB2;

/* JADX INFO: loaded from: classes2.dex */
public class sYMFU6 extends zoLK42 implements CompoundButton.OnCheckedChangeListener, RadioGroup.OnCheckedChangeListener {
    private boolean btnFlag;
    private Date dateEnd;
    private Date dateStart;
    private Calendar endDate;
    private String endTime;
    private boolean isCheck;
    private ImageView ivDatePickFrom;
    private ImageView ivDatePickTo;
    private wJfbB2 pvTime;
    private RadioButton rb_all;
    private RadioButton rb_ecbill;
    private RadioButton rb_eccash;
    private RadioButton rb_ecload;
    private RadioButton rb_gopay;
    private RadioButton rb_remit;
    private RadioButton rb_voucher;
    private RadioGroup rg_one;
    private RadioGroup rg_three;
    private RadioGroup rg_two;
    private Calendar selectedDate;
    private Calendar startDate;
    private String startTime;
    private String transactionType;
    private TextView tvEndTime;
    private TextView tvStartTime;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public sYMFU6() {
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
            r1.isCheck = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sYMFU6.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$000(vUK9P3.vj.teUXU7.ui.xL32i4.sYMFU6 r1, java.util.Date r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.setDate(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sYMFU6.access$000(vUK9P3.vj.teUXU7.ui.xL32i4.sYMFU6, java.util.Date):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void bjtds4() {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Calendar r0 = java.util.Calendar.getInstance()
            r9.selectedDate = r0
            java.util.Calendar r0 = java.util.Calendar.getInstance()
            r9.startDate = r0
            java.util.Calendar r0 = java.util.Calendar.getInstance()
            r9.endDate = r0
            java.util.Calendar r0 = r9.startDate
            java.util.Calendar r1 = r9.selectedDate
            r2 = 1
            int r1 = r1.get(r2)
            int r1 = r1 - r2
            r3 = 0
            r0.set(r1, r3, r2)
            java.util.Calendar r0 = r9.endDate
            java.util.Calendar r1 = r9.selectedDate
            int r1 = r1.get(r2)
            int r1 = r1 + r2
            r2 = 11
            r3 = 31
            r0.set(r1, r2, r3)
            vUK9P3.v6Lhm3.qp12q6.qkC052.x8dK62 r0 = new vUK9P3.v6Lhm3.qp12q6.qkC052.x8dK62
            vUK9P3.vj.teUXU7.ui.xL32i4.sYMFU6$1 r1 = new vUK9P3.vj.teUXU7.ui.xL32i4.sYMFU6$1
            r1.<init>(r9)
            r0.<init>(r9, r1)
            java.lang.String r1 = "DDeGy"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            vUK9P3.v6Lhm3.qp12q6.qkC052.x8dK62 r0 = r0.setCancelText(r1)
            java.lang.String r1 = "DDeGl"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            vUK9P3.v6Lhm3.qp12q6.qkC052.x8dK62 r2 = r0.setSubmitText(r1)
            java.lang.String r7 = "DDeGq"
            java.lang.String r7 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r7)
            java.lang.String r8 = "DDeGV"
            java.lang.String r8 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r8)
            java.lang.String r3 = "DDeGv"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            java.lang.String r4 = "DDeGM"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            java.lang.String r5 = "DDeGk"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            java.lang.String r6 = "DDeGg"
            java.lang.String r6 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r6)
            vUK9P3.v6Lhm3.qp12q6.qkC052.x8dK62 r0 = r2.setLabel(r3, r4, r5, r6, r7, r8)
            java.util.Calendar r1 = r9.selectedDate
            vUK9P3.v6Lhm3.qp12q6.qkC052.x8dK62 r0 = r0.setDate(r1)
            android.content.res.Resources r1 = r9.getResources()
            r2 = 2131034161(0x7f050031, float:1.7678832E38)
            int r1 = r1.getColor(r2)
            vUK9P3.v6Lhm3.qp12q6.qkC052.x8dK62 r0 = r0.setTextColorCenter(r1)
            android.content.res.Resources r1 = r9.getResources()
            r2 = 2131034251(0x7f05008b, float:1.7679014E38)
            int r1 = r1.getColor(r2)
            vUK9P3.v6Lhm3.qp12q6.qkC052.x8dK62 r0 = r0.setTextColorOut(r1)
            java.util.Calendar r1 = r9.startDate
            java.util.Calendar r2 = r9.endDate
            vUK9P3.v6Lhm3.qp12q6.qkC052.x8dK62 r0 = r0.y49f28(r1, r2)
            vUK9P3.v6Lhm3.qp12q6.mUdVZ1.wJfbB2 r0 = r0.build()
            r9.pvTime = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sYMFU6.bjtds4():void");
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
            android.widget.TextView r0 = r2.title
            java.lang.String r1 = "DDeGd"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.setText(r1)
            android.widget.TextView r0 = r2.btnNext
            java.lang.String r1 = "DDeGa"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.setText(r1)
            r0 = 2131296750(0x7f0901ee, float:1.8211425E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r2.ivDatePickFrom = r0
            r0 = 2131296751(0x7f0901ef, float:1.8211428E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r2.ivDatePickTo = r0
            r0 = 2131297851(0x7f09063b, float:1.8213659E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r2.tvStartTime = r0
            r0 = 2131297727(0x7f0905bf, float:1.8213407E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r2.tvEndTime = r0
            r0 = 2131297307(0x7f09041b, float:1.8212555E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.RadioGroup r0 = (android.widget.RadioGroup) r0
            r2.rg_one = r0
            r0 = 2131297309(0x7f09041d, float:1.821256E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.RadioGroup r0 = (android.widget.RadioGroup) r0
            r2.rg_two = r0
            r0 = 2131297308(0x7f09041c, float:1.8212557E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.RadioGroup r0 = (android.widget.RadioGroup) r0
            r2.rg_three = r0
            r0 = 2131297267(0x7f0903f3, float:1.8212474E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.RadioButton r0 = (android.widget.RadioButton) r0
            r2.rb_all = r0
            r0 = 2131297271(0x7f0903f7, float:1.8212482E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.RadioButton r0 = (android.widget.RadioButton) r0
            r2.rb_ecload = r0
            r0 = 2131297269(0x7f0903f5, float:1.8212478E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.RadioButton r0 = (android.widget.RadioButton) r0
            r2.rb_ecbill = r0
            r0 = 2131297270(0x7f0903f6, float:1.821248E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.RadioButton r0 = (android.widget.RadioButton) r0
            r2.rb_eccash = r0
            r0 = 2131297275(0x7f0903fb, float:1.821249E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.RadioButton r0 = (android.widget.RadioButton) r0
            r2.rb_gopay = r0
            r0 = 2131297282(0x7f090402, float:1.8212505E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.RadioButton r0 = (android.widget.RadioButton) r0
            r2.rb_remit = r0
            r0 = 2131297285(0x7f090405, float:1.821251E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.RadioButton r0 = (android.widget.RadioButton) r0
            r2.rb_voucher = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sYMFU6.dzBDh8():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void gVx5r4(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.btnFlag = r2
            vUK9P3.v6Lhm3.qp12q6.mUdVZ1.wJfbB2 r2 = r1.pvTime
            r2.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sYMFU6.gVx5r4(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void jKQ8Q4() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.TextView r0 = r2.tvEndTime
            java.lang.String r1 = "DDeGp"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.setText(r1)
            android.widget.TextView r0 = r2.tvStartTime
            r0.setText(r1)
            r0 = 0
            r2.dateStart = r0
            r2.dateEnd = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sYMFU6.jKQ8Q4():void");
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
            android.widget.ImageView r0 = r1.ivDatePickFrom
            r0.setOnClickListener(r1)
            android.widget.ImageView r0 = r1.ivDatePickTo
            r0.setOnClickListener(r1)
            android.widget.RadioButton r0 = r1.rb_all
            r0.setOnClickListener(r1)
            android.widget.RadioButton r0 = r1.rb_ecload
            r0.setOnClickListener(r1)
            android.widget.RadioButton r0 = r1.rb_ecbill
            r0.setOnClickListener(r1)
            android.widget.RadioButton r0 = r1.rb_eccash
            r0.setOnClickListener(r1)
            android.widget.RadioButton r0 = r1.rb_gopay
            r0.setOnClickListener(r1)
            android.widget.RadioButton r0 = r1.rb_remit
            r0.setOnClickListener(r1)
            android.widget.RadioButton r0 = r1.rb_voucher
            r0.setOnClickListener(r1)
            android.widget.RadioButton r0 = r1.rb_all
            r0.setOnCheckedChangeListener(r1)
            android.widget.RadioButton r0 = r1.rb_ecload
            r0.setOnCheckedChangeListener(r1)
            android.widget.RadioButton r0 = r1.rb_ecbill
            r0.setOnCheckedChangeListener(r1)
            android.widget.RadioButton r0 = r1.rb_eccash
            r0.setOnCheckedChangeListener(r1)
            android.widget.RadioButton r0 = r1.rb_gopay
            r0.setOnCheckedChangeListener(r1)
            android.widget.RadioButton r0 = r1.rb_remit
            r0.setOnCheckedChangeListener(r1)
            android.widget.RadioButton r0 = r1.rb_voucher
            r0.setOnCheckedChangeListener(r1)
            android.widget.RadioGroup r0 = r1.rg_one
            r0.setOnCheckedChangeListener(r1)
            android.widget.RadioGroup r0 = r1.rg_two
            r0.setOnCheckedChangeListener(r1)
            android.widget.RadioGroup r0 = r1.rg_three
            r0.setOnCheckedChangeListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sYMFU6.lNRRb5():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void s5tCe7() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Date r0 = r4.dateEnd
            if (r0 == 0) goto L29
            java.util.Date r0 = r4.dateStart
            if (r0 == 0) goto L29
            long r0 = r0.getTime()
            java.util.Date r2 = r4.dateEnd
            long r2 = r2.getTime()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L29
            r0 = 2131821316(0x7f110304, float:1.9275372E38)
            java.lang.String r0 = r4.getString(r0)
            r1 = 1
            r4.sF5qg6(r0, r1)
            r4.jKQ8Q4()
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sYMFU6.s5tCe7():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setDate(java.util.Date r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.btnFlag
            java.lang.String r1 = "DDeGS"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            if (r0 == 0) goto L1d
            r2.dateStart = r3
            java.lang.String r3 = vUK9P3.vj.teUXU7.zQOAa7.futxF6.getTime(r3, r1)
            r2.startTime = r3
            android.widget.TextView r0 = r2.tvStartTime
            r0.setText(r3)
            goto L2a
        L1d:
            r2.dateEnd = r3
            java.lang.String r3 = vUK9P3.vj.teUXU7.zQOAa7.futxF6.getTime(r3, r1)
            r2.endTime = r3
            android.widget.TextView r0 = r2.tvEndTime
            r0.setText(r3)
        L2a:
            r2.s5tCe7()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sYMFU6.setDate(java.util.Date):void");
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
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.btnBottomOnclick()
            boolean r0 = r5.isCheck
            if (r0 != 0) goto L17
            r0 = 2131821308(0x7f1102fc, float:1.9275356E38)
            java.lang.String r0 = r5.getString(r0)
            r5.sF5qg6(r0)
            return
        L17:
            java.lang.String r0 = r5.startTime
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L3e
            java.lang.String r0 = r5.endTime
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L28
            goto L3e
        L28:
            org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.getDefault()
            vUK9P3.vj.teUXU7.jb6uj2.hj9ZH6 r1 = new vUK9P3.vj.teUXU7.jb6uj2.hj9ZH6
            java.lang.String r2 = r5.transactionType
            java.lang.String r3 = r5.startTime
            java.lang.String r4 = r5.endTime
            r1.<init>(r2, r3, r4)
            r0.post(r1)
            r5.finish()
            return
        L3e:
            r0 = 2131821307(0x7f1102fb, float:1.9275353E38)
            java.lang.String r0 = r5.getString(r0)
            r5.sF5qg6(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sYMFU6.btnBottomOnclick():void");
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
                case 2131297267: goto L28;
                case 2131297269: goto L28;
                case 2131297270: goto L1b;
                case 2131297271: goto L28;
                case 2131297275: goto L1b;
                case 2131297282: goto L1b;
                case 2131297285: goto Le;
                default: goto Ld;
            }
        Ld:
            goto L34
        Le:
            if (r3 == 0) goto L34
            android.widget.RadioGroup r2 = r1.rg_one
            r2.check(r0)
            android.widget.RadioGroup r2 = r1.rg_two
            r2.check(r0)
            goto L34
        L1b:
            if (r3 == 0) goto L34
            android.widget.RadioGroup r2 = r1.rg_one
            r2.check(r0)
            android.widget.RadioGroup r2 = r1.rg_three
            r2.check(r0)
            goto L34
        L28:
            if (r3 == 0) goto L34
            android.widget.RadioGroup r2 = r1.rg_two
            r2.check(r0)
            android.widget.RadioGroup r2 = r1.rg_three
            r2.check(r0)
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sYMFU6.onCheckedChanged(android.widget.CompoundButton, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(android.widget.RadioGroup r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 1
            r1.isCheck = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sYMFU6.onCheckedChanged(android.widget.RadioGroup, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.ui.xL32i4.zoLK42, android.view.View.OnClickListener
    public void onClick(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onClick(r2)
            int r2 = r2.getId()
            switch(r2) {
                case 2131296750: goto L54;
                case 2131296751: goto L4f;
                case 2131297267: goto L46;
                case 2131297269: goto L3d;
                case 2131297270: goto L34;
                case 2131297271: goto L2b;
                case 2131297275: goto L22;
                case 2131297282: goto L19;
                case 2131297285: goto L10;
                default: goto Lf;
            }
        Lf:
            goto L58
        L10:
            java.lang.String r2 = "DDeGu"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.transactionType = r2
            goto L58
        L19:
            java.lang.String r2 = "DDeGc"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.transactionType = r2
            goto L58
        L22:
            java.lang.String r2 = "DDeGO"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.transactionType = r2
            goto L58
        L2b:
            java.lang.String r2 = "DDeGo"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.transactionType = r2
            goto L58
        L34:
            java.lang.String r2 = "DDeGi"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.transactionType = r2
            goto L58
        L3d:
            java.lang.String r2 = "DDeGC"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.transactionType = r2
            goto L58
        L46:
            java.lang.String r2 = "DDeG3"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.transactionType = r2
            goto L58
        L4f:
            r2 = 0
            r1.gVx5r4(r2)
            goto L58
        L54:
            r2 = 1
            r1.gVx5r4(r2)
        L58:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sYMFU6.onClick(android.view.View):void");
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
            super.onCreate(r2)
            r1.dzBDh8()
            r1.lNRRb5()
            r1.bjtds4()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sYMFU6.onCreate(android.os.Bundle):void");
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
            r0 = 2131493035(0x7f0c00ab, float:1.8609539E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sYMFU6.setContentId():int");
    }
}
