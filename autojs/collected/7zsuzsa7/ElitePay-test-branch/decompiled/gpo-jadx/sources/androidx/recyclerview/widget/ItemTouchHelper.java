package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.VelocityTracker;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.GestureDetectorCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ItemTouchHelper extends RecyclerView.ItemDecoration implements RecyclerView.OnChildAttachStateChangeListener {
    static final int ACTION_MODE_DRAG_MASK = 16711680;
    private static final int ACTION_MODE_IDLE_MASK = 255;
    static final int ACTION_MODE_SWIPE_MASK = 65280;
    public static final int ACTION_STATE_DRAG = 2;
    public static final int ACTION_STATE_IDLE = 0;
    public static final int ACTION_STATE_SWIPE = 1;
    private static final int ACTIVE_POINTER_ID_NONE = -1;
    public static final int ANIMATION_TYPE_DRAG = 8;
    public static final int ANIMATION_TYPE_SWIPE_CANCEL = 4;
    public static final int ANIMATION_TYPE_SWIPE_SUCCESS = 2;
    private static final boolean DEBUG = false;
    static final int DIRECTION_FLAG_COUNT = 8;
    public static final int DOWN = 2;
    public static final int END = 32;
    public static final int LEFT = 4;
    private static final int PIXELS_PER_SECOND = 1000;
    public static final int RIGHT = 8;
    public static final int START = 16;
    private static final String TAG = "ItemTouchHelper";
    public static final int UP = 1;
    private int mActionState;
    int mActivePointerId;
    Callback mCallback;
    private RecyclerView.ChildDrawingOrderCallback mChildDrawingOrderCallback;
    private List<Integer> mDistances;
    private long mDragScrollStartTimeInMs;
    float mDx;
    float mDy;
    GestureDetectorCompat mGestureDetector;
    float mInitialTouchX;
    float mInitialTouchY;
    private ItemTouchHelperGestureListener mItemTouchHelperGestureListener;
    private float mMaxSwipeVelocity;
    private final RecyclerView.OnItemTouchListener mOnItemTouchListener;
    View mOverdrawChild;
    int mOverdrawChildPosition;
    final List<View> mPendingCleanup;
    List<RecoverAnimation> mRecoverAnimations;
    RecyclerView mRecyclerView;
    final Runnable mScrollRunnable;
    RecyclerView.ViewHolder mSelected;
    int mSelectedFlags;
    private float mSelectedStartX;
    private float mSelectedStartY;
    private int mSlop;
    private List<RecyclerView.ViewHolder> mSwapTargets;
    private float mSwipeEscapeVelocity;
    private final float[] mTmpPosition;
    private Rect mTmpRect;
    VelocityTracker mVelocityTracker;

    public interface ViewDropHandler {
        void prepareForDrop(View view, View view2, int i, int i2);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void addChildDrawingOrderCallback() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.addChildDrawingOrderCallback():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    public void onChildViewAttachedToWindow(android.view.View r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.onChildViewAttachedToWindow(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ItemTouchHelper(androidx.recyclerview.widget.ItemTouchHelper.Callback r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.mPendingCleanup = r0
            r0 = 2
            float[] r0 = new float[r0]
            r3.mTmpPosition = r0
            r0 = 0
            r3.mSelected = r0
            r1 = -1
            r3.mActivePointerId = r1
            r2 = 0
            r3.mActionState = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r3.mRecoverAnimations = r2
            androidx.recyclerview.widget.ItemTouchHelper$1 r2 = new androidx.recyclerview.widget.ItemTouchHelper$1
            r2.<init>(r3)
            r3.mScrollRunnable = r2
            r3.mChildDrawingOrderCallback = r0
            r3.mOverdrawChild = r0
            r3.mOverdrawChildPosition = r1
            androidx.recyclerview.widget.ItemTouchHelper$2 r0 = new androidx.recyclerview.widget.ItemTouchHelper$2
            r0.<init>(r3)
            r3.mOnItemTouchListener = r0
            r3.mCallback = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.<init>(androidx.recyclerview.widget.ItemTouchHelper$Callback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean hitTest(android.view.View r1, float r2, float r3, float r4, float r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 < 0) goto L23
            int r0 = r1.getWidth()
            float r0 = (float) r0
            float r4 = r4 + r0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 > 0) goto L23
            int r2 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r2 < 0) goto L23
            int r1 = r1.getHeight()
            float r1 = (float) r1
            float r5 = r5 + r1
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 > 0) goto L23
            r1 = 1
            goto L24
        L23:
            r1 = 0
        L24:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.hitTest(android.view.View, float, float, float, float):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void attachToRecyclerView(androidx.recyclerview.widget.RecyclerView r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.RecyclerView r0 = r1.mRecyclerView
            if (r0 != r2) goto La
            return
        La:
            if (r0 == 0) goto Lf
            r1.destroyCallbacks()
        Lf:
            r1.mRecyclerView = r2
            if (r2 == 0) goto L2a
            android.content.res.Resources r2 = r2.getResources()
            int r0 = androidx.recyclerview.R.dimen.item_touch_helper_swipe_escape_velocity
            float r0 = r2.getDimension(r0)
            r1.mSwipeEscapeVelocity = r0
            int r0 = androidx.recyclerview.R.dimen.item_touch_helper_swipe_escape_max_velocity
            float r2 = r2.getDimension(r0)
            r1.mMaxSwipeVelocity = r2
            r1.setupCallbacks()
        L2a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.attachToRecyclerView(androidx.recyclerview.widget.RecyclerView):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setupCallbacks() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.RecyclerView r0 = r2.mRecyclerView
            android.content.Context r0 = r0.getContext()
            android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r0)
            int r0 = r0.getScaledTouchSlop()
            r2.mSlop = r0
            androidx.recyclerview.widget.RecyclerView r0 = r2.mRecyclerView
            r0.addItemDecoration(r2)
            androidx.recyclerview.widget.RecyclerView r0 = r2.mRecyclerView
            androidx.recyclerview.widget.RecyclerView$OnItemTouchListener r1 = r2.mOnItemTouchListener
            r0.addOnItemTouchListener(r1)
            androidx.recyclerview.widget.RecyclerView r0 = r2.mRecyclerView
            r0.addOnChildAttachStateChangeListener(r2)
            r2.startGestureDetection()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.setupCallbacks():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void destroyCallbacks() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.RecyclerView r0 = r4.mRecyclerView
            r0.removeItemDecoration(r4)
            androidx.recyclerview.widget.RecyclerView r0 = r4.mRecyclerView
            androidx.recyclerview.widget.RecyclerView$OnItemTouchListener r1 = r4.mOnItemTouchListener
            r0.removeOnItemTouchListener(r1)
            androidx.recyclerview.widget.RecyclerView r0 = r4.mRecyclerView
            r0.removeOnChildAttachStateChangeListener(r4)
            java.util.List<androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation> r0 = r4.mRecoverAnimations
            int r0 = r0.size()
            int r0 = r0 + (-1)
        L1e:
            if (r0 < 0) goto L35
            java.util.List<androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation> r1 = r4.mRecoverAnimations
            r2 = 0
            java.lang.Object r1 = r1.get(r2)
            androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation r1 = (androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation) r1
            androidx.recyclerview.widget.ItemTouchHelper$Callback r2 = r4.mCallback
            androidx.recyclerview.widget.RecyclerView r3 = r4.mRecyclerView
            androidx.recyclerview.widget.RecyclerView$ViewHolder r1 = r1.mViewHolder
            r2.clearView(r3, r1)
            int r0 = r0 + (-1)
            goto L1e
        L35:
            java.util.List<androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation> r0 = r4.mRecoverAnimations
            r0.clear()
            r0 = 0
            r4.mOverdrawChild = r0
            r0 = -1
            r4.mOverdrawChildPosition = r0
            r4.releaseVelocityTracker()
            r4.stopGestureDetection()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.destroyCallbacks():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void startGestureDetection() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.ItemTouchHelper$ItemTouchHelperGestureListener r0 = new androidx.recyclerview.widget.ItemTouchHelper$ItemTouchHelperGestureListener
            r0.<init>(r3)
            r3.mItemTouchHelperGestureListener = r0
            androidx.core.view.GestureDetectorCompat r0 = new androidx.core.view.GestureDetectorCompat
            androidx.recyclerview.widget.RecyclerView r1 = r3.mRecyclerView
            android.content.Context r1 = r1.getContext()
            androidx.recyclerview.widget.ItemTouchHelper$ItemTouchHelperGestureListener r2 = r3.mItemTouchHelperGestureListener
            r0.<init>(r1, r2)
            r3.mGestureDetector = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.startGestureDetection():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void stopGestureDetection() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.ItemTouchHelper$ItemTouchHelperGestureListener r0 = r2.mItemTouchHelperGestureListener
            r1 = 0
            if (r0 == 0) goto Lf
            r0.doNotReactToLongPress()
            r2.mItemTouchHelperGestureListener = r1
        Lf:
            androidx.core.view.GestureDetectorCompat r0 = r2.mGestureDetector
            if (r0 == 0) goto L15
            r2.mGestureDetector = r1
        L15:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.stopGestureDetection():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void getSelectedDxDy(float[] r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.mSelectedFlags
            r0 = r0 & 12
            r1 = 0
            if (r0 == 0) goto L1e
            float r0 = r3.mSelectedStartX
            float r2 = r3.mDx
            float r0 = r0 + r2
            androidx.recyclerview.widget.RecyclerView$ViewHolder r2 = r3.mSelected
            android.view.View r2 = r2.itemView
            int r2 = r2.getLeft()
            float r2 = (float) r2
            float r0 = r0 - r2
            r4[r1] = r0
            goto L28
        L1e:
            androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r3.mSelected
            android.view.View r0 = r0.itemView
            float r0 = r0.getTranslationX()
            r4[r1] = r0
        L28:
            int r0 = r3.mSelectedFlags
            r0 = r0 & 3
            r1 = 1
            if (r0 == 0) goto L41
            float r0 = r3.mSelectedStartY
            float r2 = r3.mDy
            float r0 = r0 + r2
            androidx.recyclerview.widget.RecyclerView$ViewHolder r2 = r3.mSelected
            android.view.View r2 = r2.itemView
            int r2 = r2.getTop()
            float r2 = (float) r2
            float r0 = r0 - r2
            r4[r1] = r0
            goto L4b
        L41:
            androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r3.mSelected
            android.view.View r0 = r0.itemView
            float r0 = r0.getTranslationY()
            r4[r1] = r0
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.getSelectedDxDy(float[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDrawOver(android.graphics.Canvas r10, androidx.recyclerview.widget.RecyclerView r11, androidx.recyclerview.widget.RecyclerView.State r12) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.RecyclerView$ViewHolder r12 = r9.mSelected
            if (r12 == 0) goto L19
            float[] r12 = r9.mTmpPosition
            r9.getSelectedDxDy(r12)
            float[] r12 = r9.mTmpPosition
            r0 = 0
            r0 = r12[r0]
            r1 = 1
            r12 = r12[r1]
            r8 = r12
            r7 = r0
            goto L1c
        L19:
            r0 = 0
            r7 = r0
            r8 = r7
        L1c:
            androidx.recyclerview.widget.ItemTouchHelper$Callback r1 = r9.mCallback
            androidx.recyclerview.widget.RecyclerView$ViewHolder r4 = r9.mSelected
            java.util.List<androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation> r5 = r9.mRecoverAnimations
            int r6 = r9.mActionState
            r2 = r10
            r3 = r11
            r1.onDrawOver(r2, r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.onDrawOver(android.graphics.Canvas, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(android.graphics.Canvas r10, androidx.recyclerview.widget.RecyclerView r11, androidx.recyclerview.widget.RecyclerView.State r12) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r12 = -1
            r9.mOverdrawChildPosition = r12
            androidx.recyclerview.widget.RecyclerView$ViewHolder r12 = r9.mSelected
            if (r12 == 0) goto L1c
            float[] r12 = r9.mTmpPosition
            r9.getSelectedDxDy(r12)
            float[] r12 = r9.mTmpPosition
            r0 = 0
            r0 = r12[r0]
            r1 = 1
            r12 = r12[r1]
            r8 = r12
            r7 = r0
            goto L1f
        L1c:
            r0 = 0
            r7 = r0
            r8 = r7
        L1f:
            androidx.recyclerview.widget.ItemTouchHelper$Callback r1 = r9.mCallback
            androidx.recyclerview.widget.RecyclerView$ViewHolder r4 = r9.mSelected
            java.util.List<androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation> r5 = r9.mRecoverAnimations
            int r6 = r9.mActionState
            r2 = r10
            r3 = r11
            r1.onDraw(r2, r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.onDraw(android.graphics.Canvas, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void select(androidx.recyclerview.widget.RecyclerView.ViewHolder r24, int r25) {
        /*
            Method dump skipped, instruction units count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.select(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void postDispatchSwipe(androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.RecyclerView r0 = r2.mRecyclerView
            androidx.recyclerview.widget.ItemTouchHelper$4 r1 = new androidx.recyclerview.widget.ItemTouchHelper$4
            r1.<init>(r2, r3, r4)
            r0.post(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.postDispatchSwipe(androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean hasRunningRecoverAnim() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation> r0 = r4.mRecoverAnimations
            int r0 = r0.size()
            r1 = 0
            r2 = r1
        Ld:
            if (r2 >= r0) goto L20
            java.util.List<androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation> r3 = r4.mRecoverAnimations
            java.lang.Object r3 = r3.get(r2)
            androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation r3 = (androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation) r3
            boolean r3 = r3.mEnded
            if (r3 != 0) goto L1d
            r0 = 1
            return r0
        L1d:
            int r2 = r2 + 1
            goto Ld
        L20:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.hasRunningRecoverAnim():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean scrollIfNecessary() {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.scrollIfNecessary():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<androidx.recyclerview.widget.RecyclerView.ViewHolder> findSwapTargets(androidx.recyclerview.widget.RecyclerView.ViewHolder r17) {
        /*
            Method dump skipped, instruction units count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.findSwapTargets(androidx.recyclerview.widget.RecyclerView$ViewHolder):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void moveIfNecessary(androidx.recyclerview.widget.RecyclerView.ViewHolder r11) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.RecyclerView r0 = r10.mRecyclerView
            boolean r0 = r0.isLayoutRequested()
            if (r0 == 0) goto Le
            return
        Le:
            int r0 = r10.mActionState
            r1 = 2
            if (r0 == r1) goto L14
            return
        L14:
            androidx.recyclerview.widget.ItemTouchHelper$Callback r0 = r10.mCallback
            float r0 = r0.getMoveThreshold(r11)
            float r1 = r10.mSelectedStartX
            float r2 = r10.mDx
            float r1 = r1 + r2
            int r8 = (int) r1
            float r1 = r10.mSelectedStartY
            float r2 = r10.mDy
            float r1 = r1 + r2
            int r9 = (int) r1
            android.view.View r1 = r11.itemView
            int r1 = r1.getTop()
            int r1 = r9 - r1
            int r1 = java.lang.Math.abs(r1)
            float r1 = (float) r1
            android.view.View r2 = r11.itemView
            int r2 = r2.getHeight()
            float r2 = (float) r2
            float r2 = r2 * r0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 >= 0) goto L59
            android.view.View r1 = r11.itemView
            int r1 = r1.getLeft()
            int r1 = r8 - r1
            int r1 = java.lang.Math.abs(r1)
            float r1 = (float) r1
            android.view.View r2 = r11.itemView
            int r2 = r2.getWidth()
            float r2 = (float) r2
            float r2 = r2 * r0
            int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r0 >= 0) goto L59
            return
        L59:
            java.util.List r0 = r10.findSwapTargets(r11)
            int r1 = r0.size()
            if (r1 != 0) goto L64
            return
        L64:
            androidx.recyclerview.widget.ItemTouchHelper$Callback r1 = r10.mCallback
            androidx.recyclerview.widget.RecyclerView$ViewHolder r6 = r1.chooseDropTarget(r11, r0, r8, r9)
            if (r6 != 0) goto L77
            java.util.List<androidx.recyclerview.widget.RecyclerView$ViewHolder> r11 = r10.mSwapTargets
            r11.clear()
            java.util.List<java.lang.Integer> r11 = r10.mDistances
            r11.clear()
            return
        L77:
            int r7 = r6.getAdapterPosition()
            int r5 = r11.getAdapterPosition()
            androidx.recyclerview.widget.ItemTouchHelper$Callback r0 = r10.mCallback
            androidx.recyclerview.widget.RecyclerView r1 = r10.mRecyclerView
            boolean r0 = r0.onMove(r1, r11, r6)
            if (r0 == 0) goto L91
            androidx.recyclerview.widget.ItemTouchHelper$Callback r2 = r10.mCallback
            androidx.recyclerview.widget.RecyclerView r3 = r10.mRecyclerView
            r4 = r11
            r2.onMoved(r3, r4, r5, r6, r7, r8, r9)
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.moveIfNecessary(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    public void onChildViewDetachedFromWindow(android.view.View r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.removeChildDrawingOrderCallbackIfNecessary(r3)
            androidx.recyclerview.widget.RecyclerView r0 = r2.mRecyclerView
            androidx.recyclerview.widget.RecyclerView$ViewHolder r3 = r0.getChildViewHolder(r3)
            if (r3 != 0) goto L11
            return
        L11:
            androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r2.mSelected
            r1 = 0
            if (r0 == 0) goto L1d
            if (r3 != r0) goto L1d
            r3 = 0
            r2.select(r3, r1)
            goto L31
        L1d:
            r2.endRecoverAnimation(r3, r1)
            java.util.List<android.view.View> r0 = r2.mPendingCleanup
            android.view.View r1 = r3.itemView
            boolean r0 = r0.remove(r1)
            if (r0 == 0) goto L31
            androidx.recyclerview.widget.ItemTouchHelper$Callback r0 = r2.mCallback
            androidx.recyclerview.widget.RecyclerView r1 = r2.mRecyclerView
            r0.clearView(r1, r3)
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.onChildViewDetachedFromWindow(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void endRecoverAnimation(androidx.recyclerview.widget.RecyclerView.ViewHolder r4, boolean r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation> r0 = r3.mRecoverAnimations
            int r0 = r0.size()
            int r0 = r0 + (-1)
        Ld:
            if (r0 < 0) goto L30
            java.util.List<androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation> r1 = r3.mRecoverAnimations
            java.lang.Object r1 = r1.get(r0)
            androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation r1 = (androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation) r1
            androidx.recyclerview.widget.RecyclerView$ViewHolder r2 = r1.mViewHolder
            if (r2 != r4) goto L2d
            boolean r4 = r1.mOverridden
            r4 = r4 | r5
            r1.mOverridden = r4
            boolean r4 = r1.mEnded
            if (r4 != 0) goto L27
            r1.cancel()
        L27:
            java.util.List<androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation> r4 = r3.mRecoverAnimations
            r4.remove(r0)
            return
        L2d:
            int r0 = r0 + (-1)
            goto Ld
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.endRecoverAnimation(androidx.recyclerview.widget.RecyclerView$ViewHolder, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(android.graphics.Rect r2, android.view.View r3, androidx.recyclerview.widget.RecyclerView r4, androidx.recyclerview.widget.RecyclerView.State r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.setEmpty()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.getItemOffsets(android.graphics.Rect, android.view.View, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void obtainVelocityTracker() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.VelocityTracker r0 = r1.mVelocityTracker
            if (r0 == 0) goto Lc
            r0.recycle()
        Lc:
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r1.mVelocityTracker = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.obtainVelocityTracker():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void releaseVelocityTracker() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.VelocityTracker r0 = r1.mVelocityTracker
            if (r0 == 0) goto Lf
            r0.recycle()
            r0 = 0
            r1.mVelocityTracker = r0
        Lf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.releaseVelocityTracker():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private androidx.recyclerview.widget.RecyclerView.ViewHolder findSwipedView(android.view.MotionEvent r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.RecyclerView r0 = r6.mRecyclerView
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r0.getLayoutManager()
            int r1 = r6.mActivePointerId
            r2 = -1
            r3 = 0
            if (r1 != r2) goto L12
            return r3
        L12:
            int r1 = r7.findPointerIndex(r1)
            float r2 = r7.getX(r1)
            float r4 = r6.mInitialTouchX
            float r2 = r2 - r4
            float r1 = r7.getY(r1)
            float r4 = r6.mInitialTouchY
            float r1 = r1 - r4
            float r2 = java.lang.Math.abs(r2)
            float r1 = java.lang.Math.abs(r1)
            int r4 = r6.mSlop
            float r5 = (float) r4
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r5 >= 0) goto L39
            float r4 = (float) r4
            int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r4 >= 0) goto L39
            return r3
        L39:
            int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r4 <= 0) goto L44
            boolean r4 = r0.canScrollHorizontally()
            if (r4 == 0) goto L44
            return r3
        L44:
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 <= 0) goto L4f
            boolean r0 = r0.canScrollVertically()
            if (r0 == 0) goto L4f
            return r3
        L4f:
            android.view.View r7 = r6.findChildView(r7)
            if (r7 != 0) goto L56
            return r3
        L56:
            androidx.recyclerview.widget.RecyclerView r0 = r6.mRecyclerView
            androidx.recyclerview.widget.RecyclerView$ViewHolder r7 = r0.getChildViewHolder(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.findSwipedView(android.view.MotionEvent):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void checkSelectForSwipe(int r9, android.view.MotionEvent r10, int r11) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r8.mSelected
            if (r0 != 0) goto L96
            r0 = 2
            if (r9 != r0) goto L96
            int r9 = r8.mActionState
            if (r9 == r0) goto L96
            androidx.recyclerview.widget.ItemTouchHelper$Callback r9 = r8.mCallback
            boolean r9 = r9.isItemViewSwipeEnabled()
            if (r9 != 0) goto L1a
            goto L96
        L1a:
            androidx.recyclerview.widget.RecyclerView r9 = r8.mRecyclerView
            int r9 = r9.getScrollState()
            r1 = 1
            if (r9 != r1) goto L24
            return
        L24:
            androidx.recyclerview.widget.RecyclerView$ViewHolder r9 = r8.findSwipedView(r10)
            if (r9 != 0) goto L2b
            return
        L2b:
            androidx.recyclerview.widget.ItemTouchHelper$Callback r2 = r8.mCallback
            androidx.recyclerview.widget.RecyclerView r3 = r8.mRecyclerView
            int r2 = r2.getAbsoluteMovementFlags(r3, r9)
            r3 = 65280(0xff00, float:9.1477E-41)
            r2 = r2 & r3
            int r2 = r2 >> 8
            if (r2 != 0) goto L3c
            return
        L3c:
            float r3 = r10.getX(r11)
            float r11 = r10.getY(r11)
            float r4 = r8.mInitialTouchX
            float r3 = r3 - r4
            float r4 = r8.mInitialTouchY
            float r11 = r11 - r4
            float r4 = java.lang.Math.abs(r3)
            float r5 = java.lang.Math.abs(r11)
            int r6 = r8.mSlop
            float r7 = (float) r6
            int r7 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r7 >= 0) goto L5f
            float r6 = (float) r6
            int r6 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r6 >= 0) goto L5f
            return
        L5f:
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            r5 = 0
            if (r4 <= 0) goto L76
            int r11 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r11 >= 0) goto L6d
            r11 = r2 & 4
            if (r11 != 0) goto L6d
            return
        L6d:
            int r11 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r11 <= 0) goto L88
            r11 = r2 & 8
            if (r11 != 0) goto L88
            return
        L76:
            int r3 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r3 >= 0) goto L7f
            r3 = r2 & 1
            if (r3 != 0) goto L7f
            return
        L7f:
            int r11 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r11 <= 0) goto L88
            r11 = r2 & 2
            if (r11 != 0) goto L88
            return
        L88:
            r8.mDy = r5
            r8.mDx = r5
            r11 = 0
            int r10 = r10.getPointerId(r11)
            r8.mActivePointerId = r10
            r8.select(r9, r1)
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.checkSelectForSwipe(int, android.view.MotionEvent, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    android.view.View findChildView(android.view.MotionEvent r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r6.getX()
            float r6 = r6.getY()
            androidx.recyclerview.widget.RecyclerView$ViewHolder r1 = r5.mSelected
            if (r1 == 0) goto L24
            android.view.View r1 = r1.itemView
            float r2 = r5.mSelectedStartX
            float r3 = r5.mDx
            float r2 = r2 + r3
            float r3 = r5.mSelectedStartY
            float r4 = r5.mDy
            float r3 = r3 + r4
            boolean r2 = hitTest(r1, r0, r6, r2, r3)
            if (r2 == 0) goto L24
            return r1
        L24:
            java.util.List<androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation> r1 = r5.mRecoverAnimations
            int r1 = r1.size()
            int r1 = r1 + (-1)
        L2c:
            if (r1 < 0) goto L48
            java.util.List<androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation> r2 = r5.mRecoverAnimations
            java.lang.Object r2 = r2.get(r1)
            androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation r2 = (androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation) r2
            androidx.recyclerview.widget.RecyclerView$ViewHolder r3 = r2.mViewHolder
            android.view.View r3 = r3.itemView
            float r4 = r2.mX
            float r2 = r2.mY
            boolean r2 = hitTest(r3, r0, r6, r4, r2)
            if (r2 == 0) goto L45
            return r3
        L45:
            int r1 = r1 + (-1)
            goto L2c
        L48:
            androidx.recyclerview.widget.RecyclerView r1 = r5.mRecyclerView
            android.view.View r6 = r1.findChildViewUnder(r0, r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.findChildView(android.view.MotionEvent):android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void startDrag(androidx.recyclerview.widget.RecyclerView.ViewHolder r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.ItemTouchHelper$Callback r0 = r3.mCallback
            androidx.recyclerview.widget.RecyclerView r1 = r3.mRecyclerView
            boolean r0 = r0.hasDragFlag(r1, r4)
            java.lang.String r1 = "ItemTouchHelper"
            if (r0 != 0) goto L17
            java.lang.String r4 = "Start drag has been called but dragging is not enabled"
            android.util.Log.e(r1, r4)
            return
        L17:
            android.view.View r0 = r4.itemView
            android.view.ViewParent r0 = r0.getParent()
            androidx.recyclerview.widget.RecyclerView r2 = r3.mRecyclerView
            if (r0 == r2) goto L27
            java.lang.String r4 = "Start drag has been called with a view holder which is not a child of the RecyclerView which is controlled by this ItemTouchHelper."
            android.util.Log.e(r1, r4)
            return
        L27:
            r3.obtainVelocityTracker()
            r0 = 0
            r3.mDy = r0
            r3.mDx = r0
            r0 = 2
            r3.select(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.startDrag(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void startSwipe(androidx.recyclerview.widget.RecyclerView.ViewHolder r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.ItemTouchHelper$Callback r0 = r3.mCallback
            androidx.recyclerview.widget.RecyclerView r1 = r3.mRecyclerView
            boolean r0 = r0.hasSwipeFlag(r1, r4)
            java.lang.String r1 = "ItemTouchHelper"
            if (r0 != 0) goto L17
            java.lang.String r4 = "Start swipe has been called but swiping is not enabled"
            android.util.Log.e(r1, r4)
            return
        L17:
            android.view.View r0 = r4.itemView
            android.view.ViewParent r0 = r0.getParent()
            androidx.recyclerview.widget.RecyclerView r2 = r3.mRecyclerView
            if (r0 == r2) goto L27
            java.lang.String r4 = "Start swipe has been called with a view holder which is not a child of the RecyclerView controlled by this ItemTouchHelper."
            android.util.Log.e(r1, r4)
            return
        L27:
            r3.obtainVelocityTracker()
            r0 = 0
            r3.mDy = r0
            r3.mDx = r0
            r0 = 1
            r3.select(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.startSwipe(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation findAnimation(android.view.MotionEvent r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation> r0 = r4.mRecoverAnimations
            boolean r0 = r0.isEmpty()
            r1 = 0
            if (r0 == 0) goto Lf
            return r1
        Lf:
            android.view.View r5 = r4.findChildView(r5)
            java.util.List<androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation> r0 = r4.mRecoverAnimations
            int r0 = r0.size()
            int r0 = r0 + (-1)
        L1b:
            if (r0 < 0) goto L2f
            java.util.List<androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation> r2 = r4.mRecoverAnimations
            java.lang.Object r2 = r2.get(r0)
            androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation r2 = (androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation) r2
            androidx.recyclerview.widget.RecyclerView$ViewHolder r3 = r2.mViewHolder
            android.view.View r3 = r3.itemView
            if (r3 != r5) goto L2c
            return r2
        L2c:
            int r0 = r0 + (-1)
            goto L1b
        L2f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.findAnimation(android.view.MotionEvent):androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void updateDxDy(android.view.MotionEvent r2, int r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r2.getX(r4)
            float r2 = r2.getY(r4)
            float r4 = r1.mInitialTouchX
            float r0 = r0 - r4
            r1.mDx = r0
            float r4 = r1.mInitialTouchY
            float r2 = r2 - r4
            r1.mDy = r2
            r2 = r3 & 4
            r4 = 0
            if (r2 != 0) goto L22
            float r2 = java.lang.Math.max(r4, r0)
            r1.mDx = r2
        L22:
            r2 = r3 & 8
            if (r2 != 0) goto L2e
            float r2 = r1.mDx
            float r2 = java.lang.Math.min(r4, r2)
            r1.mDx = r2
        L2e:
            r2 = r3 & 1
            if (r2 != 0) goto L3a
            float r2 = r1.mDy
            float r2 = java.lang.Math.max(r4, r2)
            r1.mDy = r2
        L3a:
            r2 = r3 & 2
            if (r2 != 0) goto L46
            float r2 = r1.mDy
            float r2 = java.lang.Math.min(r4, r2)
            r1.mDy = r2
        L46:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.updateDxDy(android.view.MotionEvent, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int swipeIfNecessary(androidx.recyclerview.widget.RecyclerView.ViewHolder r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.mActionState
            r1 = 2
            r2 = 0
            if (r0 != r1) goto Lc
            return r2
        Lc:
            androidx.recyclerview.widget.ItemTouchHelper$Callback r0 = r5.mCallback
            androidx.recyclerview.widget.RecyclerView r1 = r5.mRecyclerView
            int r0 = r0.getMovementFlags(r1, r6)
            androidx.recyclerview.widget.ItemTouchHelper$Callback r1 = r5.mCallback
            androidx.recyclerview.widget.RecyclerView r3 = r5.mRecyclerView
            int r3 = androidx.core.view.ViewCompat.getLayoutDirection(r3)
            int r1 = r1.convertToAbsoluteDirection(r0, r3)
            r3 = 65280(0xff00, float:9.1477E-41)
            r1 = r1 & r3
            int r1 = r1 >> 8
            if (r1 != 0) goto L29
            return r2
        L29:
            r0 = r0 & r3
            int r0 = r0 >> 8
            float r3 = r5.mDx
            float r3 = java.lang.Math.abs(r3)
            float r4 = r5.mDy
            float r4 = java.lang.Math.abs(r4)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 <= 0) goto L59
            int r3 = r5.checkHorizontalSwipe(r6, r1)
            if (r3 <= 0) goto L52
            r6 = r0 & r3
            if (r6 != 0) goto L51
            androidx.recyclerview.widget.RecyclerView r6 = r5.mRecyclerView
            int r6 = androidx.core.view.ViewCompat.getLayoutDirection(r6)
            int r6 = androidx.recyclerview.widget.ItemTouchHelper.Callback.convertToRelativeDirection(r3, r6)
            return r6
        L51:
            return r3
        L52:
            int r6 = r5.checkVerticalSwipe(r6, r1)
            if (r6 <= 0) goto L74
            return r6
        L59:
            int r3 = r5.checkVerticalSwipe(r6, r1)
            if (r3 <= 0) goto L60
            return r3
        L60:
            int r6 = r5.checkHorizontalSwipe(r6, r1)
            if (r6 <= 0) goto L74
            r0 = r0 & r6
            if (r0 != 0) goto L73
            androidx.recyclerview.widget.RecyclerView r0 = r5.mRecyclerView
            int r0 = androidx.core.view.ViewCompat.getLayoutDirection(r0)
            int r6 = androidx.recyclerview.widget.ItemTouchHelper.Callback.convertToRelativeDirection(r6, r0)
        L73:
            return r6
        L74:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.swipeIfNecessary(androidx.recyclerview.widget.RecyclerView$ViewHolder):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int checkHorizontalSwipe(androidx.recyclerview.widget.RecyclerView.ViewHolder r8, int r9) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r9 & 12
            if (r0 == 0) goto L7e
            float r0 = r7.mDx
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r2 = 8
            r3 = 4
            if (r0 <= 0) goto L15
            r0 = r2
            goto L16
        L15:
            r0 = r3
        L16:
            android.view.VelocityTracker r4 = r7.mVelocityTracker
            if (r4 == 0) goto L61
            int r5 = r7.mActivePointerId
            r6 = -1
            if (r5 <= r6) goto L61
            androidx.recyclerview.widget.ItemTouchHelper$Callback r5 = r7.mCallback
            float r6 = r7.mMaxSwipeVelocity
            float r5 = r5.getSwipeVelocityThreshold(r6)
            r6 = 1000(0x3e8, float:1.401E-42)
            r4.computeCurrentVelocity(r6, r5)
            android.view.VelocityTracker r4 = r7.mVelocityTracker
            int r5 = r7.mActivePointerId
            float r4 = r4.getXVelocity(r5)
            android.view.VelocityTracker r5 = r7.mVelocityTracker
            int r6 = r7.mActivePointerId
            float r5 = r5.getYVelocity(r6)
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 <= 0) goto L41
            goto L42
        L41:
            r2 = r3
        L42:
            float r1 = java.lang.Math.abs(r4)
            r3 = r2 & r9
            if (r3 == 0) goto L61
            if (r0 != r2) goto L61
            androidx.recyclerview.widget.ItemTouchHelper$Callback r3 = r7.mCallback
            float r4 = r7.mSwipeEscapeVelocity
            float r3 = r3.getSwipeEscapeVelocity(r4)
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 < 0) goto L61
            float r3 = java.lang.Math.abs(r5)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L61
            return r2
        L61:
            androidx.recyclerview.widget.RecyclerView r1 = r7.mRecyclerView
            int r1 = r1.getWidth()
            float r1 = (float) r1
            androidx.recyclerview.widget.ItemTouchHelper$Callback r2 = r7.mCallback
            float r8 = r2.getSwipeThreshold(r8)
            float r1 = r1 * r8
            r8 = r9 & r0
            if (r8 == 0) goto L7e
            float r8 = r7.mDx
            float r8 = java.lang.Math.abs(r8)
            int r8 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r8 <= 0) goto L7e
            return r0
        L7e:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.checkHorizontalSwipe(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int checkVerticalSwipe(androidx.recyclerview.widget.RecyclerView.ViewHolder r8, int r9) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r9 & 3
            if (r0 == 0) goto L7d
            float r0 = r7.mDy
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r2 = 2
            r3 = 1
            if (r0 <= 0) goto L14
            r0 = r2
            goto L15
        L14:
            r0 = r3
        L15:
            android.view.VelocityTracker r4 = r7.mVelocityTracker
            if (r4 == 0) goto L60
            int r5 = r7.mActivePointerId
            r6 = -1
            if (r5 <= r6) goto L60
            androidx.recyclerview.widget.ItemTouchHelper$Callback r5 = r7.mCallback
            float r6 = r7.mMaxSwipeVelocity
            float r5 = r5.getSwipeVelocityThreshold(r6)
            r6 = 1000(0x3e8, float:1.401E-42)
            r4.computeCurrentVelocity(r6, r5)
            android.view.VelocityTracker r4 = r7.mVelocityTracker
            int r5 = r7.mActivePointerId
            float r4 = r4.getXVelocity(r5)
            android.view.VelocityTracker r5 = r7.mVelocityTracker
            int r6 = r7.mActivePointerId
            float r5 = r5.getYVelocity(r6)
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 <= 0) goto L40
            goto L41
        L40:
            r2 = r3
        L41:
            float r1 = java.lang.Math.abs(r5)
            r3 = r2 & r9
            if (r3 == 0) goto L60
            if (r2 != r0) goto L60
            androidx.recyclerview.widget.ItemTouchHelper$Callback r3 = r7.mCallback
            float r5 = r7.mSwipeEscapeVelocity
            float r3 = r3.getSwipeEscapeVelocity(r5)
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 < 0) goto L60
            float r3 = java.lang.Math.abs(r4)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L60
            return r2
        L60:
            androidx.recyclerview.widget.RecyclerView r1 = r7.mRecyclerView
            int r1 = r1.getHeight()
            float r1 = (float) r1
            androidx.recyclerview.widget.ItemTouchHelper$Callback r2 = r7.mCallback
            float r8 = r2.getSwipeThreshold(r8)
            float r1 = r1 * r8
            r8 = r9 & r0
            if (r8 == 0) goto L7d
            float r8 = r7.mDy
            float r8 = java.lang.Math.abs(r8)
            int r8 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r8 <= 0) goto L7d
            return r0
        L7d:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.checkVerticalSwipe(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):int");
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ItemTouchHelper$5, reason: invalid class name */
    class AnonymousClass5 implements RecyclerView.ChildDrawingOrderCallback {
        final /* synthetic */ ItemTouchHelper this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        AnonymousClass5(androidx.recyclerview.widget.ItemTouchHelper r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.AnonymousClass5.<init>(androidx.recyclerview.widget.ItemTouchHelper):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.recyclerview.widget.RecyclerView.ChildDrawingOrderCallback
        public int onGetChildDrawingOrder(int r3, int r4) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.recyclerview.widget.ItemTouchHelper r0 = r2.this$0
                android.view.View r0 = r0.mOverdrawChild
                if (r0 != 0) goto Lc
                return r4
            Lc:
                androidx.recyclerview.widget.ItemTouchHelper r0 = r2.this$0
                int r0 = r0.mOverdrawChildPosition
                r1 = -1
                if (r0 != r1) goto L23
                androidx.recyclerview.widget.ItemTouchHelper r0 = r2.this$0
                androidx.recyclerview.widget.RecyclerView r0 = r0.mRecyclerView
                androidx.recyclerview.widget.ItemTouchHelper r1 = r2.this$0
                android.view.View r1 = r1.mOverdrawChild
                int r0 = r0.indexOfChild(r1)
                androidx.recyclerview.widget.ItemTouchHelper r1 = r2.this$0
                r1.mOverdrawChildPosition = r0
            L23:
                int r3 = r3 + (-1)
                if (r4 != r3) goto L28
                return r0
            L28:
                if (r4 >= r0) goto L2b
                goto L2d
            L2b:
                int r4 = r4 + 1
            L2d:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.AnonymousClass5.onGetChildDrawingOrder(int, int):int");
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
    void removeChildDrawingOrderCallbackIfNecessary(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r1.mOverdrawChild
            if (r2 != r0) goto L15
            r2 = 0
            r1.mOverdrawChild = r2
            androidx.recyclerview.widget.RecyclerView$ChildDrawingOrderCallback r0 = r1.mChildDrawingOrderCallback
            if (r0 == 0) goto L15
            androidx.recyclerview.widget.RecyclerView r0 = r1.mRecyclerView
            r0.setChildDrawingOrderCallback(r2)
        L15:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.removeChildDrawingOrderCallbackIfNecessary(android.view.View):void");
    }

    public static abstract class Callback {
        private static final int ABS_HORIZONTAL_DIR_FLAGS = 789516;
        public static final int DEFAULT_DRAG_ANIMATION_DURATION = 200;
        public static final int DEFAULT_SWIPE_ANIMATION_DURATION = 250;
        private static final long DRAG_SCROLL_ACCELERATION_LIMIT_TIME_MS = 2000;
        static final int RELATIVE_DIR_FLAGS = 3158064;
        private static final Interpolator sDragScrollInterpolator;
        private static final Interpolator sDragViewScrollCapInterpolator;
        private int mCachedMaxScrollSpeed;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static int convertToRelativeDirection(int r3, int r4) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 789516(0xc0c0c, float:1.106348E-39)
                r1 = r3 & r0
                if (r1 != 0) goto Ld
                return r3
            Ld:
                int r2 = ~r1
                r3 = r3 & r2
                if (r4 != 0) goto L15
                int r4 = r1 << 2
            L13:
                r3 = r3 | r4
                return r3
            L15:
                int r4 = r1 << 1
                r1 = -789517(0xfffffffffff3f3f3, float:NaN)
                r1 = r1 & r4
                r3 = r3 | r1
                r4 = r4 & r0
                int r4 = r4 << 2
                goto L13
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.Callback.convertToRelativeDirection(int, int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static int makeFlag(int r1, int r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r1 = r1 * 8
                int r1 = r2 << r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.Callback.makeFlag(int, int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean canDropOver(androidx.recyclerview.widget.RecyclerView r2, androidx.recyclerview.widget.RecyclerView.ViewHolder r3, androidx.recyclerview.widget.RecyclerView.ViewHolder r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2 = 1
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.Callback.canDropOver(androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$ViewHolder, androidx.recyclerview.widget.RecyclerView$ViewHolder):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int convertToAbsoluteDirection(int r4, int r5) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 3158064(0x303030, float:4.42539E-39)
                r1 = r4 & r0
                if (r1 != 0) goto Ld
                return r4
            Ld:
                int r2 = ~r1
                r4 = r4 & r2
                if (r5 != 0) goto L15
                int r5 = r1 >> 2
            L13:
                r4 = r4 | r5
                return r4
            L15:
                int r5 = r1 >> 1
                r1 = -3158065(0xffffffffffcfcfcf, float:NaN)
                r1 = r1 & r5
                r4 = r4 | r1
                r5 = r5 & r0
                int r5 = r5 >> 2
                goto L13
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.Callback.convertToAbsoluteDirection(int, int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getBoundingBoxMargin() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.Callback.getBoundingBoxMargin():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public float getMoveThreshold(androidx.recyclerview.widget.RecyclerView.ViewHolder r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2 = 1056964608(0x3f000000, float:0.5)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.Callback.getMoveThreshold(androidx.recyclerview.widget.RecyclerView$ViewHolder):float");
        }

        public abstract int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder);

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public float getSwipeEscapeVelocity(float r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.Callback.getSwipeEscapeVelocity(float):float");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public float getSwipeThreshold(androidx.recyclerview.widget.RecyclerView.ViewHolder r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2 = 1056964608(0x3f000000, float:0.5)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.Callback.getSwipeThreshold(androidx.recyclerview.widget.RecyclerView$ViewHolder):float");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public float getSwipeVelocityThreshold(float r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.Callback.getSwipeVelocityThreshold(float):float");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean isItemViewSwipeEnabled() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.Callback.isItemViewSwipeEnabled():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean isLongPressDragEnabled() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.Callback.isLongPressDragEnabled():boolean");
        }

        public abstract boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2);

        public abstract void onSwiped(RecyclerView.ViewHolder viewHolder, int i);

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public Callback() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r0 = -1
                r1.mCachedMaxScrollSpeed = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.Callback.<init>():void");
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
                androidx.recyclerview.widget.ItemTouchHelper$Callback$1 r0 = new androidx.recyclerview.widget.ItemTouchHelper$Callback$1
                r0.<init>()
                androidx.recyclerview.widget.ItemTouchHelper.Callback.sDragScrollInterpolator = r0
                androidx.recyclerview.widget.ItemTouchHelper$Callback$2 r0 = new androidx.recyclerview.widget.ItemTouchHelper$Callback$2
                r0.<init>()
                androidx.recyclerview.widget.ItemTouchHelper.Callback.sDragViewScrollCapInterpolator = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.Callback.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static androidx.recyclerview.widget.ItemTouchUIUtil getDefaultUIUtil() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.recyclerview.widget.ItemTouchUIUtil r0 = androidx.recyclerview.widget.ItemTouchUIUtilImpl.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.Callback.getDefaultUIUtil():androidx.recyclerview.widget.ItemTouchUIUtil");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static int makeMovementFlags(int r2, int r3) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r1 = r3 | r2
                int r0 = makeFlag(r0, r1)
                r1 = 1
                int r3 = makeFlag(r1, r3)
                r3 = r3 | r0
                r0 = 2
                int r2 = makeFlag(r0, r2)
                r2 = r2 | r3
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.Callback.makeMovementFlags(int, int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        final int getAbsoluteMovementFlags(androidx.recyclerview.widget.RecyclerView r2, androidx.recyclerview.widget.RecyclerView.ViewHolder r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r3 = r1.getMovementFlags(r2, r3)
                int r2 = androidx.core.view.ViewCompat.getLayoutDirection(r2)
                int r2 = r1.convertToAbsoluteDirection(r3, r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.Callback.getAbsoluteMovementFlags(androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$ViewHolder):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        boolean hasDragFlag(androidx.recyclerview.widget.RecyclerView r2, androidx.recyclerview.widget.RecyclerView.ViewHolder r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r2 = r1.getAbsoluteMovementFlags(r2, r3)
                r3 = 16711680(0xff0000, float:2.3418052E-38)
                r2 = r2 & r3
                if (r2 == 0) goto L10
                r2 = 1
                goto L11
            L10:
                r2 = 0
            L11:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.Callback.hasDragFlag(androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$ViewHolder):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        boolean hasSwipeFlag(androidx.recyclerview.widget.RecyclerView r2, androidx.recyclerview.widget.RecyclerView.ViewHolder r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r2 = r1.getAbsoluteMovementFlags(r2, r3)
                r3 = 65280(0xff00, float:9.1477E-41)
                r2 = r2 & r3
                if (r2 == 0) goto L11
                r2 = 1
                goto L12
            L11:
                r2 = 0
            L12:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.Callback.hasSwipeFlag(androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$ViewHolder):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.recyclerview.widget.RecyclerView.ViewHolder chooseDropTarget(androidx.recyclerview.widget.RecyclerView.ViewHolder r15, java.util.List<androidx.recyclerview.widget.RecyclerView.ViewHolder> r16, int r17, int r18) {
            /*
                r14 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = r15
                android.view.View r1 = r0.itemView
                int r1 = r1.getWidth()
                int r1 = r17 + r1
                android.view.View r2 = r0.itemView
                int r2 = r2.getHeight()
                int r2 = r18 + r2
                android.view.View r3 = r0.itemView
                int r3 = r3.getLeft()
                int r3 = r17 - r3
                android.view.View r4 = r0.itemView
                int r4 = r4.getTop()
                int r4 = r18 - r4
                int r5 = r16.size()
                r6 = 0
                r7 = -1
                r8 = 0
            L2d:
                if (r8 >= r5) goto Lc1
                r9 = r16
                java.lang.Object r10 = r9.get(r8)
                androidx.recyclerview.widget.RecyclerView$ViewHolder r10 = (androidx.recyclerview.widget.RecyclerView.ViewHolder) r10
                if (r3 <= 0) goto L58
                android.view.View r11 = r10.itemView
                int r11 = r11.getRight()
                int r11 = r11 - r1
                if (r11 >= 0) goto L58
                android.view.View r12 = r10.itemView
                int r12 = r12.getRight()
                android.view.View r13 = r0.itemView
                int r13 = r13.getRight()
                if (r12 <= r13) goto L58
                int r11 = java.lang.Math.abs(r11)
                if (r11 <= r7) goto L58
                r6 = r10
                r7 = r11
            L58:
                if (r3 >= 0) goto L7a
                android.view.View r11 = r10.itemView
                int r11 = r11.getLeft()
                int r11 = r11 - r17
                if (r11 <= 0) goto L7a
                android.view.View r12 = r10.itemView
                int r12 = r12.getLeft()
                android.view.View r13 = r0.itemView
                int r13 = r13.getLeft()
                if (r12 >= r13) goto L7a
                int r11 = java.lang.Math.abs(r11)
                if (r11 <= r7) goto L7a
                r6 = r10
                r7 = r11
            L7a:
                if (r4 >= 0) goto L9c
                android.view.View r11 = r10.itemView
                int r11 = r11.getTop()
                int r11 = r11 - r18
                if (r11 <= 0) goto L9c
                android.view.View r12 = r10.itemView
                int r12 = r12.getTop()
                android.view.View r13 = r0.itemView
                int r13 = r13.getTop()
                if (r12 >= r13) goto L9c
                int r11 = java.lang.Math.abs(r11)
                if (r11 <= r7) goto L9c
                r6 = r10
                r7 = r11
            L9c:
                if (r4 <= 0) goto Lbd
                android.view.View r11 = r10.itemView
                int r11 = r11.getBottom()
                int r11 = r11 - r2
                if (r11 >= 0) goto Lbd
                android.view.View r12 = r10.itemView
                int r12 = r12.getBottom()
                android.view.View r13 = r0.itemView
                int r13 = r13.getBottom()
                if (r12 <= r13) goto Lbd
                int r11 = java.lang.Math.abs(r11)
                if (r11 <= r7) goto Lbd
                r6 = r10
                r7 = r11
            Lbd:
                int r8 = r8 + 1
                goto L2d
            Lc1:
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.Callback.chooseDropTarget(androidx.recyclerview.widget.RecyclerView$ViewHolder, java.util.List, int, int):androidx.recyclerview.widget.RecyclerView$ViewHolder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void onSelectedChanged(androidx.recyclerview.widget.RecyclerView.ViewHolder r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r2 == 0) goto Le
                androidx.recyclerview.widget.ItemTouchUIUtil r3 = androidx.recyclerview.widget.ItemTouchUIUtilImpl.INSTANCE
                android.view.View r2 = r2.itemView
                r3.onSelected(r2)
            Le:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.Callback.onSelectedChanged(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private int getMaxDragScroll(androidx.recyclerview.widget.RecyclerView r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.mCachedMaxScrollSpeed
                r1 = -1
                if (r0 != r1) goto L16
                android.content.res.Resources r3 = r3.getResources()
                int r0 = androidx.recyclerview.R.dimen.item_touch_helper_max_drag_scroll_per_frame
                int r3 = r3.getDimensionPixelSize(r0)
                r2.mCachedMaxScrollSpeed = r3
            L16:
                int r3 = r2.mCachedMaxScrollSpeed
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.Callback.getMaxDragScroll(androidx.recyclerview.widget.RecyclerView):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void onMoved(androidx.recyclerview.widget.RecyclerView r2, androidx.recyclerview.widget.RecyclerView.ViewHolder r3, int r4, androidx.recyclerview.widget.RecyclerView.ViewHolder r5, int r6, int r7, int r8) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.recyclerview.widget.RecyclerView$LayoutManager r4 = r2.getLayoutManager()
                boolean r0 = r4 instanceof androidx.recyclerview.widget.ItemTouchHelper.ViewDropHandler
                if (r0 == 0) goto L17
                androidx.recyclerview.widget.ItemTouchHelper$ViewDropHandler r4 = (androidx.recyclerview.widget.ItemTouchHelper.ViewDropHandler) r4
                android.view.View r2 = r3.itemView
                android.view.View r3 = r5.itemView
                r4.prepareForDrop(r2, r3, r7, r8)
                return
            L17:
                boolean r3 = r4.canScrollHorizontally()
                if (r3 == 0) goto L40
                android.view.View r3 = r5.itemView
                int r3 = r4.getDecoratedLeft(r3)
                int r7 = r2.getPaddingLeft()
                if (r3 > r7) goto L2c
                r2.scrollToPosition(r6)
            L2c:
                android.view.View r3 = r5.itemView
                int r3 = r4.getDecoratedRight(r3)
                int r7 = r2.getWidth()
                int r8 = r2.getPaddingRight()
                int r7 = r7 - r8
                if (r3 < r7) goto L40
                r2.scrollToPosition(r6)
            L40:
                boolean r3 = r4.canScrollVertically()
                if (r3 == 0) goto L69
                android.view.View r3 = r5.itemView
                int r3 = r4.getDecoratedTop(r3)
                int r7 = r2.getPaddingTop()
                if (r3 > r7) goto L55
                r2.scrollToPosition(r6)
            L55:
                android.view.View r3 = r5.itemView
                int r3 = r4.getDecoratedBottom(r3)
                int r4 = r2.getHeight()
                int r5 = r2.getPaddingBottom()
                int r4 = r4 - r5
                if (r3 < r4) goto L69
                r2.scrollToPosition(r6)
            L69:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.Callback.onMoved(androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$ViewHolder, int, androidx.recyclerview.widget.RecyclerView$ViewHolder, int, int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void onDraw(android.graphics.Canvas r14, androidx.recyclerview.widget.RecyclerView r15, androidx.recyclerview.widget.RecyclerView.ViewHolder r16, java.util.List<androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation> r17, int r18, float r19, float r20) {
            /*
                r13 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r8 = r14
                int r9 = r17.size()
                r0 = 0
                r10 = r0
            Lc:
                if (r10 >= r9) goto L32
                r11 = r17
                java.lang.Object r0 = r11.get(r10)
                androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation r0 = (androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation) r0
                r0.update()
                int r12 = r14.save()
                androidx.recyclerview.widget.RecyclerView$ViewHolder r3 = r0.mViewHolder
                float r4 = r0.mX
                float r5 = r0.mY
                int r6 = r0.mActionState
                r7 = 0
                r0 = r13
                r1 = r14
                r2 = r15
                r0.onChildDraw(r1, r2, r3, r4, r5, r6, r7)
                r14.restoreToCount(r12)
                int r10 = r10 + 1
                goto Lc
            L32:
                if (r16 == 0) goto L4a
                int r9 = r14.save()
                r7 = 1
                r0 = r13
                r1 = r14
                r2 = r15
                r3 = r16
                r4 = r19
                r5 = r20
                r6 = r18
                r0.onChildDraw(r1, r2, r3, r4, r5, r6, r7)
                r14.restoreToCount(r9)
            L4a:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.Callback.onDraw(android.graphics.Canvas, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$ViewHolder, java.util.List, int, float, float):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void onDrawOver(android.graphics.Canvas r15, androidx.recyclerview.widget.RecyclerView r16, androidx.recyclerview.widget.RecyclerView.ViewHolder r17, java.util.List<androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation> r18, int r19, float r20, float r21) {
            /*
                r14 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r8 = r15
                r9 = r18
                int r10 = r18.size()
                r11 = 0
                r12 = r11
            Le:
                if (r12 >= r10) goto L30
                java.lang.Object r0 = r9.get(r12)
                androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation r0 = (androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation) r0
                int r13 = r15.save()
                androidx.recyclerview.widget.RecyclerView$ViewHolder r3 = r0.mViewHolder
                float r4 = r0.mX
                float r5 = r0.mY
                int r6 = r0.mActionState
                r7 = 0
                r0 = r14
                r1 = r15
                r2 = r16
                r0.onChildDrawOver(r1, r2, r3, r4, r5, r6, r7)
                r15.restoreToCount(r13)
                int r12 = r12 + 1
                goto Le
            L30:
                if (r17 == 0) goto L49
                int r12 = r15.save()
                r7 = 1
                r0 = r14
                r1 = r15
                r2 = r16
                r3 = r17
                r4 = r20
                r5 = r21
                r6 = r19
                r0.onChildDrawOver(r1, r2, r3, r4, r5, r6, r7)
                r15.restoreToCount(r12)
            L49:
                r0 = 1
                int r10 = r10 - r0
            L4b:
                if (r10 < 0) goto L67
                java.lang.Object r1 = r9.get(r10)
                androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation r1 = (androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation) r1
                boolean r2 = r1.mEnded
                if (r2 == 0) goto L5f
                boolean r2 = r1.mIsPendingCleanup
                if (r2 != 0) goto L5f
                r9.remove(r10)
                goto L64
            L5f:
                boolean r1 = r1.mEnded
                if (r1 != 0) goto L64
                r11 = r0
            L64:
                int r10 = r10 + (-1)
                goto L4b
            L67:
                if (r11 == 0) goto L6c
                r16.invalidate()
            L6c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.Callback.onDrawOver(android.graphics.Canvas, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$ViewHolder, java.util.List, int, float, float):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void clearView(androidx.recyclerview.widget.RecyclerView r2, androidx.recyclerview.widget.RecyclerView.ViewHolder r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.recyclerview.widget.ItemTouchUIUtil r2 = androidx.recyclerview.widget.ItemTouchUIUtilImpl.INSTANCE
                android.view.View r3 = r3.itemView
                r2.clearView(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.Callback.clearView(androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void onChildDraw(android.graphics.Canvas r9, androidx.recyclerview.widget.RecyclerView r10, androidx.recyclerview.widget.RecyclerView.ViewHolder r11, float r12, float r13, int r14, boolean r15) {
            /*
                r8 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.recyclerview.widget.ItemTouchUIUtil r0 = androidx.recyclerview.widget.ItemTouchUIUtilImpl.INSTANCE
                android.view.View r3 = r11.itemView
                r1 = r9
                r2 = r10
                r4 = r12
                r5 = r13
                r6 = r14
                r7 = r15
                r0.onDraw(r1, r2, r3, r4, r5, r6, r7)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.Callback.onChildDraw(android.graphics.Canvas, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$ViewHolder, float, float, int, boolean):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void onChildDrawOver(android.graphics.Canvas r9, androidx.recyclerview.widget.RecyclerView r10, androidx.recyclerview.widget.RecyclerView.ViewHolder r11, float r12, float r13, int r14, boolean r15) {
            /*
                r8 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.recyclerview.widget.ItemTouchUIUtil r0 = androidx.recyclerview.widget.ItemTouchUIUtilImpl.INSTANCE
                android.view.View r3 = r11.itemView
                r1 = r9
                r2 = r10
                r4 = r12
                r5 = r13
                r6 = r14
                r7 = r15
                r0.onDrawOver(r1, r2, r3, r4, r5, r6, r7)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.Callback.onChildDrawOver(android.graphics.Canvas, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$ViewHolder, float, float, int, boolean):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public long getAnimationDuration(androidx.recyclerview.widget.RecyclerView r2, int r3, float r4, float r5) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.recyclerview.widget.RecyclerView$ItemAnimator r2 = r2.getItemAnimator()
                r4 = 8
                if (r2 != 0) goto L15
                if (r3 != r4) goto L12
                r2 = 200(0xc8, double:9.9E-322)
                goto L14
            L12:
                r2 = 250(0xfa, double:1.235E-321)
            L14:
                return r2
            L15:
                if (r3 != r4) goto L1c
                long r2 = r2.getMoveDuration()
                goto L20
            L1c:
                long r2 = r2.getRemoveDuration()
            L20:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.Callback.getAnimationDuration(androidx.recyclerview.widget.RecyclerView, int, float, float):long");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int interpolateOutOfBoundsScroll(androidx.recyclerview.widget.RecyclerView r5, int r6, int r7, int r8, long r9) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r5 = r4.getMaxDragScroll(r5)
                int r8 = java.lang.Math.abs(r7)
                float r0 = (float) r7
                float r0 = java.lang.Math.signum(r0)
                int r0 = (int) r0
                float r8 = (float) r8
                r1 = 1065353216(0x3f800000, float:1.0)
                float r8 = r8 * r1
                float r6 = (float) r6
                float r8 = r8 / r6
                float r6 = java.lang.Math.min(r1, r8)
                int r0 = r0 * r5
                float r5 = (float) r0
                android.view.animation.Interpolator r8 = androidx.recyclerview.widget.ItemTouchHelper.Callback.sDragViewScrollCapInterpolator
                float r6 = r8.getInterpolation(r6)
                float r5 = r5 * r6
                int r5 = (int) r5
                r2 = 2000(0x7d0, double:9.88E-321)
                int r6 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
                if (r6 <= 0) goto L2e
                goto L33
            L2e:
                float r6 = (float) r9
                r8 = 1157234688(0x44fa0000, float:2000.0)
                float r1 = r6 / r8
            L33:
                float r5 = (float) r5
                android.view.animation.Interpolator r6 = androidx.recyclerview.widget.ItemTouchHelper.Callback.sDragScrollInterpolator
                float r6 = r6.getInterpolation(r1)
                float r5 = r5 * r6
                int r5 = (int) r5
                if (r5 != 0) goto L43
                if (r7 <= 0) goto L42
                r5 = 1
                goto L43
            L42:
                r5 = -1
            L43:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.Callback.interpolateOutOfBoundsScroll(androidx.recyclerview.widget.RecyclerView, int, int, int, long):int");
        }
    }

    public static abstract class SimpleCallback extends Callback {
        private int mDefaultDragDirs;
        private int mDefaultSwipeDirs;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public SimpleCallback(int r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.mDefaultSwipeDirs = r3
                r1.mDefaultDragDirs = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.SimpleCallback.<init>(int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void setDefaultSwipeDirs(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.mDefaultSwipeDirs = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.SimpleCallback.setDefaultSwipeDirs(int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void setDefaultDragDirs(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.mDefaultDragDirs = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.SimpleCallback.setDefaultDragDirs(int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getSwipeDirs(androidx.recyclerview.widget.RecyclerView r2, androidx.recyclerview.widget.RecyclerView.ViewHolder r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r2 = r1.mDefaultSwipeDirs
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.SimpleCallback.getSwipeDirs(androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$ViewHolder):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getDragDirs(androidx.recyclerview.widget.RecyclerView r2, androidx.recyclerview.widget.RecyclerView.ViewHolder r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r2 = r1.mDefaultDragDirs
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.SimpleCallback.getDragDirs(androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$ViewHolder):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public int getMovementFlags(androidx.recyclerview.widget.RecyclerView r2, androidx.recyclerview.widget.RecyclerView.ViewHolder r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.getDragDirs(r2, r3)
                int r2 = r1.getSwipeDirs(r2, r3)
                int r2 = makeMovementFlags(r0, r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.SimpleCallback.getMovementFlags(androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$ViewHolder):int");
        }
    }

    private class ItemTouchHelperGestureListener extends GestureDetector.SimpleOnGestureListener {
        private boolean mShouldReactToLongPress;
        final /* synthetic */ ItemTouchHelper this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(android.view.MotionEvent r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2 = 1
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.ItemTouchHelperGestureListener.onDown(android.view.MotionEvent):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        ItemTouchHelperGestureListener(androidx.recyclerview.widget.ItemTouchHelper r2) {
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
                r2 = 1
                r1.mShouldReactToLongPress = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.ItemTouchHelperGestureListener.<init>(androidx.recyclerview.widget.ItemTouchHelper):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void doNotReactToLongPress() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r1.mShouldReactToLongPress = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.ItemTouchHelperGestureListener.doNotReactToLongPress():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(android.view.MotionEvent r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r3.mShouldReactToLongPress
                if (r0 != 0) goto La
                return
            La:
                androidx.recyclerview.widget.ItemTouchHelper r0 = r3.this$0
                android.view.View r0 = r0.findChildView(r4)
                if (r0 == 0) goto L65
                androidx.recyclerview.widget.ItemTouchHelper r1 = r3.this$0
                androidx.recyclerview.widget.RecyclerView r1 = r1.mRecyclerView
                androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r1.getChildViewHolder(r0)
                if (r0 == 0) goto L65
                androidx.recyclerview.widget.ItemTouchHelper r1 = r3.this$0
                androidx.recyclerview.widget.ItemTouchHelper$Callback r1 = r1.mCallback
                androidx.recyclerview.widget.ItemTouchHelper r2 = r3.this$0
                androidx.recyclerview.widget.RecyclerView r2 = r2.mRecyclerView
                boolean r1 = r1.hasDragFlag(r2, r0)
                if (r1 != 0) goto L2b
                return
            L2b:
                r1 = 0
                int r1 = r4.getPointerId(r1)
                androidx.recyclerview.widget.ItemTouchHelper r2 = r3.this$0
                int r2 = r2.mActivePointerId
                if (r1 != r2) goto L65
                androidx.recyclerview.widget.ItemTouchHelper r1 = r3.this$0
                int r1 = r1.mActivePointerId
                int r1 = r4.findPointerIndex(r1)
                float r2 = r4.getX(r1)
                float r4 = r4.getY(r1)
                androidx.recyclerview.widget.ItemTouchHelper r1 = r3.this$0
                r1.mInitialTouchX = r2
                androidx.recyclerview.widget.ItemTouchHelper r1 = r3.this$0
                r1.mInitialTouchY = r4
                androidx.recyclerview.widget.ItemTouchHelper r4 = r3.this$0
                r1 = 0
                r4.mDy = r1
                r4.mDx = r1
                androidx.recyclerview.widget.ItemTouchHelper r4 = r3.this$0
                androidx.recyclerview.widget.ItemTouchHelper$Callback r4 = r4.mCallback
                boolean r4 = r4.isLongPressDragEnabled()
                if (r4 == 0) goto L65
                androidx.recyclerview.widget.ItemTouchHelper r4 = r3.this$0
                r1 = 2
                r4.select(r0, r1)
            L65:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.ItemTouchHelperGestureListener.onLongPress(android.view.MotionEvent):void");
        }
    }

    private static class RecoverAnimation implements Animator.AnimatorListener {
        final int mActionState;
        final int mAnimationType;
        boolean mEnded;
        private float mFraction;
        boolean mIsPendingCleanup;
        boolean mOverridden;
        final float mStartDx;
        final float mStartDy;
        final float mTargetX;
        final float mTargetY;
        private final ValueAnimator mValueAnimator;
        final RecyclerView.ViewHolder mViewHolder;
        float mX;
        float mY;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(android.animation.Animator r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation.onAnimationRepeat(android.animation.Animator):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(android.animation.Animator r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation.onAnimationStart(android.animation.Animator):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        RecoverAnimation(androidx.recyclerview.widget.RecyclerView.ViewHolder r2, int r3, int r4, float r5, float r6, float r7, float r8) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r0 = 0
                r1.mOverridden = r0
                r1.mEnded = r0
                r1.mActionState = r4
                r1.mAnimationType = r3
                r1.mViewHolder = r2
                r1.mStartDx = r5
                r1.mStartDy = r6
                r1.mTargetX = r7
                r1.mTargetY = r8
                r3 = 2
                float[] r3 = new float[r3]
                r3 = {x003c: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
                android.animation.ValueAnimator r3 = android.animation.ValueAnimator.ofFloat(r3)
                r1.mValueAnimator = r3
                androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation$1 r4 = new androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation$1
                r4.<init>(r1)
                r3.addUpdateListener(r4)
                android.view.View r2 = r2.itemView
                r3.setTarget(r2)
                r3.addListener(r1)
                r2 = 0
                r1.setFraction(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation.<init>(androidx.recyclerview.widget.RecyclerView$ViewHolder, int, int, float, float, float, float):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void setDuration(long r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.animation.ValueAnimator r0 = r1.mValueAnimator
                r0.setDuration(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation.setDuration(long):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void start() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r2.mViewHolder
                r1 = 0
                r0.setIsRecyclable(r1)
                android.animation.ValueAnimator r0 = r2.mValueAnimator
                r0.start()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation.start():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void cancel() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.animation.ValueAnimator r0 = r1.mValueAnimator
                r0.cancel()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation.cancel():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void setFraction(float r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.mFraction = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation.setFraction(float):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void update() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                float r0 = r3.mStartDx
                float r1 = r3.mTargetX
                int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r2 != 0) goto L18
                androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r3.mViewHolder
                android.view.View r0 = r0.itemView
                float r0 = r0.getTranslationX()
                r3.mX = r0
                goto L1f
            L18:
                float r2 = r3.mFraction
                float r1 = r1 - r0
                float r2 = r2 * r1
                float r0 = r0 + r2
                r3.mX = r0
            L1f:
                float r0 = r3.mStartDy
                float r1 = r3.mTargetY
                int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r2 != 0) goto L32
                androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r3.mViewHolder
                android.view.View r0 = r0.itemView
                float r0 = r0.getTranslationY()
                r3.mY = r0
                goto L39
            L32:
                float r2 = r3.mFraction
                float r1 = r1 - r0
                float r2 = r2 * r1
                float r0 = r0 + r2
                r3.mY = r0
            L39:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation.update():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(android.animation.Animator r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r2 = r1.mEnded
                r0 = 1
                if (r2 != 0) goto Lf
                androidx.recyclerview.widget.RecyclerView$ViewHolder r2 = r1.mViewHolder
                r2.setIsRecyclable(r0)
            Lf:
                r1.mEnded = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation.onAnimationEnd(android.animation.Animator):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(android.animation.Animator r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2 = 1065353216(0x3f800000, float:1.0)
                r1.setFraction(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation.onAnimationCancel(android.animation.Animator):void");
        }
    }
}
