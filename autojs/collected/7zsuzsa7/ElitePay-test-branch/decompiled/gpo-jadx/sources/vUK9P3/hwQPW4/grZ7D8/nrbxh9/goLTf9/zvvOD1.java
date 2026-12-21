package vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.gh9bl8.nnTL08;
import vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88;
import vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.o2SI45.bzK0g1;
import vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.q1Dr30.nS3yz7;

/* JADX INFO: loaded from: classes.dex */
public abstract class zvvOD1<T, K extends mXlE88> extends RecyclerView.Adapter<K> {
    public static final int ALPHAIN = 1;
    public static final int EMPTY_VIEW = 1365;
    public static final int FOOTER_VIEW = 819;
    public static final int HEADER_VIEW = 273;
    public static final int LOADING_VIEW = 546;
    public static final int SCALEIN = 2;
    public static final int SLIDEIN_BOTTOM = 3;
    public static final int SLIDEIN_LEFT = 4;
    public static final int SLIDEIN_RIGHT = 5;
    protected static final String TAG;
    private boolean footerViewAsFlow;
    private boolean headerViewAsFlow;
    protected Context mContext;
    private nnTL08 mCustomAnimation;
    protected List<T> mData;
    private int mDuration;
    private FrameLayout mEmptyLayout;
    private boolean mEnableLoadMoreEndClick;
    private boolean mFirstOnlyEnable;
    private boolean mFootAndEmptyEnable;
    private LinearLayout mFooterLayout;
    private boolean mHeadAndEmptyEnable;
    private LinearLayout mHeaderLayout;
    private Interpolator mInterpolator;
    private boolean mIsUseEmpty;
    private int mLastPosition;
    protected LayoutInflater mLayoutInflater;
    protected int mLayoutResId;
    private boolean mLoadMoreEnable;
    private bzK0g1 mLoadMoreView;
    private boolean mLoading;
    private nS3yz7<T> mMultiTypeDelegate;
    private boolean mNextLoadEnable;
    private uIWmX7 mOnItemChildClickListener;
    private rFSq98 mOnItemChildLongClickListener;
    private h6Xwi8 mOnItemClickListener;
    private gerGm1 mOnItemLongClickListener;
    private boolean mOpenAnimationEnable;
    private int mPreLoadNumber;
    private RecyclerView mRecyclerView;
    private lZ46U4 mRequestLoadMoreListener;
    private nnTL08 mSelectAnimation;
    private uhZfx0 mSpanSizeLookup;
    private int mStartUpFetchPosition;
    private boolean mUpFetchEnable;
    private aCIU14 mUpFetchListener;
    private boolean mUpFetching;

    public interface aCIU14 {
        void onUpFetch();
    }

    public interface gerGm1 {
        boolean onItemLongClick(zvvOD1 zvvod1, View view, int i);
    }

    public interface h6Xwi8 {
        void onItemClick(zvvOD1 zvvod1, View view, int i);
    }

    public interface lZ46U4 {
        void onLoadMoreRequested();
    }

    public interface rFSq98 {
        boolean onItemChildLongClick(zvvOD1 zvvod1, View view, int i);
    }

    public interface uIWmX7 {
        void onItemChildClick(zvvOD1 zvvod1, View view, int i);
    }

    public interface uhZfx0 {
        int getSpanSize(GridLayoutManager gridLayoutManager, int i);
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
            r1 = 0
            java.lang.String r0 = "n9D"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.TAG = r0
            goto Le
        La:
            r0 = 1
            if (r0 == 0) goto La
            goto Le
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zvvOD1(int r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.<init>(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zvvOD1(int r3, java.util.List<T> r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            r0 = 0
            r2.mNextLoadEnable = r0
            r2.mLoadMoreEnable = r0
            r2.mLoading = r0
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.o2SI45.jtQRx3 r1 = new vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.o2SI45.jtQRx3
            r1.<init>()
            r2.mLoadMoreView = r1
            r2.mEnableLoadMoreEndClick = r0
            r1 = 1
            r2.mFirstOnlyEnable = r1
            r2.mOpenAnimationEnable = r0
            android.view.animation.LinearInterpolator r0 = new android.view.animation.LinearInterpolator
            r0.<init>()
            r2.mInterpolator = r0
            r0 = 300(0x12c, float:4.2E-43)
            r2.mDuration = r0
            r0 = -1
            r2.mLastPosition = r0
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.gh9bl8.xfLjM4 r0 = new vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.gh9bl8.xfLjM4
            r0.<init>()
            r2.mSelectAnimation = r0
            r2.mIsUseEmpty = r1
            r2.mStartUpFetchPosition = r1
            r2.mPreLoadNumber = r1
            if (r4 != 0) goto L3f
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L3f:
            r2.mData = r4
            if (r3 == 0) goto L45
            r2.mLayoutResId = r3
        L45:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.<init>(int, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zvvOD1(java.util.List<T> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.<init>(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.<init>(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$000(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1 r1, int[] r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1.po1pF2(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.access$000(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1, int[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.o2SI45.bzK0g1 access$100(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.o2SI45.bzK0g1 r1 = r1.mLoadMoreView
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.access$100(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1):vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.o2SI45.bzK0g1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ boolean access$200(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = r1.mEnableLoadMoreEndClick
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.access$200(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.uhZfx0 access$300(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$uhZfx0 r1 = r1.mSpanSizeLookup
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.access$300(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1):vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$uhZfx0");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.lZ46U4 access$400(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$lZ46U4 r1 = r1.mRequestLoadMoreListener
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.access$400(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1):vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$lZ46U4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void addAnimation(androidx.recyclerview.widget.RecyclerView.ViewHolder r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5.mOpenAnimationEnable
            if (r0 == 0) goto L38
            boolean r0 = r5.mFirstOnlyEnable
            if (r0 == 0) goto L15
            int r0 = r6.getLayoutPosition()
            int r1 = r5.mLastPosition
            if (r0 <= r1) goto L38
        L15:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.gh9bl8.nnTL08 r0 = r5.mCustomAnimation
            if (r0 == 0) goto L1a
            goto L1c
        L1a:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.gh9bl8.nnTL08 r0 = r5.mSelectAnimation
        L1c:
            android.view.View r1 = r6.itemView
            android.animation.Animator[] r0 = r0.getAnimators(r1)
            int r1 = r0.length
            r2 = 0
        L24:
            if (r2 >= r1) goto L32
            r3 = r0[r2]
            int r4 = r6.getLayoutPosition()
            r5.startAnim(r3, r4)
            int r2 = r2 + 1
            goto L24
        L32:
            int r6 = r6.getLayoutPosition()
            r5.mLastPosition = r6
        L38:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.addAnimation(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.Class bFSja0(java.lang.Class r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.reflect.Type r5 = r5.getGenericSuperclass()
            boolean r0 = r5 instanceof java.lang.reflect.ParameterizedType
            if (r0 == 0) goto L2b
            java.lang.reflect.ParameterizedType r5 = (java.lang.reflect.ParameterizedType) r5
            java.lang.reflect.Type[] r5 = r5.getActualTypeArguments()
            int r0 = r5.length
            r1 = 0
        L15:
            if (r1 >= r0) goto L2b
            r2 = r5[r1]
            boolean r3 = r2 instanceof java.lang.Class
            if (r3 == 0) goto L28
            java.lang.Class r2 = (java.lang.Class) r2
            java.lang.Class<vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88> r3 = vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88.class
            boolean r3 = r3.isAssignableFrom(r2)
            if (r3 == 0) goto L28
            return r2
        L28:
            int r1 = r1 + 1
            goto L15
        L2b:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.bFSja0(java.lang.Class):java.lang.Class");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private K bZ10K5(java.lang.Class r5, android.view.View r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5.isMemberClass()     // Catch: java.lang.reflect.InvocationTargetException -> L4e java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L58 java.lang.NoSuchMethodException -> L5d
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L36
            int r0 = r5.getModifiers()     // Catch: java.lang.reflect.InvocationTargetException -> L4e java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L58 java.lang.NoSuchMethodException -> L5d
            boolean r0 = java.lang.reflect.Modifier.isStatic(r0)     // Catch: java.lang.reflect.InvocationTargetException -> L4e java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L58 java.lang.NoSuchMethodException -> L5d
            if (r0 != 0) goto L36
            r0 = 2
            java.lang.Class[] r0 = new java.lang.Class[r0]     // Catch: java.lang.reflect.InvocationTargetException -> L4e java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L58 java.lang.NoSuchMethodException -> L5d
            java.lang.Class r3 = r4.getClass()     // Catch: java.lang.reflect.InvocationTargetException -> L4e java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L58 java.lang.NoSuchMethodException -> L5d
            r0[r1] = r3     // Catch: java.lang.reflect.InvocationTargetException -> L4e java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L58 java.lang.NoSuchMethodException -> L5d
            java.lang.Class<android.view.View> r1 = android.view.View.class
            r0[r2] = r1     // Catch: java.lang.reflect.InvocationTargetException -> L4e java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L58 java.lang.NoSuchMethodException -> L5d
            java.lang.reflect.Constructor r5 = r5.getDeclaredConstructor(r0)     // Catch: java.lang.reflect.InvocationTargetException -> L4e java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L58 java.lang.NoSuchMethodException -> L5d
            r5.setAccessible(r2)     // Catch: java.lang.reflect.InvocationTargetException -> L4e java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L58 java.lang.NoSuchMethodException -> L5d
            java.lang.Object[] r6 = new java.lang.Object[]{r4, r6}     // Catch: java.lang.reflect.InvocationTargetException -> L4e java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L58 java.lang.NoSuchMethodException -> L5d
            java.lang.Object r5 = r5.newInstance(r6)     // Catch: java.lang.reflect.InvocationTargetException -> L4e java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L58 java.lang.NoSuchMethodException -> L5d
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88 r5 = (vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88) r5     // Catch: java.lang.reflect.InvocationTargetException -> L4e java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L58 java.lang.NoSuchMethodException -> L5d
            return r5
        L36:
            java.lang.Class[] r0 = new java.lang.Class[r2]     // Catch: java.lang.reflect.InvocationTargetException -> L4e java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L58 java.lang.NoSuchMethodException -> L5d
            java.lang.Class<android.view.View> r3 = android.view.View.class
            r0[r1] = r3     // Catch: java.lang.reflect.InvocationTargetException -> L4e java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L58 java.lang.NoSuchMethodException -> L5d
            java.lang.reflect.Constructor r5 = r5.getDeclaredConstructor(r0)     // Catch: java.lang.reflect.InvocationTargetException -> L4e java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L58 java.lang.NoSuchMethodException -> L5d
            r5.setAccessible(r2)     // Catch: java.lang.reflect.InvocationTargetException -> L4e java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L58 java.lang.NoSuchMethodException -> L5d
            java.lang.Object[] r6 = new java.lang.Object[]{r6}     // Catch: java.lang.reflect.InvocationTargetException -> L4e java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L58 java.lang.NoSuchMethodException -> L5d
            java.lang.Object r5 = r5.newInstance(r6)     // Catch: java.lang.reflect.InvocationTargetException -> L4e java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L58 java.lang.NoSuchMethodException -> L5d
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88 r5 = (vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88) r5     // Catch: java.lang.reflect.InvocationTargetException -> L4e java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L58 java.lang.NoSuchMethodException -> L5d
            return r5
        L4e:
            r5 = move-exception
            r5.printStackTrace()
            goto L61
        L53:
            r5 = move-exception
            r5.printStackTrace()
            goto L61
        L58:
            r5 = move-exception
            r5.printStackTrace()
            goto L61
        L5d:
            r5 = move-exception
            r5.printStackTrace()
        L61:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.bZ10K5(java.lang.Class, android.view.View):vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int cQhFp5(int r6, java.util.List r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r7.size()
            int r6 = r6 + r0
            int r6 = r6 + (-1)
            int r0 = r7.size()
            int r0 = r0 + (-1)
            r1 = 0
        L13:
            if (r0 < 0) goto L44
            java.lang.Object r2 = r7.get(r0)
            boolean r2 = r2 instanceof vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.hlK2y4.ve1Pn4
            if (r2 == 0) goto L3f
            java.lang.Object r2 = r7.get(r0)
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.hlK2y4.ve1Pn4 r2 = (vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.hlK2y4.ve1Pn4) r2
            boolean r3 = r2.isExpanded()
            if (r3 == 0) goto L3f
            boolean r3 = r5.sxen25(r2)
            if (r3 == 0) goto L3f
            java.util.List r2 = r2.getSubItems()
            java.util.List<T> r3 = r5.mData
            int r4 = r6 + 1
            r3.addAll(r4, r2)
            int r2 = r5.cQhFp5(r4, r2)
            int r1 = r1 + r2
        L3f:
            int r0 = r0 + (-1)
            int r6 = r6 + (-1)
            goto L13
        L44:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.cQhFp5(int, java.util.List):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void checkNotNull() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.RecyclerView r0 = r2.getRecyclerView()
            if (r0 == 0) goto Lc
            return
        Lc:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "n97"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.checkNotNull():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int e5oJM4() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.getEmptyViewCount()
            r1 = 1
            r2 = 0
            if (r0 != r1) goto L14
            boolean r0 = r3.mHeadAndEmptyEnable
            if (r0 == 0) goto L12
            return r2
        L12:
            r0 = -1
            return r0
        L14:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.e5oJM4():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int getItemPosition(T r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L18
            java.util.List<T> r0 = r1.mData
            if (r0 == 0) goto L18
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L18
            java.util.List<T> r0 = r1.mData
            int r2 = r0.indexOf(r2)
            goto L19
        L18:
            r2 = -1
        L19:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.getItemPosition(java.lang.Object):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.hlK2y4.ve1Pn4 hBPmO2(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r2 = r1.getItem(r2)
            boolean r0 = r1.isExpandable(r2)
            if (r0 == 0) goto L12
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.hlK2y4.ve1Pn4 r2 = (vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.hlK2y4.ve1Pn4) r2
            return r2
        L12:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.hBPmO2(int):vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.hlK2y4.ve1Pn4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void hX6h53(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.getLoadMoreViewCount()
            if (r0 != 0) goto Lc
            return
        Lc:
            int r0 = r2.getItemCount()
            int r1 = r2.mPreLoadNumber
            int r0 = r0 - r1
            if (r3 >= r0) goto L16
            return
        L16:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.o2SI45.bzK0g1 r3 = r2.mLoadMoreView
            int r3 = r3.getLoadMoreStatus()
            r0 = 1
            if (r3 == r0) goto L20
            return
        L20:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.o2SI45.bzK0g1 r3 = r2.mLoadMoreView
            r1 = 2
            r3.setLoadMoreStatus(r1)
            boolean r3 = r2.mLoading
            if (r3 != 0) goto L44
            r2.mLoading = r0
            androidx.recyclerview.widget.RecyclerView r3 = r2.getRecyclerView()
            if (r3 == 0) goto L3f
            androidx.recyclerview.widget.RecyclerView r3 = r2.getRecyclerView()
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$7 r0 = new vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$7
            r0.<init>(r2)
            r3.post(r0)
            goto L44
        L3f:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$lZ46U4 r3 = r2.mRequestLoadMoreListener
            r3.onLoadMoreRequested()
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.hX6h53(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void iIlci0(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<T> r0 = r1.mData
            if (r0 != 0) goto Lb
            r0 = 0
            goto Lf
        Lb:
            int r0 = r0.size()
        Lf:
            if (r0 != r2) goto L14
            r1.notifyDataSetChanged()
        L14:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.iIlci0(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void jmk9i8(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isUpFetchEnable()
            if (r0 == 0) goto L1d
            boolean r0 = r1.isUpFetching()
            if (r0 == 0) goto L12
            goto L1d
        L12:
            int r0 = r1.mStartUpFetchPosition
            if (r2 > r0) goto L1d
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$aCIU14 r2 = r1.mUpFetchListener
            if (r2 == 0) goto L1d
            r2.onUpFetch()
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.jmk9i8(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int lHz8G4(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r5 = r4.getItem(r5)
            boolean r0 = r4.isExpandable(r5)
            r1 = 0
            if (r0 != 0) goto L11
            return r1
        L11:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.hlK2y4.ve1Pn4 r5 = (vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.hlK2y4.ve1Pn4) r5
            boolean r0 = r5.isExpanded()
            if (r0 == 0) goto L43
            java.util.List r5 = r5.getSubItems()
            int r0 = r5.size()
            int r0 = r0 + (-1)
        L23:
            if (r0 < 0) goto L43
            java.lang.Object r2 = r5.get(r0)
            int r3 = r4.getItemPosition(r2)
            if (r3 >= 0) goto L30
            goto L40
        L30:
            boolean r2 = r2 instanceof vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.hlK2y4.ve1Pn4
            if (r2 == 0) goto L39
            int r2 = r4.lHz8G4(r3)
            int r1 = r1 + r2
        L39:
            java.util.List<T> r2 = r4.mData
            r2.remove(r3)
            int r1 = r1 + 1
        L40:
            int r0 = r0 + (-1)
            goto L23
        L43:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.lHz8G4(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void ld2EY6(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.lZ46U4 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mRequestLoadMoreListener = r2
            r2 = 1
            r1.mNextLoadEnable = r2
            r1.mLoadMoreEnable = r2
            r2 = 0
            r1.mLoading = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.ld2EY6(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$lZ46U4):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private K mwxZT7(android.view.ViewGroup r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.o2SI45.bzK0g1 r0 = r2.mLoadMoreView
            int r0 = r0.getLayoutId()
            android.view.View r3 = r2.getItemView(r0, r3)
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88 r3 = r2.createBaseViewHolder(r3)
            android.view.View r0 = r3.itemView
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$3 r1 = new vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$3
            r1.<init>(r2)
            r0.setOnClickListener(r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.mwxZT7(android.view.ViewGroup):vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void ogqIp5(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88 r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 != 0) goto L8
            return
        L8:
            android.view.View r0 = r3.itemView
            if (r0 != 0) goto Ld
            return
        Ld:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$h6Xwi8 r1 = r2.getOnItemClickListener()
            if (r1 == 0) goto L1b
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$5 r1 = new vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$5
            r1.<init>(r2, r3)
            r0.setOnClickListener(r1)
        L1b:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$gerGm1 r1 = r2.getOnItemLongClickListener()
            if (r1 == 0) goto L29
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$6 r1 = new vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$6
            r1.<init>(r2, r3)
            r0.setOnLongClickListener(r1)
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.ogqIp5(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int po1pF2(int[] r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -1
            if (r5 == 0) goto L18
            int r1 = r5.length
            if (r1 != 0) goto Lc
            goto L18
        Lc:
            int r1 = r5.length
            r2 = 0
        Le:
            if (r2 >= r1) goto L18
            r3 = r5[r2]
            if (r3 <= r0) goto L15
            r0 = r3
        L15:
            int r2 = r2 + 1
            goto Le
        L18:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.po1pF2(int[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int qBGP63() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.getEmptyViewCount()
            r1 = 1
            if (r0 != r1) goto L1e
            boolean r0 = r2.mHeadAndEmptyEnable
            if (r0 == 0) goto L17
            int r0 = r2.getHeaderLayoutCount()
            if (r0 == 0) goto L17
            r1 = 2
        L17:
            boolean r0 = r2.mFootAndEmptyEnable
            if (r0 == 0) goto L1c
            return r1
        L1c:
            r0 = -1
            return r0
        L1e:
            int r0 = r2.getHeaderLayoutCount()
            java.util.List<T> r1 = r2.mData
            int r1 = r1.size()
            int r0 = r0 + r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.qBGP63():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setRecyclerView(androidx.recyclerview.widget.RecyclerView r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mRecyclerView = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setRecyclerView(androidx.recyclerview.widget.RecyclerView):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean sxen25(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.hlK2y4.ve1Pn4 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r2 != 0) goto L9
            return r0
        L9:
            java.util.List r2 = r2.getSubItems()
            if (r2 == 0) goto L16
            int r2 = r2.size()
            if (r2 <= 0) goto L16
            r0 = 1
        L16:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.sxen25(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.hlK2y4.ve1Pn4):boolean");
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
    public void add(int r2, T r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.addData(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.add(int, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addData(int r2, T r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<T> r0 = r1.mData
            r0.add(r2, r3)
            int r3 = r1.getHeaderLayoutCount()
            int r2 = r2 + r3
            r1.notifyItemInserted(r2)
            r2 = 1
            r1.iIlci0(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.addData(int, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addData(int r2, java.util.Collection<? extends T> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<T> r0 = r1.mData
            r0.addAll(r2, r3)
            int r0 = r1.getHeaderLayoutCount()
            int r2 = r2 + r0
            int r0 = r3.size()
            r1.notifyItemRangeInserted(r2, r0)
            int r2 = r3.size()
            r1.iIlci0(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.addData(int, java.util.Collection):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addData(T r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<T> r0 = r1.mData
            r0.add(r2)
            java.util.List<T> r2 = r1.mData
            int r2 = r2.size()
            int r0 = r1.getHeaderLayoutCount()
            int r2 = r2 + r0
            r1.notifyItemInserted(r2)
            r2 = 1
            r1.iIlci0(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.addData(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addData(java.util.Collection<? extends T> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<T> r0 = r2.mData
            r0.addAll(r3)
            java.util.List<T> r0 = r2.mData
            int r0 = r0.size()
            int r1 = r3.size()
            int r0 = r0 - r1
            int r1 = r2.getHeaderLayoutCount()
            int r0 = r0 + r1
            int r1 = r3.size()
            r2.notifyItemRangeInserted(r0, r1)
            int r3 = r3.size()
            r2.iIlci0(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.addData(java.util.Collection):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int addFooterView(android.view.View r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -1
            r1 = 1
            int r3 = r2.addFooterView(r3, r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.addFooterView(android.view.View):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int addFooterView(android.view.View r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            int r2 = r1.addFooterView(r2, r3, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.addFooterView(android.view.View, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int addFooterView(android.view.View r5, int r6, int r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.LinearLayout r0 = r4.mFooterLayout
            r1 = -1
            r2 = 1
            if (r0 != 0) goto L35
            android.widget.LinearLayout r0 = new android.widget.LinearLayout
            android.content.Context r3 = r5.getContext()
            r0.<init>(r3)
            r4.mFooterLayout = r0
            r3 = -2
            if (r7 != r2) goto L27
            r0.setOrientation(r2)
            android.widget.LinearLayout r7 = r4.mFooterLayout
            androidx.recyclerview.widget.RecyclerView$LayoutParams r0 = new androidx.recyclerview.widget.RecyclerView$LayoutParams
            r0.<init>(r1, r3)
            r7.setLayoutParams(r0)
            goto L35
        L27:
            r7 = 0
            r0.setOrientation(r7)
            android.widget.LinearLayout r7 = r4.mFooterLayout
            androidx.recyclerview.widget.RecyclerView$LayoutParams r0 = new androidx.recyclerview.widget.RecyclerView$LayoutParams
            r0.<init>(r3, r1)
            r7.setLayoutParams(r0)
        L35:
            android.widget.LinearLayout r7 = r4.mFooterLayout
            int r7 = r7.getChildCount()
            if (r6 < 0) goto L3f
            if (r6 <= r7) goto L40
        L3f:
            r6 = r7
        L40:
            android.widget.LinearLayout r7 = r4.mFooterLayout
            r7.addView(r5, r6)
            android.widget.LinearLayout r5 = r4.mFooterLayout
            int r5 = r5.getChildCount()
            if (r5 != r2) goto L56
            int r5 = r4.qBGP63()
            if (r5 == r1) goto L56
            r4.notifyItemInserted(r5)
        L56:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.addFooterView(android.view.View, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int addHeaderView(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -1
            int r2 = r1.addHeaderView(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.addHeaderView(android.view.View):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int addHeaderView(android.view.View r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            int r2 = r1.addHeaderView(r2, r3, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.addHeaderView(android.view.View, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int addHeaderView(android.view.View r5, int r6, int r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.LinearLayout r0 = r4.mHeaderLayout
            r1 = -1
            r2 = 1
            if (r0 != 0) goto L35
            android.widget.LinearLayout r0 = new android.widget.LinearLayout
            android.content.Context r3 = r5.getContext()
            r0.<init>(r3)
            r4.mHeaderLayout = r0
            r3 = -2
            if (r7 != r2) goto L27
            r0.setOrientation(r2)
            android.widget.LinearLayout r7 = r4.mHeaderLayout
            androidx.recyclerview.widget.RecyclerView$LayoutParams r0 = new androidx.recyclerview.widget.RecyclerView$LayoutParams
            r0.<init>(r1, r3)
            r7.setLayoutParams(r0)
            goto L35
        L27:
            r7 = 0
            r0.setOrientation(r7)
            android.widget.LinearLayout r7 = r4.mHeaderLayout
            androidx.recyclerview.widget.RecyclerView$LayoutParams r0 = new androidx.recyclerview.widget.RecyclerView$LayoutParams
            r0.<init>(r3, r1)
            r7.setLayoutParams(r0)
        L35:
            android.widget.LinearLayout r7 = r4.mHeaderLayout
            int r7 = r7.getChildCount()
            if (r6 < 0) goto L3f
            if (r6 <= r7) goto L40
        L3f:
            r6 = r7
        L40:
            android.widget.LinearLayout r7 = r4.mHeaderLayout
            r7.addView(r5, r6)
            android.widget.LinearLayout r5 = r4.mHeaderLayout
            int r5 = r5.getChildCount()
            if (r5 != r2) goto L56
            int r5 = r4.e5oJM4()
            if (r5 == r1) goto L56
            r4.notifyItemInserted(r5)
        L56:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.addHeaderView(android.view.View, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void bindToRecyclerView(androidx.recyclerview.widget.RecyclerView r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.RecyclerView r0 = r1.getRecyclerView()
            if (r0 != 0) goto L16
            r1.setRecyclerView(r2)
            androidx.recyclerview.widget.RecyclerView r2 = r1.getRecyclerView()
            r2.setAdapter(r1)
            return
        L16:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r0 = "n98"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.bindToRecyclerView(androidx.recyclerview.widget.RecyclerView):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int collapse(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            int r2 = r1.collapse(r2, r0, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.collapse(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int collapse(int r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            int r2 = r1.collapse(r2, r3, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.collapse(int, boolean):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int collapse(int r4, boolean r5, boolean r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.getHeaderLayoutCount()
            int r4 = r4 - r0
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.hlK2y4.ve1Pn4 r0 = r3.hBPmO2(r4)
            r1 = 0
            if (r0 != 0) goto L12
            return r1
        L12:
            int r2 = r3.lHz8G4(r4)
            r0.setExpanded(r1)
            int r0 = r3.getHeaderLayoutCount()
            int r4 = r4 + r0
            if (r6 == 0) goto L2e
            if (r5 == 0) goto L2b
            r3.notifyItemChanged(r4)
            int r4 = r4 + 1
            r3.notifyItemRangeRemoved(r4, r2)
            goto L2e
        L2b:
            r3.notifyDataSetChanged()
        L2e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.collapse(int, boolean, boolean):int");
    }

    protected abstract void convert(K k, T t);

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected K createBaseViewHolder(android.view.View r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class r0 = r2.getClass()
            r1 = 0
        La:
            if (r1 != 0) goto L17
            if (r0 == 0) goto L17
            java.lang.Class r1 = r2.bFSja0(r0)
            java.lang.Class r0 = r0.getSuperclass()
            goto La
        L17:
            if (r1 != 0) goto L1f
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88 r0 = new vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88
            r0.<init>(r3)
            goto L23
        L1f:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88 r0 = r2.bZ10K5(r1, r3)
        L23:
            if (r0 == 0) goto L26
            goto L2b
        L26:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88 r0 = new vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88
            r0.<init>(r3)
        L2b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.createBaseViewHolder(android.view.View):vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected K createBaseViewHolder(android.view.ViewGroup r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r2 = r1.getItemView(r3, r2)
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88 r2 = r1.createBaseViewHolder(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.createBaseViewHolder(android.view.ViewGroup, int):vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void disableLoadMoreIfNotFullPage() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.checkNotNull()
            androidx.recyclerview.widget.RecyclerView r0 = r1.getRecyclerView()
            r1.disableLoadMoreIfNotFullPage(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.disableLoadMoreIfNotFullPage():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void disableLoadMoreIfNotFullPage(androidx.recyclerview.widget.RecyclerView r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r4.setEnableLoadMore(r0)
            if (r5 != 0) goto Lc
            return
        Lc:
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r5.getLayoutManager()
            if (r0 != 0) goto L13
            return
        L13:
            boolean r1 = r0 instanceof androidx.recyclerview.widget.LinearLayoutManager
            r2 = 50
            if (r1 == 0) goto L24
            androidx.recyclerview.widget.LinearLayoutManager r0 = (androidx.recyclerview.widget.LinearLayoutManager) r0
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$1 r1 = new vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$1
            r1.<init>(r4, r0)
            r5.postDelayed(r1, r2)
            goto L32
        L24:
            boolean r1 = r0 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager
            if (r1 == 0) goto L32
            androidx.recyclerview.widget.StaggeredGridLayoutManager r0 = (androidx.recyclerview.widget.StaggeredGridLayoutManager) r0
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$2 r1 = new vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$2
            r1.<init>(r4, r0)
            r5.postDelayed(r1, r2)
        L32:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.disableLoadMoreIfNotFullPage(androidx.recyclerview.widget.RecyclerView):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void enableLoadMoreEndClick(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mEnableLoadMoreEndClick = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.enableLoadMoreEndClick(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int expand(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            int r2 = r1.expand(r2, r0, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.expand(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int expand(int r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            int r2 = r1.expand(r2, r3, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.expand(int, boolean):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int expand(int r6, boolean r7, boolean r8) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.getHeaderLayoutCount()
            int r6 = r6 - r0
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.hlK2y4.ve1Pn4 r0 = r5.hBPmO2(r6)
            r1 = 0
            if (r0 != 0) goto L12
            return r1
        L12:
            boolean r2 = r5.sxen25(r0)
            if (r2 != 0) goto L1c
            r0.setExpanded(r1)
            return r1
        L1c:
            boolean r2 = r0.isExpanded()
            r3 = 1
            if (r2 != 0) goto L3b
            java.util.List r1 = r0.getSubItems()
            java.util.List<T> r2 = r5.mData
            int r4 = r6 + 1
            r2.addAll(r4, r1)
            int r2 = r5.cQhFp5(r4, r1)
            r0.setExpanded(r3)
            int r0 = r1.size()
            int r1 = r2 + r0
        L3b:
            int r0 = r5.getHeaderLayoutCount()
            int r6 = r6 + r0
            if (r8 == 0) goto L4f
            if (r7 == 0) goto L4c
            r5.notifyItemChanged(r6)
            int r6 = r6 + r3
            r5.notifyItemRangeInserted(r6, r1)
            goto L4f
        L4c:
            r5.notifyDataSetChanged()
        L4f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.expand(int, boolean, boolean):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int expandAll(int r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r3 = r3 ^ r0
            int r2 = r1.expandAll(r2, r0, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.expandAll(int, boolean):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int expandAll(int r6, boolean r7, boolean r8) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.getHeaderLayoutCount()
            int r6 = r6 - r0
            int r0 = r6 + 1
            java.util.List<T> r1 = r5.mData
            int r1 = r1.size()
            if (r0 >= r1) goto L19
            java.lang.Object r1 = r5.getItem(r0)
            goto L1a
        L19:
            r1 = 0
        L1a:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.hlK2y4.ve1Pn4 r2 = r5.hBPmO2(r6)
            r3 = 0
            if (r2 == 0) goto L66
            boolean r2 = r5.sxen25(r2)
            if (r2 != 0) goto L28
            goto L66
        L28:
            int r2 = r5.getHeaderLayoutCount()
            int r2 = r2 + r6
            int r2 = r5.expand(r2, r3, r3)
        L31:
            java.util.List<T> r4 = r5.mData
            int r4 = r4.size()
            if (r0 >= r4) goto L53
            java.lang.Object r4 = r5.getItem(r0)
            if (r4 != r1) goto L40
            goto L53
        L40:
            boolean r4 = r5.isExpandable(r4)
            if (r4 == 0) goto L50
            int r4 = r5.getHeaderLayoutCount()
            int r4 = r4 + r0
            int r4 = r5.expand(r4, r3, r3)
            int r2 = r2 + r4
        L50:
            int r0 = r0 + 1
            goto L31
        L53:
            if (r8 == 0) goto L65
            if (r7 == 0) goto L62
            int r7 = r5.getHeaderLayoutCount()
            int r6 = r6 + r7
            int r6 = r6 + 1
            r5.notifyItemRangeInserted(r6, r2)
            goto L65
        L62:
            r5.notifyDataSetChanged()
        L65:
            return r2
        L66:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.expandAll(int, boolean, boolean):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void expandAll() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<T> r0 = r2.mData
            int r0 = r0.size()
            int r0 = r0 + (-1)
            int r1 = r2.getHeaderLayoutCount()
            int r0 = r0 + r1
        L12:
            int r1 = r2.getHeaderLayoutCount()
            if (r0 < r1) goto L1f
            r1 = 0
            r2.expandAll(r0, r1, r1)
            int r0 = r0 + (-1)
            goto L12
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.expandAll():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<T> getData() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<T> r0 = r1.mData
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.getData():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected int getDefItemViewType(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.q1Dr30.nS3yz7<T> r0 = r2.mMultiTypeDelegate
            if (r0 == 0) goto L10
            java.util.List<T> r1 = r2.mData
            int r3 = r0.getDefItemViewType(r1, r3)
            return r3
        L10:
            int r3 = super.getItemViewType(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.getDefItemViewType(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.view.View getEmptyView() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.FrameLayout r0 = r1.mEmptyLayout
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.getEmptyView():android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getEmptyViewCount() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.FrameLayout r0 = r2.mEmptyLayout
            r1 = 0
            if (r0 == 0) goto L21
            int r0 = r0.getChildCount()
            if (r0 != 0) goto L11
            goto L21
        L11:
            boolean r0 = r2.mIsUseEmpty
            if (r0 != 0) goto L16
            return r1
        L16:
            java.util.List<T> r0 = r2.mData
            int r0 = r0.size()
            if (r0 == 0) goto L1f
            return r1
        L1f:
            r0 = 1
            return r0
        L21:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.getEmptyViewCount():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.widget.LinearLayout getFooterLayout() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.LinearLayout r0 = r1.mFooterLayout
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.getFooterLayout():android.widget.LinearLayout");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getFooterLayoutCount() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.LinearLayout r0 = r1.mFooterLayout
            if (r0 == 0) goto L12
            int r0 = r0.getChildCount()
            if (r0 != 0) goto L10
            goto L12
        L10:
            r0 = 1
            return r0
        L12:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.getFooterLayoutCount():int");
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
    public int getFooterViewsCount() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.getFooterLayoutCount()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.getFooterViewsCount():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.widget.LinearLayout getHeaderLayout() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.LinearLayout r0 = r1.mHeaderLayout
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.getHeaderLayout():android.widget.LinearLayout");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getHeaderLayoutCount() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.LinearLayout r0 = r1.mHeaderLayout
            if (r0 == 0) goto L12
            int r0 = r0.getChildCount()
            if (r0 != 0) goto L10
            goto L12
        L10:
            r0 = 1
            return r0
        L12:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.getHeaderLayoutCount():int");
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
    public int getHeaderViewsCount() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.getHeaderLayoutCount()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.getHeaderViewsCount():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public T getItem(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<T> r0 = r1.mData
            int r0 = r0.size()
            if (r2 >= r0) goto L14
            java.util.List<T> r0 = r1.mData
            java.lang.Object r2 = r0.get(r2)
            return r2
        L14:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.getItem(int):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.getEmptyViewCount()
            r1 = 1
            if (r0 != r1) goto L24
            boolean r0 = r2.mHeadAndEmptyEnable
            if (r0 == 0) goto L17
            int r0 = r2.getHeaderLayoutCount()
            if (r0 == 0) goto L17
            r1 = 2
        L17:
            boolean r0 = r2.mFootAndEmptyEnable
            if (r0 == 0) goto L39
            int r0 = r2.getFooterLayoutCount()
            if (r0 == 0) goto L39
            int r1 = r1 + 1
            goto L39
        L24:
            int r0 = r2.getHeaderLayoutCount()
            java.util.List<T> r1 = r2.mData
            int r1 = r1.size()
            int r0 = r0 + r1
            int r1 = r2.getFooterLayoutCount()
            int r0 = r0 + r1
            int r1 = r2.getLoadMoreViewCount()
            int r1 = r1 + r0
        L39:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.getItemCount():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = (long) r3
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.getItemId(int):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected android.view.View getItemView(int r3, android.view.ViewGroup r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.LayoutInflater r0 = r2.mLayoutInflater
            r1 = 0
            android.view.View r3 = r0.inflate(r3, r4, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.getItemView(int, android.view.ViewGroup):android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.getEmptyViewCount()
            r1 = 273(0x111, float:3.83E-43)
            r2 = 819(0x333, float:1.148E-42)
            r3 = 1
            if (r0 != r3) goto L30
            boolean r0 = r5.mHeadAndEmptyEnable
            if (r0 == 0) goto L1c
            int r0 = r5.getHeaderLayoutCount()
            if (r0 == 0) goto L1c
            r0 = r3
            goto L1d
        L1c:
            r0 = 0
        L1d:
            r4 = 1365(0x555, float:1.913E-42)
            if (r6 == 0) goto L2c
            if (r6 == r3) goto L28
            r0 = 2
            if (r6 == r0) goto L27
            return r4
        L27:
            return r2
        L28:
            if (r0 == 0) goto L2b
            return r4
        L2b:
            return r2
        L2c:
            if (r0 == 0) goto L2f
            return r1
        L2f:
            return r4
        L30:
            int r0 = r5.getHeaderLayoutCount()
            if (r6 >= r0) goto L37
            return r1
        L37:
            int r6 = r6 - r0
            java.util.List<T> r0 = r5.mData
            int r0 = r0.size()
            if (r6 >= r0) goto L45
            int r6 = r5.getDefItemViewType(r6)
            return r6
        L45:
            int r6 = r6 - r0
            int r0 = r5.getFooterLayoutCount()
            if (r6 >= r0) goto L4d
            return r2
        L4d:
            r6 = 546(0x222, float:7.65E-43)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.getItemViewType(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getLoadMoreViewCount() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$lZ46U4 r0 = r2.mRequestLoadMoreListener
            r1 = 0
            if (r0 == 0) goto L27
            boolean r0 = r2.mLoadMoreEnable
            if (r0 != 0) goto Lf
            goto L27
        Lf:
            boolean r0 = r2.mNextLoadEnable
            if (r0 != 0) goto L1c
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.o2SI45.bzK0g1 r0 = r2.mLoadMoreView
            boolean r0 = r0.isLoadEndMoreGone()
            if (r0 == 0) goto L1c
            return r1
        L1c:
            java.util.List<T> r0 = r2.mData
            int r0 = r0.size()
            if (r0 != 0) goto L25
            return r1
        L25:
            r0 = 1
            return r0
        L27:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.getLoadMoreViewCount():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getLoadMoreViewPosition() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.getHeaderLayoutCount()
            java.util.List<T> r1 = r2.mData
            int r1 = r1.size()
            int r0 = r0 + r1
            int r1 = r2.getFooterLayoutCount()
            int r0 = r0 + r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.getLoadMoreViewPosition():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.q1Dr30.nS3yz7<T> getMultiTypeDelegate() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.q1Dr30.nS3yz7<T> r0 = r1.mMultiTypeDelegate
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.getMultiTypeDelegate():vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.q1Dr30.nS3yz7");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.uIWmX7 getOnItemChildClickListener() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$uIWmX7 r0 = r1.mOnItemChildClickListener
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.getOnItemChildClickListener():vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$uIWmX7");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.rFSq98 getOnItemChildLongClickListener() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$rFSq98 r0 = r1.mOnItemChildLongClickListener
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.getOnItemChildLongClickListener():vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$rFSq98");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.h6Xwi8 getOnItemClickListener() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$h6Xwi8 r0 = r1.mOnItemClickListener
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.getOnItemClickListener():vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$h6Xwi8");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.gerGm1 getOnItemLongClickListener() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$gerGm1 r0 = r1.mOnItemLongClickListener
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.getOnItemLongClickListener():vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$gerGm1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getParentPosition(T r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.getItemPosition(r5)
            r1 = -1
            if (r0 != r1) goto Ld
            return r1
        Ld:
            boolean r2 = r5 instanceof vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.hlK2y4.ve1Pn4
            if (r2 == 0) goto L18
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.hlK2y4.ve1Pn4 r5 = (vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.hlK2y4.ve1Pn4) r5
            int r5 = r5.getLevel()
            goto L1b
        L18:
            r5 = 2147483647(0x7fffffff, float:NaN)
        L1b:
            if (r5 != 0) goto L1e
            return r0
        L1e:
            if (r5 != r1) goto L21
            return r1
        L21:
            if (r0 < 0) goto L3f
            java.util.List<T> r2 = r4.mData
            java.lang.Object r2 = r2.get(r0)
            boolean r3 = r2 instanceof vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.hlK2y4.ve1Pn4
            if (r3 == 0) goto L3c
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.hlK2y4.ve1Pn4 r2 = (vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.hlK2y4.ve1Pn4) r2
            int r3 = r2.getLevel()
            if (r3 < 0) goto L3c
            int r2 = r2.getLevel()
            if (r2 >= r5) goto L3c
            return r0
        L3c:
            int r0 = r0 + (-1)
            goto L21
        L3f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.getParentPosition(java.lang.Object):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected androidx.recyclerview.widget.RecyclerView getRecyclerView() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.RecyclerView r0 = r1.mRecyclerView
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.getRecyclerView():androidx.recyclerview.widget.RecyclerView");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.view.View getViewByPosition(int r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.checkNotNull()
            androidx.recyclerview.widget.RecyclerView r0 = r1.getRecyclerView()
            android.view.View r2 = r1.getViewByPosition(r0, r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.getViewByPosition(int, int):android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.view.View getViewByPosition(androidx.recyclerview.widget.RecyclerView r2, int r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r2 != 0) goto L9
            return r0
        L9:
            androidx.recyclerview.widget.RecyclerView$ViewHolder r2 = r2.findViewHolderForLayoutPosition(r3)
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88 r2 = (vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88) r2
            if (r2 != 0) goto L12
            return r0
        L12:
            android.view.View r2 = r2.getView(r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.getViewByPosition(androidx.recyclerview.widget.RecyclerView, int, int):android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isExpandable(T r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto Ld
            boolean r2 = r2 instanceof vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.hlK2y4.ve1Pn4
            if (r2 == 0) goto Ld
            r2 = 1
            goto Le
        Ld:
            r2 = 0
        Le:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.isExpandable(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void isFirstOnly(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mFirstOnlyEnable = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.isFirstOnly(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected boolean isFixedViewType(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1365(0x555, float:1.913E-42)
            if (r2 == r0) goto L18
            r0 = 273(0x111, float:3.83E-43)
            if (r2 == r0) goto L18
            r0 = 819(0x333, float:1.148E-42)
            if (r2 == r0) goto L18
            r0 = 546(0x222, float:7.65E-43)
            if (r2 != r0) goto L16
            goto L18
        L16:
            r2 = 0
            goto L19
        L18:
            r2 = 1
        L19:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.isFixedViewType(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isFooterViewAsFlow() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.footerViewAsFlow
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.isFooterViewAsFlow():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isHeaderViewAsFlow() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.headerViewAsFlow
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.isHeaderViewAsFlow():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isLoadMoreEnable() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mLoadMoreEnable
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.isLoadMoreEnable():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isLoading() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mLoading
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.isLoading():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isUpFetchEnable() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mUpFetchEnable
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.isUpFetchEnable():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isUpFetching() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mUpFetching
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.isUpFetching():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void isUseEmpty(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mIsUseEmpty = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.isUseEmpty(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void loadMoreComplete() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.getLoadMoreViewCount()
            if (r0 != 0) goto Lc
            return
        Lc:
            r0 = 0
            r2.mLoading = r0
            r0 = 1
            r2.mNextLoadEnable = r0
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.o2SI45.bzK0g1 r1 = r2.mLoadMoreView
            r1.setLoadMoreStatus(r0)
            int r0 = r2.getLoadMoreViewPosition()
            r2.notifyItemChanged(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.loadMoreComplete():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void loadMoreEnd() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.loadMoreEnd(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.loadMoreEnd():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void loadMoreEnd(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.getLoadMoreViewCount()
            if (r0 != 0) goto Lc
            return
        Lc:
            r0 = 0
            r1.mLoading = r0
            r1.mNextLoadEnable = r0
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.o2SI45.bzK0g1 r0 = r1.mLoadMoreView
            r0.setLoadMoreEndGone(r2)
            if (r2 == 0) goto L20
            int r2 = r1.getLoadMoreViewPosition()
            r1.notifyItemRemoved(r2)
            goto L2d
        L20:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.o2SI45.bzK0g1 r2 = r1.mLoadMoreView
            r0 = 4
            r2.setLoadMoreStatus(r0)
            int r2 = r1.getLoadMoreViewPosition()
            r1.notifyItemChanged(r2)
        L2d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.loadMoreEnd(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void loadMoreFail() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.getLoadMoreViewCount()
            if (r0 != 0) goto Lc
            return
        Lc:
            r0 = 0
            r2.mLoading = r0
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.o2SI45.bzK0g1 r0 = r2.mLoadMoreView
            r1 = 3
            r0.setLoadMoreStatus(r1)
            int r0 = r2.getLoadMoreViewPosition()
            r2.notifyItemChanged(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.loadMoreFail():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void notifyLoadMoreToLoading() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.o2SI45.bzK0g1 r0 = r2.mLoadMoreView
            int r0 = r0.getLoadMoreStatus()
            r1 = 2
            if (r0 != r1) goto Lf
            return
        Lf:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.o2SI45.bzK0g1 r0 = r2.mLoadMoreView
            r1 = 1
            r0.setLoadMoreStatus(r1)
            int r0 = r2.getLoadMoreViewPosition()
            r2.notifyItemChanged(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.notifyLoadMoreToLoading():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(androidx.recyclerview.widget.RecyclerView r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onAttachedToRecyclerView(r2)
            androidx.recyclerview.widget.RecyclerView$LayoutManager r2 = r2.getLayoutManager()
            boolean r0 = r2 instanceof androidx.recyclerview.widget.GridLayoutManager
            if (r0 == 0) goto L1a
            androidx.recyclerview.widget.GridLayoutManager r2 = (androidx.recyclerview.widget.GridLayoutManager) r2
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$4 r0 = new vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$4
            r0.<init>(r1, r2)
            r2.setSpanSizeLookup(r0)
        L1a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.onAttachedToRecyclerView(androidx.recyclerview.widget.RecyclerView):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88 r2 = (vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88) r2
            r1.onBindViewHolder(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onBindViewHolder(K r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.jmk9i8(r4)
            r2.hX6h53(r4)
            int r0 = r3.getItemViewType()
            if (r0 == 0) goto L34
            r1 = 273(0x111, float:3.83E-43)
            if (r0 == r1) goto L40
            r1 = 546(0x222, float:7.65E-43)
            if (r0 == r1) goto L2e
            r1 = 819(0x333, float:1.148E-42)
            if (r0 == r1) goto L40
            r1 = 1365(0x555, float:1.913E-42)
            if (r0 == r1) goto L40
            int r0 = r2.getHeaderLayoutCount()
            int r4 = r4 - r0
            java.lang.Object r4 = r2.getItem(r4)
            r2.convert(r3, r4)
            goto L40
        L2e:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.o2SI45.bzK0g1 r4 = r2.mLoadMoreView
            r4.convert(r3)
            goto L40
        L34:
            int r0 = r2.getHeaderLayoutCount()
            int r4 = r4 - r0
            java.lang.Object r4 = r2.getItem(r4)
            r2.convert(r3, r4)
        L40:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.onBindViewHolder(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected K onCreateDefViewHolder(android.view.ViewGroup r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.mLayoutResId
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.q1Dr30.nS3yz7<T> r1 = r2.mMultiTypeDelegate
            if (r1 == 0) goto Lf
            int r0 = r1.getLayoutId(r4)
        Lf:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88 r3 = r2.createBaseViewHolder(r3, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.onCreateDefViewHolder(android.view.ViewGroup, int):vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateViewHolder(android.view.ViewGroup r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88 r2 = r1.onCreateViewHolder(r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.onCreateViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public K onCreateViewHolder(android.view.ViewGroup r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r2.getContext()
            r1.mContext = r0
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            r1.mLayoutInflater = r0
            r0 = 273(0x111, float:3.83E-43)
            if (r3 == r0) goto L3c
            r0 = 546(0x222, float:7.65E-43)
            if (r3 == r0) goto L37
            r0 = 819(0x333, float:1.148E-42)
            if (r3 == r0) goto L30
            r0 = 1365(0x555, float:1.913E-42)
            if (r3 == r0) goto L29
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88 r2 = r1.onCreateDefViewHolder(r2, r3)
            r1.ogqIp5(r2)
            goto L42
        L29:
            android.widget.FrameLayout r2 = r1.mEmptyLayout
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88 r2 = r1.createBaseViewHolder(r2)
            goto L42
        L30:
            android.widget.LinearLayout r2 = r1.mFooterLayout
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88 r2 = r1.createBaseViewHolder(r2)
            goto L42
        L37:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88 r2 = r1.mwxZT7(r2)
            goto L42
        L3c:
            android.widget.LinearLayout r2 = r1.mHeaderLayout
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88 r2 = r1.createBaseViewHolder(r2)
        L42:
            r2.setAdapter(r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.onCreateViewHolder(android.view.ViewGroup, int):vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onViewAttachedToWindow(androidx.recyclerview.widget.RecyclerView.ViewHolder r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88 r2 = (vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88) r2
            r1.onViewAttachedToWindow(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.onViewAttachedToWindow(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onViewAttachedToWindow(K r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onViewAttachedToWindow(r3)
            int r0 = r3.getItemViewType()
            r1 = 1365(0x555, float:1.913E-42)
            if (r0 == r1) goto L21
            r1 = 273(0x111, float:3.83E-43)
            if (r0 == r1) goto L21
            r1 = 819(0x333, float:1.148E-42)
            if (r0 == r1) goto L21
            r1 = 546(0x222, float:7.65E-43)
            if (r0 != r1) goto L1d
            goto L21
        L1d:
            r2.addAnimation(r3)
            goto L24
        L21:
            r2.setFullSpan(r3)
        L24:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.onViewAttachedToWindow(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void openLoadAnimation() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1.mOpenAnimationEnable = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.openLoadAnimation():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void openLoadAnimation(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r2.mOpenAnimationEnable = r0
            r1 = 0
            r2.mCustomAnimation = r1
            if (r3 == r0) goto L3a
            r0 = 2
            if (r3 == r0) goto L32
            r0 = 3
            if (r3 == r0) goto L2a
            r0 = 4
            if (r3 == r0) goto L22
            r0 = 5
            if (r3 == r0) goto L1a
            goto L41
        L1a:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.gh9bl8.k6MAp1 r3 = new vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.gh9bl8.k6MAp1
            r3.<init>()
            r2.mSelectAnimation = r3
            goto L41
        L22:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.gh9bl8.a3dXE2 r3 = new vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.gh9bl8.a3dXE2
            r3.<init>()
            r2.mSelectAnimation = r3
            goto L41
        L2a:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.gh9bl8.jj7Hu3 r3 = new vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.gh9bl8.jj7Hu3
            r3.<init>()
            r2.mSelectAnimation = r3
            goto L41
        L32:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.gh9bl8.cymLJ7 r3 = new vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.gh9bl8.cymLJ7
            r3.<init>()
            r2.mSelectAnimation = r3
            goto L41
        L3a:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.gh9bl8.xfLjM4 r3 = new vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.gh9bl8.xfLjM4
            r3.<init>()
            r2.mSelectAnimation = r3
        L41:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.openLoadAnimation(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void openLoadAnimation(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.gh9bl8.nnTL08 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1.mOpenAnimationEnable = r0
            r1.mCustomAnimation = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.openLoadAnimation(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.gh9bl8.nnTL08):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void remove(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<T> r0 = r1.mData
            r0.remove(r2)
            int r0 = r1.getHeaderLayoutCount()
            int r2 = r2 + r0
            r1.notifyItemRemoved(r2)
            r0 = 0
            r1.iIlci0(r0)
            java.util.List<T> r0 = r1.mData
            int r0 = r0.size()
            int r0 = r0 - r2
            r1.notifyItemRangeChanged(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.remove(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void removeAllFooterView() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.getFooterLayoutCount()
            if (r0 != 0) goto Lc
            return
        Lc:
            android.widget.LinearLayout r0 = r2.mFooterLayout
            r0.removeAllViews()
            int r0 = r2.qBGP63()
            r1 = -1
            if (r0 == r1) goto L1b
            r2.notifyItemRemoved(r0)
        L1b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.removeAllFooterView():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void removeAllHeaderView() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.getHeaderLayoutCount()
            if (r0 != 0) goto Lc
            return
        Lc:
            android.widget.LinearLayout r0 = r2.mHeaderLayout
            r0.removeAllViews()
            int r0 = r2.e5oJM4()
            r1 = -1
            if (r0 == r1) goto L1b
            r2.notifyItemRemoved(r0)
        L1b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.removeAllHeaderView():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void removeFooterView(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.getFooterLayoutCount()
            if (r0 != 0) goto Lc
            return
        Lc:
            android.widget.LinearLayout r0 = r1.mFooterLayout
            r0.removeView(r2)
            android.widget.LinearLayout r2 = r1.mFooterLayout
            int r2 = r2.getChildCount()
            if (r2 != 0) goto L23
            int r2 = r1.qBGP63()
            r0 = -1
            if (r2 == r0) goto L23
            r1.notifyItemRemoved(r2)
        L23:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.removeFooterView(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void removeHeaderView(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.getHeaderLayoutCount()
            if (r0 != 0) goto Lc
            return
        Lc:
            android.widget.LinearLayout r0 = r1.mHeaderLayout
            r0.removeView(r2)
            android.widget.LinearLayout r2 = r1.mHeaderLayout
            int r2 = r2.getChildCount()
            if (r2 != 0) goto L23
            int r2 = r1.e5oJM4()
            r0 = -1
            if (r2 == r0) goto L23
            r1.notifyItemRemoved(r2)
        L23:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.removeHeaderView(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void replaceData(java.util.Collection<? extends T> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<T> r0 = r1.mData
            if (r2 == r0) goto L11
            r0.clear()
            java.util.List<T> r0 = r1.mData
            r0.addAll(r2)
        L11:
            r1.notifyDataSetChanged()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.replaceData(java.util.Collection):void");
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
    public void setAutoLoadMoreSize(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.setPreLoadNumber(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setAutoLoadMoreSize(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setData(int r2, T r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<T> r0 = r1.mData
            r0.set(r2, r3)
            int r3 = r1.getHeaderLayoutCount()
            int r2 = r2 + r3
            r1.notifyItemChanged(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setData(int, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setDuration(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mDuration = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setDuration(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setEmptyView(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.checkNotNull()
            androidx.recyclerview.widget.RecyclerView r0 = r1.getRecyclerView()
            r1.setEmptyView(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setEmptyView(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setEmptyView(int r3, android.view.ViewGroup r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r4.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            r1 = 0
            android.view.View r3 = r0.inflate(r3, r4, r1)
            r2.setEmptyView(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setEmptyView(int, android.view.ViewGroup):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setEmptyView(android.view.View r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.FrameLayout r0 = r5.mEmptyLayout
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L31
            android.widget.FrameLayout r0 = new android.widget.FrameLayout
            android.content.Context r3 = r6.getContext()
            r0.<init>(r3)
            r5.mEmptyLayout = r0
            androidx.recyclerview.widget.RecyclerView$LayoutParams r0 = new androidx.recyclerview.widget.RecyclerView$LayoutParams
            r3 = -1
            r0.<init>(r3, r3)
            android.view.ViewGroup$LayoutParams r3 = r6.getLayoutParams()
            if (r3 == 0) goto L2a
            int r4 = r3.width
            r0.width = r4
            int r3 = r3.height
            r0.height = r3
        L2a:
            android.widget.FrameLayout r3 = r5.mEmptyLayout
            r3.setLayoutParams(r0)
            r0 = r1
            goto L32
        L31:
            r0 = r2
        L32:
            android.widget.FrameLayout r3 = r5.mEmptyLayout
            r3.removeAllViews()
            android.widget.FrameLayout r3 = r5.mEmptyLayout
            r3.addView(r6)
            r5.mIsUseEmpty = r1
            if (r0 == 0) goto L55
            int r6 = r5.getEmptyViewCount()
            if (r6 != r1) goto L55
            boolean r6 = r5.mHeadAndEmptyEnable
            if (r6 == 0) goto L51
            int r6 = r5.getHeaderLayoutCount()
            if (r6 == 0) goto L51
            goto L52
        L51:
            r1 = r2
        L52:
            r5.notifyItemInserted(r1)
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setEmptyView(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setEnableLoadMore(boolean r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.getLoadMoreViewCount()
            r2.mLoadMoreEnable = r3
            int r3 = r2.getLoadMoreViewCount()
            r1 = 1
            if (r0 != r1) goto L1c
            if (r3 != 0) goto L2a
            int r3 = r2.getLoadMoreViewPosition()
            r2.notifyItemRemoved(r3)
            goto L2a
        L1c:
            if (r3 != r1) goto L2a
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.o2SI45.bzK0g1 r3 = r2.mLoadMoreView
            r3.setLoadMoreStatus(r1)
            int r3 = r2.getLoadMoreViewPosition()
            r2.notifyItemInserted(r3)
        L2a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setEnableLoadMore(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int setFooterView(android.view.View r3) {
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
            int r3 = r2.setFooterView(r3, r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setFooterView(android.view.View):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int setFooterView(android.view.View r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            int r2 = r1.setFooterView(r2, r3, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setFooterView(android.view.View, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int setFooterView(android.view.View r2, int r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.LinearLayout r0 = r1.mFooterLayout
            if (r0 == 0) goto L1b
            int r0 = r0.getChildCount()
            if (r0 > r3) goto L10
            goto L1b
        L10:
            android.widget.LinearLayout r4 = r1.mFooterLayout
            r4.removeViewAt(r3)
            android.widget.LinearLayout r4 = r1.mFooterLayout
            r4.addView(r2, r3)
            return r3
        L1b:
            int r2 = r1.addFooterView(r2, r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setFooterView(android.view.View, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setFooterViewAsFlow(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.footerViewAsFlow = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setFooterViewAsFlow(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void setFullSpan(androidx.recyclerview.widget.RecyclerView.ViewHolder r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r2.itemView
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            boolean r0 = r0 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams
            if (r0 == 0) goto L1b
            android.view.View r2 = r2.itemView
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r2 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r2
            r0 = 1
            r2.setFullSpan(r0)
        L1b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setFullSpan(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setHeaderAndEmpty(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.setHeaderFooterEmpty(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setHeaderAndEmpty(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setHeaderFooterEmpty(boolean r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mHeadAndEmptyEnable = r2
            r1.mFootAndEmptyEnable = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setHeaderFooterEmpty(boolean, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int setHeaderView(android.view.View r3) {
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
            int r3 = r2.setHeaderView(r3, r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setHeaderView(android.view.View):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int setHeaderView(android.view.View r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            int r2 = r1.setHeaderView(r2, r3, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setHeaderView(android.view.View, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int setHeaderView(android.view.View r2, int r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.LinearLayout r0 = r1.mHeaderLayout
            if (r0 == 0) goto L1b
            int r0 = r0.getChildCount()
            if (r0 > r3) goto L10
            goto L1b
        L10:
            android.widget.LinearLayout r4 = r1.mHeaderLayout
            r4.removeViewAt(r3)
            android.widget.LinearLayout r4 = r1.mHeaderLayout
            r4.addView(r2, r3)
            return r3
        L1b:
            int r2 = r1.addHeaderView(r2, r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setHeaderView(android.view.View, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setHeaderViewAsFlow(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.headerViewAsFlow = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setHeaderViewAsFlow(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setLoadMoreView(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.o2SI45.bzK0g1 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mLoadMoreView = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setLoadMoreView(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.o2SI45.bzK0g1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setMultiTypeDelegate(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.q1Dr30.nS3yz7<T> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mMultiTypeDelegate = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setMultiTypeDelegate(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.q1Dr30.nS3yz7):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setNewData(java.util.List<T> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 != 0) goto Lc
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        Lc:
            r1.mData = r2
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$lZ46U4 r2 = r1.mRequestLoadMoreListener
            if (r2 == 0) goto L1f
            r2 = 1
            r1.mNextLoadEnable = r2
            r1.mLoadMoreEnable = r2
            r0 = 0
            r1.mLoading = r0
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.o2SI45.bzK0g1 r0 = r1.mLoadMoreView
            r0.setLoadMoreStatus(r2)
        L1f:
            r2 = -1
            r1.mLastPosition = r2
            r1.notifyDataSetChanged()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setNewData(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setNotDoAnimationCount(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mLastPosition = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setNotDoAnimationCount(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setOnItemChildClickListener(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.uIWmX7 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mOnItemChildClickListener = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setOnItemChildClickListener(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$uIWmX7):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setOnItemChildLongClickListener(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.rFSq98 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mOnItemChildLongClickListener = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setOnItemChildLongClickListener(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$rFSq98):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setOnItemClickListener(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.h6Xwi8 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mOnItemClickListener = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setOnItemClickListener(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$h6Xwi8):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setOnItemLongClickListener(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.gerGm1 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mOnItemLongClickListener = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setOnItemLongClickListener(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$gerGm1):void");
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
    public void setOnLoadMoreListener(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.lZ46U4 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.ld2EY6(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setOnLoadMoreListener(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$lZ46U4):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setOnLoadMoreListener(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.lZ46U4 r2, androidx.recyclerview.widget.RecyclerView r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.ld2EY6(r2)
            androidx.recyclerview.widget.RecyclerView r2 = r1.getRecyclerView()
            if (r2 != 0) goto L11
            r1.setRecyclerView(r3)
        L11:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setOnLoadMoreListener(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$lZ46U4, androidx.recyclerview.widget.RecyclerView):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setPreLoadNumber(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r2 <= r0) goto La
            r1.mPreLoadNumber = r2
        La:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setPreLoadNumber(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setSpanSizeLookup(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.uhZfx0 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mSpanSizeLookup = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setSpanSizeLookup(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$uhZfx0):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setStartUpFetchPosition(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mStartUpFetchPosition = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setStartUpFetchPosition(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setUpFetchEnable(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mUpFetchEnable = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setUpFetchEnable(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setUpFetchListener(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.aCIU14 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mUpFetchListener = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setUpFetchListener(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1$aCIU14):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setUpFetching(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mUpFetching = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.setUpFetching(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void startAnim(android.animation.Animator r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r4 = r2.mDuration
            long r0 = (long) r4
            android.animation.Animator r4 = r3.setDuration(r0)
            r4.start()
            android.view.animation.Interpolator r4 = r2.mInterpolator
            r3.setInterpolator(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.startAnim(android.animation.Animator, int):void");
    }
}
