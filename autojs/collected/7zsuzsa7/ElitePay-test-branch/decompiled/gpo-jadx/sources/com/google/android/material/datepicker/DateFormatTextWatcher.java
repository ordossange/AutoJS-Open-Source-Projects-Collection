package com.google.android.material.datepicker;

import com.google.android.material.internal.TextWatcherAdapter;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;

/* JADX INFO: loaded from: classes.dex */
abstract class DateFormatTextWatcher extends TextWatcherAdapter {
    private static final int VALIDATION_DELAY = 1000;
    private final CalendarConstraints constraints;
    private final DateFormat dateFormat;
    private final String outOfRange;
    private final Runnable setErrorCallback;
    private Runnable setRangeErrorCallback;
    private final TextInputLayout textInputLayout;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void onInvalidDate() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.DateFormatTextWatcher.onInvalidDate():void");
    }

    abstract void onValidDate(Long l);

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    DateFormatTextWatcher(java.lang.String r2, java.text.DateFormat r3, com.google.android.material.textfield.TextInputLayout r4, com.google.android.material.datepicker.CalendarConstraints r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.dateFormat = r3
            r1.textInputLayout = r4
            r1.constraints = r5
            android.content.Context r3 = r4.getContext()
            int r4 = com.google.android.material.R.string.mtrl_picker_out_of_range
            java.lang.String r3 = r3.getString(r4)
            r1.outOfRange = r3
            com.google.android.material.datepicker.DateFormatTextWatcher$$ExternalSyntheticLambda0 r3 = new com.google.android.material.datepicker.DateFormatTextWatcher$$ExternalSyntheticLambda0
            r3.<init>(r1, r2)
            r1.setErrorCallback = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.DateFormatTextWatcher.<init>(java.lang.String, java.text.DateFormat, com.google.android.material.textfield.TextInputLayout, com.google.android.material.datepicker.CalendarConstraints):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$new$0$com-google-android-material-datepicker-DateFormatTextWatcher, reason: not valid java name */
    /* synthetic */ void m66x5657fb8e(java.lang.String r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.textfield.TextInputLayout r0 = r7.textInputLayout
            java.text.DateFormat r1 = r7.dateFormat
            android.content.Context r2 = r0.getContext()
            int r3 = com.google.android.material.R.string.mtrl_picker_invalid_format
            java.lang.String r3 = r2.getString(r3)
            int r4 = com.google.android.material.R.string.mtrl_picker_invalid_format_use
            java.lang.String r4 = r2.getString(r4)
            java.lang.String r8 = r7.sanitizeDateString(r8)
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            java.lang.String r8 = java.lang.String.format(r4, r8)
            int r4 = com.google.android.material.R.string.mtrl_picker_invalid_format_example
            java.lang.String r2 = r2.getString(r4)
            java.util.Date r4 = new java.util.Date
            java.util.Calendar r5 = com.google.android.material.datepicker.UtcDates.getTodayCalendar()
            long r5 = r5.getTimeInMillis()
            r4.<init>(r5)
            java.lang.String r1 = r1.format(r4)
            java.lang.String r1 = r7.sanitizeDateString(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r1 = java.lang.String.format(r2, r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = "\n"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r8 = r2.append(r8)
            java.lang.StringBuilder r8 = r8.append(r3)
            java.lang.StringBuilder r8 = r8.append(r1)
            java.lang.String r8 = r8.toString()
            r0.setError(r8)
            r7.onInvalidDate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.DateFormatTextWatcher.m66x5657fb8e(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.material.internal.TextWatcherAdapter, android.text.TextWatcher
    public void onTextChanged(java.lang.CharSequence r2, int r3, int r4, int r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.textfield.TextInputLayout r3 = r1.textInputLayout
            java.lang.Runnable r4 = r1.setErrorCallback
            r3.removeCallbacks(r4)
            com.google.android.material.textfield.TextInputLayout r3 = r1.textInputLayout
            java.lang.Runnable r4 = r1.setRangeErrorCallback
            r3.removeCallbacks(r4)
            com.google.android.material.textfield.TextInputLayout r3 = r1.textInputLayout
            r4 = 0
            r3.setError(r4)
            r1.onValidDate(r4)
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 == 0) goto L23
            return
        L23:
            java.text.DateFormat r3 = r1.dateFormat     // Catch: java.text.ParseException -> L62
            java.lang.String r2 = r2.toString()     // Catch: java.text.ParseException -> L62
            java.util.Date r2 = r3.parse(r2)     // Catch: java.text.ParseException -> L62
            com.google.android.material.textfield.TextInputLayout r3 = r1.textInputLayout     // Catch: java.text.ParseException -> L62
            r3.setError(r4)     // Catch: java.text.ParseException -> L62
            long r3 = r2.getTime()     // Catch: java.text.ParseException -> L62
            com.google.android.material.datepicker.CalendarConstraints r5 = r1.constraints     // Catch: java.text.ParseException -> L62
            com.google.android.material.datepicker.CalendarConstraints$DateValidator r5 = r5.getDateValidator()     // Catch: java.text.ParseException -> L62
            boolean r5 = r5.isValid(r3)     // Catch: java.text.ParseException -> L62
            if (r5 == 0) goto L56
            com.google.android.material.datepicker.CalendarConstraints r5 = r1.constraints     // Catch: java.text.ParseException -> L62
            boolean r5 = r5.isWithinBounds(r3)     // Catch: java.text.ParseException -> L62
            if (r5 == 0) goto L56
            long r2 = r2.getTime()     // Catch: java.text.ParseException -> L62
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.text.ParseException -> L62
            r1.onValidDate(r2)     // Catch: java.text.ParseException -> L62
            return
        L56:
            java.lang.Runnable r2 = r1.createRangeErrorCallback(r3)     // Catch: java.text.ParseException -> L62
            r1.setRangeErrorCallback = r2     // Catch: java.text.ParseException -> L62
            com.google.android.material.textfield.TextInputLayout r3 = r1.textInputLayout     // Catch: java.text.ParseException -> L62
            r1.runValidation(r3, r2)     // Catch: java.text.ParseException -> L62
            goto L69
        L62:
            com.google.android.material.textfield.TextInputLayout r2 = r1.textInputLayout
            java.lang.Runnable r3 = r1.setErrorCallback
            r1.runValidation(r2, r3)
        L69:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.DateFormatTextWatcher.onTextChanged(java.lang.CharSequence, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.Runnable createRangeErrorCallback(long r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.datepicker.DateFormatTextWatcher$$ExternalSyntheticLambda1 r0 = new com.google.android.material.datepicker.DateFormatTextWatcher$$ExternalSyntheticLambda1
            r0.<init>(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.DateFormatTextWatcher.createRangeErrorCallback(long):java.lang.Runnable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$createRangeErrorCallback$1$com-google-android-material-datepicker-DateFormatTextWatcher, reason: not valid java name */
    /* synthetic */ void m65x14d77527(long r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r2 = com.google.android.material.datepicker.DateStrings.getDateString(r2)
            com.google.android.material.textfield.TextInputLayout r3 = r1.textInputLayout
            java.lang.String r0 = r1.outOfRange
            java.lang.String r2 = r1.sanitizeDateString(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r2 = java.lang.String.format(r0, r2)
            r3.setError(r2)
            r1.onInvalidDate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.DateFormatTextWatcher.m65x14d77527(long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.String sanitizeDateString(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 32
            r1 = 160(0xa0, float:2.24E-43)
            java.lang.String r3 = r3.replace(r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.DateFormatTextWatcher.sanitizeDateString(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void runValidation(android.view.View r3, java.lang.Runnable r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1000(0x3e8, double:4.94E-321)
            r3.postDelayed(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.DateFormatTextWatcher.runValidation(android.view.View, java.lang.Runnable):void");
    }
}
