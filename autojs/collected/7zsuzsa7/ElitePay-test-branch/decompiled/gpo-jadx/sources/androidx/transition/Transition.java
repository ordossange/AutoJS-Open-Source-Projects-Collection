package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.ArrayMap;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class Transition implements Cloneable {
    static final boolean DBG = false;
    private static final int[] DEFAULT_MATCH_ORDER;
    private static final String LOG_TAG = "Transition";
    private static final int MATCH_FIRST = 1;
    public static final int MATCH_ID = 3;
    private static final String MATCH_ID_STR = "id";
    public static final int MATCH_INSTANCE = 1;
    private static final String MATCH_INSTANCE_STR = "instance";
    public static final int MATCH_ITEM_ID = 4;
    private static final String MATCH_ITEM_ID_STR = "itemId";
    private static final int MATCH_LAST = 4;
    public static final int MATCH_NAME = 2;
    private static final String MATCH_NAME_STR = "name";
    private static final PathMotion STRAIGHT_PATH_MOTION;
    private static ThreadLocal<ArrayMap<Animator, AnimationInfo>> sRunningAnimators;
    private ArrayList<Animator> mAnimators;
    boolean mCanRemoveViews;
    ArrayList<Animator> mCurrentAnimators;
    long mDuration;
    private TransitionValuesMaps mEndValues;
    private ArrayList<TransitionValues> mEndValuesList;
    private boolean mEnded;
    private EpicenterCallback mEpicenterCallback;
    private TimeInterpolator mInterpolator;
    private ArrayList<TransitionListener> mListeners;
    private int[] mMatchOrder;
    private String mName;
    private ArrayMap<String, String> mNameOverrides;
    private int mNumInstances;
    TransitionSet mParent;
    private PathMotion mPathMotion;
    private boolean mPaused;
    TransitionPropagation mPropagation;
    private ViewGroup mSceneRoot;
    private long mStartDelay;
    private TransitionValuesMaps mStartValues;
    private ArrayList<TransitionValues> mStartValuesList;
    private ArrayList<View> mTargetChildExcludes;
    private ArrayList<View> mTargetExcludes;
    private ArrayList<Integer> mTargetIdChildExcludes;
    private ArrayList<Integer> mTargetIdExcludes;
    ArrayList<Integer> mTargetIds;
    private ArrayList<String> mTargetNameExcludes;
    private ArrayList<String> mTargetNames;
    private ArrayList<Class<?>> mTargetTypeChildExcludes;
    private ArrayList<Class<?>> mTargetTypeExcludes;
    private ArrayList<Class<?>> mTargetTypes;
    ArrayList<View> mTargets;

    @Retention(RetentionPolicy.SOURCE)
    public @interface MatchOrder {
    }

    public interface TransitionListener {
        void onTransitionCancel(Transition transition);

        void onTransitionEnd(Transition transition);

        void onTransitionPause(Transition transition);

        void onTransitionResume(Transition transition);

        void onTransitionStart(Transition transition);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isValidMatch(int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r2 < r0) goto Lc
            r1 = 4
            if (r2 > r1) goto Lc
            goto Ld
        Lc:
            r0 = 0
        Ld:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.isValidMatch(int):boolean");
    }

    public abstract void captureEndValues(TransitionValues transitionValues);

    public abstract void captureStartValues(TransitionValues transitionValues);

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.animation.Animator createAnimator(android.view.ViewGroup r2, androidx.transition.TransitionValues r3, androidx.transition.TransitionValues r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.createAnimator(android.view.ViewGroup, androidx.transition.TransitionValues, androidx.transition.TransitionValues):android.animation.Animator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String[] getTransitionProperties() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.getTransitionProperties():java.lang.String[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ java.lang.Object mo53clone() throws java.lang.CloneNotSupportedException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.Transition r0 = r1.clone()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.mo53clone():java.lang.Object");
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
            r0 = 3
            r1 = 4
            r2 = 2
            r3 = 1
            int[] r0 = new int[]{r2, r3, r0, r1}
            androidx.transition.Transition.DEFAULT_MATCH_ORDER = r0
            androidx.transition.Transition$1 r0 = new androidx.transition.Transition$1
            r0.<init>()
            androidx.transition.Transition.STRAIGHT_PATH_MOTION = r0
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            androidx.transition.Transition.sRunningAnimators = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Transition() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>()
            java.lang.Class r0 = r3.getClass()
            java.lang.String r0 = r0.getName()
            r3.mName = r0
            r0 = -1
            r3.mStartDelay = r0
            r3.mDuration = r0
            r0 = 0
            r3.mInterpolator = r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r3.mTargetIds = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r3.mTargets = r1
            r3.mTargetNames = r0
            r3.mTargetTypes = r0
            r3.mTargetIdExcludes = r0
            r3.mTargetExcludes = r0
            r3.mTargetTypeExcludes = r0
            r3.mTargetNameExcludes = r0
            r3.mTargetIdChildExcludes = r0
            r3.mTargetChildExcludes = r0
            r3.mTargetTypeChildExcludes = r0
            androidx.transition.TransitionValuesMaps r1 = new androidx.transition.TransitionValuesMaps
            r1.<init>()
            r3.mStartValues = r1
            androidx.transition.TransitionValuesMaps r1 = new androidx.transition.TransitionValuesMaps
            r1.<init>()
            r3.mEndValues = r1
            r3.mParent = r0
            int[] r1 = androidx.transition.Transition.DEFAULT_MATCH_ORDER
            r3.mMatchOrder = r1
            r3.mSceneRoot = r0
            r1 = 0
            r3.mCanRemoveViews = r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r3.mCurrentAnimators = r2
            r3.mNumInstances = r1
            r3.mPaused = r1
            r3.mEnded = r1
            r3.mListeners = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.mAnimators = r0
            androidx.transition.PathMotion r0 = androidx.transition.Transition.STRAIGHT_PATH_MOTION
            r3.mPathMotion = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Transition(android.content.Context r9, android.util.AttributeSet r10) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r8.<init>()
            java.lang.Class r0 = r8.getClass()
            java.lang.String r0 = r0.getName()
            r8.mName = r0
            r0 = -1
            r8.mStartDelay = r0
            r8.mDuration = r0
            r0 = 0
            r8.mInterpolator = r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r8.mTargetIds = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r8.mTargets = r1
            r8.mTargetNames = r0
            r8.mTargetTypes = r0
            r8.mTargetIdExcludes = r0
            r8.mTargetExcludes = r0
            r8.mTargetTypeExcludes = r0
            r8.mTargetNameExcludes = r0
            r8.mTargetIdChildExcludes = r0
            r8.mTargetChildExcludes = r0
            r8.mTargetTypeChildExcludes = r0
            androidx.transition.TransitionValuesMaps r1 = new androidx.transition.TransitionValuesMaps
            r1.<init>()
            r8.mStartValues = r1
            androidx.transition.TransitionValuesMaps r1 = new androidx.transition.TransitionValuesMaps
            r1.<init>()
            r8.mEndValues = r1
            r8.mParent = r0
            int[] r1 = androidx.transition.Transition.DEFAULT_MATCH_ORDER
            r8.mMatchOrder = r1
            r8.mSceneRoot = r0
            r1 = 0
            r8.mCanRemoveViews = r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r8.mCurrentAnimators = r2
            r8.mNumInstances = r1
            r8.mPaused = r1
            r8.mEnded = r1
            r8.mListeners = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r8.mAnimators = r0
            androidx.transition.PathMotion r0 = androidx.transition.Transition.STRAIGHT_PATH_MOTION
            r8.mPathMotion = r0
            int[] r0 = androidx.transition.Styleable.TRANSITION
            android.content.res.TypedArray r0 = r9.obtainStyledAttributes(r10, r0)
            android.content.res.XmlResourceParser r10 = (android.content.res.XmlResourceParser) r10
            java.lang.String r2 = "duration"
            r3 = 1
            r4 = -1
            int r2 = androidx.core.content.res.TypedArrayUtils.getNamedInt(r0, r10, r2, r3, r4)
            long r2 = (long) r2
            r5 = 0
            int r7 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r7 < 0) goto L88
            r8.setDuration(r2)
        L88:
            java.lang.String r2 = "startDelay"
            r3 = 2
            int r2 = androidx.core.content.res.TypedArrayUtils.getNamedInt(r0, r10, r2, r3, r4)
            long r2 = (long) r2
            int r4 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r4 <= 0) goto L97
            r8.setStartDelay(r2)
        L97:
            java.lang.String r2 = "interpolator"
            int r1 = androidx.core.content.res.TypedArrayUtils.getNamedResourceId(r0, r10, r2, r1, r1)
            if (r1 <= 0) goto La6
            android.view.animation.Interpolator r9 = android.view.animation.AnimationUtils.loadInterpolator(r9, r1)
            r8.setInterpolator(r9)
        La6:
            java.lang.String r9 = "matchOrder"
            r1 = 3
            java.lang.String r9 = androidx.core.content.res.TypedArrayUtils.getNamedString(r0, r10, r9, r1)
            if (r9 == 0) goto Lb6
            int[] r9 = parseMatchOrder(r9)
            r8.setMatchOrder(r9)
        Lb6:
            r0.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int[] parseMatchOrder(java.lang.String r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.StringTokenizer r0 = new java.util.StringTokenizer
            java.lang.String r1 = ","
            r0.<init>(r6, r1)
            int r6 = r0.countTokens()
            int[] r6 = new int[r6]
            r1 = 0
            r2 = r1
        L14:
            boolean r3 = r0.hasMoreTokens()
            if (r3 == 0) goto L7f
            java.lang.String r3 = r0.nextToken()
            java.lang.String r3 = r3.trim()
            java.lang.String r4 = "id"
            boolean r4 = r4.equalsIgnoreCase(r3)
            r5 = 1
            if (r4 == 0) goto L2f
            r3 = 3
            r6[r2] = r3
            goto L62
        L2f:
            java.lang.String r4 = "instance"
            boolean r4 = r4.equalsIgnoreCase(r3)
            if (r4 == 0) goto L3a
            r6[r2] = r5
            goto L62
        L3a:
            java.lang.String r4 = "name"
            boolean r4 = r4.equalsIgnoreCase(r3)
            if (r4 == 0) goto L46
            r3 = 2
            r6[r2] = r3
            goto L62
        L46:
            java.lang.String r4 = "itemId"
            boolean r4 = r4.equalsIgnoreCase(r3)
            if (r4 == 0) goto L52
            r3 = 4
            r6[r2] = r3
            goto L62
        L52:
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L64
            int r3 = r6.length
            int r3 = r3 - r5
            int[] r3 = new int[r3]
            java.lang.System.arraycopy(r6, r1, r3, r1, r2)
            int r2 = r2 + (-1)
            r6 = r3
        L62:
            int r2 = r2 + r5
            goto L14
        L64:
            android.view.InflateException r6 = new android.view.InflateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unknown match type in matchOrder: '"
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r1 = "'"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r6.<init>(r0)
            throw r6
        L7f:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.parseMatchOrder(java.lang.String):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.Transition setDuration(long r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mDuration = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.setDuration(long):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public long getDuration() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r2.mDuration
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.getDuration():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.Transition setStartDelay(long r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mStartDelay = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.setStartDelay(long):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public long getStartDelay() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r2.mStartDelay
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.getStartDelay():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.Transition setInterpolator(android.animation.TimeInterpolator r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mInterpolator = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.setInterpolator(android.animation.TimeInterpolator):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.animation.TimeInterpolator getInterpolator() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.animation.TimeInterpolator r0 = r1.mInterpolator
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.getInterpolator():android.animation.TimeInterpolator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setMatchOrder(int... r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L39
            int r0 = r3.length
            if (r0 != 0) goto Lb
            goto L39
        Lb:
            r0 = 0
        Lc:
            int r1 = r3.length
            if (r0 >= r1) goto L30
            r1 = r3[r0]
            boolean r1 = isValidMatch(r1)
            if (r1 == 0) goto L28
            boolean r1 = alreadyContains(r3, r0)
            if (r1 != 0) goto L20
            int r0 = r0 + 1
            goto Lc
        L20:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "matches contains a duplicate value"
            r3.<init>(r0)
            throw r3
        L28:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "matches contains invalid value"
            r3.<init>(r0)
            throw r3
        L30:
            java.lang.Object r3 = r3.clone()
            int[] r3 = (int[]) r3
            r2.mMatchOrder = r3
            goto L3d
        L39:
            int[] r3 = androidx.transition.Transition.DEFAULT_MATCH_ORDER
            r2.mMatchOrder = r3
        L3d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.setMatchOrder(int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean alreadyContains(int[] r4, int r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r4[r5]
            r1 = 0
            r2 = r1
        L9:
            if (r2 >= r5) goto L14
            r3 = r4[r2]
            if (r3 != r0) goto L11
            r4 = 1
            return r4
        L11:
            int r2 = r2 + 1
            goto L9
        L14:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.alreadyContains(int[], int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void matchInstances(androidx.collection.ArrayMap<android.view.View, androidx.transition.TransitionValues> r5, androidx.collection.ArrayMap<android.view.View, androidx.transition.TransitionValues> r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.size()
            int r0 = r0 + (-1)
        Lb:
            if (r0 < 0) goto L3e
            java.lang.Object r1 = r5.keyAt(r0)
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto L3b
            boolean r2 = r4.isValidTarget(r1)
            if (r2 == 0) goto L3b
            java.lang.Object r1 = r6.remove(r1)
            androidx.transition.TransitionValues r1 = (androidx.transition.TransitionValues) r1
            if (r1 == 0) goto L3b
            android.view.View r2 = r1.view
            boolean r2 = r4.isValidTarget(r2)
            if (r2 == 0) goto L3b
            java.lang.Object r2 = r5.removeAt(r0)
            androidx.transition.TransitionValues r2 = (androidx.transition.TransitionValues) r2
            java.util.ArrayList<androidx.transition.TransitionValues> r3 = r4.mStartValuesList
            r3.add(r2)
            java.util.ArrayList<androidx.transition.TransitionValues> r2 = r4.mEndValuesList
            r2.add(r1)
        L3b:
            int r0 = r0 + (-1)
            goto Lb
        L3e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.matchInstances(androidx.collection.ArrayMap, androidx.collection.ArrayMap):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void matchItemIds(androidx.collection.ArrayMap<android.view.View, androidx.transition.TransitionValues> r8, androidx.collection.ArrayMap<android.view.View, androidx.transition.TransitionValues> r9, androidx.collection.LongSparseArray<android.view.View> r10, androidx.collection.LongSparseArray<android.view.View> r11) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r10.size()
            r1 = 0
        La:
            if (r1 >= r0) goto L4f
            java.lang.Object r2 = r10.valueAt(r1)
            android.view.View r2 = (android.view.View) r2
            if (r2 == 0) goto L4c
            boolean r3 = r7.isValidTarget(r2)
            if (r3 == 0) goto L4c
            long r3 = r10.keyAt(r1)
            java.lang.Object r3 = r11.get(r3)
            android.view.View r3 = (android.view.View) r3
            if (r3 == 0) goto L4c
            boolean r4 = r7.isValidTarget(r3)
            if (r4 == 0) goto L4c
            java.lang.Object r4 = r8.get(r2)
            androidx.transition.TransitionValues r4 = (androidx.transition.TransitionValues) r4
            java.lang.Object r5 = r9.get(r3)
            androidx.transition.TransitionValues r5 = (androidx.transition.TransitionValues) r5
            if (r4 == 0) goto L4c
            if (r5 == 0) goto L4c
            java.util.ArrayList<androidx.transition.TransitionValues> r6 = r7.mStartValuesList
            r6.add(r4)
            java.util.ArrayList<androidx.transition.TransitionValues> r4 = r7.mEndValuesList
            r4.add(r5)
            r8.remove(r2)
            r9.remove(r3)
        L4c:
            int r1 = r1 + 1
            goto La
        L4f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.matchItemIds(androidx.collection.ArrayMap, androidx.collection.ArrayMap, androidx.collection.LongSparseArray, androidx.collection.LongSparseArray):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void matchIds(androidx.collection.ArrayMap<android.view.View, androidx.transition.TransitionValues> r8, androidx.collection.ArrayMap<android.view.View, androidx.transition.TransitionValues> r9, android.util.SparseArray<android.view.View> r10, android.util.SparseArray<android.view.View> r11) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r10.size()
            r1 = 0
        La:
            if (r1 >= r0) goto L4f
            java.lang.Object r2 = r10.valueAt(r1)
            android.view.View r2 = (android.view.View) r2
            if (r2 == 0) goto L4c
            boolean r3 = r7.isValidTarget(r2)
            if (r3 == 0) goto L4c
            int r3 = r10.keyAt(r1)
            java.lang.Object r3 = r11.get(r3)
            android.view.View r3 = (android.view.View) r3
            if (r3 == 0) goto L4c
            boolean r4 = r7.isValidTarget(r3)
            if (r4 == 0) goto L4c
            java.lang.Object r4 = r8.get(r2)
            androidx.transition.TransitionValues r4 = (androidx.transition.TransitionValues) r4
            java.lang.Object r5 = r9.get(r3)
            androidx.transition.TransitionValues r5 = (androidx.transition.TransitionValues) r5
            if (r4 == 0) goto L4c
            if (r5 == 0) goto L4c
            java.util.ArrayList<androidx.transition.TransitionValues> r6 = r7.mStartValuesList
            r6.add(r4)
            java.util.ArrayList<androidx.transition.TransitionValues> r4 = r7.mEndValuesList
            r4.add(r5)
            r8.remove(r2)
            r9.remove(r3)
        L4c:
            int r1 = r1 + 1
            goto La
        L4f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.matchIds(androidx.collection.ArrayMap, androidx.collection.ArrayMap, android.util.SparseArray, android.util.SparseArray):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void matchNames(androidx.collection.ArrayMap<android.view.View, androidx.transition.TransitionValues> r8, androidx.collection.ArrayMap<android.view.View, androidx.transition.TransitionValues> r9, androidx.collection.ArrayMap<java.lang.String, android.view.View> r10, androidx.collection.ArrayMap<java.lang.String, android.view.View> r11) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r10.size()
            r1 = 0
        La:
            if (r1 >= r0) goto L4f
            java.lang.Object r2 = r10.valueAt(r1)
            android.view.View r2 = (android.view.View) r2
            if (r2 == 0) goto L4c
            boolean r3 = r7.isValidTarget(r2)
            if (r3 == 0) goto L4c
            java.lang.Object r3 = r10.keyAt(r1)
            java.lang.Object r3 = r11.get(r3)
            android.view.View r3 = (android.view.View) r3
            if (r3 == 0) goto L4c
            boolean r4 = r7.isValidTarget(r3)
            if (r4 == 0) goto L4c
            java.lang.Object r4 = r8.get(r2)
            androidx.transition.TransitionValues r4 = (androidx.transition.TransitionValues) r4
            java.lang.Object r5 = r9.get(r3)
            androidx.transition.TransitionValues r5 = (androidx.transition.TransitionValues) r5
            if (r4 == 0) goto L4c
            if (r5 == 0) goto L4c
            java.util.ArrayList<androidx.transition.TransitionValues> r6 = r7.mStartValuesList
            r6.add(r4)
            java.util.ArrayList<androidx.transition.TransitionValues> r4 = r7.mEndValuesList
            r4.add(r5)
            r8.remove(r2)
            r9.remove(r3)
        L4c:
            int r1 = r1 + 1
            goto La
        L4f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.matchNames(androidx.collection.ArrayMap, androidx.collection.ArrayMap, androidx.collection.ArrayMap, androidx.collection.ArrayMap):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void addUnmatched(androidx.collection.ArrayMap<android.view.View, androidx.transition.TransitionValues> r6, androidx.collection.ArrayMap<android.view.View, androidx.transition.TransitionValues> r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r0
        L7:
            int r2 = r6.size()
            r3 = 0
            if (r1 >= r2) goto L29
            java.lang.Object r2 = r6.valueAt(r1)
            androidx.transition.TransitionValues r2 = (androidx.transition.TransitionValues) r2
            android.view.View r4 = r2.view
            boolean r4 = r5.isValidTarget(r4)
            if (r4 == 0) goto L26
            java.util.ArrayList<androidx.transition.TransitionValues> r4 = r5.mStartValuesList
            r4.add(r2)
            java.util.ArrayList<androidx.transition.TransitionValues> r2 = r5.mEndValuesList
            r2.add(r3)
        L26:
            int r1 = r1 + 1
            goto L7
        L29:
            int r6 = r7.size()
            if (r0 >= r6) goto L4a
            java.lang.Object r6 = r7.valueAt(r0)
            androidx.transition.TransitionValues r6 = (androidx.transition.TransitionValues) r6
            android.view.View r1 = r6.view
            boolean r1 = r5.isValidTarget(r1)
            if (r1 == 0) goto L47
            java.util.ArrayList<androidx.transition.TransitionValues> r1 = r5.mEndValuesList
            r1.add(r6)
            java.util.ArrayList<androidx.transition.TransitionValues> r6 = r5.mStartValuesList
            r6.add(r3)
        L47:
            int r0 = r0 + 1
            goto L29
        L4a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.addUnmatched(androidx.collection.ArrayMap, androidx.collection.ArrayMap):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void matchStartAndEnd(androidx.transition.TransitionValuesMaps r6, androidx.transition.TransitionValuesMaps r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.collection.ArrayMap r0 = new androidx.collection.ArrayMap
            androidx.collection.ArrayMap<android.view.View, androidx.transition.TransitionValues> r1 = r6.mViewValues
            r0.<init>(r1)
            androidx.collection.ArrayMap r1 = new androidx.collection.ArrayMap
            androidx.collection.ArrayMap<android.view.View, androidx.transition.TransitionValues> r2 = r7.mViewValues
            r1.<init>(r2)
            r2 = 0
        L14:
            int[] r3 = r5.mMatchOrder
            int r4 = r3.length
            if (r2 >= r4) goto L46
            r3 = r3[r2]
            r4 = 1
            if (r3 == r4) goto L40
            r4 = 2
            if (r3 == r4) goto L38
            r4 = 3
            if (r3 == r4) goto L30
            r4 = 4
            if (r3 == r4) goto L28
            goto L43
        L28:
            androidx.collection.LongSparseArray<android.view.View> r3 = r6.mItemIdValues
            androidx.collection.LongSparseArray<android.view.View> r4 = r7.mItemIdValues
            r5.matchItemIds(r0, r1, r3, r4)
            goto L43
        L30:
            android.util.SparseArray<android.view.View> r3 = r6.mIdValues
            android.util.SparseArray<android.view.View> r4 = r7.mIdValues
            r5.matchIds(r0, r1, r3, r4)
            goto L43
        L38:
            androidx.collection.ArrayMap<java.lang.String, android.view.View> r3 = r6.mNameValues
            androidx.collection.ArrayMap<java.lang.String, android.view.View> r4 = r7.mNameValues
            r5.matchNames(r0, r1, r3, r4)
            goto L43
        L40:
            r5.matchInstances(r0, r1)
        L43:
            int r2 = r2 + 1
            goto L14
        L46:
            r5.addUnmatched(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.matchStartAndEnd(androidx.transition.TransitionValuesMaps, androidx.transition.TransitionValuesMaps):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void createAnimators(android.view.ViewGroup r21, androidx.transition.TransitionValuesMaps r22, androidx.transition.TransitionValuesMaps r23, java.util.ArrayList<androidx.transition.TransitionValues> r24, java.util.ArrayList<androidx.transition.TransitionValues> r25) {
        /*
            Method dump skipped, instruction units count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.createAnimators(android.view.ViewGroup, androidx.transition.TransitionValuesMaps, androidx.transition.TransitionValuesMaps, java.util.ArrayList, java.util.ArrayList):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean isValidTarget(android.view.View r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.getId()
            java.util.ArrayList<java.lang.Integer> r1 = r5.mTargetIdExcludes
            r2 = 0
            if (r1 == 0) goto L19
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            boolean r1 = r1.contains(r3)
            if (r1 == 0) goto L19
            return r2
        L19:
            java.util.ArrayList<android.view.View> r1 = r5.mTargetExcludes
            if (r1 == 0) goto L24
            boolean r1 = r1.contains(r6)
            if (r1 == 0) goto L24
            return r2
        L24:
            java.util.ArrayList<java.lang.Class<?>> r1 = r5.mTargetTypeExcludes
            if (r1 == 0) goto L41
            int r1 = r1.size()
            r3 = r2
        L2d:
            if (r3 >= r1) goto L41
            java.util.ArrayList<java.lang.Class<?>> r4 = r5.mTargetTypeExcludes
            java.lang.Object r4 = r4.get(r3)
            java.lang.Class r4 = (java.lang.Class) r4
            boolean r4 = r4.isInstance(r6)
            if (r4 == 0) goto L3e
            return r2
        L3e:
            int r3 = r3 + 1
            goto L2d
        L41:
            java.util.ArrayList<java.lang.String> r1 = r5.mTargetNameExcludes
            if (r1 == 0) goto L58
            java.lang.String r1 = androidx.core.view.ViewCompat.getTransitionName(r6)
            if (r1 == 0) goto L58
            java.util.ArrayList<java.lang.String> r1 = r5.mTargetNameExcludes
            java.lang.String r3 = androidx.core.view.ViewCompat.getTransitionName(r6)
            boolean r1 = r1.contains(r3)
            if (r1 == 0) goto L58
            return r2
        L58:
            java.util.ArrayList<java.lang.Integer> r1 = r5.mTargetIds
            int r1 = r1.size()
            r3 = 1
            if (r1 != 0) goto L7e
            java.util.ArrayList<android.view.View> r1 = r5.mTargets
            int r1 = r1.size()
            if (r1 != 0) goto L7e
            java.util.ArrayList<java.lang.Class<?>> r1 = r5.mTargetTypes
            if (r1 == 0) goto L73
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L7e
        L73:
            java.util.ArrayList<java.lang.String> r1 = r5.mTargetNames
            if (r1 == 0) goto L7d
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L7e
        L7d:
            return r3
        L7e:
            java.util.ArrayList<java.lang.Integer> r1 = r5.mTargetIds
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto Lc2
            java.util.ArrayList<android.view.View> r0 = r5.mTargets
            boolean r0 = r0.contains(r6)
            if (r0 == 0) goto L93
            goto Lc2
        L93:
            java.util.ArrayList<java.lang.String> r0 = r5.mTargetNames
            if (r0 == 0) goto La2
            java.lang.String r1 = androidx.core.view.ViewCompat.getTransitionName(r6)
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto La2
            return r3
        La2:
            java.util.ArrayList<java.lang.Class<?>> r0 = r5.mTargetTypes
            if (r0 == 0) goto Lc1
            r0 = r2
        La7:
            java.util.ArrayList<java.lang.Class<?>> r1 = r5.mTargetTypes
            int r1 = r1.size()
            if (r0 >= r1) goto Lc1
            java.util.ArrayList<java.lang.Class<?>> r1 = r5.mTargetTypes
            java.lang.Object r1 = r1.get(r0)
            java.lang.Class r1 = (java.lang.Class) r1
            boolean r1 = r1.isInstance(r6)
            if (r1 == 0) goto Lbe
            return r3
        Lbe:
            int r0 = r0 + 1
            goto La7
        Lc1:
            return r2
        Lc2:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.isValidTarget(android.view.View):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static androidx.collection.ArrayMap<android.animation.Animator, androidx.transition.Transition.AnimationInfo> getRunningAnimators() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.ThreadLocal<androidx.collection.ArrayMap<android.animation.Animator, androidx.transition.Transition$AnimationInfo>> r0 = androidx.transition.Transition.sRunningAnimators
            java.lang.Object r0 = r0.get()
            androidx.collection.ArrayMap r0 = (androidx.collection.ArrayMap) r0
            if (r0 != 0) goto L19
            androidx.collection.ArrayMap r0 = new androidx.collection.ArrayMap
            r0.<init>()
            java.lang.ThreadLocal<androidx.collection.ArrayMap<android.animation.Animator, androidx.transition.Transition$AnimationInfo>> r1 = androidx.transition.Transition.sRunningAnimators
            r1.set(r0)
        L19:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.getRunningAnimators():androidx.collection.ArrayMap");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void runAnimators() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.start()
            androidx.collection.ArrayMap r0 = getRunningAnimators()
            java.util.ArrayList<android.animation.Animator> r1 = r4.mAnimators
            java.util.Iterator r1 = r1.iterator()
        L12:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2b
            java.lang.Object r2 = r1.next()
            android.animation.Animator r2 = (android.animation.Animator) r2
            boolean r3 = r0.containsKey(r2)
            if (r3 == 0) goto L12
            r4.start()
            r4.runAnimator(r2, r0)
            goto L12
        L2b:
            java.util.ArrayList<android.animation.Animator> r0 = r4.mAnimators
            r0.clear()
            r4.end()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.runAnimators():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void runAnimator(android.animation.Animator r2, androidx.collection.ArrayMap<android.animation.Animator, androidx.transition.Transition.AnimationInfo> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L12
            androidx.transition.Transition$2 r0 = new androidx.transition.Transition$2
            r0.<init>(r1, r3)
            r2.addListener(r0)
            r1.animate(r2)
        L12:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.runAnimator(android.animation.Animator, androidx.collection.ArrayMap):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.Transition addTarget(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<android.view.View> r0 = r1.mTargets
            r0.add(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.addTarget(android.view.View):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.Transition addTarget(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L10
            java.util.ArrayList<java.lang.Integer> r0 = r1.mTargetIds
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.add(r2)
        L10:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.addTarget(int):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.Transition addTarget(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<java.lang.String> r0 = r1.mTargetNames
            if (r0 != 0) goto L10
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mTargetNames = r0
        L10:
            java.util.ArrayList<java.lang.String> r0 = r1.mTargetNames
            r0.add(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.addTarget(java.lang.String):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.Transition addTarget(java.lang.Class<?> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<java.lang.Class<?>> r0 = r1.mTargetTypes
            if (r0 != 0) goto L10
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mTargetTypes = r0
        L10:
            java.util.ArrayList<java.lang.Class<?>> r0 = r1.mTargetTypes
            r0.add(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.addTarget(java.lang.Class):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.Transition removeTarget(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<android.view.View> r0 = r1.mTargets
            r0.remove(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.removeTarget(android.view.View):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.Transition removeTarget(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L10
            java.util.ArrayList<java.lang.Integer> r0 = r1.mTargetIds
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.remove(r2)
        L10:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.removeTarget(int):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.Transition removeTarget(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<java.lang.String> r0 = r1.mTargetNames
            if (r0 == 0) goto Lc
            r0.remove(r2)
        Lc:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.removeTarget(java.lang.String):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.Transition removeTarget(java.lang.Class<?> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<java.lang.Class<?>> r0 = r1.mTargetTypes
            if (r0 == 0) goto Lc
            r0.remove(r2)
        Lc:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.removeTarget(java.lang.Class):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static <T> java.util.ArrayList<T> excludeObject(java.util.ArrayList<T> r1, T r2, boolean r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L12
            if (r3 == 0) goto Le
            java.util.ArrayList r1 = androidx.transition.Transition.ArrayListManager.add(r1, r2)
            goto L12
        Le:
            java.util.ArrayList r1 = androidx.transition.Transition.ArrayListManager.remove(r1, r2)
        L12:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.excludeObject(java.util.ArrayList, java.lang.Object, boolean):java.util.ArrayList");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.Transition excludeTarget(android.view.View r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<android.view.View> r0 = r1.mTargetExcludes
            java.util.ArrayList r2 = r1.excludeView(r0, r2, r3)
            r1.mTargetExcludes = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.excludeTarget(android.view.View, boolean):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.Transition excludeTarget(int r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<java.lang.Integer> r0 = r1.mTargetIdExcludes
            java.util.ArrayList r2 = r1.excludeId(r0, r2, r3)
            r1.mTargetIdExcludes = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.excludeTarget(int, boolean):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.Transition excludeTarget(java.lang.String r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<java.lang.String> r0 = r1.mTargetNameExcludes
            java.util.ArrayList r2 = excludeObject(r0, r2, r3)
            r1.mTargetNameExcludes = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.excludeTarget(java.lang.String, boolean):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.Transition excludeChildren(android.view.View r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<android.view.View> r0 = r1.mTargetChildExcludes
            java.util.ArrayList r2 = r1.excludeView(r0, r2, r3)
            r1.mTargetChildExcludes = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.excludeChildren(android.view.View, boolean):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.Transition excludeChildren(int r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<java.lang.Integer> r0 = r1.mTargetIdChildExcludes
            java.util.ArrayList r2 = r1.excludeId(r0, r2, r3)
            r1.mTargetIdChildExcludes = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.excludeChildren(int, boolean):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.ArrayList<java.lang.Integer> excludeId(java.util.ArrayList<java.lang.Integer> r2, int r3, boolean r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 <= 0) goto L1a
            if (r4 == 0) goto L12
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.util.ArrayList r2 = androidx.transition.Transition.ArrayListManager.add(r2, r3)
            goto L1a
        L12:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.util.ArrayList r2 = androidx.transition.Transition.ArrayListManager.remove(r2, r3)
        L1a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.excludeId(java.util.ArrayList, int, boolean):java.util.ArrayList");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.ArrayList<android.view.View> excludeView(java.util.ArrayList<android.view.View> r2, android.view.View r3, boolean r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L12
            if (r4 == 0) goto Le
            java.util.ArrayList r2 = androidx.transition.Transition.ArrayListManager.add(r2, r3)
            goto L12
        Le:
            java.util.ArrayList r2 = androidx.transition.Transition.ArrayListManager.remove(r2, r3)
        L12:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.excludeView(java.util.ArrayList, android.view.View, boolean):java.util.ArrayList");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.Transition excludeTarget(java.lang.Class<?> r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<java.lang.Class<?>> r0 = r1.mTargetTypeExcludes
            java.util.ArrayList r2 = r1.excludeType(r0, r2, r3)
            r1.mTargetTypeExcludes = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.excludeTarget(java.lang.Class, boolean):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.Transition excludeChildren(java.lang.Class<?> r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<java.lang.Class<?>> r0 = r1.mTargetTypeChildExcludes
            java.util.ArrayList r2 = r1.excludeType(r0, r2, r3)
            r1.mTargetTypeChildExcludes = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.excludeChildren(java.lang.Class, boolean):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.ArrayList<java.lang.Class<?>> excludeType(java.util.ArrayList<java.lang.Class<?>> r2, java.lang.Class<?> r3, boolean r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L12
            if (r4 == 0) goto Le
            java.util.ArrayList r2 = androidx.transition.Transition.ArrayListManager.add(r2, r3)
            goto L12
        Le:
            java.util.ArrayList r2 = androidx.transition.Transition.ArrayListManager.remove(r2, r3)
        L12:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.excludeType(java.util.ArrayList, java.lang.Class, boolean):java.util.ArrayList");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<java.lang.Integer> getTargetIds() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<java.lang.Integer> r0 = r1.mTargetIds
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.getTargetIds():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<android.view.View> getTargets() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<android.view.View> r0 = r1.mTargets
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.getTargets():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<java.lang.String> getTargetNames() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<java.lang.String> r0 = r1.mTargetNames
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.getTargetNames():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<java.lang.Class<?>> getTargetTypes() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<java.lang.Class<?>> r0 = r1.mTargetTypes
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.getTargetTypes():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void captureValues(android.view.ViewGroup r6, boolean r7) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.captureValues(android.view.ViewGroup, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void addViewValues(androidx.transition.TransitionValuesMaps r3, android.view.View r4, androidx.transition.TransitionValues r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.collection.ArrayMap<android.view.View, androidx.transition.TransitionValues> r0 = r3.mViewValues
            r0.put(r4, r5)
            int r5 = r4.getId()
            r0 = 0
            if (r5 < 0) goto L24
            android.util.SparseArray<android.view.View> r1 = r3.mIdValues
            int r1 = r1.indexOfKey(r5)
            if (r1 < 0) goto L1f
            android.util.SparseArray<android.view.View> r1 = r3.mIdValues
            r1.put(r5, r0)
            goto L24
        L1f:
            android.util.SparseArray<android.view.View> r1 = r3.mIdValues
            r1.put(r5, r4)
        L24:
            java.lang.String r5 = androidx.core.view.ViewCompat.getTransitionName(r4)
            if (r5 == 0) goto L3d
            androidx.collection.ArrayMap<java.lang.String, android.view.View> r1 = r3.mNameValues
            boolean r1 = r1.containsKey(r5)
            if (r1 == 0) goto L38
            androidx.collection.ArrayMap<java.lang.String, android.view.View> r1 = r3.mNameValues
            r1.put(r5, r0)
            goto L3d
        L38:
            androidx.collection.ArrayMap<java.lang.String, android.view.View> r1 = r3.mNameValues
            r1.put(r5, r4)
        L3d:
            android.view.ViewParent r5 = r4.getParent()
            boolean r5 = r5 instanceof android.widget.ListView
            if (r5 == 0) goto L82
            android.view.ViewParent r5 = r4.getParent()
            android.widget.ListView r5 = (android.widget.ListView) r5
            android.widget.ListAdapter r1 = r5.getAdapter()
            boolean r1 = r1.hasStableIds()
            if (r1 == 0) goto L82
            int r1 = r5.getPositionForView(r4)
            long r1 = r5.getItemIdAtPosition(r1)
            androidx.collection.LongSparseArray<android.view.View> r5 = r3.mItemIdValues
            int r5 = r5.indexOfKey(r1)
            if (r5 < 0) goto L79
            androidx.collection.LongSparseArray<android.view.View> r4 = r3.mItemIdValues
            java.lang.Object r4 = r4.get(r1)
            android.view.View r4 = (android.view.View) r4
            if (r4 == 0) goto L82
            r5 = 0
            androidx.core.view.ViewCompat.setHasTransientState(r4, r5)
            androidx.collection.LongSparseArray<android.view.View> r3 = r3.mItemIdValues
            r3.put(r1, r0)
            goto L82
        L79:
            r5 = 1
            androidx.core.view.ViewCompat.setHasTransientState(r4, r5)
            androidx.collection.LongSparseArray<android.view.View> r3 = r3.mItemIdValues
            r3.put(r1, r4)
        L82:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.addViewValues(androidx.transition.TransitionValuesMaps, android.view.View, androidx.transition.TransitionValues):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void clearValues(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L1d
            androidx.transition.TransitionValuesMaps r2 = r1.mStartValues
            androidx.collection.ArrayMap<android.view.View, androidx.transition.TransitionValues> r2 = r2.mViewValues
            r2.clear()
            androidx.transition.TransitionValuesMaps r2 = r1.mStartValues
            android.util.SparseArray<android.view.View> r2 = r2.mIdValues
            r2.clear()
            androidx.transition.TransitionValuesMaps r2 = r1.mStartValues
            androidx.collection.LongSparseArray<android.view.View> r2 = r2.mItemIdValues
            r2.clear()
            goto L32
        L1d:
            androidx.transition.TransitionValuesMaps r2 = r1.mEndValues
            androidx.collection.ArrayMap<android.view.View, androidx.transition.TransitionValues> r2 = r2.mViewValues
            r2.clear()
            androidx.transition.TransitionValuesMaps r2 = r1.mEndValues
            android.util.SparseArray<android.view.View> r2 = r2.mIdValues
            r2.clear()
            androidx.transition.TransitionValuesMaps r2 = r1.mEndValues
            androidx.collection.LongSparseArray<android.view.View> r2 = r2.mItemIdValues
            r2.clear()
        L32:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.clearValues(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void captureHierarchy(android.view.View r6, boolean r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r6 != 0) goto L8
            return
        L8:
            int r0 = r6.getId()
            java.util.ArrayList<java.lang.Integer> r1 = r5.mTargetIdExcludes
            if (r1 == 0) goto L1b
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto L1b
            return
        L1b:
            java.util.ArrayList<android.view.View> r1 = r5.mTargetExcludes
            if (r1 == 0) goto L26
            boolean r1 = r1.contains(r6)
            if (r1 == 0) goto L26
            return
        L26:
            java.util.ArrayList<java.lang.Class<?>> r1 = r5.mTargetTypeExcludes
            r2 = 0
            if (r1 == 0) goto L44
            int r1 = r1.size()
            r3 = r2
        L30:
            if (r3 >= r1) goto L44
            java.util.ArrayList<java.lang.Class<?>> r4 = r5.mTargetTypeExcludes
            java.lang.Object r4 = r4.get(r3)
            java.lang.Class r4 = (java.lang.Class) r4
            boolean r4 = r4.isInstance(r6)
            if (r4 == 0) goto L41
            return
        L41:
            int r3 = r3 + 1
            goto L30
        L44:
            android.view.ViewParent r1 = r6.getParent()
            boolean r1 = r1 instanceof android.view.ViewGroup
            if (r1 == 0) goto L6f
            androidx.transition.TransitionValues r1 = new androidx.transition.TransitionValues
            r1.<init>(r6)
            if (r7 == 0) goto L57
            r5.captureStartValues(r1)
            goto L5a
        L57:
            r5.captureEndValues(r1)
        L5a:
            java.util.ArrayList<androidx.transition.Transition> r3 = r1.mTargetedTransitions
            r3.add(r5)
            r5.capturePropagationValues(r1)
            if (r7 == 0) goto L6a
            androidx.transition.TransitionValuesMaps r3 = r5.mStartValues
            addViewValues(r3, r6, r1)
            goto L6f
        L6a:
            androidx.transition.TransitionValuesMaps r3 = r5.mEndValues
            addViewValues(r3, r6, r1)
        L6f:
            boolean r1 = r6 instanceof android.view.ViewGroup
            if (r1 == 0) goto Lbc
            java.util.ArrayList<java.lang.Integer> r1 = r5.mTargetIdChildExcludes
            if (r1 == 0) goto L82
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L82
            return
        L82:
            java.util.ArrayList<android.view.View> r0 = r5.mTargetChildExcludes
            if (r0 == 0) goto L8d
            boolean r0 = r0.contains(r6)
            if (r0 == 0) goto L8d
            return
        L8d:
            java.util.ArrayList<java.lang.Class<?>> r0 = r5.mTargetTypeChildExcludes
            if (r0 == 0) goto Laa
            int r0 = r0.size()
            r1 = r2
        L96:
            if (r1 >= r0) goto Laa
            java.util.ArrayList<java.lang.Class<?>> r3 = r5.mTargetTypeChildExcludes
            java.lang.Object r3 = r3.get(r1)
            java.lang.Class r3 = (java.lang.Class) r3
            boolean r3 = r3.isInstance(r6)
            if (r3 == 0) goto La7
            return
        La7:
            int r1 = r1 + 1
            goto L96
        Laa:
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
        Lac:
            int r0 = r6.getChildCount()
            if (r2 >= r0) goto Lbc
            android.view.View r0 = r6.getChildAt(r2)
            r5.captureHierarchy(r0, r7)
            int r2 = r2 + 1
            goto Lac
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.captureHierarchy(android.view.View, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.TransitionValues getTransitionValues(android.view.View r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.TransitionSet r0 = r1.mParent
            if (r0 == 0) goto Le
            androidx.transition.TransitionValues r2 = r0.getTransitionValues(r2, r3)
            return r2
        Le:
            if (r3 == 0) goto L13
            androidx.transition.TransitionValuesMaps r3 = r1.mStartValues
            goto L15
        L13:
            androidx.transition.TransitionValuesMaps r3 = r1.mEndValues
        L15:
            androidx.collection.ArrayMap<android.view.View, androidx.transition.TransitionValues> r3 = r3.mViewValues
            java.lang.Object r2 = r3.get(r2)
            androidx.transition.TransitionValues r2 = (androidx.transition.TransitionValues) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.getTransitionValues(android.view.View, boolean):androidx.transition.TransitionValues");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    androidx.transition.TransitionValues getMatchedTransitionValues(android.view.View r6, boolean r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.TransitionSet r0 = r5.mParent
            if (r0 == 0) goto Le
            androidx.transition.TransitionValues r6 = r0.getMatchedTransitionValues(r6, r7)
            return r6
        Le:
            if (r7 == 0) goto L13
            java.util.ArrayList<androidx.transition.TransitionValues> r0 = r5.mStartValuesList
            goto L15
        L13:
            java.util.ArrayList<androidx.transition.TransitionValues> r0 = r5.mEndValuesList
        L15:
            r1 = 0
            if (r0 != 0) goto L19
            return r1
        L19:
            int r2 = r0.size()
            r3 = 0
        L1e:
            if (r3 >= r2) goto L31
            java.lang.Object r4 = r0.get(r3)
            androidx.transition.TransitionValues r4 = (androidx.transition.TransitionValues) r4
            if (r4 != 0) goto L29
            return r1
        L29:
            android.view.View r4 = r4.view
            if (r4 != r6) goto L2e
            goto L32
        L2e:
            int r3 = r3 + 1
            goto L1e
        L31:
            r3 = -1
        L32:
            if (r3 < 0) goto L42
            if (r7 == 0) goto L39
            java.util.ArrayList<androidx.transition.TransitionValues> r6 = r5.mEndValuesList
            goto L3b
        L39:
            java.util.ArrayList<androidx.transition.TransitionValues> r6 = r5.mStartValuesList
        L3b:
            java.lang.Object r6 = r6.get(r3)
            r1 = r6
            androidx.transition.TransitionValues r1 = (androidx.transition.TransitionValues) r1
        L42:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.getMatchedTransitionValues(android.view.View, boolean):androidx.transition.TransitionValues");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void pause(android.view.View r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5.mEnded
            if (r0 != 0) goto L5e
            androidx.collection.ArrayMap r0 = getRunningAnimators()
            int r1 = r0.size()
            androidx.transition.WindowIdImpl r6 = androidx.transition.ViewUtils.getWindowId(r6)
            r2 = 1
            int r1 = r1 - r2
        L17:
            if (r1 < 0) goto L37
            java.lang.Object r3 = r0.valueAt(r1)
            androidx.transition.Transition$AnimationInfo r3 = (androidx.transition.Transition.AnimationInfo) r3
            android.view.View r4 = r3.mView
            if (r4 == 0) goto L34
            androidx.transition.WindowIdImpl r3 = r3.mWindowId
            boolean r3 = r6.equals(r3)
            if (r3 == 0) goto L34
            java.lang.Object r3 = r0.keyAt(r1)
            android.animation.Animator r3 = (android.animation.Animator) r3
            androidx.transition.AnimatorUtils.pause(r3)
        L34:
            int r1 = r1 + (-1)
            goto L17
        L37:
            java.util.ArrayList<androidx.transition.Transition$TransitionListener> r6 = r5.mListeners
            if (r6 == 0) goto L5c
            int r6 = r6.size()
            if (r6 <= 0) goto L5c
            java.util.ArrayList<androidx.transition.Transition$TransitionListener> r6 = r5.mListeners
            java.lang.Object r6 = r6.clone()
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            int r0 = r6.size()
            r1 = 0
        L4e:
            if (r1 >= r0) goto L5c
            java.lang.Object r3 = r6.get(r1)
            androidx.transition.Transition$TransitionListener r3 = (androidx.transition.Transition.TransitionListener) r3
            r3.onTransitionPause(r5)
            int r1 = r1 + 1
            goto L4e
        L5c:
            r5.mPaused = r2
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.pause(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void resume(android.view.View r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5.mPaused
            if (r0 == 0) goto L63
            boolean r0 = r5.mEnded
            r1 = 0
            if (r0 != 0) goto L61
            androidx.collection.ArrayMap r0 = getRunningAnimators()
            int r2 = r0.size()
            androidx.transition.WindowIdImpl r6 = androidx.transition.ViewUtils.getWindowId(r6)
            int r2 = r2 + (-1)
        L1c:
            if (r2 < 0) goto L3c
            java.lang.Object r3 = r0.valueAt(r2)
            androidx.transition.Transition$AnimationInfo r3 = (androidx.transition.Transition.AnimationInfo) r3
            android.view.View r4 = r3.mView
            if (r4 == 0) goto L39
            androidx.transition.WindowIdImpl r3 = r3.mWindowId
            boolean r3 = r6.equals(r3)
            if (r3 == 0) goto L39
            java.lang.Object r3 = r0.keyAt(r2)
            android.animation.Animator r3 = (android.animation.Animator) r3
            androidx.transition.AnimatorUtils.resume(r3)
        L39:
            int r2 = r2 + (-1)
            goto L1c
        L3c:
            java.util.ArrayList<androidx.transition.Transition$TransitionListener> r6 = r5.mListeners
            if (r6 == 0) goto L61
            int r6 = r6.size()
            if (r6 <= 0) goto L61
            java.util.ArrayList<androidx.transition.Transition$TransitionListener> r6 = r5.mListeners
            java.lang.Object r6 = r6.clone()
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            int r0 = r6.size()
            r2 = r1
        L53:
            if (r2 >= r0) goto L61
            java.lang.Object r3 = r6.get(r2)
            androidx.transition.Transition$TransitionListener r3 = (androidx.transition.Transition.TransitionListener) r3
            r3.onTransitionResume(r5)
            int r2 = r2 + 1
            goto L53
        L61:
            r5.mPaused = r1
        L63:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.resume(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void playTransition(android.view.ViewGroup r11) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r10.mStartValuesList = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r10.mEndValuesList = r0
            androidx.transition.TransitionValuesMaps r0 = r10.mStartValues
            androidx.transition.TransitionValuesMaps r1 = r10.mEndValues
            r10.matchStartAndEnd(r0, r1)
            androidx.collection.ArrayMap r0 = getRunningAnimators()
            int r1 = r0.size()
            androidx.transition.WindowIdImpl r2 = androidx.transition.ViewUtils.getWindowId(r11)
            r3 = 1
            int r1 = r1 - r3
        L28:
            if (r1 < 0) goto L84
            java.lang.Object r4 = r0.keyAt(r1)
            android.animation.Animator r4 = (android.animation.Animator) r4
            if (r4 == 0) goto L81
            java.lang.Object r5 = r0.get(r4)
            androidx.transition.Transition$AnimationInfo r5 = (androidx.transition.Transition.AnimationInfo) r5
            if (r5 == 0) goto L81
            android.view.View r6 = r5.mView
            if (r6 == 0) goto L81
            androidx.transition.WindowIdImpl r6 = r5.mWindowId
            boolean r6 = r2.equals(r6)
            if (r6 == 0) goto L81
            androidx.transition.TransitionValues r6 = r5.mValues
            android.view.View r7 = r5.mView
            androidx.transition.TransitionValues r8 = r10.getTransitionValues(r7, r3)
            androidx.transition.TransitionValues r9 = r10.getMatchedTransitionValues(r7, r3)
            if (r8 != 0) goto L61
            if (r9 != 0) goto L61
            androidx.transition.TransitionValuesMaps r9 = r10.mEndValues
            androidx.collection.ArrayMap<android.view.View, androidx.transition.TransitionValues> r9 = r9.mViewValues
            java.lang.Object r7 = r9.get(r7)
            r9 = r7
            androidx.transition.TransitionValues r9 = (androidx.transition.TransitionValues) r9
        L61:
            if (r8 != 0) goto L65
            if (r9 == 0) goto L81
        L65:
            androidx.transition.Transition r5 = r5.mTransition
            boolean r5 = r5.isTransitionRequired(r6, r9)
            if (r5 == 0) goto L81
            boolean r5 = r4.isRunning()
            if (r5 != 0) goto L7e
            boolean r5 = r4.isStarted()
            if (r5 == 0) goto L7a
            goto L7e
        L7a:
            r0.remove(r4)
            goto L81
        L7e:
            r4.cancel()
        L81:
            int r1 = r1 + (-1)
            goto L28
        L84:
            androidx.transition.TransitionValuesMaps r6 = r10.mStartValues
            androidx.transition.TransitionValuesMaps r7 = r10.mEndValues
            java.util.ArrayList<androidx.transition.TransitionValues> r8 = r10.mStartValuesList
            java.util.ArrayList<androidx.transition.TransitionValues> r9 = r10.mEndValuesList
            r4 = r10
            r5 = r11
            r4.createAnimators(r5, r6, r7, r8, r9)
            r10.runAnimators()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.playTransition(android.view.ViewGroup):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isTransitionRequired(androidx.transition.TransitionValues r7, androidx.transition.TransitionValues r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r7 == 0) goto L3e
            if (r8 == 0) goto L3e
            java.lang.String[] r1 = r6.getTransitionProperties()
            r2 = 1
            if (r1 == 0) goto L21
            int r3 = r1.length
            r4 = r0
        L13:
            if (r4 >= r3) goto L3e
            r5 = r1[r4]
            boolean r5 = isValueChanged(r7, r8, r5)
            if (r5 == 0) goto L1e
            goto L3d
        L1e:
            int r4 = r4 + 1
            goto L13
        L21:
            java.util.Map<java.lang.String, java.lang.Object> r1 = r7.values
            java.util.Set r1 = r1.keySet()
            java.util.Iterator r1 = r1.iterator()
        L2b:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L3e
            java.lang.Object r3 = r1.next()
            java.lang.String r3 = (java.lang.String) r3
            boolean r3 = isValueChanged(r7, r8, r3)
            if (r3 == 0) goto L2b
        L3d:
            r0 = r2
        L3e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.isTransitionRequired(androidx.transition.TransitionValues, androidx.transition.TransitionValues):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isValueChanged(androidx.transition.TransitionValues r1, androidx.transition.TransitionValues r2, java.lang.String r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<java.lang.String, java.lang.Object> r1 = r1.values
            java.lang.Object r1 = r1.get(r3)
            java.util.Map<java.lang.String, java.lang.Object> r2 = r2.values
            java.lang.Object r2 = r2.get(r3)
            if (r1 != 0) goto L17
            if (r2 != 0) goto L17
            r1 = 0
            goto L24
        L17:
            r3 = 1
            if (r1 == 0) goto L23
            if (r2 != 0) goto L1d
            goto L23
        L1d:
            boolean r1 = r1.equals(r2)
            r1 = r1 ^ r3
            goto L24
        L23:
            r1 = r3
        L24:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.isValueChanged(androidx.transition.TransitionValues, androidx.transition.TransitionValues, java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void animate(android.animation.Animator r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r5 != 0) goto Lb
            r4.end()
            goto L48
        Lb:
            long r0 = r4.getDuration()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L1c
            long r0 = r4.getDuration()
            r5.setDuration(r0)
        L1c:
            long r0 = r4.getStartDelay()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L30
            long r0 = r4.getStartDelay()
            long r2 = r5.getStartDelay()
            long r0 = r0 + r2
            r5.setStartDelay(r0)
        L30:
            android.animation.TimeInterpolator r0 = r4.getInterpolator()
            if (r0 == 0) goto L3d
            android.animation.TimeInterpolator r0 = r4.getInterpolator()
            r5.setInterpolator(r0)
        L3d:
            androidx.transition.Transition$3 r0 = new androidx.transition.Transition$3
            r0.<init>(r4)
            r5.addListener(r0)
            r5.start()
        L48:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.animate(android.animation.Animator):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void start() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.mNumInstances
            if (r0 != 0) goto L31
            java.util.ArrayList<androidx.transition.Transition$TransitionListener> r0 = r5.mListeners
            r1 = 0
            if (r0 == 0) goto L2f
            int r0 = r0.size()
            if (r0 <= 0) goto L2f
            java.util.ArrayList<androidx.transition.Transition$TransitionListener> r0 = r5.mListeners
            java.lang.Object r0 = r0.clone()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r2 = r0.size()
            r3 = r1
        L21:
            if (r3 >= r2) goto L2f
            java.lang.Object r4 = r0.get(r3)
            androidx.transition.Transition$TransitionListener r4 = (androidx.transition.Transition.TransitionListener) r4
            r4.onTransitionStart(r5)
            int r3 = r3 + 1
            goto L21
        L2f:
            r5.mEnded = r1
        L31:
            int r0 = r5.mNumInstances
            int r0 = r0 + 1
            r5.mNumInstances = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.start():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void end() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.mNumInstances
            r1 = 1
            int r0 = r0 - r1
            r6.mNumInstances = r0
            if (r0 != 0) goto L6f
            java.util.ArrayList<androidx.transition.Transition$TransitionListener> r0 = r6.mListeners
            r2 = 0
            if (r0 == 0) goto L33
            int r0 = r0.size()
            if (r0 <= 0) goto L33
            java.util.ArrayList<androidx.transition.Transition$TransitionListener> r0 = r6.mListeners
            java.lang.Object r0 = r0.clone()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r3 = r0.size()
            r4 = r2
        L25:
            if (r4 >= r3) goto L33
            java.lang.Object r5 = r0.get(r4)
            androidx.transition.Transition$TransitionListener r5 = (androidx.transition.Transition.TransitionListener) r5
            r5.onTransitionEnd(r6)
            int r4 = r4 + 1
            goto L25
        L33:
            r0 = r2
        L34:
            androidx.transition.TransitionValuesMaps r3 = r6.mStartValues
            androidx.collection.LongSparseArray<android.view.View> r3 = r3.mItemIdValues
            int r3 = r3.size()
            if (r0 >= r3) goto L50
            androidx.transition.TransitionValuesMaps r3 = r6.mStartValues
            androidx.collection.LongSparseArray<android.view.View> r3 = r3.mItemIdValues
            java.lang.Object r3 = r3.valueAt(r0)
            android.view.View r3 = (android.view.View) r3
            if (r3 == 0) goto L4d
            androidx.core.view.ViewCompat.setHasTransientState(r3, r2)
        L4d:
            int r0 = r0 + 1
            goto L34
        L50:
            r0 = r2
        L51:
            androidx.transition.TransitionValuesMaps r3 = r6.mEndValues
            androidx.collection.LongSparseArray<android.view.View> r3 = r3.mItemIdValues
            int r3 = r3.size()
            if (r0 >= r3) goto L6d
            androidx.transition.TransitionValuesMaps r3 = r6.mEndValues
            androidx.collection.LongSparseArray<android.view.View> r3 = r3.mItemIdValues
            java.lang.Object r3 = r3.valueAt(r0)
            android.view.View r3 = (android.view.View) r3
            if (r3 == 0) goto L6a
            androidx.core.view.ViewCompat.setHasTransientState(r3, r2)
        L6a:
            int r0 = r0 + 1
            goto L51
        L6d:
            r6.mEnded = r1
        L6f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.end():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void forceToEnd(android.view.ViewGroup r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.collection.ArrayMap r0 = getRunningAnimators()
            int r1 = r0.size()
            if (r5 == 0) goto L42
            if (r1 != 0) goto L12
            goto L42
        L12:
            androidx.transition.WindowIdImpl r5 = androidx.transition.ViewUtils.getWindowId(r5)
            androidx.collection.ArrayMap r2 = new androidx.collection.ArrayMap
            r2.<init>(r0)
            r0.clear()
            int r1 = r1 + (-1)
        L20:
            if (r1 < 0) goto L42
            java.lang.Object r0 = r2.valueAt(r1)
            androidx.transition.Transition$AnimationInfo r0 = (androidx.transition.Transition.AnimationInfo) r0
            android.view.View r3 = r0.mView
            if (r3 == 0) goto L3f
            if (r5 == 0) goto L3f
            androidx.transition.WindowIdImpl r0 = r0.mWindowId
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L3f
            java.lang.Object r0 = r2.keyAt(r1)
            android.animation.Animator r0 = (android.animation.Animator) r0
            r0.end()
        L3f:
            int r1 = r1 + (-1)
            goto L20
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.forceToEnd(android.view.ViewGroup):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void cancel() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<android.animation.Animator> r0 = r4.mCurrentAnimators
            int r0 = r0.size()
            int r0 = r0 + (-1)
        Ld:
            if (r0 < 0) goto L1d
            java.util.ArrayList<android.animation.Animator> r1 = r4.mCurrentAnimators
            java.lang.Object r1 = r1.get(r0)
            android.animation.Animator r1 = (android.animation.Animator) r1
            r1.cancel()
            int r0 = r0 + (-1)
            goto Ld
        L1d:
            java.util.ArrayList<androidx.transition.Transition$TransitionListener> r0 = r4.mListeners
            if (r0 == 0) goto L42
            int r0 = r0.size()
            if (r0 <= 0) goto L42
            java.util.ArrayList<androidx.transition.Transition$TransitionListener> r0 = r4.mListeners
            java.lang.Object r0 = r0.clone()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = r0.size()
            r2 = 0
        L34:
            if (r2 >= r1) goto L42
            java.lang.Object r3 = r0.get(r2)
            androidx.transition.Transition$TransitionListener r3 = (androidx.transition.Transition.TransitionListener) r3
            r3.onTransitionCancel(r4)
            int r2 = r2 + 1
            goto L34
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.cancel():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.Transition addListener(androidx.transition.Transition.TransitionListener r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.transition.Transition$TransitionListener> r0 = r1.mListeners
            if (r0 != 0) goto L10
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mListeners = r0
        L10:
            java.util.ArrayList<androidx.transition.Transition$TransitionListener> r0 = r1.mListeners
            r0.add(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.addListener(androidx.transition.Transition$TransitionListener):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.Transition removeListener(androidx.transition.Transition.TransitionListener r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.transition.Transition$TransitionListener> r0 = r1.mListeners
            if (r0 != 0) goto La
            return r1
        La:
            r0.remove(r2)
            java.util.ArrayList<androidx.transition.Transition$TransitionListener> r2 = r1.mListeners
            int r2 = r2.size()
            if (r2 != 0) goto L18
            r2 = 0
            r1.mListeners = r2
        L18:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.removeListener(androidx.transition.Transition$TransitionListener):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setPathMotion(androidx.transition.PathMotion r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 != 0) goto Lc
            androidx.transition.PathMotion r2 = androidx.transition.Transition.STRAIGHT_PATH_MOTION
            r1.mPathMotion = r2
            goto Le
        Lc:
            r1.mPathMotion = r2
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.setPathMotion(androidx.transition.PathMotion):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.PathMotion getPathMotion() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.PathMotion r0 = r1.mPathMotion
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.getPathMotion():androidx.transition.PathMotion");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setEpicenterCallback(androidx.transition.Transition.EpicenterCallback r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mEpicenterCallback = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.setEpicenterCallback(androidx.transition.Transition$EpicenterCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.Transition.EpicenterCallback getEpicenterCallback() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.Transition$EpicenterCallback r0 = r1.mEpicenterCallback
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.getEpicenterCallback():androidx.transition.Transition$EpicenterCallback");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.graphics.Rect getEpicenter() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.Transition$EpicenterCallback r0 = r1.mEpicenterCallback
            if (r0 != 0) goto Lb
            r0 = 0
            return r0
        Lb:
            android.graphics.Rect r0 = r0.onGetEpicenter(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.getEpicenter():android.graphics.Rect");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setPropagation(androidx.transition.TransitionPropagation r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mPropagation = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.setPropagation(androidx.transition.TransitionPropagation):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.TransitionPropagation getPropagation() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.TransitionPropagation r0 = r1.mPropagation
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.getPropagation():androidx.transition.TransitionPropagation");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void capturePropagationValues(androidx.transition.TransitionValues r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.TransitionPropagation r0 = r4.mPropagation
            if (r0 == 0) goto L31
            java.util.Map<java.lang.String, java.lang.Object> r0 = r5.values
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L31
            androidx.transition.TransitionPropagation r0 = r4.mPropagation
            java.lang.String[] r0 = r0.getPropagationProperties()
            if (r0 != 0) goto L1a
            return
        L1a:
            r1 = 0
        L1b:
            int r2 = r0.length
            if (r1 >= r2) goto L31
            java.util.Map<java.lang.String, java.lang.Object> r2 = r5.values
            r3 = r0[r1]
            boolean r2 = r2.containsKey(r3)
            if (r2 != 0) goto L2e
            androidx.transition.TransitionPropagation r0 = r4.mPropagation
            r0.captureValues(r5)
            goto L31
        L2e:
            int r1 = r1 + 1
            goto L1b
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.capturePropagationValues(androidx.transition.TransitionValues):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    androidx.transition.Transition setSceneRoot(android.view.ViewGroup r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mSceneRoot = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.setSceneRoot(android.view.ViewGroup):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void setCanRemoveViews(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mCanRemoveViews = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.setCanRemoveViews(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String toString() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = ""
            java.lang.String r0 = r1.toString(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.toString():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.Transition clone() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.Object r1 = super.clone()     // Catch: java.lang.CloneNotSupportedException -> L26
            androidx.transition.Transition r1 = (androidx.transition.Transition) r1     // Catch: java.lang.CloneNotSupportedException -> L26
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.CloneNotSupportedException -> L26
            r2.<init>()     // Catch: java.lang.CloneNotSupportedException -> L26
            r1.mAnimators = r2     // Catch: java.lang.CloneNotSupportedException -> L26
            androidx.transition.TransitionValuesMaps r2 = new androidx.transition.TransitionValuesMaps     // Catch: java.lang.CloneNotSupportedException -> L26
            r2.<init>()     // Catch: java.lang.CloneNotSupportedException -> L26
            r1.mStartValues = r2     // Catch: java.lang.CloneNotSupportedException -> L26
            androidx.transition.TransitionValuesMaps r2 = new androidx.transition.TransitionValuesMaps     // Catch: java.lang.CloneNotSupportedException -> L26
            r2.<init>()     // Catch: java.lang.CloneNotSupportedException -> L26
            r1.mEndValues = r2     // Catch: java.lang.CloneNotSupportedException -> L26
            r1.mStartValuesList = r0     // Catch: java.lang.CloneNotSupportedException -> L26
            r1.mEndValuesList = r0     // Catch: java.lang.CloneNotSupportedException -> L26
            return r1
        L26:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.clone():androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String getName() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r1.mName
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.getName():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.lang.String toString(java.lang.String r7) {
        /*
            Method dump skipped, instruction units count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.toString(java.lang.String):java.lang.String");
    }

    private static class AnimationInfo {
        String mName;
        Transition mTransition;
        TransitionValues mValues;
        View mView;
        WindowIdImpl mWindowId;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        AnimationInfo(android.view.View r2, java.lang.String r3, androidx.transition.Transition r4, androidx.transition.WindowIdImpl r5, androidx.transition.TransitionValues r6) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.mView = r2
                r1.mName = r3
                r1.mValues = r6
                r1.mWindowId = r5
                r1.mTransition = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.AnimationInfo.<init>(android.view.View, java.lang.String, androidx.transition.Transition, androidx.transition.WindowIdImpl, androidx.transition.TransitionValues):void");
        }
    }

    private static class ArrayListManager {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private ArrayListManager() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.ArrayListManager.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static <T> java.util.ArrayList<T> add(java.util.ArrayList<T> r1, T r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r1 != 0) goto Lc
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
            Lc:
                boolean r0 = r1.contains(r2)
                if (r0 != 0) goto L15
                r1.add(r2)
            L15:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.ArrayListManager.add(java.util.ArrayList, java.lang.Object):java.util.ArrayList");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static <T> java.util.ArrayList<T> remove(java.util.ArrayList<T> r1, T r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r1 == 0) goto L11
                r1.remove(r2)
                boolean r2 = r1.isEmpty()
                if (r2 == 0) goto L11
                r1 = 0
            L11:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.ArrayListManager.remove(java.util.ArrayList, java.lang.Object):java.util.ArrayList");
        }
    }

    public static abstract class EpicenterCallback {
        public abstract Rect onGetEpicenter(Transition transition);

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public EpicenterCallback() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.EpicenterCallback.<init>():void");
        }
    }
}
