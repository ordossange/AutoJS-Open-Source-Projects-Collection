package androidx.appcompat.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class TooltipCompatHandler implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    private static final long HOVER_HIDE_TIMEOUT_MS = 15000;
    private static final long HOVER_HIDE_TIMEOUT_SHORT_MS = 3000;
    private static final long LONG_CLICK_HIDE_TIMEOUT_MS = 2500;
    private static final String TAG = "TooltipCompatHandler";
    private static TooltipCompatHandler sActiveHandler;
    private static TooltipCompatHandler sPendingHandler;
    private final View mAnchor;
    private int mAnchorX;
    private int mAnchorY;
    private boolean mForceNextChangeSignificant;
    private boolean mFromTouch;
    private final Runnable mHideRunnable;
    private final int mHoverSlop;
    private TooltipPopup mPopup;
    private final Runnable mShowRunnable;
    private final CharSequence mTooltipText;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.TooltipCompatHandler.onViewAttachedToWindow(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$new$0$androidx-appcompat-widget-TooltipCompatHandler, reason: not valid java name */
    /* synthetic */ void m7lambda$new$0$androidxappcompatwidgetTooltipCompatHandler() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.show(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.TooltipCompatHandler.m7lambda$new$0$androidxappcompatwidgetTooltipCompatHandler():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setTooltipText(android.view.View r2, java.lang.CharSequence r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.appcompat.widget.TooltipCompatHandler r0 = androidx.appcompat.widget.TooltipCompatHandler.sPendingHandler
            r1 = 0
            if (r0 == 0) goto L11
            android.view.View r0 = r0.mAnchor
            if (r0 != r2) goto L11
            setPendingHandler(r1)
        L11:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto L2d
            androidx.appcompat.widget.TooltipCompatHandler r3 = androidx.appcompat.widget.TooltipCompatHandler.sActiveHandler
            if (r3 == 0) goto L22
            android.view.View r0 = r3.mAnchor
            if (r0 != r2) goto L22
            r3.hide()
        L22:
            r2.setOnLongClickListener(r1)
            r3 = 0
            r2.setLongClickable(r3)
            r2.setOnHoverListener(r1)
            goto L32
        L2d:
            androidx.appcompat.widget.TooltipCompatHandler r0 = new androidx.appcompat.widget.TooltipCompatHandler
            r0.<init>(r2, r3)
        L32:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.TooltipCompatHandler.setTooltipText(android.view.View, java.lang.CharSequence):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private TooltipCompatHandler(android.view.View r2, java.lang.CharSequence r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            androidx.appcompat.widget.TooltipCompatHandler$$ExternalSyntheticLambda0 r0 = new androidx.appcompat.widget.TooltipCompatHandler$$ExternalSyntheticLambda0
            r0.<init>(r1)
            r1.mShowRunnable = r0
            androidx.appcompat.widget.TooltipCompatHandler$$ExternalSyntheticLambda1 r0 = new androidx.appcompat.widget.TooltipCompatHandler$$ExternalSyntheticLambda1
            r0.<init>(r1)
            r1.mHideRunnable = r0
            r1.mAnchor = r2
            r1.mTooltipText = r3
            android.content.Context r3 = r2.getContext()
            android.view.ViewConfiguration r3 = android.view.ViewConfiguration.get(r3)
            int r3 = androidx.core.view.ViewConfigurationCompat.getScaledHoverSlop(r3)
            r1.mHoverSlop = r3
            r1.forceNextChangeSignificant()
            r2.setOnLongClickListener(r1)
            r2.setOnHoverListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.TooltipCompatHandler.<init>(android.view.View, java.lang.CharSequence):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.getWidth()
            int r0 = r0 / 2
            r1.mAnchorX = r0
            int r2 = r2.getHeight()
            int r2 = r2 / 2
            r1.mAnchorY = r2
            r2 = 1
            r1.show(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.TooltipCompatHandler.onLongClick(android.view.View):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View.OnHoverListener
    public boolean onHover(android.view.View r3, android.view.MotionEvent r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.appcompat.widget.TooltipPopup r3 = r2.mPopup
            r0 = 0
            if (r3 == 0) goto Lf
            boolean r3 = r2.mFromTouch
            if (r3 == 0) goto Lf
            return r0
        Lf:
            android.view.View r3 = r2.mAnchor
            android.content.Context r3 = r3.getContext()
            java.lang.String r1 = "accessibility"
            java.lang.Object r3 = r3.getSystemService(r1)
            android.view.accessibility.AccessibilityManager r3 = (android.view.accessibility.AccessibilityManager) r3
            boolean r1 = r3.isEnabled()
            if (r1 == 0) goto L2a
            boolean r3 = r3.isTouchExplorationEnabled()
            if (r3 == 0) goto L2a
            return r0
        L2a:
            int r3 = r4.getAction()
            r1 = 7
            if (r3 == r1) goto L3d
            r4 = 10
            if (r3 == r4) goto L36
            goto L52
        L36:
            r2.forceNextChangeSignificant()
            r2.hide()
            goto L52
        L3d:
            android.view.View r3 = r2.mAnchor
            boolean r3 = r3.isEnabled()
            if (r3 == 0) goto L52
            androidx.appcompat.widget.TooltipPopup r3 = r2.mPopup
            if (r3 != 0) goto L52
            boolean r3 = r2.updateAnchorPos(r4)
            if (r3 == 0) goto L52
            setPendingHandler(r2)
        L52:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.TooltipCompatHandler.onHover(android.view.View, android.view.MotionEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.hide()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.TooltipCompatHandler.onViewDetachedFromWindow(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void show(boolean r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r7.mAnchor
            boolean r0 = androidx.core.view.ViewCompat.isAttachedToWindow(r0)
            if (r0 != 0) goto Le
            return
        Le:
            r0 = 0
            setPendingHandler(r0)
            androidx.appcompat.widget.TooltipCompatHandler r0 = androidx.appcompat.widget.TooltipCompatHandler.sActiveHandler
            if (r0 == 0) goto L19
            r0.hide()
        L19:
            androidx.appcompat.widget.TooltipCompatHandler.sActiveHandler = r7
            r7.mFromTouch = r8
            androidx.appcompat.widget.TooltipPopup r1 = new androidx.appcompat.widget.TooltipPopup
            android.view.View r8 = r7.mAnchor
            android.content.Context r8 = r8.getContext()
            r1.<init>(r8)
            r7.mPopup = r1
            android.view.View r2 = r7.mAnchor
            int r3 = r7.mAnchorX
            int r4 = r7.mAnchorY
            boolean r5 = r7.mFromTouch
            java.lang.CharSequence r6 = r7.mTooltipText
            r1.show(r2, r3, r4, r5, r6)
            android.view.View r8 = r7.mAnchor
            r8.addOnAttachStateChangeListener(r7)
            boolean r8 = r7.mFromTouch
            if (r8 == 0) goto L43
            r0 = 2500(0x9c4, double:1.235E-320)
            goto L5e
        L43:
            android.view.View r8 = r7.mAnchor
            int r8 = androidx.core.view.ViewCompat.getWindowSystemUiVisibility(r8)
            r0 = 1
            r8 = r8 & r0
            if (r8 != r0) goto L55
            int r8 = android.view.ViewConfiguration.getLongPressTimeout()
            long r0 = (long) r8
            r2 = 3000(0xbb8, double:1.482E-320)
            goto L5c
        L55:
            int r8 = android.view.ViewConfiguration.getLongPressTimeout()
            long r0 = (long) r8
            r2 = 15000(0x3a98, double:7.411E-320)
        L5c:
            long r0 = r2 - r0
        L5e:
            android.view.View r8 = r7.mAnchor
            java.lang.Runnable r2 = r7.mHideRunnable
            r8.removeCallbacks(r2)
            android.view.View r8 = r7.mAnchor
            java.lang.Runnable r2 = r7.mHideRunnable
            r8.postDelayed(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.TooltipCompatHandler.show(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void hide() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.appcompat.widget.TooltipCompatHandler r0 = androidx.appcompat.widget.TooltipCompatHandler.sActiveHandler
            r1 = 0
            if (r0 != r3) goto L25
            androidx.appcompat.widget.TooltipCompatHandler.sActiveHandler = r1
            androidx.appcompat.widget.TooltipPopup r0 = r3.mPopup
            if (r0 == 0) goto L1e
            r0.hide()
            r3.mPopup = r1
            r3.forceNextChangeSignificant()
            android.view.View r0 = r3.mAnchor
            r0.removeOnAttachStateChangeListener(r3)
            goto L25
        L1e:
            java.lang.String r0 = "TooltipCompatHandler"
            java.lang.String r2 = "sActiveHandler.mPopup == null"
            android.util.Log.e(r0, r2)
        L25:
            androidx.appcompat.widget.TooltipCompatHandler r0 = androidx.appcompat.widget.TooltipCompatHandler.sPendingHandler
            if (r0 != r3) goto L2c
            setPendingHandler(r1)
        L2c:
            android.view.View r0 = r3.mAnchor
            java.lang.Runnable r1 = r3.mHideRunnable
            r0.removeCallbacks(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.TooltipCompatHandler.hide():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void setPendingHandler(androidx.appcompat.widget.TooltipCompatHandler r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.appcompat.widget.TooltipCompatHandler r0 = androidx.appcompat.widget.TooltipCompatHandler.sPendingHandler
            if (r0 == 0) goto Lc
            r0.cancelPendingShow()
        Lc:
            androidx.appcompat.widget.TooltipCompatHandler.sPendingHandler = r1
            if (r1 == 0) goto L13
            r1.scheduleShow()
        L13:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.TooltipCompatHandler.setPendingHandler(androidx.appcompat.widget.TooltipCompatHandler):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void scheduleShow() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r4.mAnchor
            java.lang.Runnable r1 = r4.mShowRunnable
            int r2 = android.view.ViewConfiguration.getLongPressTimeout()
            long r2 = (long) r2
            r0.postDelayed(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.TooltipCompatHandler.scheduleShow():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void cancelPendingShow() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r2.mAnchor
            java.lang.Runnable r1 = r2.mShowRunnable
            r0.removeCallbacks(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.TooltipCompatHandler.cancelPendingShow():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean updateAnchorPos(android.view.MotionEvent r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r5.getX()
            int r0 = (int) r0
            float r5 = r5.getY()
            int r5 = (int) r5
            boolean r1 = r4.mForceNextChangeSignificant
            r2 = 0
            if (r1 != 0) goto L2e
            int r1 = r4.mAnchorX
            int r1 = r0 - r1
            int r1 = java.lang.Math.abs(r1)
            int r3 = r4.mHoverSlop
            if (r1 > r3) goto L2e
            int r1 = r4.mAnchorY
            int r1 = r5 - r1
            int r1 = java.lang.Math.abs(r1)
            int r3 = r4.mHoverSlop
            if (r1 <= r3) goto L2d
            goto L2e
        L2d:
            return r2
        L2e:
            r4.mAnchorX = r0
            r4.mAnchorY = r5
            r4.mForceNextChangeSignificant = r2
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.TooltipCompatHandler.updateAnchorPos(android.view.MotionEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void forceNextChangeSignificant() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1.mForceNextChangeSignificant = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.TooltipCompatHandler.forceNextChangeSignificant():void");
    }
}
