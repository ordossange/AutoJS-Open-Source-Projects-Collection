package androidx.databinding.adapters;

/* JADX INFO: loaded from: classes.dex */
public class SearchViewBindingAdapter {

    public interface OnQueryTextChange {
        boolean onQueryTextChange(String str);
    }

    public interface OnQueryTextSubmit {
        boolean onQueryTextSubmit(String str);
    }

    public interface OnSuggestionClick {
        boolean onSuggestionClick(int i);
    }

    public interface OnSuggestionSelect {
        boolean onSuggestionSelect(int i);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public SearchViewBindingAdapter() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.SearchViewBindingAdapter.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setOnQueryTextListener(android.widget.SearchView r1, androidx.databinding.adapters.SearchViewBindingAdapter.OnQueryTextSubmit r2, androidx.databinding.adapters.SearchViewBindingAdapter.OnQueryTextChange r3) {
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
            r1.setOnQueryTextListener(r2)
            goto L16
        Le:
            androidx.databinding.adapters.SearchViewBindingAdapter$1 r0 = new androidx.databinding.adapters.SearchViewBindingAdapter$1
            r0.<init>(r2, r3)
            r1.setOnQueryTextListener(r0)
        L16:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.SearchViewBindingAdapter.setOnQueryTextListener(android.widget.SearchView, androidx.databinding.adapters.SearchViewBindingAdapter$OnQueryTextSubmit, androidx.databinding.adapters.SearchViewBindingAdapter$OnQueryTextChange):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setOnSuggestListener(android.widget.SearchView r1, androidx.databinding.adapters.SearchViewBindingAdapter.OnSuggestionSelect r2, androidx.databinding.adapters.SearchViewBindingAdapter.OnSuggestionClick r3) {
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
            r1.setOnSuggestionListener(r2)
            goto L16
        Le:
            androidx.databinding.adapters.SearchViewBindingAdapter$2 r0 = new androidx.databinding.adapters.SearchViewBindingAdapter$2
            r0.<init>(r2, r3)
            r1.setOnSuggestionListener(r0)
        L16:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.SearchViewBindingAdapter.setOnSuggestListener(android.widget.SearchView, androidx.databinding.adapters.SearchViewBindingAdapter$OnSuggestionSelect, androidx.databinding.adapters.SearchViewBindingAdapter$OnSuggestionClick):void");
    }
}
