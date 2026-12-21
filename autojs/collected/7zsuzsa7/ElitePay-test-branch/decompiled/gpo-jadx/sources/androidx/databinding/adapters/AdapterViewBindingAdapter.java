package androidx.databinding.adapters;

import android.view.View;
import android.widget.AdapterView;
import androidx.databinding.InverseBindingListener;

/* JADX INFO: loaded from: classes.dex */
public class AdapterViewBindingAdapter {

    public interface OnItemSelected {
        void onItemSelected(AdapterView<?> adapterView, View view, int i, long j);
    }

    public interface OnNothingSelected {
        void onNothingSelected(AdapterView<?> adapterView);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AdapterViewBindingAdapter() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.AdapterViewBindingAdapter.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setSelectedItemPosition(android.widget.AdapterView r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.getSelectedItemPosition()
            if (r0 == r2) goto Le
            r1.setSelection(r2)
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.AdapterViewBindingAdapter.setSelectedItemPosition(android.widget.AdapterView, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setSelection(android.widget.AdapterView r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            setSelectedItemPosition(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.AdapterViewBindingAdapter.setSelection(android.widget.AdapterView, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setSelectedItemPosition(android.widget.AdapterView r1, int r2, android.widget.Adapter r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.Adapter r0 = r1.getAdapter()
            if (r3 == r0) goto L12
            r1.setAdapter(r3)
            r1.setSelection(r2)
            goto L1b
        L12:
            int r3 = r1.getSelectedItemPosition()
            if (r3 == r2) goto L1b
            r1.setSelection(r2)
        L1b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.AdapterViewBindingAdapter.setSelectedItemPosition(android.widget.AdapterView, int, android.widget.Adapter):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setSelection(android.widget.AdapterView r1, int r2, android.widget.Adapter r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            setSelectedItemPosition(r1, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.AdapterViewBindingAdapter.setSelection(android.widget.AdapterView, int, android.widget.Adapter):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setOnItemSelectedListener(android.widget.AdapterView r1, androidx.databinding.adapters.AdapterViewBindingAdapter.OnItemSelected r2, androidx.databinding.adapters.AdapterViewBindingAdapter.OnNothingSelected r3, androidx.databinding.InverseBindingListener r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 != 0) goto L10
            if (r3 != 0) goto L10
            if (r4 != 0) goto L10
            r2 = 0
            r1.setOnItemSelectedListener(r2)
            goto L18
        L10:
            androidx.databinding.adapters.AdapterViewBindingAdapter$OnItemSelectedComponentListener r0 = new androidx.databinding.adapters.AdapterViewBindingAdapter$OnItemSelectedComponentListener
            r0.<init>(r2, r3, r4)
            r1.setOnItemSelectedListener(r0)
        L18:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.AdapterViewBindingAdapter.setOnItemSelectedListener(android.widget.AdapterView, androidx.databinding.adapters.AdapterViewBindingAdapter$OnItemSelected, androidx.databinding.adapters.AdapterViewBindingAdapter$OnNothingSelected, androidx.databinding.InverseBindingListener):void");
    }

    public static class OnItemSelectedComponentListener implements AdapterView.OnItemSelectedListener {
        private final InverseBindingListener mAttrChanged;
        private final OnNothingSelected mNothingSelected;
        private final OnItemSelected mSelected;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public OnItemSelectedComponentListener(androidx.databinding.adapters.AdapterViewBindingAdapter.OnItemSelected r2, androidx.databinding.adapters.AdapterViewBindingAdapter.OnNothingSelected r3, androidx.databinding.InverseBindingListener r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.mSelected = r2
                r1.mNothingSelected = r3
                r1.mAttrChanged = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.AdapterViewBindingAdapter.OnItemSelectedComponentListener.<init>(androidx.databinding.adapters.AdapterViewBindingAdapter$OnItemSelected, androidx.databinding.adapters.AdapterViewBindingAdapter$OnNothingSelected, androidx.databinding.InverseBindingListener):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(android.widget.AdapterView<?> r7, android.view.View r8, int r9, long r10) {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.databinding.adapters.AdapterViewBindingAdapter$OnItemSelected r0 = r6.mSelected
                if (r0 == 0) goto L10
                r1 = r7
                r2 = r8
                r3 = r9
                r4 = r10
                r0.onItemSelected(r1, r2, r3, r4)
            L10:
                androidx.databinding.InverseBindingListener r7 = r6.mAttrChanged
                if (r7 == 0) goto L17
                r7.onChange()
            L17:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.AdapterViewBindingAdapter.OnItemSelectedComponentListener.onItemSelected(android.widget.AdapterView, android.view.View, int, long):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(android.widget.AdapterView<?> r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.databinding.adapters.AdapterViewBindingAdapter$OnNothingSelected r0 = r1.mNothingSelected
                if (r0 == 0) goto Lc
                r0.onNothingSelected(r2)
            Lc:
                androidx.databinding.InverseBindingListener r2 = r1.mAttrChanged
                if (r2 == 0) goto L13
                r2.onChange()
            L13:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.AdapterViewBindingAdapter.OnItemSelectedComponentListener.onNothingSelected(android.widget.AdapterView):void");
        }
    }
}
