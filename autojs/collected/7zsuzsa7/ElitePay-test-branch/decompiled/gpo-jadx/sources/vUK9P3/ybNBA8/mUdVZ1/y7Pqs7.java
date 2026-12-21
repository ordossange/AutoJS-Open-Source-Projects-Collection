package vUK9P3.ybNBA8.mUdVZ1;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.View;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import vUK9P3.ybNBA8.nrbxh9.r5A1b2;
import vUK9P3.ybNBA8.tesxu8.pfqPd3;

/* JADX INFO: loaded from: classes.dex */
public class y7Pqs7 extends View {
    private static final float SCALE_CONTENT = 0.8f;
    private static final String[] TIME_NUM;
    private static final int VELOCITY_FLING = 5;
    private float CENTER_CONTENT_OFFSET;
    private r5A1b2 adapter;
    private float centerY;
    private Context context;
    private int dividerColor;
    private lABk78 dividerType;
    private int dividerWidth;
    private int drawCenterContentStart;
    private int drawOutContentStart;
    private float firstLineY;
    private GestureDetector gestureDetector;
    private Handler handler;
    private int initPosition;
    private boolean isAlphaGradient;
    private boolean isCenterLabel;
    private boolean isLoop;
    private boolean isOptions;
    private float itemHeight;
    private int itemsVisible;
    private String label;
    private float lineSpacingMultiplier;
    private ScheduledExecutorService mExecutor;
    private ScheduledFuture<?> mFuture;
    private int mGravity;
    private int mOffset;
    private int maxTextHeight;
    private int maxTextWidth;
    private int measuredHeight;
    private int measuredWidth;
    private pfqPd3 onItemSelectedListener;
    private Paint paintCenterText;
    private Paint paintIndicator;
    private Paint paintOuterText;
    private int preCurrentIndex;
    private float previousY;
    private int radius;
    private float secondLineY;
    private int selectedItem;
    private long startTime;
    private int textColorCenter;
    private int textColorOut;
    private int textSize;
    private int textXOffset;
    private float totalScrollY;
    private Typeface typeface;
    private int widthMeasureSpec;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class lABk78 {
        private static final /* synthetic */ lABk78[] $VALUES;
        public static final lABk78 CIRCLE;
        public static final lABk78 FILL;
        public static final lABk78 WRAP;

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
                vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$lABk78 r0 = new vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$lABk78
                java.lang.String r1 = "nUn"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 0
                r0.<init>(r1, r2)
                vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.lABk78.FILL = r0
                vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$lABk78 r1 = new vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$lABk78
                java.lang.String r2 = "nUD"
                java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
                r3 = 1
                r1.<init>(r2, r3)
                vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.lABk78.WRAP = r1
                vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$lABk78 r2 = new vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$lABk78
                java.lang.String r3 = "nU7"
                java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
                r4 = 2
                r2.<init>(r3, r4)
                vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.lABk78.CIRCLE = r2
                vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$lABk78[] r0 = new vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.lABk78[]{r0, r1, r2}
                vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.lABk78.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.lABk78.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private lABk78(java.lang.String r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.lABk78.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.lABk78 valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$lABk78> r0 = vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.lABk78.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$lABk78 r1 = (vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.lABk78) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.lABk78.valueOf(java.lang.String):vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$lABk78");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.lABk78[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$lABk78[] r0 = vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.lABk78.$VALUES
                java.lang.Object r0 = r0.clone()
                vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$lABk78[] r0 = (vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.lABk78[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.lABk78.values():vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$lABk78[]");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class s9LJo7 {
        private static final /* synthetic */ s9LJo7[] $VALUES;
        public static final s9LJo7 CLICK;
        public static final s9LJo7 DAGGLE;
        public static final s9LJo7 FLING;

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
                vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$s9LJo7 r0 = new vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$s9LJo7
                java.lang.String r1 = "nUL"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 0
                r0.<init>(r1, r2)
                vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.s9LJo7.CLICK = r0
                vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$s9LJo7 r1 = new vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$s9LJo7
                java.lang.String r2 = "nUt"
                java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
                r3 = 1
                r1.<init>(r2, r3)
                vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.s9LJo7.FLING = r1
                vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$s9LJo7 r2 = new vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$s9LJo7
                java.lang.String r3 = "nUx"
                java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
                r4 = 2
                r2.<init>(r3, r4)
                vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.s9LJo7.DAGGLE = r2
                vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$s9LJo7[] r0 = new vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.s9LJo7[]{r0, r1, r2}
                vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.s9LJo7.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.s9LJo7.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private s9LJo7(java.lang.String r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.s9LJo7.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.s9LJo7 valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$s9LJo7> r0 = vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.s9LJo7.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$s9LJo7 r1 = (vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.s9LJo7) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.s9LJo7.valueOf(java.lang.String):vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$s9LJo7");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.s9LJo7[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$s9LJo7[] r0 = vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.s9LJo7.$VALUES
                java.lang.Object r0 = r0.clone()
                vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$s9LJo7[] r0 = (vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.s9LJo7[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.s9LJo7.values():vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$s9LJo7[]");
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
    static {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 10
            java.lang.String[] r0 = new java.lang.String[r0]
            r1 = 0
            java.lang.String r2 = "nU2"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0[r1] = r2
            r1 = 1
            java.lang.String r2 = "nUT"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0[r1] = r2
            r1 = 2
            java.lang.String r2 = "nUY"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0[r1] = r2
            r1 = 3
            java.lang.String r2 = "nUE"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0[r1] = r2
            r1 = 4
            java.lang.String r2 = "nUA"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0[r1] = r2
            r1 = 5
            java.lang.String r2 = "nU6"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0[r1] = r2
            r1 = 6
            java.lang.String r2 = "nU5"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0[r1] = r2
            r1 = 7
            java.lang.String r2 = "nU9"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0[r1] = r2
            r1 = 8
            java.lang.String r2 = "nUr"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0[r1] = r2
            r1 = 9
            java.lang.String r2 = "nUX"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0[r1] = r2
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.TIME_NUM = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public y7Pqs7(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.<init>(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public y7Pqs7(android.content.Context r6, android.util.AttributeSet r7) {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.ybNBA8.tesxu8.pfqPd3 access$000(vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.ybNBA8.tesxu8.pfqPd3 r1 = r1.onItemSelectedListener
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.access$000(vUK9P3.ybNBA8.mUdVZ1.y7Pqs7):vUK9P3.ybNBA8.tesxu8.pfqPd3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void c8gcR6(java.lang.String r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            android.graphics.Paint r1 = r4.paintCenterText
            int r2 = r5.length()
            r3 = 0
            r1.getTextBounds(r5, r3, r2, r0)
            int r5 = r4.mGravity
            r1 = 3
            if (r5 == r1) goto L66
            r1 = 5
            if (r5 == r1) goto L58
            r1 = 17
            if (r5 == r1) goto L21
            goto L68
        L21:
            boolean r5 = r4.isOptions
            if (r5 != 0) goto L49
            java.lang.String r5 = r4.label
            if (r5 == 0) goto L49
            java.lang.String r1 = "nUJ"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L49
            boolean r5 = r4.isCenterLabel
            if (r5 != 0) goto L3a
            goto L49
        L3a:
            int r5 = r4.measuredWidth
            int r0 = r0.width()
            int r5 = r5 - r0
            double r0 = (double) r5
            r2 = 4598175219545276416(0x3fd0000000000000, double:0.25)
            double r0 = r0 * r2
            int r5 = (int) r0
            r4.drawCenterContentStart = r5
            goto L68
        L49:
            int r5 = r4.measuredWidth
            int r0 = r0.width()
            int r5 = r5 - r0
            double r0 = (double) r5
            r2 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            double r0 = r0 * r2
            int r5 = (int) r0
            r4.drawCenterContentStart = r5
            goto L68
        L58:
            int r5 = r4.measuredWidth
            int r0 = r0.width()
            int r5 = r5 - r0
            float r0 = r4.CENTER_CONTENT_OFFSET
            int r0 = (int) r0
            int r5 = r5 - r0
            r4.drawCenterContentStart = r5
            goto L68
        L66:
            r4.drawCenterContentStart = r3
        L68:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.c8gcR6(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void cgAB22(java.lang.String r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            android.graphics.Paint r1 = r4.paintOuterText
            int r2 = r5.length()
            r3 = 0
            r1.getTextBounds(r5, r3, r2, r0)
            int r5 = r4.mGravity
            r1 = 3
            if (r5 == r1) goto L66
            r1 = 5
            if (r5 == r1) goto L58
            r1 = 17
            if (r5 == r1) goto L21
            goto L68
        L21:
            boolean r5 = r4.isOptions
            if (r5 != 0) goto L49
            java.lang.String r5 = r4.label
            if (r5 == 0) goto L49
            java.lang.String r1 = "nU4"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L49
            boolean r5 = r4.isCenterLabel
            if (r5 != 0) goto L3a
            goto L49
        L3a:
            int r5 = r4.measuredWidth
            int r0 = r0.width()
            int r5 = r5 - r0
            double r0 = (double) r5
            r2 = 4598175219545276416(0x3fd0000000000000, double:0.25)
            double r0 = r0 * r2
            int r5 = (int) r0
            r4.drawOutContentStart = r5
            goto L68
        L49:
            int r5 = r4.measuredWidth
            int r0 = r0.width()
            int r5 = r5 - r0
            double r0 = (double) r5
            r2 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            double r0 = r0 * r2
            int r5 = (int) r0
            r4.drawOutContentStart = r5
            goto L68
        L58:
            int r5 = r4.measuredWidth
            int r0 = r0.width()
            int r5 = r5 - r0
            float r0 = r4.CENTER_CONTENT_OFFSET
            int r0 = (int) r0
            int r5 = r5 - r0
            r4.drawOutContentStart = r5
            goto L68
        L66:
            r4.drawOutContentStart = r3
        L68:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.cgAB22(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void egX283() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r3.paintOuterText = r0
            int r1 = r3.textColorOut
            r0.setColor(r1)
            android.graphics.Paint r0 = r3.paintOuterText
            r1 = 1
            r0.setAntiAlias(r1)
            android.graphics.Paint r0 = r3.paintOuterText
            android.graphics.Typeface r2 = r3.typeface
            r0.setTypeface(r2)
            android.graphics.Paint r0 = r3.paintOuterText
            int r2 = r3.textSize
            float r2 = (float) r2
            r0.setTextSize(r2)
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r3.paintCenterText = r0
            int r2 = r3.textColorCenter
            r0.setColor(r2)
            android.graphics.Paint r0 = r3.paintCenterText
            r0.setAntiAlias(r1)
            android.graphics.Paint r0 = r3.paintCenterText
            r2 = 1066192077(0x3f8ccccd, float:1.1)
            r0.setTextScaleX(r2)
            android.graphics.Paint r0 = r3.paintCenterText
            android.graphics.Typeface r2 = r3.typeface
            r0.setTypeface(r2)
            android.graphics.Paint r0 = r3.paintCenterText
            int r2 = r3.textSize
            float r2 = (float) r2
            r0.setTextSize(r2)
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r3.paintIndicator = r0
            int r2 = r3.dividerColor
            r0.setColor(r2)
            android.graphics.Paint r0 = r3.paintIndicator
            r0.setAntiAlias(r1)
            r0 = 0
            r3.setLayerType(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.egX283():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.String getContentText(java.lang.Object r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 != 0) goto Le
            java.lang.String r2 = "nUH"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            return r2
        Le:
            boolean r0 = r2 instanceof vUK9P3.ybNBA8.rfmLI9.mNUec0
            if (r0 == 0) goto L19
            vUK9P3.ybNBA8.rfmLI9.mNUec0 r2 = (vUK9P3.ybNBA8.rfmLI9.mNUec0) r2
            java.lang.String r2 = r2.getPickerViewText()
            return r2
        L19:
            boolean r0 = r2 instanceof java.lang.Integer
            if (r0 == 0) goto L28
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            java.lang.String r2 = r1.kmkLe8(r2)
            return r2
        L28:
            java.lang.String r2 = r2.toString()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.getContentText(java.lang.Object):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void hHnZz9() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.ybNBA8.nrbxh9.r5A1b2 r0 = r5.adapter
            if (r0 != 0) goto La
            return
        La:
            r5.wHbe37()
            float r0 = r5.itemHeight
            int r1 = r5.itemsVisible
            int r1 = r1 + (-1)
            float r1 = (float) r1
            float r0 = r0 * r1
            int r0 = (int) r0
            int r1 = r0 * 2
            double r1 = (double) r1
            r3 = 4614256656552045848(0x400921fb54442d18, double:3.141592653589793)
            double r1 = r1 / r3
            int r1 = (int) r1
            r5.measuredHeight = r1
            double r0 = (double) r0
            double r0 = r0 / r3
            int r0 = (int) r0
            r5.radius = r0
            int r0 = r5.widthMeasureSpec
            int r0 = android.view.View.MeasureSpec.getSize(r0)
            r5.measuredWidth = r0
            int r0 = r5.measuredHeight
            float r1 = (float) r0
            float r2 = r5.itemHeight
            float r1 = r1 - r2
            r3 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r3
            r5.firstLineY = r1
            float r0 = (float) r0
            float r0 = r0 + r2
            float r0 = r0 / r3
            r5.secondLineY = r0
            int r1 = r5.maxTextHeight
            float r1 = (float) r1
            float r2 = r2 - r1
            float r2 = r2 / r3
            float r0 = r0 - r2
            float r1 = r5.CENTER_CONTENT_OFFSET
            float r0 = r0 - r1
            r5.centerY = r0
            int r0 = r5.initPosition
            r1 = -1
            if (r0 != r1) goto L63
            boolean r0 = r5.isLoop
            if (r0 == 0) goto L60
            vUK9P3.ybNBA8.nrbxh9.r5A1b2 r0 = r5.adapter
            int r0 = r0.getItemsCount()
            int r0 = r0 + 1
            int r0 = r0 / 2
            r5.initPosition = r0
            goto L63
        L60:
            r0 = 0
            r5.initPosition = r0
        L63:
            int r0 = r5.initPosition
            r5.preCurrentIndex = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.hHnZz9():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void jNBLY6() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r3.lineSpacingMultiplier
            r1 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 >= 0) goto L10
            r3.lineSpacingMultiplier = r1
            goto L18
        L10:
            r1 = 1082130432(0x40800000, float:4.0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L18
            r3.lineSpacingMultiplier = r1
        L18:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.jNBLY6():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.String kmkLe8(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 < 0) goto L10
            r0 = 10
            if (r2 >= r0) goto L10
            java.lang.String[] r0 = vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.TIME_NUM
            r2 = r0[r2]
            goto L14
        L10:
            java.lang.String r2 = java.lang.String.valueOf(r2)
        L14:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.kmkLe8(int):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void tgJq12(android.content.Context r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.context = r3
            vUK9P3.ybNBA8.fGRBV0.nB92k1 r0 = new vUK9P3.ybNBA8.fGRBV0.nB92k1
            r0.<init>(r2)
            r2.handler = r0
            android.view.GestureDetector r0 = new android.view.GestureDetector
            vUK9P3.ybNBA8.tesxu8.xkKID4 r1 = new vUK9P3.ybNBA8.tesxu8.xkKID4
            r1.<init>(r2)
            r0.<init>(r3, r1)
            r2.gestureDetector = r0
            r3 = 0
            r0.setIsLongpressEnabled(r3)
            r3 = 1
            r2.isLoop = r3
            r3 = 0
            r2.totalScrollY = r3
            r3 = -1
            r2.initPosition = r3
            r2.egX283()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.tgJq12(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int vsk7g2(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 >= 0) goto L13
            vUK9P3.ybNBA8.nrbxh9.r5A1b2 r0 = r1.adapter
            int r0 = r0.getItemsCount()
            int r2 = r2 + r0
            int r2 = r1.vsk7g2(r2)
            goto L28
        L13:
            vUK9P3.ybNBA8.nrbxh9.r5A1b2 r0 = r1.adapter
            int r0 = r0.getItemsCount()
            int r0 = r0 + (-1)
            if (r2 <= r0) goto L28
            vUK9P3.ybNBA8.nrbxh9.r5A1b2 r0 = r1.adapter
            int r0 = r0.getItemsCount()
            int r2 = r2 - r0
            int r2 = r1.vsk7g2(r2)
        L28:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.vsk7g2(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void wHbe37() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r1 = 0
            r2 = r1
        Lc:
            vUK9P3.ybNBA8.nrbxh9.r5A1b2 r3 = r6.adapter
            int r3 = r3.getItemsCount()
            if (r2 >= r3) goto L34
            vUK9P3.ybNBA8.nrbxh9.r5A1b2 r3 = r6.adapter
            java.lang.Object r3 = r3.getItem(r2)
            java.lang.String r3 = r6.getContentText(r3)
            android.graphics.Paint r4 = r6.paintCenterText
            int r5 = r3.length()
            r4.getTextBounds(r3, r1, r5, r0)
            int r3 = r0.width()
            int r4 = r6.maxTextWidth
            if (r3 <= r4) goto L31
            r6.maxTextWidth = r3
        L31:
            int r2 = r2 + 1
            goto Lc
        L34:
            android.graphics.Paint r2 = r6.paintCenterText
            java.lang.String r3 = "nUK"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r4 = 2
            r2.getTextBounds(r3, r1, r4, r0)
            int r0 = r0.height()
            int r0 = r0 + r4
            r6.maxTextHeight = r0
            float r1 = r6.lineSpacingMultiplier
            float r0 = (float) r0
            float r1 = r1 * r0
            r6.itemHeight = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.wHbe37():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void wY5jV8(java.lang.String r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            android.graphics.Paint r1 = r5.paintCenterText
            int r2 = r6.length()
            r3 = 0
            r1.getTextBounds(r6, r3, r2, r0)
            int r1 = r0.width()
            int r2 = r5.textSize
        L1a:
            int r4 = r5.measuredWidth
            if (r1 <= r4) goto L34
            int r2 = r2 + (-1)
            android.graphics.Paint r1 = r5.paintCenterText
            float r4 = (float) r2
            r1.setTextSize(r4)
            android.graphics.Paint r1 = r5.paintCenterText
            int r4 = r6.length()
            r1.getTextBounds(r6, r3, r4, r0)
            int r1 = r0.width()
            goto L1a
        L34:
            android.graphics.Paint r6 = r5.paintOuterText
            float r0 = (float) r2
            r6.setTextSize(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.wY5jV8(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void y3SGv2(float r6, float r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.textXOffset
            r1 = -1
            r2 = 1
            if (r0 <= 0) goto Ld
            r0 = r2
            goto L12
        Ld:
            if (r0 >= 0) goto L11
            r0 = r1
            goto L12
        L11:
            r0 = 0
        L12:
            android.graphics.Paint r3 = r5.paintOuterText
            r4 = 0
            int r4 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r4 <= 0) goto L1a
            goto L1b
        L1a:
            r1 = r2
        L1b:
            int r0 = r0 * r1
            float r0 = (float) r0
            r1 = 1056964608(0x3f000000, float:0.5)
            float r0 = r0 * r1
            float r0 = r0 * r6
            r3.setTextSkewX(r0)
            boolean r6 = r5.isAlphaGradient
            if (r6 == 0) goto L36
            float r6 = java.lang.Math.abs(r7)
            r7 = 1119092736(0x42b40000, float:90.0)
            float r6 = r7 - r6
            float r6 = r6 / r7
            r7 = 1132396544(0x437f0000, float:255.0)
            float r6 = r6 * r7
            int r6 = (int) r6
            goto L38
        L36:
            r6 = 255(0xff, float:3.57E-43)
        L38:
            android.graphics.Paint r7 = r5.paintOuterText
            r7.setAlpha(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.y3SGv2(float, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void cancelFuture() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.ScheduledFuture<?> r0 = r2.mFuture
            if (r0 == 0) goto L18
            boolean r0 = r0.isCancelled()
            if (r0 != 0) goto L18
            java.util.concurrent.ScheduledFuture<?> r0 = r2.mFuture
            r1 = 1
            r0.cancel(r1)
            r0 = 0
            r2.mFuture = r0
        L18:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.cancelFuture():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final vUK9P3.ybNBA8.nrbxh9.r5A1b2 getAdapter() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.ybNBA8.nrbxh9.r5A1b2 r0 = r1.adapter
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.getAdapter():vUK9P3.ybNBA8.nrbxh9.r5A1b2");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final int getCurrentItem() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.ybNBA8.nrbxh9.r5A1b2 r0 = r3.adapter
            r1 = 0
            if (r0 != 0) goto Lb
            return r1
        Lb:
            boolean r2 = r3.isLoop
            if (r2 == 0) goto L3b
            int r2 = r3.selectedItem
            if (r2 < 0) goto L19
            int r0 = r0.getItemsCount()
            if (r2 < r0) goto L3b
        L19:
            int r0 = r3.selectedItem
            int r0 = java.lang.Math.abs(r0)
            vUK9P3.ybNBA8.nrbxh9.r5A1b2 r2 = r3.adapter
            int r2 = r2.getItemsCount()
            int r0 = r0 - r2
            int r0 = java.lang.Math.abs(r0)
            vUK9P3.ybNBA8.nrbxh9.r5A1b2 r2 = r3.adapter
            int r2 = r2.getItemsCount()
            int r2 = r2 + (-1)
            int r0 = java.lang.Math.min(r0, r2)
            int r0 = java.lang.Math.max(r1, r0)
            return r0
        L3b:
            int r0 = r3.selectedItem
            vUK9P3.ybNBA8.nrbxh9.r5A1b2 r2 = r3.adapter
            int r2 = r2.getItemsCount()
            int r2 = r2 + (-1)
            int r0 = java.lang.Math.min(r0, r2)
            int r0 = java.lang.Math.max(r1, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.getCurrentItem():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View
    public android.os.Handler getHandler() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Handler r0 = r1.handler
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.getHandler():android.os.Handler");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getInitPosition() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.initPosition
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.getInitPosition():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getItemHeight() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.itemHeight
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.getItemHeight():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getItemsCount() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.ybNBA8.nrbxh9.r5A1b2 r0 = r1.adapter
            if (r0 == 0) goto Le
            int r0 = r0.getItemsCount()
            goto Lf
        Le:
            r0 = 0
        Lf:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.getItemsCount():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getTextWidth(android.graphics.Paint r6, java.lang.String r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r7 == 0) goto L27
            int r1 = r7.length()
            if (r1 <= 0) goto L27
            int r1 = r7.length()
            float[] r2 = new float[r1]
            r6.getTextWidths(r7, r2)
            r6 = r0
        L18:
            if (r0 >= r1) goto L26
            r7 = r2[r0]
            double r3 = (double) r7
            double r3 = java.lang.Math.ceil(r3)
            int r7 = (int) r3
            int r6 = r6 + r7
            int r0 = r0 + 1
            goto L18
        L26:
            r0 = r6
        L27:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.getTextWidth(android.graphics.Paint, java.lang.String):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getTotalScrollY() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.totalScrollY
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.getTotalScrollY():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void isCenterLabel(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.isCenterLabel = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.isCenterLabel(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isLoop() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isLoop
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.isLoop():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View
    protected void onDraw(android.graphics.Canvas r18) {
        /*
            Method dump skipped, instruction units count: 868
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.onDraw(android.graphics.Canvas):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void onItemSelected() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.ybNBA8.tesxu8.pfqPd3 r0 = r3.onItemSelectedListener
            if (r0 == 0) goto L13
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$1 r0 = new vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$1
            r0.<init>(r3)
            r1 = 200(0xc8, double:9.9E-322)
            r3.postDelayed(r0, r1)
        L13:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.onItemSelected():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View
    protected void onMeasure(int r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.widthMeasureSpec = r2
            r1.hHnZz9()
            int r2 = r1.measuredWidth
            int r3 = r1.measuredHeight
            r1.setMeasuredDimension(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.onMeasure(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View
    public boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.GestureDetector r0 = r8.gestureDetector
            boolean r0 = r0.onTouchEvent(r9)
            int r1 = r8.initPosition
            int r1 = -r1
            float r1 = (float) r1
            float r2 = r8.itemHeight
            float r1 = r1 * r2
            vUK9P3.ybNBA8.nrbxh9.r5A1b2 r2 = r8.adapter
            int r2 = r2.getItemsCount()
            r3 = 1
            int r2 = r2 - r3
            int r4 = r8.initPosition
            int r2 = r2 - r4
            float r2 = (float) r2
            float r4 = r8.itemHeight
            float r2 = r2 * r4
            int r4 = r9.getAction()
            if (r4 == 0) goto La7
            r5 = 2
            if (r4 == r5) goto L72
            if (r0 != 0) goto Lb6
            float r0 = r9.getY()
            int r1 = r8.radius
            float r2 = (float) r1
            float r2 = r2 - r0
            float r0 = (float) r1
            float r2 = r2 / r0
            double r0 = (double) r2
            double r0 = java.lang.Math.acos(r0)
            int r2 = r8.radius
            double r6 = (double) r2
            double r0 = r0 * r6
            float r2 = r8.itemHeight
            r4 = 1073741824(0x40000000, float:2.0)
            float r4 = r2 / r4
            double r6 = (double) r4
            double r0 = r0 + r6
            double r6 = (double) r2
            double r0 = r0 / r6
            int r0 = (int) r0
            float r1 = r8.totalScrollY
            float r1 = r1 % r2
            float r1 = r1 + r2
            float r1 = r1 % r2
            int r4 = r8.itemsVisible
            int r4 = r4 / r5
            int r0 = r0 - r4
            float r0 = (float) r0
            float r0 = r0 * r2
            float r0 = r0 - r1
            int r0 = (int) r0
            r8.mOffset = r0
            long r0 = java.lang.System.currentTimeMillis()
            long r4 = r8.startTime
            long r0 = r0 - r4
            r4 = 120(0x78, double:5.93E-322)
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 <= 0) goto L6c
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$s9LJo7 r0 = vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.s9LJo7.DAGGLE
            r8.smoothScroll(r0)
            goto Lb6
        L6c:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$s9LJo7 r0 = vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.s9LJo7.CLICK
            r8.smoothScroll(r0)
            goto Lb6
        L72:
            float r0 = r8.previousY
            float r4 = r9.getRawY()
            float r0 = r0 - r4
            float r4 = r9.getRawY()
            r8.previousY = r4
            float r4 = r8.totalScrollY
            float r4 = r4 + r0
            r8.totalScrollY = r4
            boolean r5 = r8.isLoop
            if (r5 != 0) goto Lb6
            float r5 = r8.itemHeight
            r6 = 1048576000(0x3e800000, float:0.25)
            float r7 = r5 * r6
            float r7 = r4 - r7
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            r7 = 0
            if (r1 >= 0) goto L99
            int r1 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r1 < 0) goto La3
        L99:
            float r5 = r5 * r6
            float r5 = r5 + r4
            int r1 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r1 <= 0) goto Lb6
            int r1 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r1 <= 0) goto Lb6
        La3:
            float r4 = r4 - r0
            r8.totalScrollY = r4
            goto Lbf
        La7:
            long r0 = java.lang.System.currentTimeMillis()
            r8.startTime = r0
            r8.cancelFuture()
            float r0 = r9.getRawY()
            r8.previousY = r0
        Lb6:
            int r9 = r9.getAction()
            if (r9 == 0) goto Lbf
            r8.invalidate()
        Lbf:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void scrollBy(float r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r7.cancelFuture()
            java.util.concurrent.ScheduledExecutorService r0 = r7.mExecutor
            vUK9P3.ybNBA8.fGRBV0.nZ6G38 r1 = new vUK9P3.ybNBA8.fGRBV0.nZ6G38
            r1.<init>(r7, r8)
            r4 = 5
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.MILLISECONDS
            r2 = 0
            java.util.concurrent.ScheduledFuture r8 = r0.scheduleWithFixedDelay(r1, r2, r4, r6)
            r7.mFuture = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.scrollBy(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void setAdapter(vUK9P3.ybNBA8.nrbxh9.r5A1b2 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.adapter = r2
            r1.hHnZz9()
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.setAdapter(vUK9P3.ybNBA8.nrbxh9.r5A1b2):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setAlphaGradient(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.isAlphaGradient = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.setAlphaGradient(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void setCurrentItem(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.selectedItem = r2
            r1.initPosition = r2
            r2 = 0
            r1.totalScrollY = r2
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.setCurrentItem(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void setCyclic(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.isLoop = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.setCyclic(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setDividerColor(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.dividerColor = r2
            android.graphics.Paint r0 = r1.paintIndicator
            r0.setColor(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.setDividerColor(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setDividerType(vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.lABk78 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.dividerType = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.setDividerType(vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$lABk78):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setDividerWidth(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.dividerWidth = r2
            android.graphics.Paint r0 = r1.paintIndicator
            float r2 = (float) r2
            r0.setStrokeWidth(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.setDividerWidth(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setGravity(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mGravity = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.setGravity(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setIsOptions(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.isOptions = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.setIsOptions(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setItemsVisibleCount(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2 % 2
            if (r0 != 0) goto Lb
            int r2 = r2 + 1
        Lb:
            int r2 = r2 + 2
            r1.itemsVisible = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.setItemsVisibleCount(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setLabel(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.label = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.setLabel(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setLineSpacingMultiplier(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto Lf
            r1.lineSpacingMultiplier = r2
            r1.jNBLY6()
        Lf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.setLineSpacingMultiplier(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void setOnItemSelectedListener(vUK9P3.ybNBA8.tesxu8.pfqPd3 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.onItemSelectedListener = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.setOnItemSelectedListener(vUK9P3.ybNBA8.tesxu8.pfqPd3):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextColorCenter(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.textColorCenter = r2
            android.graphics.Paint r0 = r1.paintCenterText
            r0.setColor(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.setTextColorCenter(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextColorOut(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.textColorOut = r2
            android.graphics.Paint r0 = r1.paintOuterText
            r0.setColor(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.setTextColorOut(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void setTextSize(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L28
            android.content.Context r0 = r1.context
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.density
            float r0 = r0 * r2
            int r2 = (int) r0
            r1.textSize = r2
            android.graphics.Paint r0 = r1.paintOuterText
            float r2 = (float) r2
            r0.setTextSize(r2)
            android.graphics.Paint r2 = r1.paintCenterText
            int r0 = r1.textSize
            float r0 = (float) r0
            r2.setTextSize(r0)
        L28:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.setTextSize(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextXOffset(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.textXOffset = r2
            if (r2 == 0) goto L10
            android.graphics.Paint r2 = r1.paintCenterText
            r0 = 1065353216(0x3f800000, float:1.0)
            r2.setTextScaleX(r0)
        L10:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.setTextXOffset(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTotalScrollY(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.totalScrollY = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.setTotalScrollY(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void setTypeface(android.graphics.Typeface r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.typeface = r2
            android.graphics.Paint r0 = r1.paintOuterText
            r0.setTypeface(r2)
            android.graphics.Paint r2 = r1.paintCenterText
            android.graphics.Typeface r0 = r1.typeface
            r2.setTypeface(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.setTypeface(android.graphics.Typeface):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void smoothScroll(vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.s9LJo7 r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r7.cancelFuture()
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$s9LJo7 r0 = vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.s9LJo7.FLING
            if (r8 == r0) goto L10
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$s9LJo7 r0 = vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.s9LJo7.DAGGLE
            if (r8 != r0) goto L2c
        L10:
            float r8 = r7.totalScrollY
            float r0 = r7.itemHeight
            float r8 = r8 % r0
            float r8 = r8 + r0
            float r8 = r8 % r0
            int r8 = (int) r8
            r7.mOffset = r8
            float r1 = (float) r8
            r2 = 1073741824(0x40000000, float:2.0)
            float r2 = r0 / r2
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 <= 0) goto L29
            float r8 = (float) r8
            float r0 = r0 - r8
            int r8 = (int) r0
            r7.mOffset = r8
            goto L2c
        L29:
            int r8 = -r8
            r7.mOffset = r8
        L2c:
            java.util.concurrent.ScheduledExecutorService r0 = r7.mExecutor
            vUK9P3.ybNBA8.fGRBV0.o4Am16 r1 = new vUK9P3.ybNBA8.fGRBV0.o4Am16
            int r8 = r7.mOffset
            r1.<init>(r7, r8)
            r4 = 10
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.MILLISECONDS
            r2 = 0
            java.util.concurrent.ScheduledFuture r8 = r0.scheduleWithFixedDelay(r1, r2, r4, r6)
            r7.mFuture = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.smoothScroll(vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$s9LJo7):void");
    }
}
