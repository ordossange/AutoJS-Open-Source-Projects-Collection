package com.google.android.material.timepicker;

import android.view.View;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
class TimePickerTextInputKeyController implements TextView.OnEditorActionListener, View.OnKeyListener {
    private final ChipTextInputComboView hourLayoutComboView;
    private boolean keyListenerRunning;
    private final ChipTextInputComboView minuteLayoutComboView;
    private final TimeModel time;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    TimePickerTextInputKeyController(com.google.android.material.timepicker.ChipTextInputComboView r2, com.google.android.material.timepicker.ChipTextInputComboView r3, com.google.android.material.timepicker.TimeModel r4) {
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
            r1.keyListenerRunning = r0
            r1.hourLayoutComboView = r2
            r1.minuteLayoutComboView = r3
            r1.time = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerTextInputKeyController.<init>(com.google.android.material.timepicker.ChipTextInputComboView, com.google.android.material.timepicker.ChipTextInputComboView, com.google.android.material.timepicker.TimeModel):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void bind() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.timepicker.ChipTextInputComboView r0 = r3.hourLayoutComboView
            com.google.android.material.textfield.TextInputLayout r0 = r0.getTextInput()
            com.google.android.material.timepicker.ChipTextInputComboView r1 = r3.minuteLayoutComboView
            com.google.android.material.textfield.TextInputLayout r1 = r1.getTextInput()
            android.widget.EditText r0 = r0.getEditText()
            android.widget.EditText r1 = r1.getEditText()
            r2 = 268435461(0x10000005, float:2.5243564E-29)
            r0.setImeOptions(r2)
            r2 = 268435462(0x10000006, float:2.5243567E-29)
            r1.setImeOptions(r2)
            r0.setOnEditorActionListener(r3)
            r0.setOnKeyListener(r3)
            r1.setOnKeyListener(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerTextInputKeyController.bind():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void moveSelection(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.timepicker.ChipTextInputComboView r0 = r4.minuteLayoutComboView
            r1 = 12
            r2 = 1
            r3 = 0
            if (r5 != r1) goto Lf
            r1 = r2
            goto L10
        Lf:
            r1 = r3
        L10:
            r0.setChecked(r1)
            com.google.android.material.timepicker.ChipTextInputComboView r0 = r4.hourLayoutComboView
            r1 = 10
            if (r5 != r1) goto L1a
            goto L1b
        L1a:
            r2 = r3
        L1b:
            r0.setChecked(r2)
            com.google.android.material.timepicker.TimeModel r0 = r4.time
            r0.selection = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerTextInputKeyController.moveSelection(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(android.widget.TextView r2, int r3, android.view.KeyEvent r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 5
            if (r3 != r2) goto La
            r2 = 1
            goto Lb
        La:
            r2 = 0
        Lb:
            if (r2 == 0) goto L12
            r3 = 12
            r1.moveSelection(r3)
        L12:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerTextInputKeyController.onEditorAction(android.widget.TextView, int, android.view.KeyEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View.OnKeyListener
    public boolean onKey(android.view.View r4, int r5, android.view.KeyEvent r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.keyListenerRunning
            r1 = 0
            if (r0 == 0) goto Lb
            return r1
        Lb:
            r0 = 1
            r3.keyListenerRunning = r0
            android.widget.EditText r4 = (android.widget.EditText) r4
            com.google.android.material.timepicker.TimeModel r0 = r3.time
            int r0 = r0.selection
            r2 = 12
            if (r0 != r2) goto L1d
            boolean r4 = r3.onMinuteKeyPress(r5, r6, r4)
            goto L21
        L1d:
            boolean r4 = r3.onHourKeyPress(r5, r6, r4)
        L21:
            r3.keyListenerRunning = r1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerTextInputKeyController.onKey(android.view.View, int, android.view.KeyEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean onMinuteKeyPress(int r2, android.view.KeyEvent r3, android.widget.EditText r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 67
            if (r2 != r0) goto L20
            int r2 = r3.getAction()
            if (r2 != 0) goto L20
            android.text.Editable r2 = r4.getText()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L20
            r2 = 10
            r1.moveSelection(r2)
            r2 = 1
            return r2
        L20:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerTextInputKeyController.onMinuteKeyPress(int, android.view.KeyEvent, android.widget.EditText):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean onHourKeyPress(int r4, android.view.KeyEvent r5, android.widget.EditText r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.text.Editable r0 = r6.getText()
            r1 = 0
            if (r0 != 0) goto Ld
            return r1
        Ld:
            r2 = 7
            if (r4 < r2) goto L2e
            r2 = 16
            if (r4 > r2) goto L2e
            int r4 = r5.getAction()
            r5 = 1
            if (r4 != r5) goto L2e
            int r4 = r6.getSelectionStart()
            r6 = 2
            if (r4 != r6) goto L2e
            int r4 = r0.length()
            if (r4 != r6) goto L2e
            r4 = 12
            r3.moveSelection(r4)
            return r5
        L2e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.timepicker.TimePickerTextInputKeyController.onHourKeyPress(int, android.view.KeyEvent, android.widget.EditText):boolean");
    }
}
