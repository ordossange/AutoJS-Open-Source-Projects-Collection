package com.google.android.material.dialog;

import android.app.Dialog;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class InsetDialogOnTouchListener implements View.OnTouchListener {
    private final Dialog dialog;
    private final int leftInset;
    private final int prePieSlop;
    private final int topInset;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public InsetDialogOnTouchListener(android.app.Dialog r2, android.graphics.Rect r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.dialog = r2
            int r0 = r3.left
            r1.leftInset = r0
            int r3 = r3.top
            r1.topInset = r3
            android.content.Context r2 = r2.getContext()
            android.view.ViewConfiguration r2 = android.view.ViewConfiguration.get(r2)
            int r2 = r2.getScaledWindowTouchSlop()
            r1.prePieSlop = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.dialog.InsetDialogOnTouchListener.<init>(android.app.Dialog, android.graphics.Rect):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r0 = r6.findViewById(r0)
            int r1 = r5.leftInset
            int r2 = r0.getLeft()
            int r1 = r1 + r2
            int r2 = r0.getWidth()
            int r2 = r2 + r1
            int r3 = r5.topInset
            int r4 = r0.getTop()
            int r3 = r3 + r4
            int r0 = r0.getHeight()
            int r0 = r0 + r3
            android.graphics.RectF r4 = new android.graphics.RectF
            float r1 = (float) r1
            float r3 = (float) r3
            float r2 = (float) r2
            float r0 = (float) r0
            r4.<init>(r1, r3, r2, r0)
            float r0 = r7.getX()
            float r1 = r7.getY()
            boolean r0 = r4.contains(r0, r1)
            r1 = 0
            if (r0 == 0) goto L3d
            return r1
        L3d:
            android.view.MotionEvent r0 = android.view.MotionEvent.obtain(r7)
            int r7 = r7.getAction()
            r2 = 1
            if (r7 != r2) goto L4c
            r7 = 4
            r0.setAction(r7)
        L4c:
            int r7 = android.os.Build.VERSION.SDK_INT
            r3 = 28
            if (r7 >= r3) goto L60
            r0.setAction(r1)
            int r7 = r5.prePieSlop
            int r1 = -r7
            int r1 = r1 - r2
            float r1 = (float) r1
            int r7 = -r7
            int r7 = r7 - r2
            float r7 = (float) r7
            r0.setLocation(r1, r7)
        L60:
            r6.performClick()
            android.app.Dialog r6 = r5.dialog
            boolean r6 = r6.onTouchEvent(r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.dialog.InsetDialogOnTouchListener.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
