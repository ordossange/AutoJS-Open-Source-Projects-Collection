package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
class AppCompatHintHelper {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.InputConnection r1, android.view.inputmethod.EditorInfo r2, android.view.View r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r1 == 0) goto L25
            java.lang.CharSequence r0 = r2.hintText
            if (r0 != 0) goto L25
            android.view.ViewParent r3 = r3.getParent()
        Lf:
            boolean r0 = r3 instanceof android.view.View
            if (r0 == 0) goto L25
            boolean r0 = r3 instanceof androidx.appcompat.widget.WithHint
            if (r0 == 0) goto L20
            androidx.appcompat.widget.WithHint r3 = (androidx.appcompat.widget.WithHint) r3
            java.lang.CharSequence r3 = r3.getHint()
            r2.hintText = r3
            goto L25
        L20:
            android.view.ViewParent r3 = r3.getParent()
            goto Lf
        L25:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatHintHelper.onCreateInputConnection(android.view.inputmethod.InputConnection, android.view.inputmethod.EditorInfo, android.view.View):android.view.inputmethod.InputConnection");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private AppCompatHintHelper() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatHintHelper.<init>():void");
    }
}
