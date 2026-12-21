package com.google.android.material.datepicker;

import android.graphics.Paint;

/* JADX INFO: loaded from: classes.dex */
final class CalendarStyle {
    final CalendarItemStyle day;
    final CalendarItemStyle invalidDay;
    final Paint rangeFill;
    final CalendarItemStyle selectedDay;
    final CalendarItemStyle selectedYear;
    final CalendarItemStyle todayDay;
    final CalendarItemStyle todayYear;
    final CalendarItemStyle year;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    CalendarStyle(android.content.Context r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.<init>()
            int r0 = com.google.android.material.R.attr.materialCalendarStyle
            java.lang.Class<com.google.android.material.datepicker.MaterialCalendar> r1 = com.google.android.material.datepicker.MaterialCalendar.class
            java.lang.String r1 = r1.getCanonicalName()
            int r0 = com.google.android.material.resources.MaterialAttributes.resolveOrThrow(r5, r0, r1)
            int[] r1 = com.google.android.material.R.styleable.MaterialCalendar
            android.content.res.TypedArray r0 = r5.obtainStyledAttributes(r0, r1)
            int r1 = com.google.android.material.R.styleable.MaterialCalendar_dayStyle
            r2 = 0
            int r1 = r0.getResourceId(r1, r2)
            com.google.android.material.datepicker.CalendarItemStyle r1 = com.google.android.material.datepicker.CalendarItemStyle.create(r5, r1)
            r4.day = r1
            int r1 = com.google.android.material.R.styleable.MaterialCalendar_dayInvalidStyle
            int r1 = r0.getResourceId(r1, r2)
            com.google.android.material.datepicker.CalendarItemStyle r1 = com.google.android.material.datepicker.CalendarItemStyle.create(r5, r1)
            r4.invalidDay = r1
            int r1 = com.google.android.material.R.styleable.MaterialCalendar_daySelectedStyle
            int r1 = r0.getResourceId(r1, r2)
            com.google.android.material.datepicker.CalendarItemStyle r1 = com.google.android.material.datepicker.CalendarItemStyle.create(r5, r1)
            r4.selectedDay = r1
            int r1 = com.google.android.material.R.styleable.MaterialCalendar_dayTodayStyle
            int r1 = r0.getResourceId(r1, r2)
            com.google.android.material.datepicker.CalendarItemStyle r1 = com.google.android.material.datepicker.CalendarItemStyle.create(r5, r1)
            r4.todayDay = r1
            int r1 = com.google.android.material.R.styleable.MaterialCalendar_rangeFillColor
            android.content.res.ColorStateList r1 = com.google.android.material.resources.MaterialResources.getColorStateList(r5, r0, r1)
            int r3 = com.google.android.material.R.styleable.MaterialCalendar_yearStyle
            int r3 = r0.getResourceId(r3, r2)
            com.google.android.material.datepicker.CalendarItemStyle r3 = com.google.android.material.datepicker.CalendarItemStyle.create(r5, r3)
            r4.year = r3
            int r3 = com.google.android.material.R.styleable.MaterialCalendar_yearSelectedStyle
            int r3 = r0.getResourceId(r3, r2)
            com.google.android.material.datepicker.CalendarItemStyle r3 = com.google.android.material.datepicker.CalendarItemStyle.create(r5, r3)
            r4.selectedYear = r3
            int r3 = com.google.android.material.R.styleable.MaterialCalendar_yearTodayStyle
            int r2 = r0.getResourceId(r3, r2)
            com.google.android.material.datepicker.CalendarItemStyle r5 = com.google.android.material.datepicker.CalendarItemStyle.create(r5, r2)
            r4.todayYear = r5
            android.graphics.Paint r5 = new android.graphics.Paint
            r5.<init>()
            r4.rangeFill = r5
            int r1 = r1.getDefaultColor()
            r5.setColor(r1)
            r0.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.CalendarStyle.<init>(android.content.Context):void");
    }
}
