package androidx.databinding.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.BaseAdapter;
import androidx.databinding.ObservableList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class ObservableListAdapter<T> extends BaseAdapter {
    private final Context mContext;
    private final int mDropDownResourceId;
    private final LayoutInflater mLayoutInflater;
    private List<T> mList;
    private ObservableList.OnListChangedCallback mListChangedCallback;
    private final int mResourceId;
    private final int mTextViewResourceId;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.widget.Adapter
    public long getItemId(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = (long) r3
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.ObservableListAdapter.getItemId(int):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ObservableListAdapter(android.content.Context r2, java.util.List<T> r3, int r4, int r5, int r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.mContext = r2
            r1.mResourceId = r4
            r1.mDropDownResourceId = r5
            r1.mTextViewResourceId = r6
            if (r4 != 0) goto L14
            r2 = 0
            goto L1c
        L14:
            java.lang.String r4 = "layout_inflater"
            java.lang.Object r2 = r2.getSystemService(r4)
            android.view.LayoutInflater r2 = (android.view.LayoutInflater) r2
        L1c:
            r1.mLayoutInflater = r2
            r1.setList(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.ObservableListAdapter.<init>(android.content.Context, java.util.List, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setList(java.util.List<T> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<T> r0 = r2.mList
            if (r0 != r3) goto La
            return
        La:
            boolean r1 = r0 instanceof androidx.databinding.ObservableList
            if (r1 == 0) goto L15
            androidx.databinding.ObservableList r0 = (androidx.databinding.ObservableList) r0
            androidx.databinding.ObservableList$OnListChangedCallback r1 = r2.mListChangedCallback
            r0.removeOnListChangedCallback(r1)
        L15:
            r2.mList = r3
            boolean r3 = r3 instanceof androidx.databinding.ObservableList
            if (r3 == 0) goto L2f
            androidx.databinding.ObservableList$OnListChangedCallback r3 = r2.mListChangedCallback
            if (r3 != 0) goto L26
            androidx.databinding.adapters.ObservableListAdapter$1 r3 = new androidx.databinding.adapters.ObservableListAdapter$1
            r3.<init>(r2)
            r2.mListChangedCallback = r3
        L26:
            java.util.List<T> r3 = r2.mList
            androidx.databinding.ObservableList r3 = (androidx.databinding.ObservableList) r3
            androidx.databinding.ObservableList$OnListChangedCallback r0 = r2.mListChangedCallback
            r3.addOnListChangedCallback(r0)
        L2f:
            r2.notifyDataSetChanged()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.ObservableListAdapter.setList(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.widget.Adapter
    public int getCount() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<T> r0 = r1.mList
            int r0 = r0.size()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.ObservableListAdapter.getCount():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.widget.Adapter
    public java.lang.Object getItem(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<T> r0 = r1.mList
            java.lang.Object r2 = r0.get(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.ObservableListAdapter.getItem(int):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.widget.Adapter
    public android.view.View getView(int r2, android.view.View r3, android.view.ViewGroup r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mResourceId
            android.view.View r2 = r1.getViewForResource(r0, r2, r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.ObservableListAdapter.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public android.view.View getDropDownView(int r2, android.view.View r3, android.view.ViewGroup r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mDropDownResourceId
            android.view.View r2 = r1.getViewForResource(r0, r2, r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.ObservableListAdapter.getDropDownView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.view.View getViewForResource(int r2, int r3, android.view.View r4, android.view.ViewGroup r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 != 0) goto L18
            if (r2 != 0) goto L11
            android.widget.TextView r4 = new android.widget.TextView
            android.content.Context r2 = r1.mContext
            r4.<init>(r2)
            goto L18
        L11:
            android.view.LayoutInflater r4 = r1.mLayoutInflater
            r0 = 0
            android.view.View r4 = r4.inflate(r2, r5, r0)
        L18:
            int r2 = r1.mTextViewResourceId
            if (r2 != 0) goto L1e
            r2 = r4
            goto L22
        L1e:
            android.view.View r2 = r4.findViewById(r2)
        L22:
            android.widget.TextView r2 = (android.widget.TextView) r2
            java.util.List<T> r5 = r1.mList
            java.lang.Object r3 = r5.get(r3)
            boolean r5 = r3 instanceof java.lang.CharSequence
            if (r5 == 0) goto L31
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            goto L35
        L31:
            java.lang.String r3 = java.lang.String.valueOf(r3)
        L35:
            r2.setText(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.ObservableListAdapter.getViewForResource(int, int, android.view.View, android.view.ViewGroup):android.view.View");
    }
}
