package vUK9P3.pSurk4.fT7l43;

import android.content.Context;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import vUK9P3.pSurk4.fT7l43.goLTf9.kOZnw1;
import vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5;

/* JADX INFO: loaded from: classes2.dex */
public class op2iD5 {
    public static final int MProgressBarDialogStyle_Circle = 1;
    public static final int MProgressBarDialogStyle_Horizontal = 0;
    private xzk8w5 circularProgressBar;
    private RelativeLayout dialog_view_bg;
    private RelativeLayout dialog_window_background;
    private ProgressBar horizontalProgressBar;
    private cEE2p5 mBuilder;
    private Context mContext;
    private kOZnw1 mDialog;
    private long mDuration;
    private TextView tvShow;

    public static final class cEE2p5 {
        int animationID;
        int backgroundViewColor;
        int backgroundWindowColor;
        int circleProgressBarBackgroundWidth;
        int circleProgressBarWidth;
        float cornerRadius;
        int horizontalProgressBarHeight;
        private Context mContext;
        int progressColor;
        float progressCornerRadius;
        int progressbarBackgroundColor;
        int strokeColor;
        float strokeWidth;
        int style;
        int textColor;
        boolean windowFullscreen;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public cEE2p5(android.content.Context r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.<init>()
                r2.mContext = r3
                r0 = 0
                r2.backgroundWindowColor = r0
                android.content.res.Resources r3 = r3.getResources()
                int r1 = vUK9P3.pSurk4.fT7l43.R.color.mn_colorDialogViewBg
                int r3 = r3.getColor(r1)
                r2.backgroundViewColor = r3
                android.content.Context r3 = r2.mContext
                android.content.res.Resources r3 = r3.getResources()
                int r1 = vUK9P3.pSurk4.fT7l43.R.color.mn_colorDialogTrans
                int r3 = r3.getColor(r1)
                r2.strokeColor = r3
                android.content.Context r3 = r2.mContext
                android.content.res.Resources r3 = r3.getResources()
                int r1 = vUK9P3.pSurk4.fT7l43.R.color.mn_colorDialogTextColor
                int r3 = r3.getColor(r1)
                r2.textColor = r3
                r3 = 1086324736(0x40c00000, float:6.0)
                r2.cornerRadius = r3
                r3 = 0
                r2.strokeWidth = r3
                android.content.Context r3 = r2.mContext
                android.content.res.Resources r3 = r3.getResources()
                int r1 = vUK9P3.pSurk4.fT7l43.R.color.mn_colorDialogProgressBarBgColor
                int r3 = r3.getColor(r1)
                r2.progressbarBackgroundColor = r3
                android.content.Context r3 = r2.mContext
                android.content.res.Resources r3 = r3.getResources()
                int r1 = vUK9P3.pSurk4.fT7l43.R.color.mn_colorDialogProgressBarProgressColor
                int r3 = r3.getColor(r1)
                r2.progressColor = r3
                r3 = 1073741824(0x40000000, float:2.0)
                r2.progressCornerRadius = r3
                r2.style = r0
                r3 = 3
                r2.circleProgressBarWidth = r3
                r3 = 1
                r2.circleProgressBarBackgroundWidth = r3
                r3 = 4
                r2.horizontalProgressBarHeight = r3
                r2.animationID = r0
                r2.windowFullscreen = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5.<init>(android.content.Context):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public vUK9P3.pSurk4.fT7l43.op2iD5 build() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.pSurk4.fT7l43.op2iD5 r0 = new vUK9P3.pSurk4.fT7l43.op2iD5
                android.content.Context r1 = r2.mContext
                r0.<init>(r1, r2)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5.build():vUK9P3.pSurk4.fT7l43.op2iD5");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5 isWindowFullscreen(boolean r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.windowFullscreen = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5.isWindowFullscreen(boolean):vUK9P3.pSurk4.fT7l43.op2iD5$cEE2p5");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5 setAnimationID(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.animationID = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5.setAnimationID(int):vUK9P3.pSurk4.fT7l43.op2iD5$cEE2p5");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5 setBackgroundViewColor(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.backgroundViewColor = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5.setBackgroundViewColor(int):vUK9P3.pSurk4.fT7l43.op2iD5$cEE2p5");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5 setBackgroundWindowColor(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.backgroundWindowColor = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5.setBackgroundWindowColor(int):vUK9P3.pSurk4.fT7l43.op2iD5$cEE2p5");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5 setCircleProgressBarBackgroundWidth(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.circleProgressBarBackgroundWidth = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5.setCircleProgressBarBackgroundWidth(int):vUK9P3.pSurk4.fT7l43.op2iD5$cEE2p5");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5 setCircleProgressBarWidth(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.circleProgressBarWidth = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5.setCircleProgressBarWidth(int):vUK9P3.pSurk4.fT7l43.op2iD5$cEE2p5");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5 setCornerRadius(float r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.cornerRadius = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5.setCornerRadius(float):vUK9P3.pSurk4.fT7l43.op2iD5$cEE2p5");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5 setHorizontalProgressBarHeight(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.horizontalProgressBarHeight = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5.setHorizontalProgressBarHeight(int):vUK9P3.pSurk4.fT7l43.op2iD5$cEE2p5");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5 setProgressColor(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.progressColor = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5.setProgressColor(int):vUK9P3.pSurk4.fT7l43.op2iD5$cEE2p5");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5 setProgressCornerRadius(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                float r2 = (float) r2
                r1.progressCornerRadius = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5.setProgressCornerRadius(int):vUK9P3.pSurk4.fT7l43.op2iD5$cEE2p5");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5 setProgressbarBackgroundColor(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.progressbarBackgroundColor = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5.setProgressbarBackgroundColor(int):vUK9P3.pSurk4.fT7l43.op2iD5$cEE2p5");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5 setStrokeColor(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.strokeColor = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5.setStrokeColor(int):vUK9P3.pSurk4.fT7l43.op2iD5$cEE2p5");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5 setStrokeWidth(float r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.strokeWidth = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5.setStrokeWidth(float):vUK9P3.pSurk4.fT7l43.op2iD5$cEE2p5");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5 setStyle(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.style = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5.setStyle(int):vUK9P3.pSurk4.fT7l43.op2iD5$cEE2p5");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5 setTextColor(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.textColor = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5.setTextColor(int):vUK9P3.pSurk4.fT7l43.op2iD5$cEE2p5");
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
    public op2iD5(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.pSurk4.fT7l43.op2iD5$cEE2p5 r0 = new vUK9P3.pSurk4.fT7l43.op2iD5$cEE2p5
            r0.<init>(r2)
            r1.<init>(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public op2iD5(android.content.Context r3, vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5 r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            r0 = 300(0x12c, double:1.48E-321)
            r2.mDuration = r0
            r2.mContext = r3
            r2.mBuilder = r4
            if (r4 != 0) goto L1b
            vUK9P3.pSurk4.fT7l43.op2iD5$cEE2p5 r3 = new vUK9P3.pSurk4.fT7l43.op2iD5$cEE2p5
            android.content.Context r4 = r2.mContext
            r3.<init>(r4)
            r2.mBuilder = r3
        L1b:
            r2.lV1wY7()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.<init>(android.content.Context, vUK9P3.pSurk4.fT7l43.op2iD5$cEE2p5):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$000(vUK9P3.pSurk4.fT7l43.op2iD5 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.jlsl17()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.access$000(vUK9P3.pSurk4.fT7l43.op2iD5):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ android.widget.ProgressBar access$100(vUK9P3.pSurk4.fT7l43.op2iD5 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.ProgressBar r1 = r1.horizontalProgressBar
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.access$100(vUK9P3.pSurk4.fT7l43.op2iD5):android.widget.ProgressBar");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void ilIvy9() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.pSurk4.fT7l43.op2iD5$cEE2p5 r0 = r2.mBuilder
            if (r0 != 0) goto L12
            vUK9P3.pSurk4.fT7l43.op2iD5$cEE2p5 r0 = new vUK9P3.pSurk4.fT7l43.op2iD5$cEE2p5
            android.content.Context r1 = r2.mContext
            r0.<init>(r1)
            r2.mBuilder = r0
        L12:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.ilIvy9():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void jlsl17() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.mDialog = r0
            r1.mContext = r0
            r1.mBuilder = r0
            r1.dialog_window_background = r0
            r1.dialog_view_bg = r0
            r1.tvShow = r0
            r1.horizontalProgressBar = r0
            r1.circularProgressBar = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.jlsl17():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void lV1wY7() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.ilIvy9()
            android.content.Context r0 = r4.mContext     // Catch: java.lang.Exception -> L90
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)     // Catch: java.lang.Exception -> L90
            int r1 = vUK9P3.pSurk4.fT7l43.R.layout.mn_progress_bar_dialog_layout     // Catch: java.lang.Exception -> L90
            r2 = 0
            android.view.View r0 = r0.inflate(r1, r2)     // Catch: java.lang.Exception -> L90
            vUK9P3.pSurk4.fT7l43.goLTf9.kOZnw1 r1 = new vUK9P3.pSurk4.fT7l43.goLTf9.kOZnw1     // Catch: java.lang.Exception -> L90
            android.content.Context r2 = r4.mContext     // Catch: java.lang.Exception -> L90
            int r3 = vUK9P3.pSurk4.fT7l43.R.style.MNCustomDialog     // Catch: java.lang.Exception -> L90
            r1.<init>(r2, r3)     // Catch: java.lang.Exception -> L90
            r4.mDialog = r1     // Catch: java.lang.Exception -> L90
            r1.setContentView(r0)     // Catch: java.lang.Exception -> L90
            vUK9P3.pSurk4.fT7l43.goLTf9.kOZnw1 r1 = r4.mDialog     // Catch: java.lang.Exception -> L90
            vUK9P3.pSurk4.fT7l43.op2iD5$cEE2p5 r2 = r4.mBuilder     // Catch: java.lang.Exception -> L90
            boolean r2 = r2.windowFullscreen     // Catch: java.lang.Exception -> L90
            r1.initStatusBar(r2)     // Catch: java.lang.Exception -> L90
            vUK9P3.pSurk4.fT7l43.goLTf9.kOZnw1 r1 = r4.mDialog     // Catch: java.lang.Exception -> L90
            vUK9P3.pSurk4.fT7l43.op2iD5$1 r2 = new vUK9P3.pSurk4.fT7l43.op2iD5$1     // Catch: java.lang.Exception -> L90
            r2.<init>(r4)     // Catch: java.lang.Exception -> L90
            r1.setOnCancelListener(r2)     // Catch: java.lang.Exception -> L90
            int r1 = vUK9P3.pSurk4.fT7l43.R.id.dialog_window_background     // Catch: java.lang.Exception -> L90
            android.view.View r1 = r0.findViewById(r1)     // Catch: java.lang.Exception -> L90
            android.widget.RelativeLayout r1 = (android.widget.RelativeLayout) r1     // Catch: java.lang.Exception -> L90
            r4.dialog_window_background = r1     // Catch: java.lang.Exception -> L90
            int r1 = vUK9P3.pSurk4.fT7l43.R.id.dialog_view_bg     // Catch: java.lang.Exception -> L90
            android.view.View r1 = r0.findViewById(r1)     // Catch: java.lang.Exception -> L90
            android.widget.RelativeLayout r1 = (android.widget.RelativeLayout) r1     // Catch: java.lang.Exception -> L90
            r4.dialog_view_bg = r1     // Catch: java.lang.Exception -> L90
            int r1 = vUK9P3.pSurk4.fT7l43.R.id.tvShow     // Catch: java.lang.Exception -> L90
            android.view.View r1 = r0.findViewById(r1)     // Catch: java.lang.Exception -> L90
            android.widget.TextView r1 = (android.widget.TextView) r1     // Catch: java.lang.Exception -> L90
            r4.tvShow = r1     // Catch: java.lang.Exception -> L90
            int r1 = vUK9P3.pSurk4.fT7l43.R.id.horizontalProgressBar     // Catch: java.lang.Exception -> L90
            android.view.View r1 = r0.findViewById(r1)     // Catch: java.lang.Exception -> L90
            android.widget.ProgressBar r1 = (android.widget.ProgressBar) r1     // Catch: java.lang.Exception -> L90
            r4.horizontalProgressBar = r1     // Catch: java.lang.Exception -> L90
            int r1 = vUK9P3.pSurk4.fT7l43.R.id.circularProgressBar     // Catch: java.lang.Exception -> L90
            android.view.View r0 = r0.findViewById(r1)     // Catch: java.lang.Exception -> L90
            vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5 r0 = (vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5) r0     // Catch: java.lang.Exception -> L90
            r4.circularProgressBar = r0     // Catch: java.lang.Exception -> L90
            android.widget.ProgressBar r0 = r4.horizontalProgressBar     // Catch: java.lang.Exception -> L90
            r1 = 8
            r0.setVisibility(r1)     // Catch: java.lang.Exception -> L90
            vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5 r0 = r4.circularProgressBar     // Catch: java.lang.Exception -> L90
            r0.setVisibility(r1)     // Catch: java.lang.Exception -> L90
            android.widget.ProgressBar r0 = r4.horizontalProgressBar     // Catch: java.lang.Exception -> L90
            r1 = 0
            r0.setProgress(r1)     // Catch: java.lang.Exception -> L90
            android.widget.ProgressBar r0 = r4.horizontalProgressBar     // Catch: java.lang.Exception -> L90
            r0.setSecondaryProgress(r1)     // Catch: java.lang.Exception -> L90
            vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5 r0 = r4.circularProgressBar     // Catch: java.lang.Exception -> L90
            r1 = 0
            r0.setProgress(r1)     // Catch: java.lang.Exception -> L90
            android.widget.TextView r0 = r4.tvShow     // Catch: java.lang.Exception -> L90
            java.lang.String r1 = ""
            r0.setText(r1)     // Catch: java.lang.Exception -> L90
            r4.pFpp51()     // Catch: java.lang.Exception -> L90
            goto L94
        L90:
            r0 = move-exception
            r0.printStackTrace()
        L94:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.lV1wY7():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void pFpp51() {
        /*
            Method dump skipped, instruction units count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.pFpp51():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void dismiss() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "nae"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.pSurk4.fT7l43.goLTf9.kOZnw1 r1 = r4.mDialog     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L20
            if (r1 == 0) goto L1a
            boolean r1 = r1.isShowing()     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L20
            if (r1 == 0) goto L1a
            vUK9P3.pSurk4.fT7l43.goLTf9.kOZnw1 r1 = r4.mDialog     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L20
            r1.dismiss()     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L20
        L1a:
            r4.jlsl17()
            goto L3b
        L1e:
            r0 = move-exception
            goto L3c
        L20:
            r1 = move-exception
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L1e
            java.lang.String r2 = ">>>MProgress>>>"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1e
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L1e
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L1e
            java.lang.StringBuilder r0 = r3.append(r0)     // Catch: java.lang.Throwable -> L1e
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L1e
            android.util.Log.e(r2, r0)     // Catch: java.lang.Throwable -> L1e
            goto L1a
        L3b:
            return
        L3c:
            r4.jlsl17()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.dismiss():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isShowing() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.pSurk4.fT7l43.goLTf9.kOZnw1 r0 = r1.mDialog
            if (r0 == 0) goto Le
            boolean r0 = r0.isShowing()
            return r0
        Le:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.isShowing():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void lM64q9(int r2, int r3, java.lang.String r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1.lM64q9(r2, r3, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.lM64q9(int, int, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void lM64q9(int r4, int r5, java.lang.String r6, boolean r7) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.pSurk4.fT7l43.goLTf9.kOZnw1 r0 = r3.mDialog     // Catch: java.lang.Exception -> L9b
            if (r0 != 0) goto La
            return
        La:
            r3.ilIvy9()     // Catch: java.lang.Exception -> L9b
            vUK9P3.pSurk4.fT7l43.op2iD5$cEE2p5 r0 = r3.mBuilder     // Catch: java.lang.Exception -> L9b
            int r0 = r0.style     // Catch: java.lang.Exception -> L9b
            r1 = 0
            r2 = 8
            if (r0 != 0) goto L7d
            android.widget.ProgressBar r0 = r3.horizontalProgressBar     // Catch: java.lang.Exception -> L9b
            int r0 = r0.getVisibility()     // Catch: java.lang.Exception -> L9b
            if (r0 != r2) goto L23
            android.widget.ProgressBar r0 = r3.horizontalProgressBar     // Catch: java.lang.Exception -> L9b
            r0.setVisibility(r1)     // Catch: java.lang.Exception -> L9b
        L23:
            if (r7 != 0) goto L30
            android.widget.ProgressBar r7 = r3.horizontalProgressBar     // Catch: java.lang.Exception -> L9b
            r7.setProgress(r4)     // Catch: java.lang.Exception -> L9b
            android.widget.ProgressBar r4 = r3.horizontalProgressBar     // Catch: java.lang.Exception -> L9b
            r4.setSecondaryProgress(r5)     // Catch: java.lang.Exception -> L9b
            goto L90
        L30:
            android.widget.ProgressBar r7 = r3.horizontalProgressBar     // Catch: java.lang.Exception -> L9b
            int r7 = r7.getProgress()     // Catch: java.lang.Exception -> L9b
            int[] r4 = new int[]{r7, r4}     // Catch: java.lang.Exception -> L9b
            android.animation.ValueAnimator r4 = android.animation.ValueAnimator.ofInt(r4)     // Catch: java.lang.Exception -> L9b
            android.view.animation.AccelerateDecelerateInterpolator r7 = new android.view.animation.AccelerateDecelerateInterpolator     // Catch: java.lang.Exception -> L9b
            r7.<init>()     // Catch: java.lang.Exception -> L9b
            r4.setInterpolator(r7)     // Catch: java.lang.Exception -> L9b
            long r0 = r3.mDuration     // Catch: java.lang.Exception -> L9b
            r4.setDuration(r0)     // Catch: java.lang.Exception -> L9b
            vUK9P3.pSurk4.fT7l43.op2iD5$2 r7 = new vUK9P3.pSurk4.fT7l43.op2iD5$2     // Catch: java.lang.Exception -> L9b
            r7.<init>(r3)     // Catch: java.lang.Exception -> L9b
            r4.addUpdateListener(r7)     // Catch: java.lang.Exception -> L9b
            r4.start()     // Catch: java.lang.Exception -> L9b
            android.widget.ProgressBar r4 = r3.horizontalProgressBar     // Catch: java.lang.Exception -> L9b
            int r4 = r4.getSecondaryProgress()     // Catch: java.lang.Exception -> L9b
            int[] r4 = new int[]{r4, r5}     // Catch: java.lang.Exception -> L9b
            android.animation.ValueAnimator r4 = android.animation.ValueAnimator.ofInt(r4)     // Catch: java.lang.Exception -> L9b
            android.view.animation.AccelerateDecelerateInterpolator r5 = new android.view.animation.AccelerateDecelerateInterpolator     // Catch: java.lang.Exception -> L9b
            r5.<init>()     // Catch: java.lang.Exception -> L9b
            r4.setInterpolator(r5)     // Catch: java.lang.Exception -> L9b
            long r0 = r3.mDuration     // Catch: java.lang.Exception -> L9b
            r4.setDuration(r0)     // Catch: java.lang.Exception -> L9b
            vUK9P3.pSurk4.fT7l43.op2iD5$3 r5 = new vUK9P3.pSurk4.fT7l43.op2iD5$3     // Catch: java.lang.Exception -> L9b
            r5.<init>(r3)     // Catch: java.lang.Exception -> L9b
            r4.addUpdateListener(r5)     // Catch: java.lang.Exception -> L9b
            r4.start()     // Catch: java.lang.Exception -> L9b
            goto L90
        L7d:
            vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5 r5 = r3.circularProgressBar     // Catch: java.lang.Exception -> L9b
            int r5 = r5.getVisibility()     // Catch: java.lang.Exception -> L9b
            if (r5 != r2) goto L8a
            vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5 r5 = r3.circularProgressBar     // Catch: java.lang.Exception -> L9b
            r5.setVisibility(r1)     // Catch: java.lang.Exception -> L9b
        L8a:
            vUK9P3.pSurk4.fT7l43.mUdVZ1.xzk8w5 r5 = r3.circularProgressBar     // Catch: java.lang.Exception -> L9b
            float r4 = (float) r4     // Catch: java.lang.Exception -> L9b
            r5.setProgress(r4, r7)     // Catch: java.lang.Exception -> L9b
        L90:
            android.widget.TextView r4 = r3.tvShow     // Catch: java.lang.Exception -> L9b
            r4.setText(r6)     // Catch: java.lang.Exception -> L9b
            vUK9P3.pSurk4.fT7l43.goLTf9.kOZnw1 r4 = r3.mDialog     // Catch: java.lang.Exception -> L9b
            r4.show()     // Catch: java.lang.Exception -> L9b
            goto L9f
        L9b:
            r4 = move-exception
            r4.printStackTrace()
        L9f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.lM64q9(int, int, java.lang.String, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void lM64q9(int r3, java.lang.String r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = 1
            r2.lM64q9(r3, r0, r4, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.lM64q9(int, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void lM64q9(int r2, java.lang.String r3, boolean r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.lM64q9(r2, r0, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.lM64q9(int, java.lang.String, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void refreshBuilder(vUK9P3.pSurk4.fT7l43.op2iD5.cEE2p5 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mBuilder = r2
            r1.pFpp51()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.op2iD5.refreshBuilder(vUK9P3.pSurk4.fT7l43.op2iD5$cEE2p5):void");
    }
}
