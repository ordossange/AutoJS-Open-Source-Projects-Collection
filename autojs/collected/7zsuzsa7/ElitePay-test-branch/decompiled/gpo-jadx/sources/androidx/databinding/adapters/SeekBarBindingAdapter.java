package androidx.databinding.adapters;

import android.widget.SeekBar;

/* JADX INFO: loaded from: classes.dex */
public class SeekBarBindingAdapter {

    public interface OnProgressChanged {
        void onProgressChanged(SeekBar seekBar, int i, boolean z);
    }

    public interface OnStartTrackingTouch {
        void onStartTrackingTouch(SeekBar seekBar);
    }

    public interface OnStopTrackingTouch {
        void onStopTrackingTouch(SeekBar seekBar);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public SeekBarBindingAdapter() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.SeekBarBindingAdapter.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setProgress(android.widget.SeekBar r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.getProgress()
            if (r2 == r0) goto Le
            r1.setProgress(r2)
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.SeekBarBindingAdapter.setProgress(android.widget.SeekBar, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setOnSeekBarChangeListener(android.widget.SeekBar r1, androidx.databinding.adapters.SeekBarBindingAdapter.OnStartTrackingTouch r2, androidx.databinding.adapters.SeekBarBindingAdapter.OnStopTrackingTouch r3, androidx.databinding.adapters.SeekBarBindingAdapter.OnProgressChanged r4, androidx.databinding.InverseBindingListener r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 != 0) goto L12
            if (r3 != 0) goto L12
            if (r4 != 0) goto L12
            if (r5 != 0) goto L12
            r2 = 0
            r1.setOnSeekBarChangeListener(r2)
            goto L1a
        L12:
            androidx.databinding.adapters.SeekBarBindingAdapter$1 r0 = new androidx.databinding.adapters.SeekBarBindingAdapter$1
            r0.<init>(r4, r5, r2, r3)
            r1.setOnSeekBarChangeListener(r0)
        L1a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.SeekBarBindingAdapter.setOnSeekBarChangeListener(android.widget.SeekBar, androidx.databinding.adapters.SeekBarBindingAdapter$OnStartTrackingTouch, androidx.databinding.adapters.SeekBarBindingAdapter$OnStopTrackingTouch, androidx.databinding.adapters.SeekBarBindingAdapter$OnProgressChanged, androidx.databinding.InverseBindingListener):void");
    }
}
