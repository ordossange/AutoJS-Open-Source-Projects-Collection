package vUK9P3.v6Lhm3.qp12q6.hJpNA6;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import java.util.Calendar;
import vUK9P3.v6Lhm3.qp12q6.tesxu8.k6cma0;
import vUK9P3.v6Lhm3.qp12q6.tesxu8.nT7tr5;
import vUK9P3.v6Lhm3.qp12q6.tesxu8.o3UMA0;
import vUK9P3.v6Lhm3.qp12q6.tesxu8.voJaK3;
import vUK9P3.v6Lhm3.qp12q6.tesxu8.xIktI6;
import vUK9P3.ybNBA8.mUdVZ1.y7Pqs7;

/* JADX INFO: loaded from: classes.dex */
public class byRE23 {
    private static final int PICKER_VIEW_BG_COLOR_DEFAULT = -1;
    private static final int PICKER_VIEW_BG_COLOR_TITLE = -657931;
    private static final int PICKER_VIEW_BTN_COLOR_NORMAL = -16417281;
    private static final int PICKER_VIEW_COLOR_TITLE = -16777216;
    public static final int TYPE_PICKER_OPTIONS = 1;
    public static final int TYPE_PICKER_TIME = 2;
    public int bgColorTitle;
    public int bgColorWheel;
    public View.OnClickListener cancelListener;
    public boolean cancelable;
    public Context context;
    public o3UMA0 customListener;
    public boolean cyclic;
    public boolean cyclic1;
    public boolean cyclic2;
    public boolean cyclic3;
    public Calendar date;
    public ViewGroup decorView;
    public int dividerColor;
    public y7Pqs7.lABk78 dividerType;
    public Calendar endDate;
    public int endYear;
    public Typeface font;
    public boolean isAlphaGradient;
    public boolean isCenterLabel;
    public boolean isDialog;
    public boolean isLunarCalendar;
    public boolean isRestoreItem;
    public int itemsVisibleCount;
    public String label1;
    public String label2;
    public String label3;
    public String label_day;
    public String label_hours;
    public String label_minutes;
    public String label_month;
    public String label_seconds;
    public String label_year;
    public int layoutRes;
    public float lineSpacingMultiplier;
    public int option1;
    public int option2;
    public int option3;
    public nT7tr5 optionsSelectChangeListener;
    public k6cma0 optionsSelectListener;
    public int outSideColor;
    public Calendar startDate;
    public int startYear;
    public int textColorCancel;
    public int textColorCenter;
    public int textColorConfirm;
    public int textColorOut;
    public int textColorTitle;
    public String textContentCancel;
    public String textContentConfirm;
    public String textContentTitle;
    public int textGravity;
    public int textSizeContent;
    public int textSizeSubmitCancel;
    public int textSizeTitle;
    public xIktI6 timeSelectChangeListener;
    public voJaK3 timeSelectListener;
    public boolean[] type;
    public int x_offset_day;
    public int x_offset_hours;
    public int x_offset_minutes;
    public int x_offset_month;
    public int x_offset_one;
    public int x_offset_seconds;
    public int x_offset_three;
    public int x_offset_two;
    public int x_offset_year;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public byRE23(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.<init>()
            r0 = 0
            r4.cyclic1 = r0
            r4.cyclic2 = r0
            r4.cyclic3 = r0
            r4.isRestoreItem = r0
            r1 = 6
            boolean[] r1 = new boolean[r1]
            r1 = {x0072: FILL_ARRAY_DATA , data: [1, 1, 1, 0, 0, 0} // fill-array
            r4.type = r1
            r4.cyclic = r0
            r4.isLunarCalendar = r0
            r1 = 17
            r4.textGravity = r1
            r2 = -16417281(0xffffffffff057dff, float:-1.7744153E38)
            r4.textColorConfirm = r2
            r4.textColorCancel = r2
            r2 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r4.textColorTitle = r2
            r2 = -1
            r4.bgColorWheel = r2
            r3 = -657931(0xfffffffffff5f5f5, float:NaN)
            r4.bgColorTitle = r3
            r4.textSizeSubmitCancel = r1
            r1 = 18
            r4.textSizeTitle = r1
            r4.textSizeContent = r1
            r1 = -5723992(0xffffffffffa8a8a8, float:NaN)
            r4.textColorOut = r1
            r1 = -14013910(0xffffffffff2a2a2a, float:-2.2618769E38)
            r4.textColorCenter = r1
            r1 = -2763307(0xffffffffffd5d5d5, float:NaN)
            r4.dividerColor = r1
            r4.outSideColor = r2
            r1 = 1070386381(0x3fcccccd, float:1.6)
            r4.lineSpacingMultiplier = r1
            r1 = 1
            r4.cancelable = r1
            r4.isCenterLabel = r0
            android.graphics.Typeface r2 = android.graphics.Typeface.MONOSPACE
            r4.font = r2
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$lABk78 r2 = vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.lABk78.FILL
            r4.dividerType = r2
            r2 = 9
            r4.itemsVisibleCount = r2
            r4.isAlphaGradient = r0
            if (r5 != r1) goto L6c
            int r5 = vUK9P3.v6Lhm3.qp12q6.R.layout.pickerview_options
            r4.layoutRes = r5
            goto L70
        L6c:
            int r5 = vUK9P3.v6Lhm3.qp12q6.R.layout.pickerview_time
            r4.layoutRes = r5
        L70:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.v6Lhm3.qp12q6.hJpNA6.byRE23.<init>(int):void");
    }
}
