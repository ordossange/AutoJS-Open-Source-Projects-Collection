package androidx.databinding.adapters;

import android.widget.DatePicker;
import androidx.databinding.InverseBindingListener;

/* JADX INFO: loaded from: classes.dex */
public class DatePickerBindingAdapter {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public DatePickerBindingAdapter() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.DatePickerBindingAdapter.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setListeners(android.widget.DatePicker r2, int r3, int r4, int r5, android.widget.DatePicker.OnDateChangedListener r6, androidx.databinding.InverseBindingListener r7, androidx.databinding.InverseBindingListener r8, androidx.databinding.InverseBindingListener r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 != 0) goto Lb
            int r3 = r2.getYear()
        Lb:
            if (r5 != 0) goto L11
            int r5 = r2.getDayOfMonth()
        L11:
            if (r7 != 0) goto L1b
            if (r8 != 0) goto L1b
            if (r9 != 0) goto L1b
            r2.init(r3, r4, r5, r6)
            goto L36
        L1b:
            int r0 = androidx.databinding.library.baseAdapters.R.id.onDateChanged
            java.lang.Object r0 = androidx.databinding.adapters.ListenerUtil.getListener(r2, r0)
            androidx.databinding.adapters.DatePickerBindingAdapter$DateChangedListener r0 = (androidx.databinding.adapters.DatePickerBindingAdapter.DateChangedListener) r0
            if (r0 != 0) goto L30
            androidx.databinding.adapters.DatePickerBindingAdapter$DateChangedListener r0 = new androidx.databinding.adapters.DatePickerBindingAdapter$DateChangedListener
            r1 = 0
            r0.<init>(r1)
            int r1 = androidx.databinding.library.baseAdapters.R.id.onDateChanged
            androidx.databinding.adapters.ListenerUtil.trackListener(r2, r0, r1)
        L30:
            r0.setListeners(r6, r7, r8, r9)
            r2.init(r3, r4, r5, r0)
        L36:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.DatePickerBindingAdapter.setListeners(android.widget.DatePicker, int, int, int, android.widget.DatePicker$OnDateChangedListener, androidx.databinding.InverseBindingListener, androidx.databinding.InverseBindingListener, androidx.databinding.InverseBindingListener):void");
    }

    private static class DateChangedListener implements DatePicker.OnDateChangedListener {
        InverseBindingListener mDayChanged;
        DatePicker.OnDateChangedListener mListener;
        InverseBindingListener mMonthChanged;
        InverseBindingListener mYearChanged;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private DateChangedListener() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.DatePickerBindingAdapter.DateChangedListener.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ DateChangedListener(androidx.databinding.adapters.DatePickerBindingAdapter.AnonymousClass1 r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.DatePickerBindingAdapter.DateChangedListener.<init>(androidx.databinding.adapters.DatePickerBindingAdapter$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void setListeners(android.widget.DatePicker.OnDateChangedListener r2, androidx.databinding.InverseBindingListener r3, androidx.databinding.InverseBindingListener r4, androidx.databinding.InverseBindingListener r5) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.mListener = r2
                r1.mYearChanged = r3
                r1.mMonthChanged = r4
                r1.mDayChanged = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.DatePickerBindingAdapter.DateChangedListener.setListeners(android.widget.DatePicker$OnDateChangedListener, androidx.databinding.InverseBindingListener, androidx.databinding.InverseBindingListener, androidx.databinding.InverseBindingListener):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.widget.DatePicker.OnDateChangedListener
        public void onDateChanged(android.widget.DatePicker r2, int r3, int r4, int r5) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.widget.DatePicker$OnDateChangedListener r0 = r1.mListener
                if (r0 == 0) goto Lc
                r0.onDateChanged(r2, r3, r4, r5)
            Lc:
                androidx.databinding.InverseBindingListener r2 = r1.mYearChanged
                if (r2 == 0) goto L13
                r2.onChange()
            L13:
                androidx.databinding.InverseBindingListener r2 = r1.mMonthChanged
                if (r2 == 0) goto L1a
                r2.onChange()
            L1a:
                androidx.databinding.InverseBindingListener r2 = r1.mDayChanged
                if (r2 == 0) goto L21
                r2.onChange()
            L21:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.DatePickerBindingAdapter.DateChangedListener.onDateChanged(android.widget.DatePicker, int, int, int):void");
        }
    }
}
