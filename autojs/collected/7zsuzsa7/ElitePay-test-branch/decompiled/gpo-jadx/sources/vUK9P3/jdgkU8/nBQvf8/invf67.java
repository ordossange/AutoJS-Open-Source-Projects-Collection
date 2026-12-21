package vUK9P3.jdgkU8.nBQvf8;

import android.graphics.Paint;
import android.widget.ListView;

/* JADX INFO: loaded from: classes2.dex */
class invf67 extends ListView {
    private static final int DAY_SEPARATOR_WIDTH = 1;
    private static final int DEFAULT_HEIGHT = 100;
    private static final int DEFAULT_NUM_DAYS = 4;
    private static final int DEFAULT_NUM_ROWS = 3;
    private static final int MAX_NUM_ROWS = 3;
    private int _maxMonth;
    private int _minMonth;
    private int _monthBgSelectedColor;
    private int _monthFontColorDisabled;
    private int _monthFontColorNormal;
    private int _monthFontColorSelected;
    private int _monthHeaderSize;
    private String[] _monthNames;
    private Paint _monthNumberDisabledPaint;
    private Paint _monthNumberPaint;
    private Paint _monthNumberSelectedPaint;
    private int _monthSelectedCircleSize;
    private int _monthTextSize;
    private int _numCells;
    private int _numDays;
    private int _numRows;
    private xhRuX0 _onMonthClickListener;
    private int _padding;
    private int _rowHeight;
    private int _rowHeightKey;
    private int _selectedMonth;
    private int _width;

    public interface xhRuX0 {
        void onMonthClick(invf67 invf67Var, int i);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public invf67(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.<init>(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.invf67.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public invf67(android.content.Context r2, android.util.AttributeSet r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = vUK9P3.cpB543.d5rQB1.cKKzh4.R.style.MonthPickerDialogStyle
            r1.<init>(r2, r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.invf67.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public invf67(android.content.Context r4, android.util.AttributeSet r5, int r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>(r4, r5, r6)
            r5 = 4
            r3._numDays = r5
            r3._numCells = r5
            r5 = 3
            r3._numRows = r5
            r6 = 40
            r3._padding = r6
            r6 = 100
            r3._rowHeight = r6
            r6 = -1
            r3._selectedMonth = r6
            java.text.DateFormatSymbols r6 = new java.text.DateFormatSymbols
            java.util.Locale r0 = java.util.Locale.getDefault()
            r6.<init>(r0)
            java.lang.String[] r6 = r6.getShortMonths()
            r3._monthNames = r6
            android.content.res.Resources r4 = r4.getResources()
            android.util.DisplayMetrics r4 = r4.getDisplayMetrics()
            r6 = 2
            r0 = 1098907648(0x41800000, float:16.0)
            float r6 = android.util.TypedValue.applyDimension(r6, r0, r4)
            int r6 = (int) r6
            r3._monthTextSize = r6
            r6 = 1
            float r1 = android.util.TypedValue.applyDimension(r6, r0, r4)
            int r1 = (int) r1
            r3._monthHeaderSize = r1
            android.content.res.Resources r1 = r3.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            int r1 = r1.orientation
            r2 = 1110179840(0x422c0000, float:43.0)
            if (r1 != r6) goto L5a
            float r1 = android.util.TypedValue.applyDimension(r6, r2, r4)
            int r1 = (int) r1
            r3._monthSelectedCircleSize = r1
            goto L61
        L5a:
            float r1 = android.util.TypedValue.applyDimension(r6, r2, r4)
            int r1 = (int) r1
            r3._monthSelectedCircleSize = r1
        L61:
            r1 = 1132068864(0x437a0000, float:250.0)
            float r1 = android.util.TypedValue.applyDimension(r6, r1, r4)
            int r1 = (int) r1
            r3._rowHeightKey = r1
            int r2 = r3._monthHeaderSize
            int r1 = r1 - r2
            int r1 = r1 / r5
            r3._rowHeight = r1
            float r4 = android.util.TypedValue.applyDimension(r6, r0, r4)
            int r4 = (int) r4
            r3._padding = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.invf67.<init>(android.content.Context, android.util.AttributeSet, int):void");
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
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r3._monthNumberSelectedPaint = r0
            r1 = 1
            r0.setAntiAlias(r1)
            int r0 = r3._monthBgSelectedColor
            if (r0 == 0) goto L19
            android.graphics.Paint r2 = r3._monthNumberSelectedPaint
            r2.setColor(r0)
        L19:
            android.graphics.Paint r0 = r3._monthNumberSelectedPaint
            android.graphics.Paint$Align r2 = android.graphics.Paint.Align.CENTER
            r0.setTextAlign(r2)
            android.graphics.Paint r0 = r3._monthNumberSelectedPaint
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.FILL
            r0.setStyle(r2)
            android.graphics.Paint r0 = r3._monthNumberSelectedPaint
            r0.setFakeBoldText(r1)
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r3._monthNumberPaint = r0
            r0.setAntiAlias(r1)
            int r0 = r3._monthFontColorNormal
            if (r0 == 0) goto L3f
            android.graphics.Paint r2 = r3._monthNumberPaint
            r2.setColor(r0)
        L3f:
            android.graphics.Paint r0 = r3._monthNumberPaint
            int r2 = r3._monthTextSize
            float r2 = (float) r2
            r0.setTextSize(r2)
            android.graphics.Paint r0 = r3._monthNumberPaint
            android.graphics.Paint$Align r2 = android.graphics.Paint.Align.CENTER
            r0.setTextAlign(r2)
            android.graphics.Paint r0 = r3._monthNumberPaint
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.FILL
            r0.setStyle(r2)
            android.graphics.Paint r0 = r3._monthNumberPaint
            r2 = 0
            r0.setFakeBoldText(r2)
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r3._monthNumberDisabledPaint = r0
            r0.setAntiAlias(r1)
            int r0 = r3._monthFontColorDisabled
            if (r0 == 0) goto L6e
            android.graphics.Paint r1 = r3._monthNumberDisabledPaint
            r1.setColor(r0)
        L6e:
            android.graphics.Paint r0 = r3._monthNumberDisabledPaint
            int r1 = r3._monthTextSize
            float r1 = (float) r1
            r0.setTextSize(r1)
            android.graphics.Paint r0 = r3._monthNumberDisabledPaint
            android.graphics.Paint$Align r1 = android.graphics.Paint.Align.CENTER
            r0.setTextAlign(r1)
            android.graphics.Paint r0 = r3._monthNumberDisabledPaint
            android.graphics.Paint$Style r1 = android.graphics.Paint.Style.FILL
            r0.setStyle(r1)
            android.graphics.Paint r0 = r3._monthNumberDisabledPaint
            r0.setFakeBoldText(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.invf67.dzBDh8():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void jpqgj1(android.graphics.Canvas r11) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r10._rowHeight
            int r1 = r10._monthTextSize
            int r0 = r0 + r1
            int r0 = r0 / 2
            int r0 = r0 + (-1)
            int r1 = r10._monthHeaderSize
            int r0 = r0 + r1
            int r1 = r10._width
            int r2 = r10._padding
            int r2 = r2 * 2
            int r1 = r1 - r2
            int r2 = r10._numDays
            int r2 = r2 * 2
            int r1 = r1 / r2
            r2 = 0
            r3 = r2
            r4 = r3
        L20:
            java.lang.String[] r5 = r10._monthNames
            int r5 = r5.length
            if (r3 >= r5) goto L78
            int r5 = r4 * 2
            int r5 = r5 + 1
            int r5 = r5 * r1
            int r6 = r10._padding
            int r5 = r5 + r6
            int r6 = r10._selectedMonth
            if (r6 != r3) goto L4b
            float r6 = (float) r5
            int r7 = r10._monthTextSize
            int r7 = r7 / 3
            int r7 = r0 - r7
            float r7 = (float) r7
            int r8 = r10._monthSelectedCircleSize
            float r8 = (float) r8
            android.graphics.Paint r9 = r10._monthNumberSelectedPaint
            r11.drawCircle(r6, r7, r8, r9)
            int r6 = r10._monthFontColorSelected
            if (r6 == 0) goto L54
            android.graphics.Paint r7 = r10._monthNumberPaint
            r7.setColor(r6)
            goto L54
        L4b:
            int r6 = r10._monthFontColorNormal
            if (r6 == 0) goto L54
            android.graphics.Paint r7 = r10._monthNumberPaint
            r7.setColor(r6)
        L54:
            int r6 = r10._minMonth
            if (r3 < r6) goto L60
            int r6 = r10._maxMonth
            if (r3 <= r6) goto L5d
            goto L60
        L5d:
            android.graphics.Paint r6 = r10._monthNumberPaint
            goto L62
        L60:
            android.graphics.Paint r6 = r10._monthNumberDisabledPaint
        L62:
            java.lang.String[] r7 = r10._monthNames
            r7 = r7[r3]
            float r5 = (float) r5
            float r8 = (float) r0
            r11.drawText(r7, r5, r8, r6)
            int r4 = r4 + 1
            int r5 = r10._numDays
            if (r4 != r5) goto L75
            int r4 = r10._rowHeight
            int r0 = r0 + r4
            r4 = r2
        L75:
            int r3 = r3 + 1
            goto L20
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.invf67.jpqgj1(android.graphics.Canvas):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int oWU1E1(float r6, float r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5._padding
            float r1 = (float) r0
            int r2 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            r3 = -1
            if (r2 < 0) goto L37
            int r2 = r5._width
            int r4 = r2 - r0
            float r4 = (float) r4
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 <= 0) goto L17
            goto L37
        L17:
            int r4 = r5._monthHeaderSize
            float r4 = (float) r4
            float r7 = r7 - r4
            int r7 = (int) r7
            int r4 = r5._rowHeight
            int r7 = r7 / r4
            float r6 = r6 - r1
            int r1 = r5._numDays
            float r4 = (float) r1
            float r6 = r6 * r4
            int r2 = r2 - r0
            int r2 = r2 - r0
            float r0 = (float) r2
            float r6 = r6 / r0
            int r6 = (int) r6
            int r6 = r6 + 1
            int r7 = r7 * r1
            int r6 = r6 + r7
            if (r6 < 0) goto L37
            int r7 = r5._numCells
            if (r6 <= r7) goto L34
            goto L37
        L34:
            int r6 = r6 + (-1)
            return r6
        L37:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.invf67.oWU1E1(float, float):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void onDayClick(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.jdgkU8.nBQvf8.invf67$xhRuX0 r0 = r1._onMonthClickListener
            if (r0 == 0) goto Lc
            r0.onMonthClick(r1, r2)
        Lc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.invf67.onDayClick(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View
    protected void onDraw(android.graphics.Canvas r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.jpqgj1(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.invf67.onDraw(android.graphics.Canvas):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    protected void onMeasure(int r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = android.view.View.MeasureSpec.getSize(r2)
            int r3 = r1._rowHeight
            int r0 = r1._numRows
            int r3 = r3 * r0
            int r0 = r1._monthHeaderSize
            int r0 = r0 * 2
            int r3 = r3 + r0
            r1.setMeasuredDimension(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.invf67.onMeasure(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    protected void onSizeChanged(int r2, int r3, int r4, int r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1._width = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.invf67.onSizeChanged(int, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(android.view.MotionEvent r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.getAction()
            r1 = 1
            if (r0 == r1) goto Ld
            goto L1e
        Ld:
            float r0 = r3.getX()
            float r3 = r3.getY()
            int r3 = r2.oWU1E1(r0, r3)
            if (r3 < 0) goto L1e
            r2.onDayClick(r3)
        L1e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.invf67.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void reuse() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 3
            r1._numRows = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.invf67.reuse():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void setColors(java.util.HashMap<java.lang.String, java.lang.Integer> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DDtl"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r1 = r3.containsKey(r0)
            if (r1 == 0) goto L1d
            java.lang.Object r0 = r3.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2._monthBgSelectedColor = r0
        L1d:
            java.lang.String r0 = "DDtq"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r1 = r3.containsKey(r0)
            if (r1 == 0) goto L35
            java.lang.Object r0 = r3.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2._monthFontColorNormal = r0
        L35:
            java.lang.String r0 = "DDtV"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r1 = r3.containsKey(r0)
            if (r1 == 0) goto L4d
            java.lang.Object r0 = r3.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2._monthFontColorSelected = r0
        L4d:
            java.lang.String r0 = "DDtv"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r1 = r3.containsKey(r0)
            if (r1 == 0) goto L65
            java.lang.Object r3 = r3.get(r0)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r2._monthFontColorDisabled = r3
        L65:
            r2.dzBDh8()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.invf67.setColors(java.util.HashMap):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void setMonthParams(int r2, int r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1._selectedMonth = r2
            r1._minMonth = r3
            r1._maxMonth = r4
            r2 = 12
            r1._numCells = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.invf67.setMonthParams(int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setOnMonthClickListener(vUK9P3.jdgkU8.nBQvf8.invf67.xhRuX0 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1._onMonthClickListener = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.invf67.setOnMonthClickListener(vUK9P3.jdgkU8.nBQvf8.invf67$xhRuX0):void");
    }
}
