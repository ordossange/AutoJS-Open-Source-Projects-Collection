package vUK9P3.cpB543.pWL1t3.soKyB0;

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.List;
import vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55;

/* JADX INFO: loaded from: classes.dex */
public class i7fUO3 extends FrameLayout {
    private static final int DEFAULT_SCRIM_COLOR = -1728053248;
    private static final float DEFAULT_SCROLL_THRESHOLD = 0.3f;
    public static final int EDGE_ALL = 11;
    public static final int EDGE_BOTTOM = 8;
    private static final int[] EDGE_FLAGS;
    public static final int EDGE_LEFT = 1;
    public static final int EDGE_RIGHT = 2;
    private static final int FULL_ALPHA = 255;
    private static final int MIN_FLING_VELOCITY = 400;
    private static final int OVERSCROLL_DISTANCE = 10;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_IDLE = 0;
    public static final int STATE_SETTLING = 2;
    private boolean isFull;
    private Activity mActivity;
    private int mContentLeft;
    private int mContentTop;
    private View mContentView;
    private sNDy55 mDragHelper;
    private int mEdgeFlag;
    private boolean mEnable;
    private boolean mInLayout;
    private List<jir2Q2> mListeners;
    private int mScrimColor;
    private float mScrimOpacity;
    private float mScrollPercent;
    private float mScrollThreshold;
    private Drawable mShadowBottom;
    private Drawable mShadowLeft;
    private Drawable mShadowRight;
    private Rect mTmpRect;
    private int mTrackingEdge;

    public interface jir2Q2 {
        void onEdgeTouch(int i);

        void onScrollOverThreshold();

        void onScrollStateChange(int i, float f);
    }

    private class tPd4z4 extends sNDy55.havKA1 {
        private boolean mIsScrollOverValid;
        final /* synthetic */ i7fUO3 this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private tPd4z4(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.this$0 = r2
                r1.<init>()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.tPd4z4.<init>(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ tPd4z4(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r2, vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.AnonymousClass1 r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.tPd4z4.<init>(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3, vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.havKA1
        public int clampViewPositionHorizontal(android.view.View r2, int r3, int r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r4 = r1.this$0
                int r4 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$300(r4)
                r4 = r4 & 1
                r0 = 0
                if (r4 == 0) goto L1d
                int r2 = r2.getWidth()
                int r3 = java.lang.Math.max(r3, r0)
                int r0 = java.lang.Math.min(r2, r3)
                goto L34
            L1d:
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r4 = r1.this$0
                int r4 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$300(r4)
                r4 = r4 & 2
                if (r4 == 0) goto L34
                int r2 = r2.getWidth()
                int r2 = -r2
                int r2 = java.lang.Math.max(r3, r2)
                int r0 = java.lang.Math.min(r0, r2)
            L34:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.tPd4z4.clampViewPositionHorizontal(android.view.View, int, int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.havKA1
        public int clampViewPositionVertical(android.view.View r2, int r3, int r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r4 = r1.this$0
                int r4 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$300(r4)
                r4 = r4 & 8
                r0 = 0
                if (r4 == 0) goto L1d
                int r2 = r2.getHeight()
                int r2 = -r2
                int r2 = java.lang.Math.max(r3, r2)
                int r0 = java.lang.Math.min(r0, r2)
            L1d:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.tPd4z4.clampViewPositionVertical(android.view.View, int, int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.havKA1
        public int getViewHorizontalDragRange(android.view.View r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r2 = r1.this$0
                int r2 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$100(r2)
                r2 = r2 & 3
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.tPd4z4.getViewHorizontalDragRange(android.view.View):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.havKA1
        public int getViewVerticalDragRange(android.view.View r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r2 = r1.this$0
                int r2 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$100(r2)
                r2 = r2 & 8
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.tPd4z4.getViewVerticalDragRange(android.view.View):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.havKA1
        public void onViewDragStateChanged(int r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                super.onViewDragStateChanged(r4)
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r0 = r3.this$0
                java.util.List r0 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$400(r0)
                if (r0 == 0) goto L3c
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r0 = r3.this$0
                java.util.List r0 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$400(r0)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L3c
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r0 = r3.this$0
                java.util.List r0 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$400(r0)
                java.util.Iterator r0 = r0.iterator()
            L26:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L3c
                java.lang.Object r1 = r0.next()
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3$jir2Q2 r1 = (vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.jir2Q2) r1
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r2 = r3.this$0
                float r2 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$500(r2)
                r1.onScrollStateChange(r4, r2)
                goto L26
            L3c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.tPd4z4.onViewDragStateChanged(int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.havKA1
        public void onViewPositionChanged(android.view.View r3, int r4, int r5, int r6, int r7) {
            /*
                Method dump skipped, instruction units count: 378
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.tPd4z4.onViewPositionChanged(android.view.View, int, int, int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.havKA1
        public void onViewReleased(android.view.View r6, float r7, float r8) {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r6.getWidth()
                int r6 = r6.getHeight()
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r1 = r5.this$0
                int r1 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$300(r1)
                r1 = r1 & 1
                r2 = 0
                r3 = 0
                if (r1 == 0) goto L43
                int r6 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
                if (r6 > 0) goto L32
                if (r6 != 0) goto L30
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r6 = r5.this$0
                float r6 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$500(r6)
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r7 = r5.this$0
                float r7 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$1200(r7)
                int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
                if (r6 <= 0) goto L30
                goto L32
            L30:
                r0 = r3
                goto L3f
            L32:
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r6 = r5.this$0
                android.graphics.drawable.Drawable r6 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$700(r6)
                int r6 = r6.getIntrinsicWidth()
                int r0 = r0 + r6
                int r0 = r0 + 10
            L3f:
                r6 = r3
                r3 = r0
                goto Lac
            L43:
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r1 = r5.this$0
                int r1 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$300(r1)
                r1 = r1 & 2
                if (r1 == 0) goto L7a
                int r6 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
                if (r6 < 0) goto L68
                int r6 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
                if (r6 != 0) goto L66
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r6 = r5.this$0
                float r6 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$500(r6)
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r7 = r5.this$0
                float r7 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$1200(r7)
                int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
                if (r6 <= 0) goto L66
                goto L68
            L66:
                r6 = r3
                goto L76
            L68:
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r6 = r5.this$0
                android.graphics.drawable.Drawable r6 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$700(r6)
                int r6 = r6.getIntrinsicWidth()
                int r0 = r0 + r6
                int r0 = r0 + 10
                int r6 = -r0
            L76:
                r4 = r3
                r3 = r6
                r6 = r4
                goto Lac
            L7a:
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r7 = r5.this$0
                int r7 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$300(r7)
                r7 = r7 & 8
                if (r7 == 0) goto Lab
                int r7 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
                if (r7 < 0) goto L9c
                int r7 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
                if (r7 != 0) goto Lab
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r7 = r5.this$0
                float r7 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$500(r7)
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r8 = r5.this$0
                float r8 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$1200(r8)
                int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
                if (r7 <= 0) goto Lab
            L9c:
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r7 = r5.this$0
                android.graphics.drawable.Drawable r7 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$900(r7)
                int r7 = r7.getIntrinsicHeight()
                int r6 = r6 + r7
                int r6 = r6 + 10
                int r6 = -r6
                goto Lac
            Lab:
                r6 = r3
            Lac:
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r7 = r5.this$0
                vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55 r7 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$200(r7)
                r7.settleCapturedViewAt(r3, r6)
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r6 = r5.this$0
                r6.invalidate()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.tPd4z4.onViewReleased(android.view.View, float, float):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.havKA1
        public boolean tryCaptureView(android.view.View r7, int r8) {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r7 = r6.this$0
                vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55 r7 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$200(r7)
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r0 = r6.this$0
                int r0 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$100(r0)
                boolean r7 = r7.isEdgeTouched(r0, r8)
                r0 = 8
                r1 = 2
                r2 = 1
                if (r7 == 0) goto L86
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r3 = r6.this$0
                vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55 r3 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$200(r3)
                boolean r3 = r3.isEdgeTouched(r2, r8)
                if (r3 == 0) goto L2d
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r3 = r6.this$0
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$302(r3, r2)
                goto L50
            L2d:
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r3 = r6.this$0
                vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55 r3 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$200(r3)
                boolean r3 = r3.isEdgeTouched(r1, r8)
                if (r3 == 0) goto L3f
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r3 = r6.this$0
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$302(r3, r1)
                goto L50
            L3f:
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r3 = r6.this$0
                vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55 r3 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$200(r3)
                boolean r3 = r3.isEdgeTouched(r0, r8)
                if (r3 == 0) goto L50
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r3 = r6.this$0
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$302(r3, r0)
            L50:
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r3 = r6.this$0
                java.util.List r3 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$400(r3)
                if (r3 == 0) goto L84
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r3 = r6.this$0
                java.util.List r3 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$400(r3)
                boolean r3 = r3.isEmpty()
                if (r3 != 0) goto L84
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r3 = r6.this$0
                java.util.List r3 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$400(r3)
                java.util.Iterator r3 = r3.iterator()
            L6e:
                boolean r4 = r3.hasNext()
                if (r4 == 0) goto L84
                java.lang.Object r4 = r3.next()
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3$jir2Q2 r4 = (vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.jir2Q2) r4
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r5 = r6.this$0
                int r5 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$300(r5)
                r4.onEdgeTouch(r5)
                goto L6e
            L84:
                r6.mIsScrollOverValid = r2
            L86:
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r3 = r6.this$0
                int r3 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$100(r3)
                if (r3 == r2) goto Lb7
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r3 = r6.this$0
                int r3 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$100(r3)
                if (r3 != r1) goto L97
                goto Lb7
            L97:
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r1 = r6.this$0
                int r1 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$100(r1)
                if (r1 != r0) goto Laa
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r0 = r6.this$0
                vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55 r0 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$200(r0)
                boolean r8 = r0.checkTouchSlop(r2, r8)
                goto Lc1
            Laa:
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r8 = r6.this$0
                int r8 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$100(r8)
                r0 = 11
                if (r8 != r0) goto Lb5
                goto Lc2
            Lb5:
                r2 = 0
                goto Lc2
            Lb7:
                vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r0 = r6.this$0
                vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55 r0 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$200(r0)
                boolean r8 = r0.checkTouchSlop(r1, r8)
            Lc1:
                r2 = r2 ^ r8
            Lc2:
                r7 = r7 & r2
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.tPd4z4.tryCaptureView(android.view.View, int):boolean");
        }
    }

    public interface uVXTH1 extends jir2Q2 {
        void onContentViewSwipedBack();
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
            r0 = 8
            r1 = 11
            r2 = 1
            r3 = 2
            int[] r0 = new int[]{r2, r3, r0, r1}
            vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.EDGE_FLAGS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public i7fUO3(android.content.Context r4, android.util.AttributeSet r5, int r6, boolean r7) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>(r4, r5)
            r0 = 1050253722(0x3e99999a, float:0.3)
            r3.mScrollThreshold = r0
            r0 = 1
            r3.mEnable = r0
            r1 = -1728053248(0xffffffff99000000, float:-6.617445E-24)
            r3.mScrimColor = r1
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r3.mTmpRect = r1
            r1 = 0
            if (r7 == 0) goto L2a
            vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3$tPd4z4 r2 = new vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3$tPd4z4
            r2.<init>(r3, r1)
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55 r7 = vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.create(r3, r2, r7)
            r3.mDragHelper = r7
            goto L35
        L2a:
            vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3$tPd4z4 r7 = new vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3$tPd4z4
            r7.<init>(r3, r1)
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55 r7 = vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55.create(r3, r7)
            r3.mDragHelper = r7
        L35:
            int[] r7 = vUK9P3.cpB543.pWL1t3.R.styleable.SwipeBackLayout
            int r1 = vUK9P3.cpB543.pWL1t3.R.style.SwipeBackLayout
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r7, r6, r1)
            int r5 = vUK9P3.cpB543.pWL1t3.R.styleable.SwipeBackLayout_edge_size
            r6 = -1
            int r5 = r4.getDimensionPixelSize(r5, r6)
            if (r5 <= 0) goto L49
            r3.setEdgeSize(r5)
        L49:
            int[] r5 = vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.EDGE_FLAGS
            int r6 = vUK9P3.cpB543.pWL1t3.R.styleable.SwipeBackLayout_edge_flag
            r7 = 0
            int r6 = r4.getInt(r6, r7)
            r5 = r5[r6]
            r3.setEdgeTrackingEnabled(r5)
            int r5 = vUK9P3.cpB543.pWL1t3.R.styleable.SwipeBackLayout_shadow_left
            int r6 = vUK9P3.cpB543.pWL1t3.R.drawable.bga_sbl_shadow
            int r5 = r4.getResourceId(r5, r6)
            r3.setShadow(r5, r0)
            r4.recycle()
            android.content.res.Resources r4 = r3.getResources()
            android.util.DisplayMetrics r4 = r4.getDisplayMetrics()
            float r4 = r4.density
            r5 = 1137180672(0x43c80000, float:400.0)
            float r4 = r4 * r5
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55 r5 = r3.mDragHelper
            r5.setMinVelocity(r4)
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55 r5 = r3.mDragHelper
            r6 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 * r6
            r5.setMaxVelocity(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.<init>(android.content.Context, android.util.AttributeSet, int, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public i7fUO3(android.content.Context r2, android.util.AttributeSet r3, boolean r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = vUK9P3.cpB543.pWL1t3.R.attr.SwipeBackLayoutStyle
            r1.<init>(r2, r3, r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.<init>(android.content.Context, android.util.AttributeSet, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public i7fUO3(android.content.Context r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.<init>(r2, r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.<init>(android.content.Context, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$100(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1.mEdgeFlag
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$100(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$1002(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mContentLeft = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$1002(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$1102(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mContentTop = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$1102(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ float access$1200(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r1 = r1.mScrollThreshold
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$1200(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55 access$200(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55 r1 = r1.mDragHelper
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$200(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3):vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$300(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1.mTrackingEdge
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$300(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$302(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mTrackingEdge = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$302(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.List access$400(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3$jir2Q2> r1 = r1.mListeners
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$400(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ float access$500(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r1 = r1.mScrollPercent
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$500(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ float access$502(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r1, float r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mScrollPercent = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$502(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3, float):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ android.view.View access$600(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r1 = r1.mContentView
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$600(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3):android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ android.graphics.drawable.Drawable access$700(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.drawable.Drawable r1 = r1.mShadowLeft
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$700(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3):android.graphics.drawable.Drawable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ android.graphics.drawable.Drawable access$800(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.drawable.Drawable r1 = r1.mShadowRight
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$800(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3):android.graphics.drawable.Drawable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ android.graphics.drawable.Drawable access$900(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.drawable.Drawable r1 = r1.mShadowBottom
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.access$900(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3):android.graphics.drawable.Drawable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void drawShadow(android.graphics.Canvas r7, android.view.View r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Rect r0 = r6.mTmpRect
            r8.getHitRect(r0)
            int r8 = r6.mEdgeFlag
            r8 = r8 & 1
            r1 = 1132396544(0x437f0000, float:255.0)
            if (r8 == 0) goto L34
            android.graphics.drawable.Drawable r8 = r6.mShadowLeft
            int r2 = r0.left
            android.graphics.drawable.Drawable r3 = r6.mShadowLeft
            int r3 = r3.getIntrinsicWidth()
            int r2 = r2 - r3
            int r3 = r0.top
            int r4 = r0.left
            int r5 = r0.bottom
            r8.setBounds(r2, r3, r4, r5)
            android.graphics.drawable.Drawable r8 = r6.mShadowLeft
            float r2 = r6.mScrimOpacity
            float r2 = r2 * r1
            int r2 = (int) r2
            r8.setAlpha(r2)
            android.graphics.drawable.Drawable r8 = r6.mShadowLeft
            r8.draw(r7)
        L34:
            int r8 = r6.mEdgeFlag
            r8 = r8 & 2
            if (r8 == 0) goto L5c
            android.graphics.drawable.Drawable r8 = r6.mShadowRight
            int r2 = r0.right
            int r3 = r0.top
            int r4 = r0.right
            android.graphics.drawable.Drawable r5 = r6.mShadowRight
            int r5 = r5.getIntrinsicWidth()
            int r4 = r4 + r5
            int r5 = r0.bottom
            r8.setBounds(r2, r3, r4, r5)
            android.graphics.drawable.Drawable r8 = r6.mShadowRight
            float r2 = r6.mScrimOpacity
            float r2 = r2 * r1
            int r2 = (int) r2
            r8.setAlpha(r2)
            android.graphics.drawable.Drawable r8 = r6.mShadowRight
            r8.draw(r7)
        L5c:
            int r8 = r6.mEdgeFlag
            r8 = r8 & 8
            if (r8 == 0) goto L84
            android.graphics.drawable.Drawable r8 = r6.mShadowBottom
            int r2 = r0.left
            int r3 = r0.bottom
            int r4 = r0.right
            int r0 = r0.bottom
            android.graphics.drawable.Drawable r5 = r6.mShadowBottom
            int r5 = r5.getIntrinsicHeight()
            int r0 = r0 + r5
            r8.setBounds(r2, r3, r4, r0)
            android.graphics.drawable.Drawable r8 = r6.mShadowBottom
            float r0 = r6.mScrimOpacity
            float r0 = r0 * r1
            int r0 = (int) r0
            r8.setAlpha(r0)
            android.graphics.drawable.Drawable r8 = r6.mShadowBottom
            r8.draw(r7)
        L84:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.drawShadow(android.graphics.Canvas, android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void pIY6U0(android.graphics.Canvas r5, android.view.View r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.mScrimColor
            r1 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r1 = r1 & r0
            int r1 = r1 >>> 24
            float r1 = (float) r1
            float r2 = r4.mScrimOpacity
            float r1 = r1 * r2
            int r1 = (int) r1
            int r1 = r1 << 24
            r2 = 16777215(0xffffff, float:2.3509886E-38)
            r0 = r0 & r2
            r0 = r0 | r1
            int r1 = r4.mTrackingEdge
            r2 = r1 & 1
            r3 = 0
            if (r2 == 0) goto L2b
            int r6 = r6.getLeft()
            int r1 = r4.getHeight()
            r5.clipRect(r3, r3, r6, r1)
            goto L56
        L2b:
            r2 = r1 & 2
            if (r2 == 0) goto L3f
            int r6 = r6.getRight()
            int r1 = r4.getRight()
            int r2 = r4.getHeight()
            r5.clipRect(r6, r3, r1, r2)
            goto L56
        L3f:
            r1 = r1 & 8
            if (r1 == 0) goto L56
            int r1 = r6.getLeft()
            int r6 = r6.getBottom()
            int r2 = r4.getRight()
            int r3 = r4.getHeight()
            r5.clipRect(r1, r6, r2, r3)
        L56:
            r5.drawColor(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.pIY6U0(android.graphics.Canvas, android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addSwipeListener(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.jir2Q2 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3$jir2Q2> r0 = r1.mListeners
            if (r0 != 0) goto L10
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mListeners = r0
        L10:
            java.util.List<vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3$jir2Q2> r0 = r1.mListeners
            r0.add(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.addSwipeListener(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3$jir2Q2):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void attachToActivity(android.app.Activity r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.mActivity = r4
            android.content.res.Resources$Theme r0 = r4.getTheme()
            r1 = 16842836(0x1010054, float:2.3693793E-38)
            int[] r1 = new int[]{r1}
            android.content.res.TypedArray r0 = r0.obtainStyledAttributes(r1)
            r1 = 0
            int r2 = r0.getResourceId(r1, r1)
            r0.recycle()
            android.view.Window r0 = r4.getWindow()
            android.view.View r0 = r0.getDecorView()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            android.view.View r1 = r0.getChildAt(r1)
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r1.setBackgroundResource(r2)
            r0.removeView(r1)
            r3.addView(r1)
            r3.setContentView(r1)
            vUK9P3.cpB543.pWL1t3.soKyB0.vfUQH2 r1 = new vUK9P3.cpB543.pWL1t3.soKyB0.vfUQH2
            r1.<init>(r4)
            r3.addSwipeListener(r1)
            r0.addView(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.attachToActivity(android.app.Activity):void");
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
    public void computeScroll() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1065353216(0x3f800000, float:1.0)
            float r1 = r2.mScrollPercent
            float r0 = r0 - r1
            r2.mScrimOpacity = r0
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55 r0 = r2.mDragHelper
            r1 = 1
            boolean r0 = r0.continueSettling(r1)
            if (r0 == 0) goto L18
            androidx.core.view.ViewCompat.postInvalidateOnAnimation(r2)
        L18:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.computeScroll():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup
    protected boolean drawChild(android.graphics.Canvas r3, android.view.View r4, long r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r2.mContentView
            if (r4 != r0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            boolean r5 = super.drawChild(r3, r4, r5)
            float r6 = r2.mScrimOpacity
            r1 = 0
            int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r6 <= 0) goto L27
            if (r0 == 0) goto L27
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55 r6 = r2.mDragHelper
            int r6 = r6.getViewDragState()
            if (r6 == 0) goto L27
            r2.drawShadow(r3, r4)
            r2.pIY6U0(r3, r4)
        L27:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55 getDragHelper() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55 r0 = r1.mDragHelper
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.getDragHelper():vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(android.view.MotionEvent r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.mEnable
            r1 = 0
            if (r0 != 0) goto Lb
            return r1
        Lb:
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55 r0 = r2.mDragHelper     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L12
            boolean r3 = r0.shouldInterceptTouchEvent(r3)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L12
            return r3
        L12:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 1
            r1.mInLayout = r2
            android.view.View r2 = r1.mContentView
            if (r2 == 0) goto L21
            int r3 = r1.mContentLeft
            int r4 = r1.mContentTop
            int r5 = r2.getMeasuredWidth()
            int r5 = r5 + r3
            int r6 = r1.mContentTop
            android.view.View r0 = r1.mContentView
            int r0 = r0.getMeasuredHeight()
            int r6 = r6 + r0
            r2.layout(r3, r4, r5, r6)
        L21:
            r2 = 0
            r1.mInLayout = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.onLayout(boolean, int, int, int, int):void");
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
    public boolean onTouchEvent(android.view.MotionEvent r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mEnable
            if (r0 != 0) goto Lb
            r2 = 0
            return r2
        Lb:
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55 r0 = r1.mDragHelper
            r0.processTouchEvent(r2)
            r2 = 1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void removeSwipeListener(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.jir2Q2 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3$jir2Q2> r0 = r1.mListeners
            if (r0 != 0) goto La
            return
        La:
            r0.remove(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.removeSwipeListener(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3$jir2Q2):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mInLayout
            if (r0 != 0) goto Lc
            super.requestLayout()
        Lc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.requestLayout():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void scrollToFinishActivity() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r5.mContentView
            int r0 = r0.getWidth()
            android.view.View r1 = r5.mContentView
            int r1 = r1.getHeight()
            int r2 = r5.mEdgeFlag
            r3 = r2 & 1
            r4 = 0
            if (r3 == 0) goto L27
            android.graphics.drawable.Drawable r1 = r5.mShadowLeft
            int r1 = r1.getIntrinsicWidth()
            int r0 = r0 + r1
            int r0 = r0 + 10
            r1 = 1
            r5.mTrackingEdge = r1
        L24:
            r1 = r4
            r4 = r0
            goto L4c
        L27:
            r3 = r2 & 2
            if (r3 == 0) goto L39
            int r0 = -r0
            android.graphics.drawable.Drawable r1 = r5.mShadowRight
            int r1 = r1.getIntrinsicWidth()
            int r0 = r0 - r1
            int r0 = r0 + (-10)
            r1 = 2
            r5.mTrackingEdge = r1
            goto L24
        L39:
            r0 = 8
            r2 = r2 & r0
            if (r2 == 0) goto L4b
            int r1 = -r1
            android.graphics.drawable.Drawable r2 = r5.mShadowBottom
            int r2 = r2.getIntrinsicHeight()
            int r1 = r1 - r2
            int r1 = r1 + (-10)
            r5.mTrackingEdge = r0
            goto L4c
        L4b:
            r1 = r4
        L4c:
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55 r0 = r5.mDragHelper
            android.view.View r2 = r5.mContentView
            r0.smoothSlideViewTo(r2, r4, r1)
            r5.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.scrollToFinishActivity():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setContentView(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mContentView = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.setContentView(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setEdgeSize(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55 r0 = r1.mDragHelper
            r0.setEdgeSize(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.setEdgeSize(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setEdgeTrackingEnabled(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mEdgeFlag = r2
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55 r0 = r1.mDragHelper
            r0.setEdgeTrackingEnabled(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.setEdgeTrackingEnabled(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setEnableGesture(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mEnable = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.setEnableGesture(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setScrimColor(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mScrimColor = r2
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.setScrimColor(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setScrollThresHold(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L13
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L13
            r1.mScrollThreshold = r2
            return
        L13:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "npt"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.setScrollThresHold(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setSensitivity(android.content.Context r2, float r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.soKyB0.sNDy55 r0 = r1.mDragHelper
            r0.setSensitivity(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.setSensitivity(android.content.Context, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setShadow(int r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.res.Resources r0 = r1.getResources()
            android.graphics.drawable.Drawable r2 = r0.getDrawable(r2)
            r1.setShadow(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.setShadow(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setShadow(android.graphics.drawable.Drawable r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r3 & 1
            if (r0 == 0) goto Lc
            r1.mShadowLeft = r2
            goto L19
        Lc:
            r0 = r3 & 2
            if (r0 == 0) goto L13
            r1.mShadowRight = r2
            goto L19
        L13:
            r3 = r3 & 8
            if (r3 == 0) goto L19
            r1.mShadowBottom = r2
        L19:
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.setShadow(android.graphics.drawable.Drawable, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @java.lang.Deprecated
    public void setSwipeListener(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.jir2Q2 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.addSwipeListener(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3.setSwipeListener(vUK9P3.cpB543.pWL1t3.soKyB0.i7fUO3$jir2Q2):void");
    }
}
