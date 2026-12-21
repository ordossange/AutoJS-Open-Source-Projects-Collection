package androidx.databinding.adapters;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class TableLayoutBindingAdapter {
    private static final int MAX_COLUMNS = 20;
    private static Pattern sColumnPattern;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public TableLayoutBindingAdapter() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TableLayoutBindingAdapter.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "\\s*,\\s*"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            androidx.databinding.adapters.TableLayoutBindingAdapter.sColumnPattern = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TableLayoutBindingAdapter.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setCollapseColumns(android.widget.TableLayout r4, java.lang.CharSequence r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.util.SparseBooleanArray r5 = parseColumns(r5)
            r0 = 0
            r1 = r0
        Lb:
            r2 = 20
            if (r1 >= r2) goto L1f
            boolean r2 = r5.get(r1, r0)
            boolean r3 = r4.isColumnCollapsed(r1)
            if (r2 == r3) goto L1c
            r4.setColumnCollapsed(r1, r2)
        L1c:
            int r1 = r1 + 1
            goto Lb
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TableLayoutBindingAdapter.setCollapseColumns(android.widget.TableLayout, java.lang.CharSequence):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setShrinkColumns(android.widget.TableLayout r4, java.lang.CharSequence r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r5 == 0) goto L1b
            int r1 = r5.length()
            if (r1 <= 0) goto L1b
            char r1 = r5.charAt(r0)
            r2 = 42
            if (r1 != r2) goto L1b
            r5 = 1
            r4.setShrinkAllColumns(r5)
            goto L38
        L1b:
            r4.setShrinkAllColumns(r0)
            android.util.SparseBooleanArray r5 = parseColumns(r5)
            int r1 = r5.size()
        L26:
            if (r0 >= r1) goto L38
            int r2 = r5.keyAt(r0)
            boolean r3 = r5.valueAt(r0)
            if (r3 == 0) goto L35
            r4.setColumnShrinkable(r2, r3)
        L35:
            int r0 = r0 + 1
            goto L26
        L38:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TableLayoutBindingAdapter.setShrinkColumns(android.widget.TableLayout, java.lang.CharSequence):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setStretchColumns(android.widget.TableLayout r4, java.lang.CharSequence r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r5 == 0) goto L1b
            int r1 = r5.length()
            if (r1 <= 0) goto L1b
            char r1 = r5.charAt(r0)
            r2 = 42
            if (r1 != r2) goto L1b
            r5 = 1
            r4.setStretchAllColumns(r5)
            goto L38
        L1b:
            r4.setStretchAllColumns(r0)
            android.util.SparseBooleanArray r5 = parseColumns(r5)
            int r1 = r5.size()
        L26:
            if (r0 >= r1) goto L38
            int r2 = r5.keyAt(r0)
            boolean r3 = r5.valueAt(r0)
            if (r3 == 0) goto L35
            r4.setColumnStretchable(r2, r3)
        L35:
            int r0 = r0 + 1
            goto L26
        L38:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TableLayoutBindingAdapter.setStretchColumns(android.widget.TableLayout, java.lang.CharSequence):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static android.util.SparseBooleanArray parseColumns(java.lang.CharSequence r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.util.SparseBooleanArray r0 = new android.util.SparseBooleanArray
            r0.<init>()
            if (r5 != 0) goto Ld
            return r0
        Ld:
            java.util.regex.Pattern r1 = androidx.databinding.adapters.TableLayoutBindingAdapter.sColumnPattern
            java.lang.String[] r5 = r1.split(r5)
            int r1 = r5.length
            r2 = 0
        L15:
            if (r2 >= r1) goto L26
            r3 = r5[r2]
            int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.NumberFormatException -> L23
            if (r3 < 0) goto L23
            r4 = 1
            r0.put(r3, r4)     // Catch: java.lang.NumberFormatException -> L23
        L23:
            int r2 = r2 + 1
            goto L15
        L26:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TableLayoutBindingAdapter.parseColumns(java.lang.CharSequence):android.util.SparseBooleanArray");
    }
}
