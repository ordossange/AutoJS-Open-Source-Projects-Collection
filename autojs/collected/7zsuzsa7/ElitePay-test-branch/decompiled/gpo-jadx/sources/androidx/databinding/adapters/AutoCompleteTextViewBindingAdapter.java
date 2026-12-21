package androidx.databinding.adapters;

/* JADX INFO: loaded from: classes.dex */
public class AutoCompleteTextViewBindingAdapter {

    public interface FixText {
        CharSequence fixText(CharSequence charSequence);
    }

    public interface IsValid {
        boolean isValid(CharSequence charSequence);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AutoCompleteTextViewBindingAdapter() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.AutoCompleteTextViewBindingAdapter.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setValidator(android.widget.AutoCompleteTextView r1, androidx.databinding.adapters.AutoCompleteTextViewBindingAdapter.FixText r2, androidx.databinding.adapters.AutoCompleteTextViewBindingAdapter.IsValid r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 != 0) goto Le
            if (r3 != 0) goto Le
            r2 = 0
            r1.setValidator(r2)
            goto L16
        Le:
            androidx.databinding.adapters.AutoCompleteTextViewBindingAdapter$1 r0 = new androidx.databinding.adapters.AutoCompleteTextViewBindingAdapter$1
            r0.<init>(r3, r2)
            r1.setValidator(r0)
        L16:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.AutoCompleteTextViewBindingAdapter.setValidator(android.widget.AutoCompleteTextView, androidx.databinding.adapters.AutoCompleteTextViewBindingAdapter$FixText, androidx.databinding.adapters.AutoCompleteTextViewBindingAdapter$IsValid):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setOnItemSelectedListener(android.widget.AutoCompleteTextView r2, androidx.databinding.adapters.AdapterViewBindingAdapter.OnItemSelected r3, androidx.databinding.adapters.AdapterViewBindingAdapter.OnNothingSelected r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r3 != 0) goto Le
            if (r4 != 0) goto Le
            r2.setOnItemSelectedListener(r0)
            goto L16
        Le:
            androidx.databinding.adapters.AdapterViewBindingAdapter$OnItemSelectedComponentListener r1 = new androidx.databinding.adapters.AdapterViewBindingAdapter$OnItemSelectedComponentListener
            r1.<init>(r3, r4, r0)
            r2.setOnItemSelectedListener(r1)
        L16:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.AutoCompleteTextViewBindingAdapter.setOnItemSelectedListener(android.widget.AutoCompleteTextView, androidx.databinding.adapters.AdapterViewBindingAdapter$OnItemSelected, androidx.databinding.adapters.AdapterViewBindingAdapter$OnNothingSelected):void");
    }
}
