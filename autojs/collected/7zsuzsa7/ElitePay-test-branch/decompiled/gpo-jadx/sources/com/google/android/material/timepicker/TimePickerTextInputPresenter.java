package com.google.android.material.timepicker;

import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.timepicker.TimePickerView;

/* JADX INFO: loaded from: classes.dex */
class TimePickerTextInputPresenter implements TimePickerView.OnSelectionChange, TimePickerPresenter {
    private final TimePickerTextInputKeyController controller;
    private final EditText hourEditText;
    private final ChipTextInputComboView hourTextInput;
    private final TextWatcher hourTextWatcher;
    private final EditText minuteEditText;
    private final ChipTextInputComboView minuteTextInput;
    private final TextWatcher minuteTextWatcher;
    private final TimeModel time;
    private final LinearLayout timePickerView;
    private MaterialButtonToggleGroup toggle;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.android.material.timepicker.TimeModel access$000(com.google.android.material.timepicker.TimePickerTextInputPresenter r1) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerTextInputPresenter.access$000(com.google.android.material.timepicker.TimePickerTextInputPresenter):com.google.android.material.timepicker.TimeModel");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public TimePickerTextInputPresenter(android.widget.LinearLayout r7, com.google.android.material.timepicker.TimeModel r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r6.<init>()
            com.google.android.material.timepicker.TimePickerTextInputPresenter$1 r0 = new com.google.android.material.timepicker.TimePickerTextInputPresenter$1
            r0.<init>(r6)
            r6.minuteTextWatcher = r0
            com.google.android.material.timepicker.TimePickerTextInputPresenter$2 r0 = new com.google.android.material.timepicker.TimePickerTextInputPresenter$2
            r0.<init>(r6)
            r6.hourTextWatcher = r0
            r6.timePickerView = r7
            r6.time = r8
            android.content.res.Resources r0 = r7.getResources()
            int r1 = com.google.android.material.R.id.material_minute_text_input
            android.view.View r1 = r7.findViewById(r1)
            com.google.android.material.timepicker.ChipTextInputComboView r1 = (com.google.android.material.timepicker.ChipTextInputComboView) r1
            r6.minuteTextInput = r1
            int r2 = com.google.android.material.R.id.material_hour_text_input
            android.view.View r2 = r7.findViewById(r2)
            com.google.android.material.timepicker.ChipTextInputComboView r2 = (com.google.android.material.timepicker.ChipTextInputComboView) r2
            r6.hourTextInput = r2
            int r3 = com.google.android.material.R.id.material_label
            android.view.View r3 = r1.findViewById(r3)
            android.widget.TextView r3 = (android.widget.TextView) r3
            int r4 = com.google.android.material.R.id.material_label
            android.view.View r4 = r2.findViewById(r4)
            android.widget.TextView r4 = (android.widget.TextView) r4
            int r5 = com.google.android.material.R.string.material_timepicker_minute
            java.lang.String r5 = r0.getString(r5)
            r3.setText(r5)
            int r3 = com.google.android.material.R.string.material_timepicker_hour
            java.lang.String r0 = r0.getString(r3)
            r4.setText(r0)
            int r0 = com.google.android.material.R.id.selection_type
            r3 = 12
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r1.setTag(r0, r3)
            int r0 = com.google.android.material.R.id.selection_type
            r3 = 10
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.setTag(r0, r3)
            int r0 = r8.format
            if (r0 != 0) goto L71
            r6.setupPeriodToggle()
        L71:
            com.google.android.material.timepicker.TimePickerTextInputPresenter$3 r0 = new com.google.android.material.timepicker.TimePickerTextInputPresenter$3
            r0.<init>(r6)
            r2.setOnClickListener(r0)
            r1.setOnClickListener(r0)
            com.google.android.material.timepicker.MaxInputValidator r0 = r8.getHourInputValidator()
            r2.addInputFilter(r0)
            com.google.android.material.timepicker.MaxInputValidator r0 = r8.getMinuteInputValidator()
            r1.addInputFilter(r0)
            com.google.android.material.textfield.TextInputLayout r0 = r2.getTextInput()
            android.widget.EditText r0 = r0.getEditText()
            r6.hourEditText = r0
            com.google.android.material.textfield.TextInputLayout r0 = r1.getTextInput()
            android.widget.EditText r0 = r0.getEditText()
            r6.minuteEditText = r0
            com.google.android.material.timepicker.TimePickerTextInputKeyController r0 = new com.google.android.material.timepicker.TimePickerTextInputKeyController
            r0.<init>(r2, r1, r8)
            r6.controller = r0
            com.google.android.material.timepicker.TimePickerTextInputPresenter$4 r0 = new com.google.android.material.timepicker.TimePickerTextInputPresenter$4
            android.content.Context r3 = r7.getContext()
            int r4 = com.google.android.material.R.string.material_hour_selection
            r0.<init>(r6, r3, r4, r8)
            r2.setChipDelegate(r0)
            com.google.android.material.timepicker.TimePickerTextInputPresenter$5 r0 = new com.google.android.material.timepicker.TimePickerTextInputPresenter$5
            android.content.Context r7 = r7.getContext()
            int r2 = com.google.android.material.R.string.material_minute_selection
            r0.<init>(r6, r7, r2, r8)
            r1.setChipDelegate(r0)
            r6.initialize()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerTextInputPresenter.<init>(android.widget.LinearLayout, com.google.android.material.timepicker.TimeModel):void");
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
            r1.addTextWatchers()
            com.google.android.material.timepicker.TimeModel r0 = r1.time
            r1.setTime(r0)
            com.google.android.material.timepicker.TimePickerTextInputKeyController r0 = r1.controller
            r0.bind()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerTextInputPresenter.initialize():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void addTextWatchers() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.EditText r0 = r2.hourEditText
            android.text.TextWatcher r1 = r2.hourTextWatcher
            r0.addTextChangedListener(r1)
            android.widget.EditText r0 = r2.minuteEditText
            android.text.TextWatcher r1 = r2.minuteTextWatcher
            r0.addTextChangedListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerTextInputPresenter.addTextWatchers():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void removeTextWatchers() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.EditText r0 = r2.hourEditText
            android.text.TextWatcher r1 = r2.hourTextWatcher
            r0.removeTextChangedListener(r1)
            android.widget.EditText r0 = r2.minuteEditText
            android.text.TextWatcher r1 = r2.minuteTextWatcher
            r0.removeTextChangedListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerTextInputPresenter.removeTextWatchers():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setTime(com.google.android.material.timepicker.TimeModel r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.removeTextWatchers()
            android.widget.LinearLayout r0 = r3.timePickerView
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            java.util.Locale r0 = r0.locale
            int r1 = r4.minute
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "%02d"
            java.lang.String r1 = java.lang.String.format(r0, r2, r1)
            int r4 = r4.getHourForDisplay()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r4 = java.lang.String.format(r0, r2, r4)
            com.google.android.material.timepicker.ChipTextInputComboView r0 = r3.minuteTextInput
            r0.setText(r1)
            com.google.android.material.timepicker.ChipTextInputComboView r0 = r3.hourTextInput
            r0.setText(r4)
            r3.addTextWatchers()
            r3.updateSelection()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerTextInputPresenter.setTime(com.google.android.material.timepicker.TimeModel):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setupPeriodToggle() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.LinearLayout r0 = r2.timePickerView
            int r1 = com.google.android.material.R.id.material_clock_period_toggle
            android.view.View r0 = r0.findViewById(r1)
            com.google.android.material.button.MaterialButtonToggleGroup r0 = (com.google.android.material.button.MaterialButtonToggleGroup) r0
            r2.toggle = r0
            com.google.android.material.timepicker.TimePickerTextInputPresenter$$ExternalSyntheticLambda0 r1 = new com.google.android.material.timepicker.TimePickerTextInputPresenter$$ExternalSyntheticLambda0
            r1.<init>(r2)
            r0.addOnButtonCheckedListener(r1)
            com.google.android.material.button.MaterialButtonToggleGroup r0 = r2.toggle
            r1 = 0
            r0.setVisibility(r1)
            r2.updateSelection()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerTextInputPresenter.setupPeriodToggle():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$setupPeriodToggle$0$com-google-android-material-timepicker-TimePickerTextInputPresenter, reason: not valid java name */
    /* synthetic */ void m81xf2085e95(com.google.android.material.button.MaterialButtonToggleGroup r2, int r3, boolean r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 != 0) goto L8
            return
        L8:
            int r2 = com.google.android.material.R.id.material_clock_period_pm_button
            if (r3 != r2) goto Le
            r2 = 1
            goto Lf
        Le:
            r2 = 0
        Lf:
            com.google.android.material.timepicker.TimeModel r3 = r1.time
            r3.setPeriod(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerTextInputPresenter.m81xf2085e95(com.google.android.material.button.MaterialButtonToggleGroup, int, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void updateSelection() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.button.MaterialButtonToggleGroup r0 = r2.toggle
            if (r0 != 0) goto La
            return
        La:
            com.google.android.material.timepicker.TimeModel r1 = r2.time
            int r1 = r1.period
            if (r1 != 0) goto L13
            int r1 = com.google.android.material.R.id.material_clock_period_am_button
            goto L15
        L13:
            int r1 = com.google.android.material.R.id.material_clock_period_pm_button
        L15:
            r0.check(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerTextInputPresenter.updateSelection():void");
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
    public void onSelectionChanged(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.timepicker.TimeModel r0 = r4.time
            r0.selection = r5
            com.google.android.material.timepicker.ChipTextInputComboView r0 = r4.minuteTextInput
            r1 = 12
            r2 = 1
            r3 = 0
            if (r5 != r1) goto L13
            r1 = r2
            goto L14
        L13:
            r1 = r3
        L14:
            r0.setChecked(r1)
            com.google.android.material.timepicker.ChipTextInputComboView r0 = r4.hourTextInput
            r1 = 10
            if (r5 != r1) goto L1e
            goto L1f
        L1e:
            r2 = r3
        L1f:
            r0.setChecked(r2)
            r4.updateSelection()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerTextInputPresenter.onSelectionChanged(int):void");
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
            android.widget.LinearLayout r0 = r2.timePickerView
            r1 = 0
            r0.setVisibility(r1)
            com.google.android.material.timepicker.TimeModel r0 = r2.time
            int r0 = r0.selection
            r2.onSelectionChanged(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerTextInputPresenter.show():void");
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
            android.widget.LinearLayout r0 = r2.timePickerView
            android.view.View r0 = r0.getFocusedChild()
            if (r0 == 0) goto L10
            com.google.android.material.internal.ViewUtils.hideKeyboard(r0)
        L10:
            android.widget.LinearLayout r0 = r2.timePickerView
            r1 = 8
            r0.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerTextInputPresenter.hide():void");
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
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.timepicker.TimeModel r0 = r1.time
            r1.setTime(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerTextInputPresenter.invalidate():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void setCursorDrawableColor(android.widget.EditText r5, int r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r5.getContext()     // Catch: java.lang.Throwable -> L49
            java.lang.Class<android.widget.TextView> r1 = android.widget.TextView.class
            java.lang.String r2 = "mCursorDrawableRes"
            java.lang.reflect.Field r1 = r1.getDeclaredField(r2)     // Catch: java.lang.Throwable -> L49
            r2 = 1
            r1.setAccessible(r2)     // Catch: java.lang.Throwable -> L49
            int r1 = r1.getInt(r5)     // Catch: java.lang.Throwable -> L49
            java.lang.Class<android.widget.TextView> r3 = android.widget.TextView.class
            java.lang.String r4 = "mEditor"
            java.lang.reflect.Field r3 = r3.getDeclaredField(r4)     // Catch: java.lang.Throwable -> L49
            r3.setAccessible(r2)     // Catch: java.lang.Throwable -> L49
            java.lang.Object r5 = r3.get(r5)     // Catch: java.lang.Throwable -> L49
            java.lang.Class r3 = r5.getClass()     // Catch: java.lang.Throwable -> L49
            java.lang.String r4 = "mCursorDrawable"
            java.lang.reflect.Field r3 = r3.getDeclaredField(r4)     // Catch: java.lang.Throwable -> L49
            r3.setAccessible(r2)     // Catch: java.lang.Throwable -> L49
            android.graphics.drawable.Drawable r0 = androidx.appcompat.content.res.AppCompatResources.getDrawable(r0, r1)     // Catch: java.lang.Throwable -> L49
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_IN     // Catch: java.lang.Throwable -> L49
            r0.setColorFilter(r6, r1)     // Catch: java.lang.Throwable -> L49
            r6 = 2
            android.graphics.drawable.Drawable[] r6 = new android.graphics.drawable.Drawable[r6]     // Catch: java.lang.Throwable -> L49
            r1 = 0
            r6[r1] = r0     // Catch: java.lang.Throwable -> L49
            r6[r2] = r0     // Catch: java.lang.Throwable -> L49
            r3.set(r5, r6)     // Catch: java.lang.Throwable -> L49
        L49:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerTextInputPresenter.setCursorDrawableColor(android.widget.EditText, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void resetChecked() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.timepicker.ChipTextInputComboView r0 = r5.minuteTextInput
            com.google.android.material.timepicker.TimeModel r1 = r5.time
            int r1 = r1.selection
            r2 = 12
            r3 = 1
            r4 = 0
            if (r1 != r2) goto L13
            r1 = r3
            goto L14
        L13:
            r1 = r4
        L14:
            r0.setChecked(r1)
            com.google.android.material.timepicker.ChipTextInputComboView r0 = r5.hourTextInput
            com.google.android.material.timepicker.TimeModel r1 = r5.time
            int r1 = r1.selection
            r2 = 10
            if (r1 != r2) goto L22
            goto L23
        L22:
            r3 = r4
        L23:
            r0.setChecked(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerTextInputPresenter.resetChecked():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void clearCheck() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.timepicker.ChipTextInputComboView r0 = r2.minuteTextInput
            r1 = 0
            r0.setChecked(r1)
            com.google.android.material.timepicker.ChipTextInputComboView r0 = r2.hourTextInput
            r0.setChecked(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerTextInputPresenter.clearCheck():void");
    }
}
