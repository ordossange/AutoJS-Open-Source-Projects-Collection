package vUK9P3.cpB543.pWL1t3.ieuHR3;

import android.app.Dialog;
import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class kOZnw1 extends Dialog {
    public static final int ALERT = 2;
    public static final int ALERT_COLOR = 6;
    public static final int APPLICATION = 11;
    public static final int APPLICATIONDUAL = 12;
    public static final int FRONTLINER = 9;
    public static final int INFO = 1;
    public static final int INPUT = 4;
    public static final int INPUT_ALERT = 5;
    public static final int LOCK = 10;
    public static final int LOGOUT = 7;
    public static final int PER = 8;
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
    private View.OnClickListener onNegativeClickListener;
    private int style;
    private String tip;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public kOZnw1(android.content.Context r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>(r4)
            r0 = 1
            r3.cancelable = r0
            android.view.Window r1 = r3.getWindow()
            r2 = 17170445(0x106000d, float:2.461195E-38)
            r1.setBackgroundDrawableResource(r2)
            r3.requestWindowFeature(r0)
            r3.setCanceledOnTouchOutside(r0)
            r3.context = r4
            r3.sTnQU6()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public kOZnw1(android.content.Context r3, int r4, int r5, java.lang.String r6, java.lang.String r7, android.view.View.OnClickListener r8) {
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
            r2.msg = r7
            r2.tip = r6
            r2.onClickListener = r8
            r2.setCancelable(r3)
            switch(r4) {
                case 0: goto L51;
                case 1: goto L4d;
                case 2: goto L49;
                case 3: goto L45;
                case 4: goto L41;
                case 5: goto L3d;
                case 6: goto L39;
                case 7: goto L35;
                case 8: goto L31;
                case 9: goto L2d;
                default: goto L2c;
            }
        L2c:
            goto L54
        L2d:
            r2.bltjS2(r6, r5)
            goto L54
        L31:
            r2.cVnTI5()
            goto L54
        L35:
            r2.oVWyS7()
            goto L54
        L39:
            r2.d5meP4()
            goto L54
        L3d:
            r2.xbew50()
            goto L54
        L41:
            r2.mDfyn1()
            goto L54
        L45:
            r2.eTHno8()
            goto L54
        L49:
            r2.iseUd5()
            goto L54
        L4d:
            r2.tUe1q5()
            goto L54
        L51:
            r2.pYVE35()
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.<init>(android.content.Context, int, int, java.lang.String, java.lang.String, android.view.View$OnClickListener):void");
    }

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
            switch(r4) {
                case 0: goto L4f;
                case 1: goto L4b;
                case 2: goto L47;
                case 3: goto L43;
                case 4: goto L3f;
                case 5: goto L3b;
                case 6: goto L37;
                case 7: goto L33;
                case 8: goto L2f;
                case 9: goto L2a;
                case 10: goto L2b;
                default: goto L2a;
            }
        L2a:
            goto L52
        L2b:
            r2.edomW9()
            goto L52
        L2f:
            r2.cVnTI5()
            goto L52
        L33:
            r2.oVWyS7()
            goto L52
        L37:
            r2.d5meP4()
            goto L52
        L3b:
            r2.xbew50()
            goto L52
        L3f:
            r2.mDfyn1()
            goto L52
        L43:
            r2.eTHno8()
            goto L52
        L47:
            r2.iseUd5()
            goto L52
        L4b:
            r2.tUe1q5()
            goto L52
        L4f:
            r2.pYVE35()
        L52:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.<init>(android.content.Context, int, java.lang.String, android.view.View$OnClickListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public kOZnw1(android.content.Context r3, int r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, android.view.View.OnClickListener r8) {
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
            r2.msg = r6
            r2.mTitle = r5
            r2.mPosButton = r7
            r2.onClickListener = r8
            r2.setCancelable(r3)
            if (r4 == r0) goto L2e
            goto L31
        L2e:
            r2.tUe1q5()
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.<init>(android.content.Context, int, java.lang.String, java.lang.String, java.lang.String, android.view.View$OnClickListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public kOZnw1(android.content.Context r3, int r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, android.view.View.OnClickListener r9) {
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
            r2.tip = r5
            r2.msg = r6
            r2.mPosButton = r7
            r2.mNegButton = r8
            r2.onClickListener = r9
            r2.setCancelable(r3)
            r3 = 8
            if (r4 == r3) goto L3a
            r3 = 11
            if (r4 == r3) goto L36
            goto L3d
        L36:
            r2.sydkD0()
            goto L3d
        L3a:
            r2.cVnTI5()
        L3d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.<init>(android.content.Context, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, android.view.View$OnClickListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public kOZnw1(android.content.Context r3, int r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, android.view.View.OnClickListener r9, android.view.View.OnClickListener r10) {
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
            r2.tip = r5
            r2.msg = r6
            r2.mPosButton = r7
            r2.mNegButton = r8
            r2.onClickListener = r9
            r2.onNegativeClickListener = r10
            r2.setCancelable(r3)
            r3 = 8
            if (r4 == r3) goto L44
            r3 = 11
            if (r4 == r3) goto L40
            r3 = 12
            if (r4 == r3) goto L3c
            goto L47
        L3c:
            r2.niUcy5()
            goto L47
        L40:
            r2.sydkD0()
            goto L47
        L44:
            r2.cVnTI5()
        L47:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.<init>(android.content.Context, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, android.view.View$OnClickListener, android.view.View$OnClickListener):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.<init>(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, android.view.View$OnClickListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void bltjS2(java.lang.String r4, int r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r3.context
            int r1 = vUK9P3.cpB543.pWL1t3.R.layout.dialog_frontliner
            r2 = 0
            android.view.View r0 = android.view.View.inflate(r0, r1, r2)
            r3.mDialogContentView = r0
            android.content.Context r0 = r3.context
            android.app.Activity r0 = (android.app.Activity) r0
            android.view.WindowManager r0 = r0.getWindowManager()
            android.view.Display r0 = r0.getDefaultDisplay()
            r0.getWidth()
            android.view.View r0 = r3.mDialogContentView
            android.widget.LinearLayout$LayoutParams r1 = new android.widget.LinearLayout$LayoutParams
            r2 = -2
            r1.<init>(r2, r2)
            r3.setContentView(r0, r1)
            int r0 = vUK9P3.cpB543.pWL1t3.R.id.confim
            android.view.View r0 = r3.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1 = 1
            if (r5 != r1) goto L44
            java.lang.String r5 = "nzT"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            r0.setText(r5)
            int r5 = vUK9P3.cpB543.pWL1t3.R.drawable.bg_dialog_confirm
            r0.setBackgroundResource(r5)
            goto L55
        L44:
            r1 = 2
            if (r5 != r1) goto L55
            java.lang.String r5 = "nzY"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            r0.setText(r5)
            int r5 = vUK9P3.cpB543.pWL1t3.R.drawable.bg_cor90_red
            r0.setBackgroundResource(r5)
        L55:
            android.view.View$OnClickListener r5 = r3.onClickListener
            r0.setOnClickListener(r5)
            int r5 = vUK9P3.cpB543.pWL1t3.R.id.cancel
            android.view.View r5 = r3.findViewById(r5)
            android.widget.TextView r5 = (android.widget.TextView) r5
            android.view.View$OnClickListener r0 = r3.onClickListener
            r5.setOnClickListener(r0)
            android.view.View r5 = r3.mDialogContentView
            int r0 = vUK9P3.cpB543.pWL1t3.R.id.dialog_content
            android.view.View r5 = r5.findViewById(r0)
            android.widget.TextView r5 = (android.widget.TextView) r5
            java.lang.String r0 = r3.msg
            r5.setText(r0)
            android.view.View r5 = r3.mDialogContentView
            int r0 = vUK9P3.cpB543.pWL1t3.R.id.tip
            android.view.View r5 = r5.findViewById(r0)
            android.widget.TextView r5 = (android.widget.TextView) r5
            r5.setText(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.bltjS2(java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void cVnTI5() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r3.context
            int r1 = vUK9P3.cpB543.pWL1t3.R.layout.dialog_per
            r2 = 0
            android.view.View r0 = android.view.View.inflate(r0, r1, r2)
            r3.mDialogContentView = r0
            android.content.Context r0 = r3.context
            android.app.Activity r0 = (android.app.Activity) r0
            android.view.WindowManager r0 = r0.getWindowManager()
            android.view.Display r0 = r0.getDefaultDisplay()
            r0.getWidth()
            android.view.View r0 = r3.mDialogContentView
            android.widget.LinearLayout$LayoutParams r1 = new android.widget.LinearLayout$LayoutParams
            r2 = -2
            r1.<init>(r2, r2)
            r3.setContentView(r0, r1)
            int r0 = vUK9P3.cpB543.pWL1t3.R.id.confim
            android.view.View r0 = r3.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            android.view.View$OnClickListener r1 = r3.onClickListener
            r0.setOnClickListener(r1)
            java.lang.String r1 = r3.mPosButton
            r0.setText(r1)
            android.view.View r0 = r3.mDialogContentView
            int r1 = vUK9P3.cpB543.pWL1t3.R.id.dialog_content
            android.view.View r0 = r0.findViewById(r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.lang.String r1 = r3.msg
            r0.setText(r1)
            android.view.View r0 = r3.mDialogContentView
            int r1 = vUK9P3.cpB543.pWL1t3.R.id.title
            android.view.View r0 = r0.findViewById(r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.lang.String r1 = r3.tip
            r0.setText(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.cVnTI5():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void d5meP4() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r4.context
            int r1 = vUK9P3.cpB543.pWL1t3.R.layout.cup_dialog_alert
            r2 = 0
            android.view.View r0 = android.view.View.inflate(r0, r1, r2)
            r4.mDialogContentView = r0
            android.content.Context r0 = r4.context
            android.app.Activity r0 = (android.app.Activity) r0
            android.view.WindowManager r0 = r0.getWindowManager()
            android.view.Display r0 = r0.getDefaultDisplay()
            int r0 = r0.getWidth()
            double r0 = (double) r0
            r2 = 4606281698874543309(0x3feccccccccccccd, double:0.9)
            double r0 = r0 * r2
            int r0 = (int) r0
            android.view.View r1 = r4.mDialogContentView
            android.widget.LinearLayout$LayoutParams r2 = new android.widget.LinearLayout$LayoutParams
            r3 = -2
            r2.<init>(r0, r3)
            r4.setContentView(r1, r2)
            int r0 = vUK9P3.cpB543.pWL1t3.R.id.dialog_info
            android.view.View r0 = r4.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            int r0 = vUK9P3.cpB543.pWL1t3.R.id.confirmation
            android.view.View r0 = r4.findViewById(r0)
            android.widget.Button r0 = (android.widget.Button) r0
            android.view.View$OnClickListener r1 = r4.onClickListener
            r0.setOnClickListener(r1)
            int r0 = vUK9P3.cpB543.pWL1t3.R.id.cancel
            android.view.View r0 = r4.findViewById(r0)
            android.widget.Button r0 = (android.widget.Button) r0
            android.view.View$OnClickListener r1 = r4.onClickListener
            r0.setOnClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.d5meP4():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void eTHno8() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r3.context
            int r1 = vUK9P3.cpB543.pWL1t3.R.layout.cup_dialog_toast
            r2 = 0
            android.view.View r0 = android.view.View.inflate(r0, r1, r2)
            r3.mDialogContentView = r0
            r3.setContentView(r0)
            int r0 = vUK9P3.cpB543.pWL1t3.R.id.dialog_info
            android.view.View r0 = r3.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.lang.String r1 = r3.msg
            r0.setText(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.eTHno8():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void edomW9() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r3.context
            int r1 = vUK9P3.cpB543.pWL1t3.R.layout.dialog_lock
            r2 = 0
            android.view.View r0 = android.view.View.inflate(r0, r1, r2)
            r3.mDialogContentView = r0
            android.content.Context r0 = r3.context
            android.app.Activity r0 = (android.app.Activity) r0
            android.view.WindowManager r0 = r0.getWindowManager()
            android.view.Display r0 = r0.getDefaultDisplay()
            r0.getWidth()
            android.view.View r0 = r3.mDialogContentView
            android.widget.LinearLayout$LayoutParams r1 = new android.widget.LinearLayout$LayoutParams
            r2 = -2
            r1.<init>(r2, r2)
            r3.setContentView(r0, r1)
            int r0 = vUK9P3.cpB543.pWL1t3.R.id.confim
            android.view.View r0 = r3.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            android.view.View$OnClickListener r1 = r3.onClickListener
            r0.setOnClickListener(r1)
            int r0 = vUK9P3.cpB543.pWL1t3.R.id.cancel
            android.view.View r0 = r3.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1$$tYqgC5 r1 = new vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1$$tYqgC5
            r1.<init>(r3)
            r0.setOnClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.edomW9():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void iseUd5() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r4.context
            int r1 = vUK9P3.cpB543.pWL1t3.R.layout.cup_dialog_alert
            r2 = 0
            android.view.View r0 = android.view.View.inflate(r0, r1, r2)
            r4.mDialogContentView = r0
            android.content.Context r0 = r4.context
            android.app.Activity r0 = (android.app.Activity) r0
            android.view.WindowManager r0 = r0.getWindowManager()
            android.view.Display r0 = r0.getDefaultDisplay()
            int r0 = r0.getWidth()
            double r0 = (double) r0
            r2 = 4606281698874543309(0x3feccccccccccccd, double:0.9)
            double r0 = r0 * r2
            int r0 = (int) r0
            android.view.View r1 = r4.mDialogContentView
            android.widget.LinearLayout$LayoutParams r2 = new android.widget.LinearLayout$LayoutParams
            r3 = -2
            r2.<init>(r0, r3)
            r4.setContentView(r1, r2)
            int r0 = vUK9P3.cpB543.pWL1t3.R.id.dialog_info
            android.view.View r0 = r4.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.lang.String r1 = r4.msg
            r0.setText(r1)
            int r0 = vUK9P3.cpB543.pWL1t3.R.id.confirmation
            android.view.View r0 = r4.findViewById(r0)
            android.widget.Button r0 = (android.widget.Button) r0
            android.view.View$OnClickListener r1 = r4.onClickListener
            r0.setOnClickListener(r1)
            int r0 = vUK9P3.cpB543.pWL1t3.R.id.cancel
            android.view.View r0 = r4.findViewById(r0)
            android.widget.Button r0 = (android.widget.Button) r0
            android.view.View$OnClickListener r1 = r4.onClickListener
            r0.setOnClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.iseUd5():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void mDfyn1() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r4.context
            int r1 = vUK9P3.cpB543.pWL1t3.R.layout.cup_dialog_input
            r2 = 0
            android.view.View r0 = android.view.View.inflate(r0, r1, r2)
            r4.mDialogContentView = r0
            android.content.Context r0 = r4.context
            android.app.Activity r0 = (android.app.Activity) r0
            android.view.WindowManager r0 = r0.getWindowManager()
            android.view.Display r0 = r0.getDefaultDisplay()
            int r0 = r0.getWidth()
            double r0 = (double) r0
            r2 = 4606281698874543309(0x3feccccccccccccd, double:0.9)
            double r0 = r0 * r2
            int r0 = (int) r0
            android.view.View r1 = r4.mDialogContentView
            android.widget.LinearLayout$LayoutParams r2 = new android.widget.LinearLayout$LayoutParams
            r3 = -2
            r2.<init>(r0, r3)
            r4.setContentView(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.mDfyn1():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void niUcy5() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r3.context
            int r1 = vUK9P3.cpB543.pWL1t3.R.layout.dialog_logout
            r2 = 0
            android.view.View r0 = android.view.View.inflate(r0, r1, r2)
            r3.mDialogContentView = r0
            android.content.Context r0 = r3.context
            android.app.Activity r0 = (android.app.Activity) r0
            android.view.WindowManager r0 = r0.getWindowManager()
            android.view.Display r0 = r0.getDefaultDisplay()
            r0.getWidth()
            android.view.View r0 = r3.mDialogContentView
            android.widget.LinearLayout$LayoutParams r1 = new android.widget.LinearLayout$LayoutParams
            r2 = -2
            r1.<init>(r2, r2)
            r3.setContentView(r0, r1)
            int r0 = vUK9P3.cpB543.pWL1t3.R.id.confim
            android.view.View r0 = r3.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.lang.String r1 = r3.mPosButton
            r0.setText(r1)
            android.view.View$OnClickListener r1 = r3.onClickListener
            r0.setOnClickListener(r1)
            int r0 = vUK9P3.cpB543.pWL1t3.R.id.cancel
            android.view.View r0 = r3.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.lang.String r1 = r3.mNegButton
            r0.setText(r1)
            android.view.View$OnClickListener r1 = r3.onNegativeClickListener
            r0.setOnClickListener(r1)
            android.view.View r0 = r3.mDialogContentView
            int r1 = vUK9P3.cpB543.pWL1t3.R.id.dialog_content
            android.view.View r0 = r0.findViewById(r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.lang.String r1 = r3.msg
            r0.setText(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.niUcy5():void");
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
            int r1 = vUK9P3.cpB543.pWL1t3.R.layout.dialog_logout
            r2 = 0
            android.view.View r0 = android.view.View.inflate(r0, r1, r2)
            r3.mDialogContentView = r0
            android.content.Context r0 = r3.context
            android.app.Activity r0 = (android.app.Activity) r0
            android.view.WindowManager r0 = r0.getWindowManager()
            android.view.Display r0 = r0.getDefaultDisplay()
            r0.getWidth()
            android.view.View r0 = r3.mDialogContentView
            android.widget.LinearLayout$LayoutParams r1 = new android.widget.LinearLayout$LayoutParams
            r2 = -2
            r1.<init>(r2, r2)
            r3.setContentView(r0, r1)
            int r0 = vUK9P3.cpB543.pWL1t3.R.id.confim
            android.view.View r0 = r3.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            android.view.View$OnClickListener r1 = r3.onClickListener
            r0.setOnClickListener(r1)
            int r0 = vUK9P3.cpB543.pWL1t3.R.id.cancel
            android.view.View r0 = r3.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            android.view.View$OnClickListener r1 = r3.onClickListener
            r0.setOnClickListener(r1)
            android.view.View r0 = r3.mDialogContentView
            int r1 = vUK9P3.cpB543.pWL1t3.R.id.dialog_content
            android.view.View r0 = r0.findViewById(r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.lang.String r1 = r3.msg
            r0.setText(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.oVWyS7():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void pYVE35() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r4.context
            int r1 = vUK9P3.cpB543.pWL1t3.R.layout.cup_dialog_progress
            r2 = 0
            android.view.View r0 = android.view.View.inflate(r0, r1, r2)
            r4.mDialogContentView = r0
            android.content.Context r0 = r4.context
            android.app.Activity r0 = (android.app.Activity) r0
            android.view.WindowManager r0 = r0.getWindowManager()
            android.view.Display r0 = r0.getDefaultDisplay()
            int r0 = r0.getWidth()
            double r0 = (double) r0
            r2 = 4606281698874543309(0x3feccccccccccccd, double:0.9)
            double r0 = r0 * r2
            int r0 = (int) r0
            android.view.View r1 = r4.mDialogContentView
            android.widget.LinearLayout$LayoutParams r2 = new android.widget.LinearLayout$LayoutParams
            r3 = -2
            r2.<init>(r0, r3)
            r4.setContentView(r1, r2)
            int r0 = vUK9P3.cpB543.pWL1t3.R.id.dialog_info
            android.view.View r0 = r4.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.lang.String r1 = r4.msg
            r0.setText(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.pYVE35():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void sTnQU6() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r4.context
            int r1 = vUK9P3.cpB543.pWL1t3.R.layout.cup_dialog_contact_us
            r2 = 0
            android.view.View r0 = android.view.View.inflate(r0, r1, r2)
            r4.mDialogContentView = r0
            android.content.Context r0 = r4.context
            android.app.Activity r0 = (android.app.Activity) r0
            android.view.WindowManager r0 = r0.getWindowManager()
            android.view.Display r0 = r0.getDefaultDisplay()
            int r0 = r0.getWidth()
            double r0 = (double) r0
            r2 = 4606281698874543309(0x3feccccccccccccd, double:0.9)
            double r0 = r0 * r2
            int r0 = (int) r0
            android.view.View r1 = r4.mDialogContentView
            android.widget.LinearLayout$LayoutParams r2 = new android.widget.LinearLayout$LayoutParams
            r3 = -2
            r2.<init>(r0, r3)
            r4.setContentView(r1, r2)
            android.view.View r0 = r4.mDialogContentView
            int r1 = vUK9P3.cpB543.pWL1t3.R.id.hotline
            android.view.View r0 = r0.findViewById(r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            android.view.View r1 = r4.mDialogContentView
            int r2 = vUK9P3.cpB543.pWL1t3.R.id.mobileNum
            android.view.View r1 = r1.findViewById(r2)
            android.widget.TextView r1 = (android.widget.TextView) r1
            android.view.View r2 = r4.mDialogContentView
            int r3 = vUK9P3.cpB543.pWL1t3.R.id.email
            android.view.View r2 = r2.findViewById(r3)
            android.widget.TextView r2 = (android.widget.TextView) r2
            java.lang.String r3 = "nzt"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            android.text.Spanned r3 = android.text.Html.fromHtml(r3)
            r0.setText(r3)
            java.lang.String r3 = "nzx"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            android.text.Spanned r3 = android.text.Html.fromHtml(r3)
            r1.setText(r3)
            java.lang.String r3 = "nz2"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            android.text.Spanned r3 = android.text.Html.fromHtml(r3)
            r2.setText(r3)
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1$$w5EQ72 r3 = new vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1$$w5EQ72
            r3.<init>(r4)
            r0.setOnClickListener(r3)
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1$$iBdHN6 r0 = new vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1$$iBdHN6
            r0.<init>(r4)
            r1.setOnClickListener(r0)
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1$$nWgOj8 r0 = new vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1$$nWgOj8
            r0.<init>(r4)
            r2.setOnClickListener(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.sTnQU6():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void sydkD0() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r3.context
            int r1 = vUK9P3.cpB543.pWL1t3.R.layout.dialog_alert_ecpay
            r2 = 0
            android.view.View r0 = android.view.View.inflate(r0, r1, r2)
            r3.mDialogContentView = r0
            android.content.Context r0 = r3.context
            android.app.Activity r0 = (android.app.Activity) r0
            android.view.WindowManager r0 = r0.getWindowManager()
            android.view.Display r0 = r0.getDefaultDisplay()
            r0.getWidth()
            android.view.View r0 = r3.mDialogContentView
            android.widget.LinearLayout$LayoutParams r1 = new android.widget.LinearLayout$LayoutParams
            r2 = -2
            r1.<init>(r2, r2)
            r3.setContentView(r0, r1)
            int r0 = vUK9P3.cpB543.pWL1t3.R.id.confim
            android.view.View r0 = r3.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.lang.String r1 = r3.mPosButton
            r0.setText(r1)
            android.view.View$OnClickListener r1 = r3.onClickListener
            r0.setOnClickListener(r1)
            int r0 = vUK9P3.cpB543.pWL1t3.R.id.cancel
            android.view.View r0 = r3.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.lang.String r1 = r3.mNegButton
            r0.setText(r1)
            android.view.View$OnClickListener r1 = r3.onClickListener
            r0.setOnClickListener(r1)
            android.view.View r0 = r3.mDialogContentView
            int r1 = vUK9P3.cpB543.pWL1t3.R.id.dialog_content
            android.view.View r0 = r0.findViewById(r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.lang.String r1 = r3.msg
            r0.setText(r1)
            android.view.View r0 = r3.mDialogContentView
            int r1 = vUK9P3.cpB543.pWL1t3.R.id.tv_tip
            android.view.View r0 = r0.findViewById(r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.lang.String r1 = r3.tip
            r0.setText(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.sydkD0():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void tUe1q5() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r4.context
            int r1 = vUK9P3.cpB543.pWL1t3.R.layout.cup_dialog_info
            r2 = 0
            android.view.View r0 = android.view.View.inflate(r0, r1, r2)
            r4.mDialogContentView = r0
            android.content.Context r0 = r4.context
            android.app.Activity r0 = (android.app.Activity) r0
            android.view.WindowManager r0 = r0.getWindowManager()
            android.view.Display r0 = r0.getDefaultDisplay()
            int r0 = r0.getWidth()
            double r0 = (double) r0
            r2 = 4606281698874543309(0x3feccccccccccccd, double:0.9)
            double r0 = r0 * r2
            int r0 = (int) r0
            android.view.View r1 = r4.mDialogContentView
            android.widget.LinearLayout$LayoutParams r2 = new android.widget.LinearLayout$LayoutParams
            r3 = -2
            r2.<init>(r0, r3)
            r4.setContentView(r1, r2)
            int r0 = vUK9P3.cpB543.pWL1t3.R.id.confirmation
            android.view.View r0 = r4.findViewById(r0)
            android.widget.Button r0 = (android.widget.Button) r0
            int r1 = vUK9P3.cpB543.pWL1t3.R.id.dialog_info
            android.view.View r1 = r4.findViewById(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            java.lang.String r2 = r4.mPosButton
            if (r2 == 0) goto L4a
            r0.setText(r2)
        L4a:
            java.lang.String r2 = r4.msg
            r1.setText(r2)
            android.view.View$OnClickListener r1 = r4.onClickListener
            r0.setOnClickListener(r1)
            r0 = 0
            r4.setCancelable(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.tUe1q5():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void xbew50() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r4.context
            int r1 = vUK9P3.cpB543.pWL1t3.R.layout.cup_dialog_alert
            r2 = 0
            android.view.View r0 = android.view.View.inflate(r0, r1, r2)
            r4.mDialogContentView = r0
            android.content.Context r0 = r4.context
            android.app.Activity r0 = (android.app.Activity) r0
            android.view.WindowManager r0 = r0.getWindowManager()
            android.view.Display r0 = r0.getDefaultDisplay()
            int r0 = r0.getWidth()
            double r0 = (double) r0
            r2 = 4606281698874543309(0x3feccccccccccccd, double:0.9)
            double r0 = r0 * r2
            int r0 = (int) r0
            android.view.View r1 = r4.mDialogContentView
            android.widget.LinearLayout$LayoutParams r2 = new android.widget.LinearLayout$LayoutParams
            r3 = -2
            r2.<init>(r0, r3)
            r4.setContentView(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.xbew50():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void yRpLM3(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r2.context
            java.lang.String r1 = "nzI"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.Object r0 = r0.getSystemService(r1)
            android.content.ClipboardManager r0 = (android.content.ClipboardManager) r0
            java.lang.String r1 = "nz0"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            android.content.ClipData r3 = android.content.ClipData.newPlainText(r1, r3)
            r0.setPrimaryClip(r3)
            java.lang.String r3 = "nzL"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r0 = 1
            vUK9P3.x7n5I1.bWqvP0.zQOAa7.ynZIL3.sF5qg6(r3, r0)
            r2.dismiss()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.yRpLM3(java.lang.String):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.getMsg():java.lang.String");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.getStyle():int");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.isCancelable():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initContactUsStyle$0$com-example-basemodule-dialog-BaseDialog, reason: not valid java name */
    /* synthetic */ void m1736x4961d0b5(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r2 = "nzE"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.yRpLM3(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.m1736x4961d0b5(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initContactUsStyle$1$com-example-basemodule-dialog-BaseDialog, reason: not valid java name */
    /* synthetic */ void m1737x50c705d4(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r2 = "nzA"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.yRpLM3(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.m1737x50c705d4(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initContactUsStyle$2$com-example-basemodule-dialog-BaseDialog, reason: not valid java name */
    /* synthetic */ void m1738x582c3af3(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r2 = "nz6"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.yRpLM3(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.m1738x582c3af3(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initLock$3$com-example-basemodule-dialog-BaseDialog, reason: not valid java name */
    /* synthetic */ void m1739lambda$initLock$3$comexamplebasemoduledialogBaseDialog(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.dismiss()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.m1739lambda$initLock$3$comexamplebasemoduledialogBaseDialog(android.view.View):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.onKeyDown(int, android.view.KeyEvent):boolean");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 setCancelText(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.style
            if (r0 == 0) goto L1a
            android.view.View r0 = r2.mDialogContentView
            if (r0 == 0) goto L1a
            int r1 = vUK9P3.cpB543.pWL1t3.R.id.cancel
            android.view.View r0 = r0.findViewById(r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            if (r0 == 0) goto L1a
            r0.setText(r3)
        L1a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.setCancelText(java.lang.String):vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.setCancelable(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 setConfirmText(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.style
            if (r0 == 0) goto L1a
            android.view.View r0 = r2.mDialogContentView
            if (r0 == 0) goto L1a
            int r1 = vUK9P3.cpB543.pWL1t3.R.id.confirmation
            android.view.View r0 = r0.findViewById(r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            if (r0 == 0) goto L1a
            r0.setText(r3)
        L1a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.setConfirmText(java.lang.String):vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 setDialogTitle(java.lang.String r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.setDialogTitle(java.lang.String):vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 setMsg(java.lang.String r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.setMsg(java.lang.String):vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.setOnKeyListener(android.content.DialogInterface$OnKeyListener):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1.setStyle(int):void");
    }
}
