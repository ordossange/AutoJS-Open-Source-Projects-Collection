package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
final class AppCompatReceiveContentHelper {
    private static final String LOG_TAG = "ReceiveContent";

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private AppCompatReceiveContentHelper() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatReceiveContentHelper.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean maybeHandleMenuActionViaPerformReceiveContent(android.widget.TextView r5, int r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            r2 = 0
            if (r0 >= r1) goto L4f
            java.lang.String[] r0 = androidx.core.view.ViewCompat.getOnReceiveContentMimeTypes(r5)
            if (r0 == 0) goto L4f
            r0 = 16908322(0x1020022, float:2.3877324E-38)
            if (r6 == r0) goto L1d
            r1 = 16908337(0x1020031, float:2.3877366E-38)
            if (r6 == r1) goto L1d
            goto L4f
        L1d:
            android.content.Context r1 = r5.getContext()
            java.lang.String r3 = "clipboard"
            java.lang.Object r1 = r1.getSystemService(r3)
            android.content.ClipboardManager r1 = (android.content.ClipboardManager) r1
            if (r1 != 0) goto L2d
            r1 = 0
            goto L31
        L2d:
            android.content.ClipData r1 = r1.getPrimaryClip()
        L31:
            r3 = 1
            if (r1 == 0) goto L4e
            int r4 = r1.getItemCount()
            if (r4 <= 0) goto L4e
            androidx.core.view.ContentInfoCompat$Builder r4 = new androidx.core.view.ContentInfoCompat$Builder
            r4.<init>(r1, r3)
            if (r6 != r0) goto L42
            goto L43
        L42:
            r2 = r3
        L43:
            androidx.core.view.ContentInfoCompat$Builder r6 = r4.setFlags(r2)
            androidx.core.view.ContentInfoCompat r6 = r6.build()
            androidx.core.view.ViewCompat.performReceiveContent(r5, r6)
        L4e:
            return r3
        L4f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatReceiveContentHelper.maybeHandleMenuActionViaPerformReceiveContent(android.widget.TextView, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean maybeHandleDragEventViaPerformReceiveContent(android.view.View r4, android.view.DragEvent r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            r2 = 0
            if (r0 >= r1) goto L56
            java.lang.Object r0 = r5.getLocalState()
            if (r0 != 0) goto L56
            java.lang.String[] r0 = androidx.core.view.ViewCompat.getOnReceiveContentMimeTypes(r4)
            if (r0 != 0) goto L19
            goto L56
        L19:
            android.app.Activity r0 = tryGetActivity(r4)
            if (r0 != 0) goto L34
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Can't handle drop: no activity: view="
            r5.<init>(r0)
            java.lang.StringBuilder r4 = r5.append(r4)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "ReceiveContent"
            android.util.Log.i(r5, r4)
            return r2
        L34:
            int r1 = r5.getAction()
            r3 = 1
            if (r1 != r3) goto L3f
            boolean r4 = r4 instanceof android.widget.TextView
            r4 = r4 ^ r3
            return r4
        L3f:
            int r1 = r5.getAction()
            r3 = 3
            if (r1 != r3) goto L56
            boolean r1 = r4 instanceof android.widget.TextView
            if (r1 == 0) goto L51
            android.widget.TextView r4 = (android.widget.TextView) r4
            boolean r4 = androidx.appcompat.widget.AppCompatReceiveContentHelper.OnDropApi24Impl.onDropForTextView(r5, r4, r0)
            goto L55
        L51:
            boolean r4 = androidx.appcompat.widget.AppCompatReceiveContentHelper.OnDropApi24Impl.onDropForView(r5, r4, r0)
        L55:
            return r4
        L56:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatReceiveContentHelper.maybeHandleDragEventViaPerformReceiveContent(android.view.View, android.view.DragEvent):boolean");
    }

    private static final class OnDropApi24Impl {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private OnDropApi24Impl() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatReceiveContentHelper.OnDropApi24Impl.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static boolean onDropForTextView(android.view.DragEvent r1, android.widget.TextView r2, android.app.Activity r3) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r3.requestDragAndDropPermissions(r1)
                float r3 = r1.getX()
                float r0 = r1.getY()
                int r3 = r2.getOffsetForPosition(r3, r0)
                r2.beginBatchEdit()
                java.lang.CharSequence r0 = r2.getText()     // Catch: java.lang.Throwable -> L36
                android.text.Spannable r0 = (android.text.Spannable) r0     // Catch: java.lang.Throwable -> L36
                android.text.Selection.setSelection(r0, r3)     // Catch: java.lang.Throwable -> L36
                androidx.core.view.ContentInfoCompat$Builder r3 = new androidx.core.view.ContentInfoCompat$Builder     // Catch: java.lang.Throwable -> L36
                android.content.ClipData r1 = r1.getClipData()     // Catch: java.lang.Throwable -> L36
                r0 = 3
                r3.<init>(r1, r0)     // Catch: java.lang.Throwable -> L36
                androidx.core.view.ContentInfoCompat r1 = r3.build()     // Catch: java.lang.Throwable -> L36
                androidx.core.view.ViewCompat.performReceiveContent(r2, r1)     // Catch: java.lang.Throwable -> L36
                r2.endBatchEdit()
                r1 = 1
                return r1
            L36:
                r1 = move-exception
                r2.endBatchEdit()
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatReceiveContentHelper.OnDropApi24Impl.onDropForTextView(android.view.DragEvent, android.widget.TextView, android.app.Activity):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static boolean onDropForView(android.view.DragEvent r1, android.view.View r2, android.app.Activity r3) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r3.requestDragAndDropPermissions(r1)
                androidx.core.view.ContentInfoCompat$Builder r3 = new androidx.core.view.ContentInfoCompat$Builder
                android.content.ClipData r1 = r1.getClipData()
                r0 = 3
                r3.<init>(r1, r0)
                androidx.core.view.ContentInfoCompat r1 = r3.build()
                androidx.core.view.ViewCompat.performReceiveContent(r2, r1)
                r1 = 1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatReceiveContentHelper.OnDropApi24Impl.onDropForView(android.view.DragEvent, android.view.View, android.app.Activity):boolean");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static android.app.Activity tryGetActivity(android.view.View r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r1 = r1.getContext()
        L9:
            boolean r0 = r1 instanceof android.content.ContextWrapper
            if (r0 == 0) goto L1b
            boolean r0 = r1 instanceof android.app.Activity
            if (r0 == 0) goto L14
            android.app.Activity r1 = (android.app.Activity) r1
            return r1
        L14:
            android.content.ContextWrapper r1 = (android.content.ContextWrapper) r1
            android.content.Context r1 = r1.getBaseContext()
            goto L9
        L1b:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatReceiveContentHelper.tryGetActivity(android.view.View):android.app.Activity");
    }
}
