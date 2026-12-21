package vUK9P3.v6Lhm3.qp12q6.mUdVZ1;

import android.view.View;
import ucu082.tv5zP4.jH2Jx5;

/* JADX INFO: loaded from: classes.dex */
public class wJfbB2 extends okp9L1 implements View.OnClickListener {
    private static final String TAG_CANCEL = jH2Jx5.s7Rg00("n0W");
    private static final String TAG_SUBMIT = jH2Jx5.s7Rg00("n0U");
    private rR3809 wheelTime;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public wJfbB2(vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r2.context
            r1.<init>(r0)
            r1.mPickerOptions = r2
            android.content.Context r2 = r2.context
            r1.dzBDh8(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.wJfbB2.<init>(vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809 access$000(vUK9P3.v6Lhm3.qp12q6.mUdVZ1.wJfbB2 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809 r1 = r1.wheelTime
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.wJfbB2.access$000(vUK9P3.v6Lhm3.qp12q6.mUdVZ1.wJfbB2):vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void cpdha6() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r0 = r4.mPickerOptions
            java.util.Calendar r0 = r0.startDate
            if (r0 == 0) goto L48
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r0 = r4.mPickerOptions
            java.util.Calendar r0 = r0.endDate
            if (r0 == 0) goto L48
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r0 = r4.mPickerOptions
            java.util.Calendar r0 = r0.date
            if (r0 == 0) goto L3f
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r0 = r4.mPickerOptions
            java.util.Calendar r0 = r0.date
            long r0 = r0.getTimeInMillis()
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r2 = r4.mPickerOptions
            java.util.Calendar r2 = r2.startDate
            long r2 = r2.getTimeInMillis()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L3f
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r0 = r4.mPickerOptions
            java.util.Calendar r0 = r0.date
            long r0 = r0.getTimeInMillis()
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r2 = r4.mPickerOptions
            java.util.Calendar r2 = r2.endDate
            long r2 = r2.getTimeInMillis()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L65
        L3f:
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r0 = r4.mPickerOptions
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r1 = r4.mPickerOptions
            java.util.Calendar r1 = r1.startDate
            r0.date = r1
            goto L65
        L48:
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r0 = r4.mPickerOptions
            java.util.Calendar r0 = r0.startDate
            if (r0 == 0) goto L57
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r0 = r4.mPickerOptions
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r1 = r4.mPickerOptions
            java.util.Calendar r1 = r1.startDate
            r0.date = r1
            goto L65
        L57:
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r0 = r4.mPickerOptions
            java.util.Calendar r0 = r0.endDate
            if (r0 == 0) goto L65
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r0 = r4.mPickerOptions
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r1 = r4.mPickerOptions
            java.util.Calendar r1 = r1.endDate
            r0.date = r1
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.wJfbB2.cpdha6():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void dzBDh8(android.content.Context r7) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.wJfbB2.dzBDh8(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void jfeGt2(android.widget.LinearLayout r18) {
        /*
            Method dump skipped, instruction units count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.wJfbB2.jfeGt2(android.widget.LinearLayout):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setRange() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809 r0 = r2.wheelTime
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r1 = r2.mPickerOptions
            int r1 = r1.startYear
            r0.setStartYear(r1)
            vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809 r0 = r2.wheelTime
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r1 = r2.mPickerOptions
            int r1 = r1.endYear
            r0.setEndYear(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.wJfbB2.setRange():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setTime() {
        /*
            r14 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Calendar r0 = java.util.Calendar.getInstance()
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r1 = r14.mPickerOptions
            java.util.Calendar r1 = r1.date
            r2 = 13
            r3 = 12
            r4 = 11
            r5 = 5
            r6 = 2
            r7 = 1
            if (r1 != 0) goto L38
            long r8 = java.lang.System.currentTimeMillis()
            r0.setTimeInMillis(r8)
            int r1 = r0.get(r7)
            int r6 = r0.get(r6)
            int r5 = r0.get(r5)
            int r4 = r0.get(r4)
            int r3 = r0.get(r3)
            int r0 = r0.get(r2)
            goto L68
        L38:
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r0 = r14.mPickerOptions
            java.util.Calendar r0 = r0.date
            int r1 = r0.get(r7)
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r0 = r14.mPickerOptions
            java.util.Calendar r0 = r0.date
            int r6 = r0.get(r6)
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r0 = r14.mPickerOptions
            java.util.Calendar r0 = r0.date
            int r5 = r0.get(r5)
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r0 = r14.mPickerOptions
            java.util.Calendar r0 = r0.date
            int r4 = r0.get(r4)
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r0 = r14.mPickerOptions
            java.util.Calendar r0 = r0.date
            int r3 = r0.get(r3)
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r0 = r14.mPickerOptions
            java.util.Calendar r0 = r0.date
            int r0 = r0.get(r2)
        L68:
            r13 = r0
            r8 = r1
            r12 = r3
            r11 = r4
            r10 = r5
            r9 = r6
            vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809 r7 = r14.wheelTime
            r7.setPicker(r8, r9, r10, r11, r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.wJfbB2.setTime():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void y49f28() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809 r0 = r3.wheelTime
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r1 = r3.mPickerOptions
            java.util.Calendar r1 = r1.startDate
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r2 = r3.mPickerOptions
            java.util.Calendar r2 = r2.endDate
            r0.y49f28(r1, r2)
            r3.cpdha6()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.wJfbB2.y49f28():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.v6Lhm3.qp12q6.mUdVZ1.okp9L1
    public boolean isDialog() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r0 = r1.mPickerOptions
            boolean r0 = r0.isDialog
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.wJfbB2.isDialog():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isLunarCalendar() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809 r0 = r1.wheelTime
            boolean r0 = r0.isLunarMode()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.wJfbB2.isLunarCalendar():boolean");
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
            java.lang.Object r0 = r3.getTag()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = "n0y"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L1b
            r2.returnData()
            goto L34
        L1b:
            java.lang.String r1 = "n0l"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L34
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r0 = r2.mPickerOptions
            android.view.View$OnClickListener r0 = r0.cancelListener
            if (r0 == 0) goto L34
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r0 = r2.mPickerOptions
            android.view.View$OnClickListener r0 = r0.cancelListener
            r0.onClick(r3)
        L34:
            r2.dismiss()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.wJfbB2.onClick(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void returnData() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r0 = r3.mPickerOptions
            vUK9P3.v6Lhm3.qp12q6.tesxu8.voJaK3 r0 = r0.timeSelectListener
            if (r0 == 0) goto L25
            java.text.DateFormat r0 = vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.dateFormat     // Catch: java.text.ParseException -> L21
            vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809 r1 = r3.wheelTime     // Catch: java.text.ParseException -> L21
            java.lang.String r1 = r1.getTime()     // Catch: java.text.ParseException -> L21
            java.util.Date r0 = r0.parse(r1)     // Catch: java.text.ParseException -> L21
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r1 = r3.mPickerOptions     // Catch: java.text.ParseException -> L21
            vUK9P3.v6Lhm3.qp12q6.tesxu8.voJaK3 r1 = r1.timeSelectListener     // Catch: java.text.ParseException -> L21
            android.view.View r2 = r3.clickView     // Catch: java.text.ParseException -> L21
            r1.onTimeSelect(r0, r2)     // Catch: java.text.ParseException -> L21
            goto L25
        L21:
            r0 = move-exception
            r0.printStackTrace()
        L25:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.wJfbB2.returnData():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setDate(java.util.Calendar r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r0 = r1.mPickerOptions
            r0.date = r2
            r1.setTime()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.wJfbB2.setDate(java.util.Calendar):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setLunarCalendar(boolean r18) {
        /*
            r17 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1 = r17
            java.util.Calendar r0 = java.util.Calendar.getInstance()     // Catch: java.text.ParseException -> L67
            java.text.DateFormat r2 = vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.dateFormat     // Catch: java.text.ParseException -> L67
            vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809 r3 = r1.wheelTime     // Catch: java.text.ParseException -> L67
            java.lang.String r3 = r3.getTime()     // Catch: java.text.ParseException -> L67
            java.util.Date r2 = r2.parse(r3)     // Catch: java.text.ParseException -> L67
            r0.setTime(r2)     // Catch: java.text.ParseException -> L67
            r2 = 1
            int r4 = r0.get(r2)     // Catch: java.text.ParseException -> L67
            r2 = 2
            int r5 = r0.get(r2)     // Catch: java.text.ParseException -> L67
            r2 = 5
            int r6 = r0.get(r2)     // Catch: java.text.ParseException -> L67
            r2 = 11
            int r7 = r0.get(r2)     // Catch: java.text.ParseException -> L67
            r2 = 12
            int r8 = r0.get(r2)     // Catch: java.text.ParseException -> L67
            r2 = 13
            int r9 = r0.get(r2)     // Catch: java.text.ParseException -> L67
            vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809 r0 = r1.wheelTime     // Catch: java.text.ParseException -> L67
            r2 = r18
            r0.setLunarMode(r2)     // Catch: java.text.ParseException -> L67
            vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809 r10 = r1.wheelTime     // Catch: java.text.ParseException -> L67
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r0 = r1.mPickerOptions     // Catch: java.text.ParseException -> L67
            java.lang.String r11 = r0.label_year     // Catch: java.text.ParseException -> L67
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r0 = r1.mPickerOptions     // Catch: java.text.ParseException -> L67
            java.lang.String r12 = r0.label_month     // Catch: java.text.ParseException -> L67
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r0 = r1.mPickerOptions     // Catch: java.text.ParseException -> L67
            java.lang.String r13 = r0.label_day     // Catch: java.text.ParseException -> L67
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r0 = r1.mPickerOptions     // Catch: java.text.ParseException -> L67
            java.lang.String r14 = r0.label_hours     // Catch: java.text.ParseException -> L67
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r0 = r1.mPickerOptions     // Catch: java.text.ParseException -> L67
            java.lang.String r15 = r0.label_minutes     // Catch: java.text.ParseException -> L67
            vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23 r0 = r1.mPickerOptions     // Catch: java.text.ParseException -> L67
            java.lang.String r0 = r0.label_seconds     // Catch: java.text.ParseException -> L67
            r16 = r0
            r10.setLabels(r11, r12, r13, r14, r15, r16)     // Catch: java.text.ParseException -> L67
            vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809 r3 = r1.wheelTime     // Catch: java.text.ParseException -> L67
            r3.setPicker(r4, r5, r6, r7, r8, r9)     // Catch: java.text.ParseException -> L67
            goto L6b
        L67:
            r0 = move-exception
            r0.printStackTrace()
        L6b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.wJfbB2.setLunarCalendar(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTitleText(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = vUK9P3.v6Lhm3.qp12q6.R.id.tvTitle
            android.view.View r0 = r1.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            if (r0 == 0) goto L12
            r0.setText(r2)
        L12:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.wJfbB2.setTitleText(java.lang.String):void");
    }
}
