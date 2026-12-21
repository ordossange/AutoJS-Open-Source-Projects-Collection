package androidx.transition;

/* JADX INFO: loaded from: classes.dex */
class Styleable {
    static final int[] ARC_MOTION;
    static final int[] CHANGE_BOUNDS;
    static final int[] CHANGE_TRANSFORM;
    static final int[] FADE;
    static final int[] PATTERN_PATH_MOTION;
    static final int[] SLIDE;
    static final int[] TRANSITION;
    static final int[] TRANSITION_MANAGER;
    static final int[] TRANSITION_SET;
    static final int[] TRANSITION_TARGET;
    static final int[] VISIBILITY_TRANSITION;

    interface ArcMotion {
        public static final int MAXIMUM_ANGLE = 2;
        public static final int MINIMUM_HORIZONTAL_ANGLE = 0;
        public static final int MINIMUM_VERTICAL_ANGLE = 1;
    }

    interface ChangeBounds {
        public static final int RESIZE_CLIP = 0;
    }

    interface ChangeTransform {
        public static final int REPARENT = 0;
        public static final int REPARENT_WITH_OVERLAY = 1;
    }

    interface Fade {
        public static final int FADING_MODE = 0;
    }

    interface PatternPathMotion {
        public static final int PATTERN_PATH_DATA = 0;
    }

    interface Slide {
        public static final int SLIDE_EDGE = 0;
    }

    interface Transition {
        public static final int DURATION = 1;
        public static final int INTERPOLATOR = 0;
        public static final int MATCH_ORDER = 3;
        public static final int START_DELAY = 2;
    }

    interface TransitionManager {
        public static final int FROM_SCENE = 0;
        public static final int TO_SCENE = 1;
        public static final int TRANSITION = 2;
    }

    interface TransitionSet {
        public static final int TRANSITION_ORDERING = 0;
    }

    interface TransitionTarget {
        public static final int EXCLUDE_CLASS = 3;
        public static final int EXCLUDE_ID = 2;
        public static final int EXCLUDE_NAME = 5;
        public static final int TARGET_CLASS = 0;
        public static final int TARGET_ID = 1;
        public static final int TARGET_NAME = 4;
    }

    interface VisibilityTransition {
        public static final int TRANSITION_VISIBILITY_MODE = 0;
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
            r0 = 6
            int[] r0 = new int[r0]
            r0 = {x0080: FILL_ARRAY_DATA , data: [16842799, 16843740, 16843841, 16843842, 16843853, 16843854} // fill-array
            androidx.transition.Styleable.TRANSITION_TARGET = r0
            r0 = 16843742(0x10103de, float:2.3696333E-38)
            r1 = 16843743(0x10103df, float:2.3696335E-38)
            r2 = 16843741(0x10103dd, float:2.369633E-38)
            int[] r0 = new int[]{r2, r0, r1}
            androidx.transition.Styleable.TRANSITION_MANAGER = r0
            r0 = 16843746(0x10103e2, float:2.3696344E-38)
            r1 = 16843855(0x101044f, float:2.369665E-38)
            r2 = 16843073(0x1010141, float:2.3694458E-38)
            r3 = 16843160(0x1010198, float:2.3694701E-38)
            int[] r0 = new int[]{r2, r3, r0, r1}
            androidx.transition.Styleable.TRANSITION = r0
            r0 = 16843983(0x10104cf, float:2.3697008E-38)
            int[] r0 = new int[]{r0}
            androidx.transition.Styleable.CHANGE_BOUNDS = r0
            r0 = 16843900(0x101047c, float:2.3696775E-38)
            int[] r0 = new int[]{r0}
            androidx.transition.Styleable.VISIBILITY_TRANSITION = r0
            r0 = 16843745(0x10103e1, float:2.369634E-38)
            int[] r0 = new int[]{r0}
            androidx.transition.Styleable.FADE = r0
            r0 = 16843964(0x10104bc, float:2.3696955E-38)
            r1 = 16843965(0x10104bd, float:2.3696958E-38)
            int[] r0 = new int[]{r0, r1}
            androidx.transition.Styleable.CHANGE_TRANSFORM = r0
            r0 = 16843824(0x1010430, float:2.3696562E-38)
            int[] r0 = new int[]{r0}
            androidx.transition.Styleable.SLIDE = r0
            r0 = 16843744(0x10103e0, float:2.3696338E-38)
            int[] r0 = new int[]{r0}
            androidx.transition.Styleable.TRANSITION_SET = r0
            r0 = 16843902(0x101047e, float:2.369678E-38)
            r1 = 16843903(0x101047f, float:2.3696784E-38)
            r2 = 16843901(0x101047d, float:2.3696778E-38)
            int[] r0 = new int[]{r2, r0, r1}
            androidx.transition.Styleable.ARC_MOTION = r0
            r0 = 16843978(0x10104ca, float:2.3696994E-38)
            int[] r0 = new int[]{r0}
            androidx.transition.Styleable.PATTERN_PATH_MOTION = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Styleable.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private Styleable() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Styleable.<init>():void");
    }
}
