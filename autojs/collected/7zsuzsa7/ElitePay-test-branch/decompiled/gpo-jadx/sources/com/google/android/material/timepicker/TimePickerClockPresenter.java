package com.google.android.material.timepicker;

import com.google.android.material.timepicker.ClockHandView;
import com.google.android.material.timepicker.TimePickerView;

/* JADX INFO: loaded from: classes.dex */
class TimePickerClockPresenter implements ClockHandView.OnRotateListener, TimePickerView.OnSelectionChange, TimePickerView.OnPeriodChangeListener, ClockHandView.OnActionUpListener, TimePickerPresenter {
    private static final int DEGREES_PER_HOUR = 30;
    private static final int DEGREES_PER_MINUTE = 6;
    private static final String[] HOUR_CLOCK_24_VALUES;
    private static final String[] HOUR_CLOCK_VALUES;
    private static final String[] MINUTE_CLOCK_VALUES;
    private boolean broadcasting;
    private float hourRotation;
    private float minuteRotation;
    private final TimeModel time;
    private final TimePickerView timePickerView;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.android.material.timepicker.TimeModel access$000(com.google.android.material.timepicker.TimePickerClockPresenter r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.timepicker.TimeModel r1 = r1.time
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerClockPresenter.access$000(com.google.android.material.timepicker.TimePickerClockPresenter):com.google.android.material.timepicker.TimeModel");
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
            r0 = 12
            java.lang.String[] r1 = new java.lang.String[r0]
            r2 = 0
            java.lang.String r3 = "12"
            r1[r2] = r3
            java.lang.String r4 = "1"
            r5 = 1
            r1[r5] = r4
            r4 = 2
            java.lang.String r6 = "2"
            r1[r4] = r6
            java.lang.String r7 = "3"
            r8 = 3
            r1[r8] = r7
            r7 = 4
            java.lang.String r9 = "4"
            r1[r7] = r9
            r10 = 5
            java.lang.String r11 = "5"
            r1[r10] = r11
            r12 = 6
            java.lang.String r13 = "6"
            r1[r12] = r13
            java.lang.String r14 = "7"
            r15 = 7
            r1[r15] = r14
            r14 = 8
            java.lang.String r16 = "8"
            r1[r14] = r16
            java.lang.String r17 = "9"
            r18 = 9
            r1[r18] = r17
            r17 = 10
            java.lang.String r19 = "10"
            r1[r17] = r19
            java.lang.String r20 = "11"
            r21 = 11
            r1[r21] = r20
            com.google.android.material.timepicker.TimePickerClockPresenter.HOUR_CLOCK_VALUES = r1
            java.lang.String[] r1 = new java.lang.String[r0]
            java.lang.String r20 = "00"
            r1[r2] = r20
            r1[r5] = r6
            r1[r4] = r9
            r1[r8] = r13
            r1[r7] = r16
            r1[r10] = r19
            r1[r12] = r3
            java.lang.String r3 = "14"
            r1[r15] = r3
            java.lang.String r3 = "16"
            r1[r14] = r3
            java.lang.String r3 = "18"
            r1[r18] = r3
            java.lang.String r3 = "20"
            r1[r17] = r3
            java.lang.String r6 = "22"
            r1[r21] = r6
            com.google.android.material.timepicker.TimePickerClockPresenter.HOUR_CLOCK_24_VALUES = r1
            java.lang.String[] r0 = new java.lang.String[r0]
            r0[r2] = r20
            r0[r5] = r11
            r0[r4] = r19
            java.lang.String r1 = "15"
            r0[r8] = r1
            r0[r7] = r3
            java.lang.String r1 = "25"
            r0[r10] = r1
            java.lang.String r1 = "30"
            r0[r12] = r1
            java.lang.String r1 = "35"
            r0[r15] = r1
            java.lang.String r1 = "40"
            r0[r14] = r1
            java.lang.String r1 = "45"
            r0[r18] = r1
            java.lang.String r1 = "50"
            r0[r17] = r1
            java.lang.String r1 = "55"
            r0[r21] = r1
            com.google.android.material.timepicker.TimePickerClockPresenter.MINUTE_CLOCK_VALUES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerClockPresenter.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public TimePickerClockPresenter(com.google.android.material.timepicker.TimePickerView r2, com.google.android.material.timepicker.TimeModel r3) {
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
            r1.broadcasting = r0
            r1.timePickerView = r2
            r1.time = r3
            r1.initialize()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerClockPresenter.<init>(com.google.android.material.timepicker.TimePickerView, com.google.android.material.timepicker.TimeModel):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.timepicker.TimePickerPresenter
    public void initialize() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.timepicker.TimeModel r0 = r1.time
            int r0 = r0.format
            if (r0 != 0) goto L10
            com.google.android.material.timepicker.TimePickerView r0 = r1.timePickerView
            r0.showToggle()
        L10:
            com.google.android.material.timepicker.TimePickerView r0 = r1.timePickerView
            r0.addOnRotateListener(r1)
            com.google.android.material.timepicker.TimePickerView r0 = r1.timePickerView
            r0.setOnSelectionChangeListener(r1)
            com.google.android.material.timepicker.TimePickerView r0 = r1.timePickerView
            r0.setOnPeriodChangeListener(r1)
            com.google.android.material.timepicker.TimePickerView r0 = r1.timePickerView
            r0.setOnActionUpListener(r1)
            r1.updateValues()
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerClockPresenter.initialize():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.timepicker.TimePickerPresenter
    public void invalidate() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.timepicker.TimeModel r0 = r2.time
            int r0 = r0.getHourForDisplay()
            int r1 = r2.getDegreesPerHour()
            int r0 = r0 * r1
            float r0 = (float) r0
            r2.hourRotation = r0
            com.google.android.material.timepicker.TimeModel r0 = r2.time
            int r0 = r0.minute
            int r0 = r0 * 6
            float r0 = (float) r0
            r2.minuteRotation = r0
            com.google.android.material.timepicker.TimeModel r0 = r2.time
            int r0 = r0.selection
            r1 = 0
            r2.setSelection(r0, r1)
            r2.updateTime()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerClockPresenter.invalidate():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.timepicker.TimePickerPresenter
    public void show() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.timepicker.TimePickerView r0 = r2.timePickerView
            r1 = 0
            r0.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerClockPresenter.show():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.timepicker.TimePickerPresenter
    public void hide() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.timepicker.TimePickerView r0 = r2.timePickerView
            r1 = 8
            r0.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerClockPresenter.hide():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.String[] getHourClockValues() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.timepicker.TimeModel r0 = r2.time
            int r0 = r0.format
            r1 = 1
            if (r0 != r1) goto Lf
            java.lang.String[] r0 = com.google.android.material.timepicker.TimePickerClockPresenter.HOUR_CLOCK_24_VALUES
            goto L11
        Lf:
            java.lang.String[] r0 = com.google.android.material.timepicker.TimePickerClockPresenter.HOUR_CLOCK_VALUES
        L11:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerClockPresenter.getHourClockValues():java.lang.String[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int getDegreesPerHour() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.timepicker.TimeModel r0 = r2.time
            int r0 = r0.format
            r1 = 1
            if (r0 != r1) goto Lf
            r0 = 15
            goto L11
        Lf:
            r0 = 30
        L11:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerClockPresenter.getDegreesPerHour():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.timepicker.ClockHandView.OnRotateListener
    public void onRotate(float r5, boolean r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.broadcasting
            if (r0 == 0) goto La
            return
        La:
            com.google.android.material.timepicker.TimeModel r0 = r4.time
            int r0 = r0.hour
            com.google.android.material.timepicker.TimeModel r1 = r4.time
            int r1 = r1.minute
            int r5 = java.lang.Math.round(r5)
            com.google.android.material.timepicker.TimeModel r2 = r4.time
            int r2 = r2.selection
            r3 = 12
            if (r2 != r3) goto L36
            com.google.android.material.timepicker.TimeModel r2 = r4.time
            int r5 = r5 + 3
            int r5 = r5 / 6
            r2.setMinute(r5)
            com.google.android.material.timepicker.TimeModel r5 = r4.time
            int r5 = r5.minute
            int r5 = r5 * 6
            double r2 = (double) r5
            double r2 = java.lang.Math.floor(r2)
            float r5 = (float) r2
            r4.minuteRotation = r5
            goto L55
        L36:
            int r2 = r4.getDegreesPerHour()
            int r2 = r2 / 2
            com.google.android.material.timepicker.TimeModel r3 = r4.time
            int r5 = r5 + r2
            int r2 = r4.getDegreesPerHour()
            int r5 = r5 / r2
            r3.setHour(r5)
            com.google.android.material.timepicker.TimeModel r5 = r4.time
            int r5 = r5.getHourForDisplay()
            int r2 = r4.getDegreesPerHour()
            int r5 = r5 * r2
            float r5 = (float) r5
            r4.hourRotation = r5
        L55:
            if (r6 != 0) goto L5d
            r4.updateTime()
            r4.performHapticFeedback(r0, r1)
        L5d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerClockPresenter.onRotate(float, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void performHapticFeedback(int r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.timepicker.TimeModel r0 = r1.time
            int r0 = r0.minute
            if (r0 != r3) goto L11
            com.google.android.material.timepicker.TimeModel r3 = r1.time
            int r3 = r3.hour
            if (r3 == r2) goto L17
        L11:
            com.google.android.material.timepicker.TimePickerView r2 = r1.timePickerView
            r3 = 4
            r2.performHapticFeedback(r3)
        L17:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerClockPresenter.performHapticFeedback(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.timepicker.TimePickerView.OnSelectionChange
    public void onSelectionChanged(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1.setSelection(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerClockPresenter.onSelectionChanged(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.timepicker.TimePickerView.OnPeriodChangeListener
    public void onPeriodChange(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.timepicker.TimeModel r0 = r1.time
            r0.setPeriod(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerClockPresenter.onPeriodChange(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void setSelection(int r5, boolean r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 12
            if (r5 != r0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            com.google.android.material.timepicker.TimePickerView r1 = r4.timePickerView
            r1.setAnimateOnTouchUp(r0)
            com.google.android.material.timepicker.TimeModel r1 = r4.time
            r1.selection = r5
            com.google.android.material.timepicker.TimePickerView r1 = r4.timePickerView
            if (r0 == 0) goto L1c
            java.lang.String[] r2 = com.google.android.material.timepicker.TimePickerClockPresenter.MINUTE_CLOCK_VALUES
            goto L20
        L1c:
            java.lang.String[] r2 = r4.getHourClockValues()
        L20:
            if (r0 == 0) goto L25
            int r3 = com.google.android.material.R.string.material_minute_suffix
            goto L27
        L25:
            int r3 = com.google.android.material.R.string.material_hour_suffix
        L27:
            r1.setValues(r2, r3)
            com.google.android.material.timepicker.TimePickerView r1 = r4.timePickerView
            if (r0 == 0) goto L31
            float r0 = r4.minuteRotation
            goto L33
        L31:
            float r0 = r4.hourRotation
        L33:
            r1.setHandRotation(r0, r6)
            com.google.android.material.timepicker.TimePickerView r6 = r4.timePickerView
            r6.setActiveSelection(r5)
            com.google.android.material.timepicker.TimePickerView r5 = r4.timePickerView
            com.google.android.material.timepicker.TimePickerClockPresenter$1 r6 = new com.google.android.material.timepicker.TimePickerClockPresenter$1
            com.google.android.material.timepicker.TimePickerView r0 = r4.timePickerView
            android.content.Context r0 = r0.getContext()
            int r1 = com.google.android.material.R.string.material_hour_selection
            r6.<init>(r4, r0, r1)
            r5.setMinuteHourDelegate(r6)
            com.google.android.material.timepicker.TimePickerView r5 = r4.timePickerView
            com.google.android.material.timepicker.TimePickerClockPresenter$2 r6 = new com.google.android.material.timepicker.TimePickerClockPresenter$2
            com.google.android.material.timepicker.TimePickerView r0 = r4.timePickerView
            android.content.Context r0 = r0.getContext()
            int r1 = com.google.android.material.R.string.material_minute_selection
            r6.<init>(r4, r0, r1)
            r5.setHourClickDelegate(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerClockPresenter.setSelection(int, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.timepicker.ClockHandView.OnActionUpListener
    public void onActionUp(float r7, boolean r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r6.broadcasting = r0
            com.google.android.material.timepicker.TimeModel r1 = r6.time
            int r1 = r1.minute
            com.google.android.material.timepicker.TimeModel r2 = r6.time
            int r2 = r2.hour
            com.google.android.material.timepicker.TimeModel r3 = r6.time
            int r3 = r3.selection
            r4 = 10
            r5 = 0
            if (r3 != r4) goto L3d
            com.google.android.material.timepicker.TimePickerView r7 = r6.timePickerView
            float r8 = r6.hourRotation
            r7.setHandRotation(r8, r5)
            com.google.android.material.timepicker.TimePickerView r7 = r6.timePickerView
            android.content.Context r7 = r7.getContext()
            java.lang.Class<android.view.accessibility.AccessibilityManager> r8 = android.view.accessibility.AccessibilityManager.class
            java.lang.Object r7 = androidx.core.content.ContextCompat.getSystemService(r7, r8)
            android.view.accessibility.AccessibilityManager r7 = (android.view.accessibility.AccessibilityManager) r7
            if (r7 == 0) goto L37
            boolean r7 = r7.isTouchExplorationEnabled()
            if (r7 == 0) goto L37
            goto L5e
        L37:
            r7 = 12
            r6.setSelection(r7, r0)
            goto L5e
        L3d:
            int r7 = java.lang.Math.round(r7)
            if (r8 != 0) goto L57
            int r7 = r7 + 15
            int r7 = r7 / 30
            com.google.android.material.timepicker.TimeModel r0 = r6.time
            int r7 = r7 * 5
            r0.setMinute(r7)
            com.google.android.material.timepicker.TimeModel r7 = r6.time
            int r7 = r7.minute
            int r7 = r7 * 6
            float r7 = (float) r7
            r6.minuteRotation = r7
        L57:
            com.google.android.material.timepicker.TimePickerView r7 = r6.timePickerView
            float r0 = r6.minuteRotation
            r7.setHandRotation(r0, r8)
        L5e:
            r6.broadcasting = r5
            r6.updateTime()
            r6.performHapticFeedback(r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerClockPresenter.onActionUp(float, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void updateTime() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.timepicker.TimePickerView r0 = r4.timePickerView
            com.google.android.material.timepicker.TimeModel r1 = r4.time
            int r1 = r1.period
            com.google.android.material.timepicker.TimeModel r2 = r4.time
            int r2 = r2.getHourForDisplay()
            com.google.android.material.timepicker.TimeModel r3 = r4.time
            int r3 = r3.minute
            r0.updateTime(r1, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerClockPresenter.updateTime():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void updateValues() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String[] r0 = com.google.android.material.timepicker.TimePickerClockPresenter.HOUR_CLOCK_VALUES
            java.lang.String r1 = "%d"
            r2.updateValues(r0, r1)
            java.lang.String[] r0 = com.google.android.material.timepicker.TimePickerClockPresenter.HOUR_CLOCK_24_VALUES
            r2.updateValues(r0, r1)
            java.lang.String[] r0 = com.google.android.material.timepicker.TimePickerClockPresenter.MINUTE_CLOCK_VALUES
            java.lang.String r1 = "%02d"
            r2.updateValues(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerClockPresenter.updateValues():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void updateValues(java.lang.String[] r4, java.lang.String r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            int r1 = r4.length
            if (r0 >= r1) goto L1a
            com.google.android.material.timepicker.TimePickerView r1 = r3.timePickerView
            android.content.res.Resources r1 = r1.getResources()
            r2 = r4[r0]
            java.lang.String r1 = com.google.android.material.timepicker.TimeModel.formatText(r1, r2, r5)
            r4[r0] = r1
            int r0 = r0 + 1
            goto L6
        L1a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerClockPresenter.updateValues(java.lang.String[], java.lang.String):void");
    }
}
