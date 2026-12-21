package androidx.constraintlayout.helper.widget;

import android.view.View;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class Carousel extends MotionHelper {
    private static final boolean DEBUG = false;
    private static final String TAG = "Carousel";
    public static final int TOUCH_UP_CARRY_ON = 2;
    public static final int TOUCH_UP_IMMEDIATE_STOP = 1;
    private int backwardTransition;
    private float dampening;
    private int emptyViewBehavior;
    private int firstViewReference;
    private int forwardTransition;
    private boolean infiniteCarousel;
    private Adapter mAdapter;
    private int mAnimateTargetDelay;
    private int mIndex;
    int mLastStartId;
    private final ArrayList<View> mList;
    private MotionLayout mMotionLayout;
    private int mPreviousIndex;
    private int mTargetIndex;
    Runnable mUpdateRunnable;
    private int nextState;
    private int previousState;
    private int startIndex;
    private int touchUpMode;
    private float velocityThreshold;

    public interface Adapter {
        int count();

        void onNewItem(int index);

        void populate(View view, int index);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ androidx.constraintlayout.motion.widget.MotionLayout access$000(androidx.constraintlayout.helper.widget.Carousel r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.motion.widget.MotionLayout r1 = r1.mMotionLayout
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Carousel.access$000(androidx.constraintlayout.helper.widget.Carousel):androidx.constraintlayout.motion.widget.MotionLayout");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$100(androidx.constraintlayout.helper.widget.Carousel r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.updateItems()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Carousel.access$100(androidx.constraintlayout.helper.widget.Carousel):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$200(androidx.constraintlayout.helper.widget.Carousel r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1.mIndex
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Carousel.access$200(androidx.constraintlayout.helper.widget.Carousel):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ androidx.constraintlayout.helper.widget.Carousel.Adapter access$300(androidx.constraintlayout.helper.widget.Carousel r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.helper.widget.Carousel$Adapter r1 = r1.mAdapter
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Carousel.access$300(androidx.constraintlayout.helper.widget.Carousel):androidx.constraintlayout.helper.widget.Carousel$Adapter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$400(androidx.constraintlayout.helper.widget.Carousel r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1.touchUpMode
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Carousel.access$400(androidx.constraintlayout.helper.widget.Carousel):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ float access$500(androidx.constraintlayout.helper.widget.Carousel r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r1 = r1.velocityThreshold
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Carousel.access$500(androidx.constraintlayout.helper.widget.Carousel):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ float access$600(androidx.constraintlayout.helper.widget.Carousel r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r1 = r1.dampening
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Carousel.access$600(androidx.constraintlayout.helper.widget.Carousel):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$700(androidx.constraintlayout.helper.widget.Carousel r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1.mPreviousIndex
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Carousel.access$700(androidx.constraintlayout.helper.widget.Carousel):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Carousel(android.content.Context r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>(r3)
            r3 = 0
            r2.mAdapter = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.mList = r3
            r3 = 0
            r2.mPreviousIndex = r3
            r2.mIndex = r3
            r0 = -1
            r2.firstViewReference = r0
            r2.infiniteCarousel = r3
            r2.backwardTransition = r0
            r2.forwardTransition = r0
            r2.previousState = r0
            r2.nextState = r0
            r1 = 1063675494(0x3f666666, float:0.9)
            r2.dampening = r1
            r2.startIndex = r3
            r3 = 4
            r2.emptyViewBehavior = r3
            r3 = 1
            r2.touchUpMode = r3
            r3 = 1073741824(0x40000000, float:2.0)
            r2.velocityThreshold = r3
            r2.mTargetIndex = r0
            r3 = 200(0xc8, float:2.8E-43)
            r2.mAnimateTargetDelay = r3
            r2.mLastStartId = r0
            androidx.constraintlayout.helper.widget.Carousel$1 r3 = new androidx.constraintlayout.helper.widget.Carousel$1
            r3.<init>(r2)
            r2.mUpdateRunnable = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Carousel.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Carousel(android.content.Context r4, android.util.AttributeSet r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>(r4, r5)
            r0 = 0
            r3.mAdapter = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.mList = r0
            r0 = 0
            r3.mPreviousIndex = r0
            r3.mIndex = r0
            r1 = -1
            r3.firstViewReference = r1
            r3.infiniteCarousel = r0
            r3.backwardTransition = r1
            r3.forwardTransition = r1
            r3.previousState = r1
            r3.nextState = r1
            r2 = 1063675494(0x3f666666, float:0.9)
            r3.dampening = r2
            r3.startIndex = r0
            r0 = 4
            r3.emptyViewBehavior = r0
            r0 = 1
            r3.touchUpMode = r0
            r0 = 1073741824(0x40000000, float:2.0)
            r3.velocityThreshold = r0
            r3.mTargetIndex = r1
            r0 = 200(0xc8, float:2.8E-43)
            r3.mAnimateTargetDelay = r0
            r3.mLastStartId = r1
            androidx.constraintlayout.helper.widget.Carousel$1 r0 = new androidx.constraintlayout.helper.widget.Carousel$1
            r0.<init>(r3)
            r3.mUpdateRunnable = r0
            r3.init(r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Carousel.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Carousel(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>(r3, r4, r5)
            r5 = 0
            r2.mAdapter = r5
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r2.mList = r5
            r5 = 0
            r2.mPreviousIndex = r5
            r2.mIndex = r5
            r0 = -1
            r2.firstViewReference = r0
            r2.infiniteCarousel = r5
            r2.backwardTransition = r0
            r2.forwardTransition = r0
            r2.previousState = r0
            r2.nextState = r0
            r1 = 1063675494(0x3f666666, float:0.9)
            r2.dampening = r1
            r2.startIndex = r5
            r5 = 4
            r2.emptyViewBehavior = r5
            r5 = 1
            r2.touchUpMode = r5
            r5 = 1073741824(0x40000000, float:2.0)
            r2.velocityThreshold = r5
            r2.mTargetIndex = r0
            r5 = 200(0xc8, float:2.8E-43)
            r2.mAnimateTargetDelay = r5
            r2.mLastStartId = r0
            androidx.constraintlayout.helper.widget.Carousel$1 r5 = new androidx.constraintlayout.helper.widget.Carousel$1
            r5.<init>(r2)
            r2.mUpdateRunnable = r5
            r2.init(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Carousel.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void init(android.content.Context r4, android.util.AttributeSet r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r5 == 0) goto La2
            int[] r0 = androidx.constraintlayout.widget.R.styleable.Carousel
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r0)
            int r5 = r4.getIndexCount()
            r0 = 0
        L12:
            if (r0 >= r5) goto L9f
            int r1 = r4.getIndex(r0)
            int r2 = androidx.constraintlayout.widget.R.styleable.Carousel_carousel_firstView
            if (r1 != r2) goto L26
            int r2 = r3.firstViewReference
            int r1 = r4.getResourceId(r1, r2)
            r3.firstViewReference = r1
            goto L9b
        L26:
            int r2 = androidx.constraintlayout.widget.R.styleable.Carousel_carousel_backwardTransition
            if (r1 != r2) goto L34
            int r2 = r3.backwardTransition
            int r1 = r4.getResourceId(r1, r2)
            r3.backwardTransition = r1
            goto L9b
        L34:
            int r2 = androidx.constraintlayout.widget.R.styleable.Carousel_carousel_forwardTransition
            if (r1 != r2) goto L41
            int r2 = r3.forwardTransition
            int r1 = r4.getResourceId(r1, r2)
            r3.forwardTransition = r1
            goto L9b
        L41:
            int r2 = androidx.constraintlayout.widget.R.styleable.Carousel_carousel_emptyViewsBehavior
            if (r1 != r2) goto L4e
            int r2 = r3.emptyViewBehavior
            int r1 = r4.getInt(r1, r2)
            r3.emptyViewBehavior = r1
            goto L9b
        L4e:
            int r2 = androidx.constraintlayout.widget.R.styleable.Carousel_carousel_previousState
            if (r1 != r2) goto L5b
            int r2 = r3.previousState
            int r1 = r4.getResourceId(r1, r2)
            r3.previousState = r1
            goto L9b
        L5b:
            int r2 = androidx.constraintlayout.widget.R.styleable.Carousel_carousel_nextState
            if (r1 != r2) goto L68
            int r2 = r3.nextState
            int r1 = r4.getResourceId(r1, r2)
            r3.nextState = r1
            goto L9b
        L68:
            int r2 = androidx.constraintlayout.widget.R.styleable.Carousel_carousel_touchUp_dampeningFactor
            if (r1 != r2) goto L75
            float r2 = r3.dampening
            float r1 = r4.getFloat(r1, r2)
            r3.dampening = r1
            goto L9b
        L75:
            int r2 = androidx.constraintlayout.widget.R.styleable.Carousel_carousel_touchUpMode
            if (r1 != r2) goto L82
            int r2 = r3.touchUpMode
            int r1 = r4.getInt(r1, r2)
            r3.touchUpMode = r1
            goto L9b
        L82:
            int r2 = androidx.constraintlayout.widget.R.styleable.Carousel_carousel_touchUp_velocityThreshold
            if (r1 != r2) goto L8f
            float r2 = r3.velocityThreshold
            float r1 = r4.getFloat(r1, r2)
            r3.velocityThreshold = r1
            goto L9b
        L8f:
            int r2 = androidx.constraintlayout.widget.R.styleable.Carousel_carousel_infinite
            if (r1 != r2) goto L9b
            boolean r2 = r3.infiniteCarousel
            boolean r1 = r4.getBoolean(r1, r2)
            r3.infiniteCarousel = r1
        L9b:
            int r0 = r0 + 1
            goto L12
        L9f:
            r4.recycle()
        La2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Carousel.init(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setAdapter(androidx.constraintlayout.helper.widget.Carousel.Adapter r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mAdapter = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Carousel.setAdapter(androidx.constraintlayout.helper.widget.Carousel$Adapter):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getCount() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.helper.widget.Carousel$Adapter r0 = r1.mAdapter
            if (r0 == 0) goto Le
            int r0 = r0.count()
            return r0
        Le:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Carousel.getCount():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getCurrentIndex() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mIndex
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Carousel.getCurrentIndex():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void transitionToIndex(int r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.getCount()
            int r0 = r0 + (-1)
            int r0 = java.lang.Math.min(r0, r3)
            r1 = 0
            int r0 = java.lang.Math.max(r1, r0)
            r2.mTargetIndex = r0
            int r4 = java.lang.Math.max(r1, r4)
            r2.mAnimateTargetDelay = r4
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r2.mMotionLayout
            r0.setTransitionDuration(r4)
            int r4 = r2.mIndex
            if (r3 >= r4) goto L2f
            androidx.constraintlayout.motion.widget.MotionLayout r3 = r2.mMotionLayout
            int r4 = r2.previousState
            int r0 = r2.mAnimateTargetDelay
            r3.transitionToState(r4, r0)
            goto L38
        L2f:
            androidx.constraintlayout.motion.widget.MotionLayout r3 = r2.mMotionLayout
            int r4 = r2.nextState
            int r0 = r2.mAnimateTargetDelay
            r3.transitionToState(r4, r0)
        L38:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Carousel.transitionToIndex(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void jumpToIndex(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.getCount()
            int r0 = r0 + (-1)
            int r2 = java.lang.Math.min(r0, r2)
            r0 = 0
            int r2 = java.lang.Math.max(r0, r2)
            r1.mIndex = r2
            r1.refresh()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Carousel.jumpToIndex(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void refresh() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<android.view.View> r0 = r5.mList
            int r0 = r0.size()
            r1 = 0
            r2 = r1
        Ld:
            if (r2 >= r0) goto L2b
            java.util.ArrayList<android.view.View> r3 = r5.mList
            java.lang.Object r3 = r3.get(r2)
            android.view.View r3 = (android.view.View) r3
            androidx.constraintlayout.helper.widget.Carousel$Adapter r4 = r5.mAdapter
            int r4 = r4.count()
            if (r4 != 0) goto L25
            int r4 = r5.emptyViewBehavior
            r5.updateViewVisibility(r3, r4)
            goto L28
        L25:
            r5.updateViewVisibility(r3, r1)
        L28:
            int r2 = r2 + 1
            goto Ld
        L2b:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r5.mMotionLayout
            r0.rebuildScene()
            r5.updateItems()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Carousel.refresh():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.motion.widget.MotionHelper, androidx.constraintlayout.motion.widget.MotionLayout.TransitionListener
    public void onTransitionChange(androidx.constraintlayout.motion.widget.MotionLayout r2, int r3, int r4, float r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mLastStartId = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Carousel.onTransitionChange(androidx.constraintlayout.motion.widget.MotionLayout, int, int, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.motion.widget.MotionHelper, androidx.constraintlayout.motion.widget.MotionLayout.TransitionListener
    public void onTransitionCompleted(androidx.constraintlayout.motion.widget.MotionLayout r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.mIndex
            r1.mPreviousIndex = r2
            int r0 = r1.nextState
            if (r3 != r0) goto L12
            int r2 = r2 + 1
            r1.mIndex = r2
            goto L1a
        L12:
            int r0 = r1.previousState
            if (r3 != r0) goto L1a
            int r2 = r2 + (-1)
            r1.mIndex = r2
        L1a:
            boolean r2 = r1.infiniteCarousel
            r3 = 0
            if (r2 == 0) goto L3a
            int r2 = r1.mIndex
            androidx.constraintlayout.helper.widget.Carousel$Adapter r0 = r1.mAdapter
            int r0 = r0.count()
            if (r2 < r0) goto L2b
            r1.mIndex = r3
        L2b:
            int r2 = r1.mIndex
            if (r2 >= 0) goto L54
            androidx.constraintlayout.helper.widget.Carousel$Adapter r2 = r1.mAdapter
            int r2 = r2.count()
            int r2 = r2 + (-1)
            r1.mIndex = r2
            goto L54
        L3a:
            int r2 = r1.mIndex
            androidx.constraintlayout.helper.widget.Carousel$Adapter r0 = r1.mAdapter
            int r0 = r0.count()
            if (r2 < r0) goto L4e
            androidx.constraintlayout.helper.widget.Carousel$Adapter r2 = r1.mAdapter
            int r2 = r2.count()
            int r2 = r2 + (-1)
            r1.mIndex = r2
        L4e:
            int r2 = r1.mIndex
            if (r2 >= 0) goto L54
            r1.mIndex = r3
        L54:
            int r2 = r1.mPreviousIndex
            int r3 = r1.mIndex
            if (r2 == r3) goto L61
            androidx.constraintlayout.motion.widget.MotionLayout r2 = r1.mMotionLayout
            java.lang.Runnable r3 = r1.mUpdateRunnable
            r2.post(r3)
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Carousel.onTransitionCompleted(androidx.constraintlayout.motion.widget.MotionLayout, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void enableAllTransitions(boolean r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r2.mMotionLayout
            java.util.ArrayList r0 = r0.getDefinedTransitions()
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1f
            java.lang.Object r1 = r0.next()
            androidx.constraintlayout.motion.widget.MotionScene$Transition r1 = (androidx.constraintlayout.motion.widget.MotionScene.Transition) r1
            r1.setEnabled(r3)
            goto Lf
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Carousel.enableAllTransitions(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean enableTransition(int r3, boolean r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -1
            r1 = 0
            if (r3 != r0) goto La
            return r1
        La:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r2.mMotionLayout
            if (r0 != 0) goto Lf
            return r1
        Lf:
            androidx.constraintlayout.motion.widget.MotionScene$Transition r3 = r0.getTransition(r3)
            if (r3 != 0) goto L16
            return r1
        L16:
            boolean r0 = r3.isEnabled()
            if (r4 != r0) goto L1d
            return r1
        L1d:
            r3.setEnabled(r4)
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Carousel.enableTransition(int, boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    protected void onAttachedToWindow() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onAttachedToWindow()
            android.view.ViewParent r0 = r5.getParent()
            boolean r0 = r0 instanceof androidx.constraintlayout.motion.widget.MotionLayout
            if (r0 == 0) goto L54
            android.view.ViewParent r0 = r5.getParent()
            androidx.constraintlayout.motion.widget.MotionLayout r0 = (androidx.constraintlayout.motion.widget.MotionLayout) r0
            r1 = 0
        L17:
            int r2 = r5.mCount
            if (r1 >= r2) goto L31
            int[] r2 = r5.mIds
            r2 = r2[r1]
            android.view.View r3 = r0.getViewById(r2)
            int r4 = r5.firstViewReference
            if (r4 != r2) goto L29
            r5.startIndex = r1
        L29:
            java.util.ArrayList<android.view.View> r2 = r5.mList
            r2.add(r3)
            int r1 = r1 + 1
            goto L17
        L31:
            r5.mMotionLayout = r0
            int r1 = r5.touchUpMode
            r2 = 2
            if (r1 != r2) goto L51
            int r1 = r5.forwardTransition
            androidx.constraintlayout.motion.widget.MotionScene$Transition r0 = r0.getTransition(r1)
            r1 = 5
            if (r0 == 0) goto L44
            r0.setOnTouchUp(r1)
        L44:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r5.mMotionLayout
            int r2 = r5.backwardTransition
            androidx.constraintlayout.motion.widget.MotionScene$Transition r0 = r0.getTransition(r2)
            if (r0 == 0) goto L51
            r0.setOnTouchUp(r1)
        L51:
            r5.updateItems()
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Carousel.onAttachedToWindow():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean updateViewVisibility(android.view.View r5, int r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r4.mMotionLayout
            r1 = 0
            if (r0 != 0) goto Lb
            return r1
        Lb:
            int[] r0 = r0.getConstraintSetIds()
            r2 = r1
        L10:
            int r3 = r0.length
            if (r1 >= r3) goto L1d
            r3 = r0[r1]
            boolean r3 = r4.updateViewVisibility(r3, r5, r6)
            r2 = r2 | r3
            int r1 = r1 + 1
            goto L10
        L1d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Carousel.updateViewVisibility(android.view.View, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean updateViewVisibility(int r3, android.view.View r4, int r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r2.mMotionLayout
            androidx.constraintlayout.widget.ConstraintSet r3 = r0.getConstraintSet(r3)
            r0 = 0
            if (r3 != 0) goto Lf
            return r0
        Lf:
            int r1 = r4.getId()
            androidx.constraintlayout.widget.ConstraintSet$Constraint r3 = r3.getConstraint(r1)
            if (r3 != 0) goto L1a
            return r0
        L1a:
            androidx.constraintlayout.widget.ConstraintSet$PropertySet r3 = r3.propertySet
            r0 = 1
            r3.mVisibilityMode = r0
            r4.setVisibility(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Carousel.updateViewVisibility(int, android.view.View, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void updateItems() {
        /*
            Method dump skipped, instruction units count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Carousel.updateItems():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$updateItems$0$androidx-constraintlayout-helper-widget-Carousel, reason: not valid java name */
    /* synthetic */ void m11xc943cdea() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r3.mMotionLayout
            int r1 = r3.mAnimateTargetDelay
            r0.setTransitionDuration(r1)
            int r0 = r3.mTargetIndex
            int r1 = r3.mIndex
            if (r0 >= r1) goto L1c
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r3.mMotionLayout
            int r1 = r3.previousState
            int r2 = r3.mAnimateTargetDelay
            r0.transitionToState(r1, r2)
            goto L25
        L1c:
            androidx.constraintlayout.motion.widget.MotionLayout r0 = r3.mMotionLayout
            int r1 = r3.nextState
            int r2 = r3.mAnimateTargetDelay
            r0.transitionToState(r1, r2)
        L25:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Carousel.m11xc943cdea():void");
    }
}
