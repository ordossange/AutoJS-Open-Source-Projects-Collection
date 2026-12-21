package vUK9P3.x7n5I1.bWqvP0.ieuHR3;

import android.app.Dialog;
import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class kOZnw1 extends Dialog {
    public static final int ALERT = 2;
    public static final int ALERT_COLOR = 6;
    public static final int INFO = 1;
    public static final int INPUT = 4;
    public static final int INPUT_ALERT = 5;
    public static final int LOGOUT = 7;
    public static final int PROGRESS = 0;
    public static final int TOAST = 3;
    private boolean cancelable;
    private Context context;
    private View mDialogContentView;
    private String mNegButton;
    private String mPosButton;
    private String mTitle;
    private String msg;
    private View.OnClickListener onClickListener;
    private int style;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public kOZnw1(android.content.Context r3, int r4, java.lang.String r5, android.view.View.OnClickListener r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>(r3)
            r0 = 1
            r2.cancelable = r0
            r2.context = r3
            android.view.Window r3 = r2.getWindow()
            r1 = 17170445(0x106000d, float:2.461195E-38)
            r3.setBackgroundDrawableResource(r1)
            r2.requestWindowFeature(r0)
            r3 = 0
            r2.setCanceledOnTouchOutside(r3)
            r2.style = r4
            r2.msg = r5
            r2.onClickListener = r6
            r2.setCancelable(r3)
            r3 = 7
            if (r4 == r3) goto L2b
            goto L2e
        L2b:
            r2.oVWyS7()
        L2e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.ieuHR3.kOZnw1.<init>(android.content.Context, int, java.lang.String, android.view.View$OnClickListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public kOZnw1(android.content.Context r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, android.view.View.OnClickListener r8) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>(r3)
            r0 = 1
            r2.cancelable = r0
            r2.context = r3
            android.view.Window r3 = r2.getWindow()
            r1 = 17170445(0x106000d, float:2.461195E-38)
            r3.setBackgroundDrawableResource(r1)
            r2.requestWindowFeature(r0)
            r3 = 0
            r2.setCanceledOnTouchOutside(r3)
            r2.mTitle = r4
            r2.msg = r5
            r2.mPosButton = r6
            r2.mNegButton = r7
            r2.onClickListener = r8
            r2.setCancelable(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.ieuHR3.kOZnw1.<init>(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, android.view.View$OnClickListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void oVWyS7() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r3.context
            int r1 = vUK9P3.x7n5I1.bWqvP0.R.layout.dialog_logout
            r2 = 0
            android.view.View r0 = android.view.View.inflate(r0, r1, r2)
            r3.mDialogContentView = r0
            android.widget.LinearLayout$LayoutParams r1 = new android.widget.LinearLayout$LayoutParams
            r2 = -2
            r1.<init>(r2, r2)
            r3.setContentView(r0, r1)
            int r0 = vUK9P3.x7n5I1.bWqvP0.R.id.confim
            android.view.View r0 = r3.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            android.view.View$OnClickListener r1 = r3.onClickListener
            r0.setOnClickListener(r1)
            int r0 = vUK9P3.x7n5I1.bWqvP0.R.id.cancel
            android.view.View r0 = r3.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            android.view.View$OnClickListener r1 = r3.onClickListener
            r0.setOnClickListener(r1)
            android.view.View r0 = r3.mDialogContentView
            int r1 = vUK9P3.x7n5I1.bWqvP0.R.id.dialog_content
            android.view.View r0 = r0.findViewById(r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.lang.String r1 = r3.msg
            r0.setText(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.ieuHR3.kOZnw1.oVWyS7():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String getMsg() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r1.msg
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.ieuHR3.kOZnw1.getMsg():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getStyle() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.style
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.ieuHR3.kOZnw1.getStyle():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isCancelable() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.cancelable
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.ieuHR3.kOZnw1.isCancelable():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int r2, android.view.KeyEvent r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 4
            if (r2 != r0) goto Le
            boolean r0 = r1.cancelable
            if (r0 != 0) goto Le
            r2 = 1
            return r2
        Le:
            boolean r2 = super.onKeyDown(r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.ieuHR3.kOZnw1.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.app.Dialog
    public boolean onTouchEvent(android.view.MotionEvent r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r2 = super.onTouchEvent(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.ieuHR3.kOZnw1.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.app.Dialog
    public void setCancelable(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.cancelable = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.ieuHR3.kOZnw1.setCancelable(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.x7n5I1.bWqvP0.ieuHR3.kOZnw1 setDialogTitle(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.ieuHR3.kOZnw1.setDialogTitle(java.lang.String):vUK9P3.x7n5I1.bWqvP0.ieuHR3.kOZnw1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.x7n5I1.bWqvP0.ieuHR3.kOZnw1 setMsg(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.msg = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.ieuHR3.kOZnw1.setMsg(java.lang.String):vUK9P3.x7n5I1.bWqvP0.ieuHR3.kOZnw1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.app.Dialog
    public void setOnKeyListener(android.content.DialogInterface.OnKeyListener r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.setOnKeyListener(r2)
            r2 = 1
            r1.setCancelable(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.ieuHR3.kOZnw1.setOnKeyListener(android.content.DialogInterface$OnKeyListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setStyle(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.style = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.ieuHR3.kOZnw1.setStyle(int):void");
    }
}
