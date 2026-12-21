package vUK9P3.v6Lhm3.qp12q6.mUdVZ1;

import android.view.View;
import java.text.DateFormat;
import vUK9P3.v6Lhm3.qp12q6.tesxu8.yoVhu3;
import vUK9P3.ybNBA8.mUdVZ1.y7Pqs7;

/* JADX INFO: loaded from: classes.dex */
public class rR3809 {
    private static final int DEFAULT_END_DAY = 31;
    private static final int DEFAULT_END_MONTH = 12;
    private static final int DEFAULT_END_YEAR = 2100;
    private static final int DEFAULT_START_DAY = 1;
    private static final int DEFAULT_START_MONTH = 1;
    private static final int DEFAULT_START_YEAR = 1900;
    public static DateFormat dateFormat;
    private int currentYear;
    private int endDay;
    private int endMonth;
    private int endYear;
    private int gravity;
    private boolean isLunarCalendar;
    private yoVhu3 mSelectChangeCallback;
    private int startDay;
    private int startMonth;
    private int startYear;
    private int textSize;
    private boolean[] type;
    private View view;
    private y7Pqs7 wv_day;
    private y7Pqs7 wv_hours;
    private y7Pqs7 wv_minutes;
    private y7Pqs7 wv_month;
    private y7Pqs7 wv_seconds;
    private y7Pqs7 wv_year;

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
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r1 = "n0n"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.<init>(r1)
            vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.dateFormat = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public rR3809(android.view.View r3, boolean[] r4, int r5, int r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            r0 = 1900(0x76c, float:2.662E-42)
            r2.startYear = r0
            r0 = 2100(0x834, float:2.943E-42)
            r2.endYear = r0
            r0 = 1
            r2.startMonth = r0
            r1 = 12
            r2.endMonth = r1
            r2.startDay = r0
            r0 = 31
            r2.endDay = r0
            r0 = 0
            r2.isLunarCalendar = r0
            r2.view = r3
            r2.type = r4
            r2.gravity = r5
            r2.textSize = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.<init>(android.view.View, boolean[], int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.String aImPk6() {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r1 = r7.wv_year
            int r1 = r1.getCurrentItem()
            int r2 = r7.startYear
            int r1 = r1 + r2
            int r2 = vUK9P3.v6Lhm3.qp12q6.zQOAa7.nMfKs1.rCTdX7(r1)
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L24
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r2 = r7.wv_month
            int r2 = r2.getCurrentItem()
        L21:
            int r2 = r2 + r3
        L22:
            r5 = r4
            goto L56
        L24:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r2 = r7.wv_month
            int r2 = r2.getCurrentItem()
            int r2 = r2 + r3
            int r5 = vUK9P3.v6Lhm3.qp12q6.zQOAa7.nMfKs1.rCTdX7(r1)
            int r2 = r2 - r5
            if (r2 > 0) goto L39
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r2 = r7.wv_month
            int r2 = r2.getCurrentItem()
            goto L21
        L39:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r2 = r7.wv_month
            int r2 = r2.getCurrentItem()
            int r2 = r2 + r3
            int r5 = vUK9P3.v6Lhm3.qp12q6.zQOAa7.nMfKs1.rCTdX7(r1)
            int r2 = r2 - r5
            if (r2 != r3) goto L4f
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r2 = r7.wv_month
            int r2 = r2.getCurrentItem()
            r5 = r3
            goto L56
        L4f:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r2 = r7.wv_month
            int r2 = r2.getCurrentItem()
            goto L22
        L56:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r6 = r7.wv_day
            int r6 = r6.getCurrentItem()
            int r6 = r6 + r3
            int[] r1 = vUK9P3.v6Lhm3.qp12q6.zQOAa7.bE3Vm1.hgo2g7(r1, r2, r6, r5)
            r2 = r1[r4]
            java.lang.StringBuilder r2 = r0.append(r2)
            java.lang.String r4 = "n0D"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            java.lang.StringBuilder r2 = r2.append(r4)
            r3 = r1[r3]
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r4)
            r3 = 2
            r1 = r1[r3]
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r2 = "n07"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r2 = r7.wv_hours
            int r2 = r2.getCurrentItem()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = "n08"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r3 = r7.wv_minutes
            int r3 = r3.getCurrentItem()
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r1 = r1.append(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r2 = r7.wv_seconds
            int r2 = r2.getCurrentItem()
            r1.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.aImPk6():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$000(vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1.startYear
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.access$000(vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 access$100(vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r1 = r1.wv_month
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.access$100(vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809):vUK9P3.ybNBA8.mUdVZ1.y7Pqs7");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$1000(vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1.endDay
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.access$1000(vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$1100(vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809 r1, int r2, int r3, int r4, int r5, java.util.List r6, java.util.List r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.cNZb39(r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.access$1100(vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809, int, int, int, int, java.util.List, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 access$200(vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r1 = r1.wv_day
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.access$200(vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809):vUK9P3.ybNBA8.mUdVZ1.y7Pqs7");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.v6Lhm3.qp12q6.tesxu8.yoVhu3 access$300(vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.v6Lhm3.qp12q6.tesxu8.yoVhu3 r1 = r1.mSelectChangeCallback
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.access$300(vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809):vUK9P3.v6Lhm3.qp12q6.tesxu8.yoVhu3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 access$400(vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r1 = r1.wv_year
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.access$400(vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809):vUK9P3.ybNBA8.mUdVZ1.y7Pqs7");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$500(vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1.currentYear
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.access$500(vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$502(vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809 r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.currentYear = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.access$502(vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$600(vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1.endYear
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.access$600(vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$700(vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1.startMonth
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.access$700(vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$800(vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1.endMonth
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.access$800(vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$900(vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1.startDay
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.access$900(vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void cNZb39(int r3, int r4, int r5, int r6, java.util.List<java.lang.String> r7, java.util.List<java.lang.String> r8) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r2.wv_day
            int r0 = r0.getCurrentItem()
            java.lang.String r1 = java.lang.String.valueOf(r4)
            boolean r7 = r7.contains(r1)
            if (r7 == 0) goto L25
            r3 = 31
            if (r6 <= r3) goto L1a
            r6 = r3
        L1a:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r3 = r2.wv_day
            vUK9P3.v6Lhm3.qp12q6.nrbxh9.snM7c2 r4 = new vUK9P3.v6Lhm3.qp12q6.nrbxh9.snM7c2
            r4.<init>(r5, r6)
            r3.setAdapter(r4)
            goto L6a
        L25:
            java.lang.String r4 = java.lang.String.valueOf(r4)
            boolean r4 = r8.contains(r4)
            if (r4 == 0) goto L3f
            r3 = 30
            if (r6 <= r3) goto L34
            r6 = r3
        L34:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r3 = r2.wv_day
            vUK9P3.v6Lhm3.qp12q6.nrbxh9.snM7c2 r4 = new vUK9P3.v6Lhm3.qp12q6.nrbxh9.snM7c2
            r4.<init>(r5, r6)
            r3.setAdapter(r4)
            goto L6a
        L3f:
            int r4 = r3 % 4
            if (r4 != 0) goto L47
            int r4 = r3 % 100
            if (r4 != 0) goto L4b
        L47:
            int r3 = r3 % 400
            if (r3 != 0) goto L5b
        L4b:
            r3 = 29
            if (r6 <= r3) goto L50
            r6 = r3
        L50:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r3 = r2.wv_day
            vUK9P3.v6Lhm3.qp12q6.nrbxh9.snM7c2 r4 = new vUK9P3.v6Lhm3.qp12q6.nrbxh9.snM7c2
            r4.<init>(r5, r6)
            r3.setAdapter(r4)
            goto L6a
        L5b:
            r3 = 28
            if (r6 <= r3) goto L60
            r6 = r3
        L60:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r3 = r2.wv_day
            vUK9P3.v6Lhm3.qp12q6.nrbxh9.snM7c2 r4 = new vUK9P3.v6Lhm3.qp12q6.nrbxh9.snM7c2
            r4.<init>(r5, r6)
            r3.setAdapter(r4)
        L6a:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r3 = r2.wv_day
            vUK9P3.ybNBA8.nrbxh9.r5A1b2 r3 = r3.getAdapter()
            int r3 = r3.getItemsCount()
            int r3 = r3 + (-1)
            if (r0 <= r3) goto L89
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r3 = r2.wv_day
            vUK9P3.ybNBA8.nrbxh9.r5A1b2 r3 = r3.getAdapter()
            int r3 = r3.getItemsCount()
            int r3 = r3 + (-1)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r4 = r2.wv_day
            r4.setCurrentItem(r3)
        L89:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.cNZb39(int, int, int, int, java.util.List, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void sgO3u0(int r17, int r18, int r19, int r20, int r21, int r22) {
        /*
            Method dump skipped, instruction units count: 953
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.sgO3u0(int, int, int, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void tgwwf0(vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.v6Lhm3.qp12q6.tesxu8.yoVhu3 r0 = r1.mSelectChangeCallback
            if (r0 == 0) goto L11
            vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809$5 r0 = new vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809$5
            r0.<init>(r1)
            r2.setOnItemSelectedListener(r0)
        L11:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.tgwwf0(vUK9P3.ybNBA8.mUdVZ1.y7Pqs7):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void uFPHX1(int r4, int r5, int r6, boolean r7, int r8, int r9, int r10) {
        /*
            Method dump skipped, instruction units count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.uFPHX1(int, int, int, boolean, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void zxw141() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r2.wv_day
            int r1 = r2.textSize
            float r1 = (float) r1
            r0.setTextSize(r1)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r2.wv_month
            int r1 = r2.textSize
            float r1 = (float) r1
            r0.setTextSize(r1)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r2.wv_year
            int r1 = r2.textSize
            float r1 = (float) r1
            r0.setTextSize(r1)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r2.wv_hours
            int r1 = r2.textSize
            float r1 = (float) r1
            r0.setTextSize(r1)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r2.wv_minutes
            int r1 = r2.textSize
            float r1 = (float) r1
            r0.setTextSize(r1)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r2.wv_seconds
            int r1 = r2.textSize
            float r1 = (float) r1
            r0.setTextSize(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.zxw141():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getEndYear() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.endYear
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.getEndYear():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getStartYear() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.startYear
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.getStartYear():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String getTime() {
        /*
            Method dump skipped, instruction units count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.getTime():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.view.View getView() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r1.view
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.getView():android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void isCenterLabel(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_day
            r0.isCenterLabel(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_month
            r0.isCenterLabel(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_year
            r0.isCenterLabel(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_hours
            r0.isCenterLabel(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_minutes
            r0.isCenterLabel(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_seconds
            r0.isCenterLabel(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.isCenterLabel(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isLunarMode() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isLunarCalendar
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.isLunarMode():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setAlphaGradient(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_day
            r0.setAlphaGradient(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_month
            r0.setAlphaGradient(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_year
            r0.setAlphaGradient(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_hours
            r0.setAlphaGradient(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_minutes
            r0.setAlphaGradient(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_seconds
            r0.setAlphaGradient(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.setAlphaGradient(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setCyclic(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_year
            r0.setCyclic(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_month
            r0.setCyclic(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_day
            r0.setCyclic(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_hours
            r0.setCyclic(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_minutes
            r0.setCyclic(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_seconds
            r0.setCyclic(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.setCyclic(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setDividerColor(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_day
            r0.setDividerColor(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_month
            r0.setDividerColor(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_year
            r0.setDividerColor(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_hours
            r0.setDividerColor(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_minutes
            r0.setDividerColor(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_seconds
            r0.setDividerColor(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.setDividerColor(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setDividerType(vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.lABk78 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_day
            r0.setDividerType(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_month
            r0.setDividerType(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_year
            r0.setDividerType(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_hours
            r0.setDividerType(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_minutes
            r0.setDividerType(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_seconds
            r0.setDividerType(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.setDividerType(vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$lABk78):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setEndYear(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.endYear = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.setEndYear(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setItemsVisible(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_day
            r0.setItemsVisibleCount(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_month
            r0.setItemsVisibleCount(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_year
            r0.setItemsVisibleCount(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_hours
            r0.setItemsVisibleCount(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_minutes
            r0.setItemsVisibleCount(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_seconds
            r0.setItemsVisibleCount(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.setItemsVisible(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setLabels(java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.isLunarCalendar
            if (r0 == 0) goto La
            return
        La:
            if (r3 == 0) goto L12
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r2.wv_year
            r0.setLabel(r3)
            goto L23
        L12:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r3 = r2.wv_year
            android.view.View r0 = r2.view
            android.content.Context r0 = r0.getContext()
            int r1 = vUK9P3.v6Lhm3.qp12q6.R.string.pickerview_year
            java.lang.String r0 = r0.getString(r1)
            r3.setLabel(r0)
        L23:
            if (r4 == 0) goto L2b
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r3 = r2.wv_month
            r3.setLabel(r4)
            goto L3c
        L2b:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r3 = r2.wv_month
            android.view.View r4 = r2.view
            android.content.Context r4 = r4.getContext()
            int r0 = vUK9P3.v6Lhm3.qp12q6.R.string.pickerview_month
            java.lang.String r4 = r4.getString(r0)
            r3.setLabel(r4)
        L3c:
            if (r5 == 0) goto L44
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r3 = r2.wv_day
            r3.setLabel(r5)
            goto L55
        L44:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r3 = r2.wv_day
            android.view.View r4 = r2.view
            android.content.Context r4 = r4.getContext()
            int r5 = vUK9P3.v6Lhm3.qp12q6.R.string.pickerview_day
            java.lang.String r4 = r4.getString(r5)
            r3.setLabel(r4)
        L55:
            if (r6 == 0) goto L5d
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r3 = r2.wv_hours
            r3.setLabel(r6)
            goto L6e
        L5d:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r3 = r2.wv_hours
            android.view.View r4 = r2.view
            android.content.Context r4 = r4.getContext()
            int r5 = vUK9P3.v6Lhm3.qp12q6.R.string.pickerview_hours
            java.lang.String r4 = r4.getString(r5)
            r3.setLabel(r4)
        L6e:
            if (r7 == 0) goto L76
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r3 = r2.wv_minutes
            r3.setLabel(r7)
            goto L87
        L76:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r3 = r2.wv_minutes
            android.view.View r4 = r2.view
            android.content.Context r4 = r4.getContext()
            int r5 = vUK9P3.v6Lhm3.qp12q6.R.string.pickerview_minutes
            java.lang.String r4 = r4.getString(r5)
            r3.setLabel(r4)
        L87:
            if (r8 == 0) goto L8f
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r3 = r2.wv_seconds
            r3.setLabel(r8)
            goto La0
        L8f:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r3 = r2.wv_seconds
            android.view.View r4 = r2.view
            android.content.Context r4 = r4.getContext()
            int r5 = vUK9P3.v6Lhm3.qp12q6.R.string.pickerview_seconds
            java.lang.String r4 = r4.getString(r5)
            r3.setLabel(r4)
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.setLabels(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setLineSpacingMultiplier(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_day
            r0.setLineSpacingMultiplier(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_month
            r0.setLineSpacingMultiplier(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_year
            r0.setLineSpacingMultiplier(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_hours
            r0.setLineSpacingMultiplier(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_minutes
            r0.setLineSpacingMultiplier(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_seconds
            r0.setLineSpacingMultiplier(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.setLineSpacingMultiplier(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setLunarMode(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.isLunarCalendar = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.setLunarMode(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setPicker(int r8, int r9, int r10) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5 = 0
            r6 = 0
            r4 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r0.setPicker(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.setPicker(int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setPicker(int r10, int r11, int r12, int r13, int r14, int r15) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r9.isLunarCalendar
            if (r0 == 0) goto L29
            r0 = 1
            int r11 = r11 + r0
            int[] r10 = vUK9P3.v6Lhm3.qp12q6.zQOAa7.bE3Vm1.jq4zL2(r10, r11, r12)
            r11 = 0
            r2 = r10[r11]
            r12 = r10[r0]
            int r3 = r12 + (-1)
            r12 = 2
            r4 = r10[r12]
            r12 = 3
            r10 = r10[r12]
            if (r10 != r0) goto L20
            r5 = r0
            goto L21
        L20:
            r5 = r11
        L21:
            r1 = r9
            r6 = r13
            r7 = r14
            r8 = r15
            r1.uFPHX1(r2, r3, r4, r5, r6, r7, r8)
            goto L2c
        L29:
            r9.sgO3u0(r10, r11, r12, r13, r14, r15)
        L2c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.setPicker(int, int, int, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setSelectChangeCallback(vUK9P3.v6Lhm3.qp12q6.tesxu8.yoVhu3 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mSelectChangeCallback = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.setSelectChangeCallback(vUK9P3.v6Lhm3.qp12q6.tesxu8.yoVhu3):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setStartYear(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.startYear = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.setStartYear(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextColorCenter(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_day
            r0.setTextColorCenter(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_month
            r0.setTextColorCenter(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_year
            r0.setTextColorCenter(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_hours
            r0.setTextColorCenter(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_minutes
            r0.setTextColorCenter(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_seconds
            r0.setTextColorCenter(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.setTextColorCenter(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextColorOut(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_day
            r0.setTextColorOut(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_month
            r0.setTextColorOut(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_year
            r0.setTextColorOut(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_hours
            r0.setTextColorOut(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_minutes
            r0.setTextColorOut(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_seconds
            r0.setTextColorOut(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.setTextColorOut(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextXOffset(int r2, int r3, int r4, int r5, int r6, int r7) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r1.wv_year
            r0.setTextXOffset(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r2 = r1.wv_month
            r2.setTextXOffset(r3)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r2 = r1.wv_day
            r2.setTextXOffset(r4)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r2 = r1.wv_hours
            r2.setTextXOffset(r5)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r2 = r1.wv_minutes
            r2.setTextXOffset(r6)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r2 = r1.wv_seconds
            r2.setTextXOffset(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.setTextXOffset(int, int, int, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void y49f28(java.util.Calendar r5, java.util.Calendar r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 5
            r1 = 2
            r2 = 1
            if (r5 != 0) goto L40
            if (r6 == 0) goto L40
            int r5 = r6.get(r2)
            int r1 = r6.get(r1)
            int r1 = r1 + r2
            int r6 = r6.get(r0)
            int r0 = r4.startYear
            if (r5 <= r0) goto L25
            r4.endYear = r5
            r4.endMonth = r1
            r4.endDay = r6
            goto La0
        L25:
            if (r5 != r0) goto La0
            int r0 = r4.startMonth
            if (r1 <= r0) goto L33
            r4.endYear = r5
            r4.endMonth = r1
            r4.endDay = r6
            goto La0
        L33:
            if (r1 != r0) goto La0
            int r0 = r4.startDay
            if (r6 <= r0) goto La0
            r4.endYear = r5
            r4.endMonth = r1
            r4.endDay = r6
            goto La0
        L40:
            if (r5 == 0) goto L76
            if (r6 != 0) goto L76
            int r6 = r5.get(r2)
            int r1 = r5.get(r1)
            int r1 = r1 + r2
            int r5 = r5.get(r0)
            int r0 = r4.endYear
            if (r6 >= r0) goto L5c
            r4.startMonth = r1
            r4.startDay = r5
            r4.startYear = r6
            goto La0
        L5c:
            if (r6 != r0) goto La0
            int r0 = r4.endMonth
            if (r1 >= r0) goto L69
            r4.startMonth = r1
            r4.startDay = r5
            r4.startYear = r6
            goto La0
        L69:
            if (r1 != r0) goto La0
            int r0 = r4.endDay
            if (r5 >= r0) goto La0
            r4.startMonth = r1
            r4.startDay = r5
            r4.startYear = r6
            goto La0
        L76:
            if (r5 == 0) goto La0
            if (r6 == 0) goto La0
            int r3 = r5.get(r2)
            r4.startYear = r3
            int r3 = r6.get(r2)
            r4.endYear = r3
            int r3 = r5.get(r1)
            int r3 = r3 + r2
            r4.startMonth = r3
            int r1 = r6.get(r1)
            int r1 = r1 + r2
            r4.endMonth = r1
            int r5 = r5.get(r0)
            r4.startDay = r5
            int r5 = r6.get(r0)
            r4.endDay = r5
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.mUdVZ1.rR3809.y49f28(java.util.Calendar, java.util.Calendar):void");
    }
}
