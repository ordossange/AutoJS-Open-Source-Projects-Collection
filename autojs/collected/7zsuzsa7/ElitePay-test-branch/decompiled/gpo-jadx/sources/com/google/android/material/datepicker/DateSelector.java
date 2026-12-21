package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.util.Pair;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public interface DateSelector<S> extends Parcelable {
    int getDefaultThemeResId(Context context);

    int getDefaultTitleResId();

    Collection<Long> getSelectedDays();

    Collection<Pair<Long, Long>> getSelectedRanges();

    S getSelection();

    String getSelectionDisplayString(Context context);

    boolean isSelectionComplete();

    View onCreateTextInputView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, OnSelectionChangedListener<S> onSelectionChangedListener);

    void select(long j);

    void setSelection(S s);

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void showKeyboardWithAutoHideBehavior(android.widget.EditText... r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.length
            if (r0 != 0) goto L9
            return
        L9:
            com.google.android.material.datepicker.DateSelector$$ExternalSyntheticLambda0 r0 = new com.google.android.material.datepicker.DateSelector$$ExternalSyntheticLambda0
            r0.<init>(r5)
            int r1 = r5.length
            r2 = 0
            r3 = r2
        L11:
            if (r3 >= r1) goto L1b
            r4 = r5[r3]
            r4.setOnFocusChangeListener(r0)
            int r3 = r3 + 1
            goto L11
        L1b:
            r5 = r5[r2]
            com.google.android.material.internal.ViewUtils.requestFocusAndShowKeyboard(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.DateSelector.showKeyboardWithAutoHideBehavior(android.widget.EditText[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void lambda$showKeyboardWithAutoHideBehavior$0(android.widget.EditText[] r2, android.view.View r3, boolean r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r4 = r2.length
            r0 = 0
        L7:
            if (r0 >= r4) goto L15
            r1 = r2[r0]
            boolean r1 = r1.hasFocus()
            if (r1 == 0) goto L12
            return
        L12:
            int r0 = r0 + 1
            goto L7
        L15:
            com.google.android.material.internal.ViewUtils.hideKeyboard(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.DateSelector.lambda$showKeyboardWithAutoHideBehavior$0(android.widget.EditText[], android.view.View, boolean):void");
    }
}
