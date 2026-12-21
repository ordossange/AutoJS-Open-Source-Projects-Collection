package androidx.databinding.adapters;

/* JADX INFO: loaded from: classes.dex */
public class AbsSpinnerBindingAdapter {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AbsSpinnerBindingAdapter() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.AbsSpinnerBindingAdapter.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T extends java.lang.CharSequence> void setEntries(android.widget.AbsSpinner r4, T[] r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r5 == 0) goto L3e
            android.widget.SpinnerAdapter r0 = r4.getAdapter()
            if (r0 == 0) goto L28
            int r1 = r0.getCount()
            int r2 = r5.length
            if (r1 != r2) goto L28
            r1 = 0
        L15:
            int r2 = r5.length
            if (r1 >= r2) goto L42
            r2 = r5[r1]
            java.lang.Object r3 = r0.getItem(r1)
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L25
            goto L28
        L25:
            int r1 = r1 + 1
            goto L15
        L28:
            android.widget.ArrayAdapter r0 = new android.widget.ArrayAdapter
            android.content.Context r1 = r4.getContext()
            r2 = 17367048(0x1090008, float:2.5162948E-38)
            r0.<init>(r1, r2, r5)
            r5 = 17367049(0x1090009, float:2.516295E-38)
            r0.setDropDownViewResource(r5)
            r4.setAdapter(r0)
            goto L42
        L3e:
            r5 = 0
            r4.setAdapter(r5)
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.AbsSpinnerBindingAdapter.setEntries(android.widget.AbsSpinner, java.lang.CharSequence[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T> void setEntries(android.widget.AbsSpinner r7, java.util.List<T> r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r8 == 0) goto L2b
            android.widget.SpinnerAdapter r0 = r7.getAdapter()
            boolean r1 = r0 instanceof androidx.databinding.adapters.ObservableListAdapter
            if (r1 == 0) goto L15
            androidx.databinding.adapters.ObservableListAdapter r0 = (androidx.databinding.adapters.ObservableListAdapter) r0
            r0.setList(r8)
            goto L2f
        L15:
            androidx.databinding.adapters.ObservableListAdapter r0 = new androidx.databinding.adapters.ObservableListAdapter
            android.content.Context r2 = r7.getContext()
            r5 = 17367049(0x1090009, float:2.516295E-38)
            r6 = 0
            r4 = 17367048(0x1090008, float:2.5162948E-38)
            r1 = r0
            r3 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            r7.setAdapter(r0)
            goto L2f
        L2b:
            r8 = 0
            r7.setAdapter(r8)
        L2f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.AbsSpinnerBindingAdapter.setEntries(android.widget.AbsSpinner, java.util.List):void");
    }
}
