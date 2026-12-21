package androidx.databinding.adapters;

/* JADX INFO: loaded from: classes.dex */
public class NumberPickerBindingAdapter {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public NumberPickerBindingAdapter() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.NumberPickerBindingAdapter.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setValue(android.widget.NumberPicker r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.getValue()
            if (r0 == r2) goto Le
            r1.setValue(r2)
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.NumberPickerBindingAdapter.setValue(android.widget.NumberPicker, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setListeners(android.widget.NumberPicker r1, android.widget.NumberPicker.OnValueChangeListener r2, androidx.databinding.InverseBindingListener r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 != 0) goto Lb
            r1.setOnValueChangedListener(r2)
            goto L13
        Lb:
            androidx.databinding.adapters.NumberPickerBindingAdapter$1 r0 = new androidx.databinding.adapters.NumberPickerBindingAdapter$1
            r0.<init>(r2, r3)
            r1.setOnValueChangedListener(r0)
        L13:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.NumberPickerBindingAdapter.setListeners(android.widget.NumberPicker, android.widget.NumberPicker$OnValueChangeListener, androidx.databinding.InverseBindingListener):void");
    }
}
