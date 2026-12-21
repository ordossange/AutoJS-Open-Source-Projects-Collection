package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public interface TypedValues {
    public static final int BOOLEAN_MASK = 1;
    public static final int FLOAT_MASK = 4;
    public static final int INT_MASK = 2;
    public static final int STRING_MASK = 8;
    public static final String S_CUSTOM = "CUSTOM";
    public static final int TYPE_FRAME_POSITION = 100;
    public static final int TYPE_TARGET = 101;

    int getId(String str);

    boolean setValue(int i, float f);

    boolean setValue(int i, int i2);

    boolean setValue(int i, String str);

    boolean setValue(int i, boolean z);

    public interface AttributesType {
        public static final String[] KEY_WORDS;
        public static final String NAME = "KeyAttributes";
        public static final String S_ALPHA = "alpha";
        public static final String S_CURVE_FIT = "curveFit";
        public static final String S_CUSTOM = "CUSTOM";
        public static final String S_EASING = "easing";
        public static final String S_ELEVATION = "elevation";
        public static final String S_FRAME = "frame";
        public static final String S_PATH_ROTATE = "pathRotate";
        public static final String S_PIVOT_TARGET = "pivotTarget";
        public static final String S_PIVOT_X = "pivotX";
        public static final String S_PIVOT_Y = "pivotY";
        public static final String S_PROGRESS = "progress";
        public static final String S_ROTATION_X = "rotationX";
        public static final String S_ROTATION_Y = "rotationY";
        public static final String S_ROTATION_Z = "rotationZ";
        public static final String S_SCALE_X = "scaleX";
        public static final String S_SCALE_Y = "scaleY";
        public static final String S_TARGET = "target";
        public static final String S_TRANSLATION_X = "translationX";
        public static final String S_TRANSLATION_Y = "translationY";
        public static final String S_TRANSLATION_Z = "translationZ";
        public static final String S_VISIBILITY = "visibility";
        public static final int TYPE_ALPHA = 303;
        public static final int TYPE_CURVE_FIT = 301;
        public static final int TYPE_EASING = 317;
        public static final int TYPE_ELEVATION = 307;
        public static final int TYPE_PATH_ROTATE = 316;
        public static final int TYPE_PIVOT_TARGET = 318;
        public static final int TYPE_PIVOT_X = 313;
        public static final int TYPE_PIVOT_Y = 314;
        public static final int TYPE_PROGRESS = 315;
        public static final int TYPE_ROTATION_X = 308;
        public static final int TYPE_ROTATION_Y = 309;
        public static final int TYPE_ROTATION_Z = 310;
        public static final int TYPE_SCALE_X = 311;
        public static final int TYPE_SCALE_Y = 312;
        public static final int TYPE_TRANSLATION_X = 304;
        public static final int TYPE_TRANSLATION_Y = 305;
        public static final int TYPE_TRANSLATION_Z = 306;
        public static final int TYPE_VISIBILITY = 302;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static int getType(int r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 100
                if (r1 == r0) goto L17
                r0 = 101(0x65, float:1.42E-43)
                if (r1 == r0) goto L14
                switch(r1) {
                    case 301: goto L17;
                    case 302: goto L17;
                    case 303: goto L12;
                    case 304: goto L12;
                    case 305: goto L12;
                    case 306: goto L12;
                    case 307: goto L12;
                    case 308: goto L12;
                    case 309: goto L12;
                    case 310: goto L12;
                    case 311: goto L12;
                    case 312: goto L12;
                    case 313: goto L12;
                    case 314: goto L12;
                    case 315: goto L12;
                    case 316: goto L12;
                    case 317: goto L14;
                    case 318: goto L14;
                    default: goto L10;
                }
            L10:
                r1 = -1
                return r1
            L12:
                r1 = 4
                return r1
            L14:
                r1 = 8
                return r1
            L17:
                r1 = 2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedValues.AttributesType.getType(int):int");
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
                r0 = 21
                java.lang.String[] r0 = new java.lang.String[r0]
                r1 = 0
                java.lang.String r2 = "curveFit"
                r0[r1] = r2
                r1 = 1
                java.lang.String r2 = "visibility"
                r0[r1] = r2
                r1 = 2
                java.lang.String r2 = "alpha"
                r0[r1] = r2
                r1 = 3
                java.lang.String r2 = "translationX"
                r0[r1] = r2
                r1 = 4
                java.lang.String r2 = "translationY"
                r0[r1] = r2
                r1 = 5
                java.lang.String r2 = "translationZ"
                r0[r1] = r2
                r1 = 6
                java.lang.String r2 = "elevation"
                r0[r1] = r2
                r1 = 7
                java.lang.String r2 = "rotationX"
                r0[r1] = r2
                r1 = 8
                java.lang.String r2 = "rotationY"
                r0[r1] = r2
                r1 = 9
                java.lang.String r2 = "rotationZ"
                r0[r1] = r2
                r1 = 10
                java.lang.String r2 = "scaleX"
                r0[r1] = r2
                r1 = 11
                java.lang.String r2 = "scaleY"
                r0[r1] = r2
                r1 = 12
                java.lang.String r2 = "pivotX"
                r0[r1] = r2
                r1 = 13
                java.lang.String r2 = "pivotY"
                r0[r1] = r2
                r1 = 14
                java.lang.String r2 = "progress"
                r0[r1] = r2
                r1 = 15
                java.lang.String r2 = "pathRotate"
                r0[r1] = r2
                r1 = 16
                java.lang.String r2 = "easing"
                r0[r1] = r2
                r1 = 17
                java.lang.String r2 = "CUSTOM"
                r0[r1] = r2
                r1 = 18
                java.lang.String r2 = "frame"
                r0[r1] = r2
                r1 = 19
                java.lang.String r2 = "target"
                r0[r1] = r2
                r1 = 20
                java.lang.String r2 = "pivotTarget"
                r0[r1] = r2
                androidx.constraintlayout.core.motion.utils.TypedValues.AttributesType.KEY_WORDS = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedValues.AttributesType.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static int getId(java.lang.String r2) {
            /*
                Method dump skipped, instruction units count: 464
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedValues.AttributesType.getId(java.lang.String):int");
        }
    }

    public interface CycleType {
        public static final String[] KEY_WORDS;
        public static final String NAME = "KeyCycle";
        public static final String S_ALPHA = "alpha";
        public static final String S_CURVE_FIT = "curveFit";
        public static final String S_CUSTOM_WAVE_SHAPE = "customWave";
        public static final String S_EASING = "easing";
        public static final String S_ELEVATION = "elevation";
        public static final String S_PATH_ROTATE = "pathRotate";
        public static final String S_PIVOT_X = "pivotX";
        public static final String S_PIVOT_Y = "pivotY";
        public static final String S_PROGRESS = "progress";
        public static final String S_ROTATION_X = "rotationX";
        public static final String S_ROTATION_Y = "rotationY";
        public static final String S_ROTATION_Z = "rotationZ";
        public static final String S_SCALE_X = "scaleX";
        public static final String S_SCALE_Y = "scaleY";
        public static final String S_TRANSLATION_X = "translationX";
        public static final String S_TRANSLATION_Y = "translationY";
        public static final String S_TRANSLATION_Z = "translationZ";
        public static final String S_VISIBILITY = "visibility";
        public static final String S_WAVE_OFFSET = "offset";
        public static final String S_WAVE_PERIOD = "period";
        public static final String S_WAVE_PHASE = "phase";
        public static final String S_WAVE_SHAPE = "waveShape";
        public static final int TYPE_ALPHA = 403;
        public static final int TYPE_CURVE_FIT = 401;
        public static final int TYPE_CUSTOM_WAVE_SHAPE = 422;
        public static final int TYPE_EASING = 420;
        public static final int TYPE_ELEVATION = 307;
        public static final int TYPE_PATH_ROTATE = 416;
        public static final int TYPE_PIVOT_X = 313;
        public static final int TYPE_PIVOT_Y = 314;
        public static final int TYPE_PROGRESS = 315;
        public static final int TYPE_ROTATION_X = 308;
        public static final int TYPE_ROTATION_Y = 309;
        public static final int TYPE_ROTATION_Z = 310;
        public static final int TYPE_SCALE_X = 311;
        public static final int TYPE_SCALE_Y = 312;
        public static final int TYPE_TRANSLATION_X = 304;
        public static final int TYPE_TRANSLATION_Y = 305;
        public static final int TYPE_TRANSLATION_Z = 306;
        public static final int TYPE_VISIBILITY = 402;
        public static final int TYPE_WAVE_OFFSET = 424;
        public static final int TYPE_WAVE_PERIOD = 423;
        public static final int TYPE_WAVE_PHASE = 425;
        public static final int TYPE_WAVE_SHAPE = 421;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static int getType(int r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 100
                if (r1 == r0) goto L29
                r0 = 101(0x65, float:1.42E-43)
                if (r1 == r0) goto L26
                r0 = 416(0x1a0, float:5.83E-43)
                if (r1 == r0) goto L24
                r0 = 420(0x1a4, float:5.89E-43)
                if (r1 == r0) goto L26
                r0 = 421(0x1a5, float:5.9E-43)
                if (r1 == r0) goto L26
                switch(r1) {
                    case 304: goto L24;
                    case 305: goto L24;
                    case 306: goto L24;
                    case 307: goto L24;
                    case 308: goto L24;
                    case 309: goto L24;
                    case 310: goto L24;
                    case 311: goto L24;
                    case 312: goto L24;
                    case 313: goto L24;
                    case 314: goto L24;
                    case 315: goto L24;
                    default: goto L1c;
                }
            L1c:
                switch(r1) {
                    case 401: goto L29;
                    case 402: goto L29;
                    case 403: goto L24;
                    default: goto L1f;
                }
            L1f:
                switch(r1) {
                    case 423: goto L24;
                    case 424: goto L24;
                    case 425: goto L24;
                    default: goto L22;
                }
            L22:
                r1 = -1
                return r1
            L24:
                r1 = 4
                return r1
            L26:
                r1 = 8
                return r1
            L29:
                r1 = 2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedValues.CycleType.getType(int):int");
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
                r0 = 22
                java.lang.String[] r0 = new java.lang.String[r0]
                r1 = 0
                java.lang.String r2 = "curveFit"
                r0[r1] = r2
                r1 = 1
                java.lang.String r2 = "visibility"
                r0[r1] = r2
                r1 = 2
                java.lang.String r2 = "alpha"
                r0[r1] = r2
                r1 = 3
                java.lang.String r2 = "translationX"
                r0[r1] = r2
                r1 = 4
                java.lang.String r2 = "translationY"
                r0[r1] = r2
                r1 = 5
                java.lang.String r2 = "translationZ"
                r0[r1] = r2
                r1 = 6
                java.lang.String r2 = "elevation"
                r0[r1] = r2
                r1 = 7
                java.lang.String r2 = "rotationX"
                r0[r1] = r2
                r1 = 8
                java.lang.String r2 = "rotationY"
                r0[r1] = r2
                r1 = 9
                java.lang.String r2 = "rotationZ"
                r0[r1] = r2
                r1 = 10
                java.lang.String r2 = "scaleX"
                r0[r1] = r2
                r1 = 11
                java.lang.String r2 = "scaleY"
                r0[r1] = r2
                r1 = 12
                java.lang.String r2 = "pivotX"
                r0[r1] = r2
                r1 = 13
                java.lang.String r2 = "pivotY"
                r0[r1] = r2
                r1 = 14
                java.lang.String r2 = "progress"
                r0[r1] = r2
                r1 = 15
                java.lang.String r2 = "pathRotate"
                r0[r1] = r2
                r1 = 16
                java.lang.String r2 = "easing"
                r0[r1] = r2
                r1 = 17
                java.lang.String r2 = "waveShape"
                r0[r1] = r2
                r1 = 18
                java.lang.String r2 = "customWave"
                r0[r1] = r2
                r1 = 19
                java.lang.String r2 = "period"
                r0[r1] = r2
                r1 = 20
                java.lang.String r2 = "offset"
                r0[r1] = r2
                r1 = 21
                java.lang.String r2 = "phase"
                r0[r1] = r2
                androidx.constraintlayout.core.motion.utils.TypedValues.CycleType.KEY_WORDS = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedValues.CycleType.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static int getId(java.lang.String r2) {
            /*
                Method dump skipped, instruction units count: 370
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedValues.CycleType.getId(java.lang.String):int");
        }
    }

    public interface TriggerType {
        public static final String CROSS = "CROSS";
        public static final String[] KEY_WORDS;
        public static final String NAME = "KeyTrigger";
        public static final String NEGATIVE_CROSS = "negativeCross";
        public static final String POSITIVE_CROSS = "positiveCross";
        public static final String POST_LAYOUT = "postLayout";
        public static final String TRIGGER_COLLISION_ID = "triggerCollisionId";
        public static final String TRIGGER_COLLISION_VIEW = "triggerCollisionView";
        public static final String TRIGGER_ID = "triggerID";
        public static final String TRIGGER_RECEIVER = "triggerReceiver";
        public static final String TRIGGER_SLACK = "triggerSlack";
        public static final int TYPE_CROSS = 312;
        public static final int TYPE_NEGATIVE_CROSS = 310;
        public static final int TYPE_POSITIVE_CROSS = 309;
        public static final int TYPE_POST_LAYOUT = 304;
        public static final int TYPE_TRIGGER_COLLISION_ID = 307;
        public static final int TYPE_TRIGGER_COLLISION_VIEW = 306;
        public static final int TYPE_TRIGGER_ID = 308;
        public static final int TYPE_TRIGGER_RECEIVER = 311;
        public static final int TYPE_TRIGGER_SLACK = 305;
        public static final int TYPE_VIEW_TRANSITION_ON_CROSS = 301;
        public static final int TYPE_VIEW_TRANSITION_ON_NEGATIVE_CROSS = 303;
        public static final int TYPE_VIEW_TRANSITION_ON_POSITIVE_CROSS = 302;
        public static final String VIEW_TRANSITION_ON_CROSS = "viewTransitionOnCross";
        public static final String VIEW_TRANSITION_ON_NEGATIVE_CROSS = "viewTransitionOnNegativeCross";
        public static final String VIEW_TRANSITION_ON_POSITIVE_CROSS = "viewTransitionOnPositiveCross";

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
                r0 = 12
                java.lang.String[] r0 = new java.lang.String[r0]
                r1 = 0
                java.lang.String r2 = "viewTransitionOnCross"
                r0[r1] = r2
                r1 = 1
                java.lang.String r2 = "viewTransitionOnPositiveCross"
                r0[r1] = r2
                r1 = 2
                java.lang.String r2 = "viewTransitionOnNegativeCross"
                r0[r1] = r2
                r1 = 3
                java.lang.String r2 = "postLayout"
                r0[r1] = r2
                r1 = 4
                java.lang.String r2 = "triggerSlack"
                r0[r1] = r2
                r1 = 5
                java.lang.String r2 = "triggerCollisionView"
                r0[r1] = r2
                r1 = 6
                java.lang.String r2 = "triggerCollisionId"
                r0[r1] = r2
                r1 = 7
                java.lang.String r2 = "triggerID"
                r0[r1] = r2
                r1 = 8
                java.lang.String r2 = "positiveCross"
                r0[r1] = r2
                r1 = 9
                java.lang.String r2 = "negativeCross"
                r0[r1] = r2
                r1 = 10
                java.lang.String r2 = "triggerReceiver"
                r0[r1] = r2
                r1 = 11
                java.lang.String r2 = "CROSS"
                r0[r1] = r2
                androidx.constraintlayout.core.motion.utils.TypedValues.TriggerType.KEY_WORDS = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedValues.TriggerType.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static int getId(java.lang.String r2) {
            /*
                Method dump skipped, instruction units count: 278
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedValues.TriggerType.getId(java.lang.String):int");
        }
    }

    public interface PositionType {
        public static final String[] KEY_WORDS;
        public static final String NAME = "KeyPosition";
        public static final String S_DRAWPATH = "drawPath";
        public static final String S_PERCENT_HEIGHT = "percentHeight";
        public static final String S_PERCENT_WIDTH = "percentWidth";
        public static final String S_PERCENT_X = "percentX";
        public static final String S_PERCENT_Y = "percentY";
        public static final String S_SIZE_PERCENT = "sizePercent";
        public static final String S_TRANSITION_EASING = "transitionEasing";
        public static final int TYPE_CURVE_FIT = 508;
        public static final int TYPE_DRAWPATH = 502;
        public static final int TYPE_PATH_MOTION_ARC = 509;
        public static final int TYPE_PERCENT_HEIGHT = 504;
        public static final int TYPE_PERCENT_WIDTH = 503;
        public static final int TYPE_PERCENT_X = 506;
        public static final int TYPE_PERCENT_Y = 507;
        public static final int TYPE_POSITION_TYPE = 510;
        public static final int TYPE_SIZE_PERCENT = 505;
        public static final int TYPE_TRANSITION_EASING = 501;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static int getType(int r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 100
                if (r1 == r0) goto L17
                r0 = 101(0x65, float:1.42E-43)
                if (r1 == r0) goto L14
                switch(r1) {
                    case 501: goto L14;
                    case 502: goto L14;
                    case 503: goto L12;
                    case 504: goto L12;
                    case 505: goto L12;
                    case 506: goto L12;
                    case 507: goto L12;
                    case 508: goto L17;
                    default: goto L10;
                }
            L10:
                r1 = -1
                return r1
            L12:
                r1 = 4
                return r1
            L14:
                r1 = 8
                return r1
            L17:
                r1 = 2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.getType(int):int");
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
                r0 = 7
                java.lang.String[] r0 = new java.lang.String[r0]
                r1 = 0
                java.lang.String r2 = "transitionEasing"
                r0[r1] = r2
                r1 = 1
                java.lang.String r2 = "drawPath"
                r0[r1] = r2
                r1 = 2
                java.lang.String r2 = "percentWidth"
                r0[r1] = r2
                r1 = 3
                java.lang.String r2 = "percentHeight"
                r0[r1] = r2
                r1 = 4
                java.lang.String r2 = "sizePercent"
                r0[r1] = r2
                r1 = 5
                java.lang.String r2 = "percentX"
                r0[r1] = r2
                r1 = 6
                java.lang.String r2 = "percentY"
                r0[r1] = r2
                androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.KEY_WORDS = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static int getId(java.lang.String r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.hashCode()
                int r0 = r2.hashCode()
                r1 = -1
                switch(r0) {
                    case -1812823328: goto L54;
                    case -1127236479: goto L49;
                    case -1017587252: goto L3e;
                    case -827014263: goto L33;
                    case -200259324: goto L28;
                    case 428090547: goto L1d;
                    case 428090548: goto L12;
                    default: goto L10;
                }
            L10:
                r2 = r1
                goto L5e
            L12:
                java.lang.String r0 = "percentY"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L1b
                goto L10
            L1b:
                r2 = 6
                goto L5e
            L1d:
                java.lang.String r0 = "percentX"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L26
                goto L10
            L26:
                r2 = 5
                goto L5e
            L28:
                java.lang.String r0 = "sizePercent"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L31
                goto L10
            L31:
                r2 = 4
                goto L5e
            L33:
                java.lang.String r0 = "drawPath"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L3c
                goto L10
            L3c:
                r2 = 3
                goto L5e
            L3e:
                java.lang.String r0 = "percentHeight"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L47
                goto L10
            L47:
                r2 = 2
                goto L5e
            L49:
                java.lang.String r0 = "percentWidth"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L52
                goto L10
            L52:
                r2 = 1
                goto L5e
            L54:
                java.lang.String r0 = "transitionEasing"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L5d
                goto L10
            L5d:
                r2 = 0
            L5e:
                switch(r2) {
                    case 0: goto L74;
                    case 1: goto L71;
                    case 2: goto L6e;
                    case 3: goto L6b;
                    case 4: goto L68;
                    case 5: goto L65;
                    case 6: goto L62;
                    default: goto L61;
                }
            L61:
                return r1
            L62:
                r2 = 507(0x1fb, float:7.1E-43)
                return r2
            L65:
                r2 = 506(0x1fa, float:7.09E-43)
                return r2
            L68:
                r2 = 505(0x1f9, float:7.08E-43)
                return r2
            L6b:
                r2 = 502(0x1f6, float:7.03E-43)
                return r2
            L6e:
                r2 = 504(0x1f8, float:7.06E-43)
                return r2
            L71:
                r2 = 503(0x1f7, float:7.05E-43)
                return r2
            L74:
                r2 = 501(0x1f5, float:7.02E-43)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.getId(java.lang.String):int");
        }
    }

    public interface MotionType {
        public static final String[] KEY_WORDS;
        public static final String NAME = "Motion";
        public static final String S_ANIMATE_CIRCLEANGLE_TO = "AnimateCircleAngleTo";
        public static final String S_ANIMATE_RELATIVE_TO = "AnimateRelativeTo";
        public static final String S_DRAW_PATH = "DrawPath";
        public static final String S_EASING = "TransitionEasing";
        public static final String S_PATHMOTION_ARC = "PathMotionArc";
        public static final String S_PATH_ROTATE = "PathRotate";
        public static final String S_POLAR_RELATIVETO = "PolarRelativeTo";
        public static final String S_QUANTIZE_INTERPOLATOR = "QuantizeInterpolator";
        public static final String S_QUANTIZE_INTERPOLATOR_ID = "QuantizeInterpolatorID";
        public static final String S_QUANTIZE_INTERPOLATOR_TYPE = "QuantizeInterpolatorType";
        public static final String S_QUANTIZE_MOTIONSTEPS = "QuantizeMotionSteps";
        public static final String S_QUANTIZE_MOTION_PHASE = "QuantizeMotionPhase";
        public static final String S_STAGGER = "Stagger";
        public static final int TYPE_ANIMATE_CIRCLEANGLE_TO = 606;
        public static final int TYPE_ANIMATE_RELATIVE_TO = 605;
        public static final int TYPE_DRAW_PATH = 608;
        public static final int TYPE_EASING = 603;
        public static final int TYPE_PATHMOTION_ARC = 607;
        public static final int TYPE_PATH_ROTATE = 601;
        public static final int TYPE_POLAR_RELATIVETO = 609;
        public static final int TYPE_QUANTIZE_INTERPOLATOR = 604;
        public static final int TYPE_QUANTIZE_INTERPOLATOR_ID = 612;
        public static final int TYPE_QUANTIZE_INTERPOLATOR_TYPE = 611;
        public static final int TYPE_QUANTIZE_MOTIONSTEPS = 610;
        public static final int TYPE_QUANTIZE_MOTION_PHASE = 602;
        public static final int TYPE_STAGGER = 600;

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
                r0 = 13
                java.lang.String[] r0 = new java.lang.String[r0]
                r1 = 0
                java.lang.String r2 = "Stagger"
                r0[r1] = r2
                r1 = 1
                java.lang.String r2 = "PathRotate"
                r0[r1] = r2
                r1 = 2
                java.lang.String r2 = "QuantizeMotionPhase"
                r0[r1] = r2
                r1 = 3
                java.lang.String r2 = "TransitionEasing"
                r0[r1] = r2
                r1 = 4
                java.lang.String r2 = "QuantizeInterpolator"
                r0[r1] = r2
                r1 = 5
                java.lang.String r2 = "AnimateRelativeTo"
                r0[r1] = r2
                r1 = 6
                java.lang.String r2 = "AnimateCircleAngleTo"
                r0[r1] = r2
                r1 = 7
                java.lang.String r2 = "PathMotionArc"
                r0[r1] = r2
                r1 = 8
                java.lang.String r2 = "DrawPath"
                r0[r1] = r2
                r1 = 9
                java.lang.String r2 = "PolarRelativeTo"
                r0[r1] = r2
                r1 = 10
                java.lang.String r2 = "QuantizeMotionSteps"
                r0[r1] = r2
                r1 = 11
                java.lang.String r2 = "QuantizeInterpolatorType"
                r0[r1] = r2
                r1 = 12
                java.lang.String r2 = "QuantizeInterpolatorID"
                r0[r1] = r2
                androidx.constraintlayout.core.motion.utils.TypedValues.MotionType.KEY_WORDS = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedValues.MotionType.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static int getId(java.lang.String r2) {
            /*
                Method dump skipped, instruction units count: 302
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedValues.MotionType.getId(java.lang.String):int");
        }
    }

    public interface Custom {
        public static final String[] KEY_WORDS;
        public static final String NAME = "Custom";
        public static final String S_BOOLEAN = "boolean";
        public static final String S_COLOR = "color";
        public static final String S_DIMENSION = "dimension";
        public static final String S_FLOAT = "float";
        public static final String S_INT = "integer";
        public static final String S_REFERENCE = "refrence";
        public static final String S_STRING = "string";
        public static final int TYPE_BOOLEAN = 904;
        public static final int TYPE_COLOR = 902;
        public static final int TYPE_DIMENSION = 905;
        public static final int TYPE_FLOAT = 901;
        public static final int TYPE_INT = 900;
        public static final int TYPE_REFERENCE = 906;
        public static final int TYPE_STRING = 903;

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
                java.lang.String[] r0 = new java.lang.String[r0]
                r1 = 0
                java.lang.String r2 = "float"
                r0[r1] = r2
                r1 = 1
                java.lang.String r2 = "color"
                r0[r1] = r2
                r1 = 2
                java.lang.String r2 = "string"
                r0[r1] = r2
                r1 = 3
                java.lang.String r2 = "boolean"
                r0[r1] = r2
                r1 = 4
                java.lang.String r2 = "dimension"
                r0[r1] = r2
                r1 = 5
                java.lang.String r2 = "refrence"
                r0[r1] = r2
                androidx.constraintlayout.core.motion.utils.TypedValues.Custom.KEY_WORDS = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedValues.Custom.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static int getId(java.lang.String r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.hashCode()
                int r0 = r2.hashCode()
                r1 = -1
                switch(r0) {
                    case -1095013018: goto L54;
                    case -891985903: goto L49;
                    case -710953590: goto L3e;
                    case 64711720: goto L33;
                    case 94842723: goto L28;
                    case 97526364: goto L1d;
                    case 1958052158: goto L12;
                    default: goto L10;
                }
            L10:
                r2 = r1
                goto L5e
            L12:
                java.lang.String r0 = "integer"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L1b
                goto L10
            L1b:
                r2 = 6
                goto L5e
            L1d:
                java.lang.String r0 = "float"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L26
                goto L10
            L26:
                r2 = 5
                goto L5e
            L28:
                java.lang.String r0 = "color"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L31
                goto L10
            L31:
                r2 = 4
                goto L5e
            L33:
                java.lang.String r0 = "boolean"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L3c
                goto L10
            L3c:
                r2 = 3
                goto L5e
            L3e:
                java.lang.String r0 = "refrence"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L47
                goto L10
            L47:
                r2 = 2
                goto L5e
            L49:
                java.lang.String r0 = "string"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L52
                goto L10
            L52:
                r2 = 1
                goto L5e
            L54:
                java.lang.String r0 = "dimension"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L5d
                goto L10
            L5d:
                r2 = 0
            L5e:
                switch(r2) {
                    case 0: goto L74;
                    case 1: goto L71;
                    case 2: goto L6e;
                    case 3: goto L6b;
                    case 4: goto L68;
                    case 5: goto L65;
                    case 6: goto L62;
                    default: goto L61;
                }
            L61:
                return r1
            L62:
                r2 = 900(0x384, float:1.261E-42)
                return r2
            L65:
                r2 = 901(0x385, float:1.263E-42)
                return r2
            L68:
                r2 = 902(0x386, float:1.264E-42)
                return r2
            L6b:
                r2 = 904(0x388, float:1.267E-42)
                return r2
            L6e:
                r2 = 906(0x38a, float:1.27E-42)
                return r2
            L71:
                r2 = 903(0x387, float:1.265E-42)
                return r2
            L74:
                r2 = 905(0x389, float:1.268E-42)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedValues.Custom.getId(java.lang.String):int");
        }
    }

    public interface MotionScene {
        public static final String[] KEY_WORDS;
        public static final String NAME = "MotionScene";
        public static final String S_DEFAULT_DURATION = "defaultDuration";
        public static final String S_LAYOUT_DURING_TRANSITION = "layoutDuringTransition";
        public static final int TYPE_DEFAULT_DURATION = 600;
        public static final int TYPE_LAYOUT_DURING_TRANSITION = 601;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static int getType(int r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 600(0x258, float:8.41E-43)
                if (r1 == r0) goto L11
                r0 = 601(0x259, float:8.42E-43)
                if (r1 == r0) goto Lf
                r1 = -1
                return r1
            Lf:
                r1 = 1
                return r1
            L11:
                r1 = 2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedValues.MotionScene.getType(int):int");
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
                r0 = 2
                java.lang.String[] r0 = new java.lang.String[r0]
                r1 = 0
                java.lang.String r2 = "defaultDuration"
                r0[r1] = r2
                r1 = 1
                java.lang.String r2 = "layoutDuringTransition"
                r0[r1] = r2
                androidx.constraintlayout.core.motion.utils.TypedValues.MotionScene.KEY_WORDS = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedValues.MotionScene.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static int getId(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.hashCode()
                java.lang.String r0 = "defaultDuration"
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L1d
                java.lang.String r0 = "layoutDuringTransition"
                boolean r1 = r1.equals(r0)
                if (r1 != 0) goto L1a
                r1 = -1
                return r1
            L1a:
                r1 = 601(0x259, float:8.42E-43)
                return r1
            L1d:
                r1 = 600(0x258, float:8.41E-43)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedValues.MotionScene.getId(java.lang.String):int");
        }
    }

    public interface TransitionType {
        public static final String[] KEY_WORDS;
        public static final String NAME = "Transitions";
        public static final String S_AUTO_TRANSITION = "autoTransition";
        public static final String S_DURATION = "duration";
        public static final String S_FROM = "from";
        public static final String S_INTERPOLATOR = "motionInterpolator";
        public static final String S_PATH_MOTION_ARC = "pathMotionArc";
        public static final String S_STAGGERED = "staggered";
        public static final String S_TO = "to";
        public static final String S_TRANSITION_FLAGS = "transitionFlags";
        public static final int TYPE_AUTO_TRANSITION = 704;
        public static final int TYPE_DURATION = 700;
        public static final int TYPE_FROM = 701;
        public static final int TYPE_INTERPOLATOR = 705;
        public static final int TYPE_PATH_MOTION_ARC = 509;
        public static final int TYPE_STAGGERED = 706;
        public static final int TYPE_TO = 702;
        public static final int TYPE_TRANSITION_FLAGS = 707;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static int getType(int r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 509(0x1fd, float:7.13E-43)
                if (r1 == r0) goto L16
                switch(r1) {
                    case 700: goto L16;
                    case 701: goto L13;
                    case 702: goto L13;
                    default: goto Lc;
                }
            Lc:
                switch(r1) {
                    case 705: goto L13;
                    case 706: goto L11;
                    case 707: goto L13;
                    default: goto Lf;
                }
            Lf:
                r1 = -1
                return r1
            L11:
                r1 = 4
                return r1
            L13:
                r1 = 8
                return r1
            L16:
                r1 = 2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedValues.TransitionType.getType(int):int");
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
                r0 = 9
                java.lang.String[] r0 = new java.lang.String[r0]
                r1 = 0
                java.lang.String r2 = "duration"
                r0[r1] = r2
                r1 = 1
                java.lang.String r2 = "from"
                r0[r1] = r2
                r1 = 2
                java.lang.String r3 = "to"
                r0[r1] = r3
                r1 = 3
                java.lang.String r3 = "pathMotionArc"
                r0[r1] = r3
                r1 = 4
                java.lang.String r3 = "autoTransition"
                r0[r1] = r3
                r1 = 5
                java.lang.String r3 = "motionInterpolator"
                r0[r1] = r3
                r1 = 6
                java.lang.String r3 = "staggered"
                r0[r1] = r3
                r1 = 7
                r0[r1] = r2
                r1 = 8
                java.lang.String r2 = "transitionFlags"
                r0[r1] = r2
                androidx.constraintlayout.core.motion.utils.TypedValues.TransitionType.KEY_WORDS = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedValues.TransitionType.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static int getId(java.lang.String r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.hashCode()
                int r0 = r2.hashCode()
                r1 = -1
                switch(r0) {
                    case -1996906958: goto L60;
                    case -1992012396: goto L55;
                    case -1357874275: goto L4a;
                    case -1298065308: goto L3f;
                    case 3707: goto L34;
                    case 3151786: goto L29;
                    case 1310733335: goto L1e;
                    case 1839260940: goto L13;
                    default: goto L10;
                }
            L10:
                r2 = r1
                goto L6a
            L13:
                java.lang.String r0 = "staggered"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L1c
                goto L10
            L1c:
                r2 = 7
                goto L6a
            L1e:
                java.lang.String r0 = "pathMotionArc"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L27
                goto L10
            L27:
                r2 = 6
                goto L6a
            L29:
                java.lang.String r0 = "from"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L32
                goto L10
            L32:
                r2 = 5
                goto L6a
            L34:
                java.lang.String r0 = "to"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L3d
                goto L10
            L3d:
                r2 = 4
                goto L6a
            L3f:
                java.lang.String r0 = "autoTransition"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L48
                goto L10
            L48:
                r2 = 3
                goto L6a
            L4a:
                java.lang.String r0 = "motionInterpolator"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L53
                goto L10
            L53:
                r2 = 2
                goto L6a
            L55:
                java.lang.String r0 = "duration"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L5e
                goto L10
            L5e:
                r2 = 1
                goto L6a
            L60:
                java.lang.String r0 = "transitionFlags"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L69
                goto L10
            L69:
                r2 = 0
            L6a:
                switch(r2) {
                    case 0: goto L83;
                    case 1: goto L80;
                    case 2: goto L7d;
                    case 3: goto L7a;
                    case 4: goto L77;
                    case 5: goto L74;
                    case 6: goto L71;
                    case 7: goto L6e;
                    default: goto L6d;
                }
            L6d:
                return r1
            L6e:
                r2 = 706(0x2c2, float:9.9E-43)
                return r2
            L71:
                r2 = 509(0x1fd, float:7.13E-43)
                return r2
            L74:
                r2 = 701(0x2bd, float:9.82E-43)
                return r2
            L77:
                r2 = 702(0x2be, float:9.84E-43)
                return r2
            L7a:
                r2 = 704(0x2c0, float:9.87E-43)
                return r2
            L7d:
                r2 = 705(0x2c1, float:9.88E-43)
                return r2
            L80:
                r2 = 700(0x2bc, float:9.81E-43)
                return r2
            L83:
                r2 = 707(0x2c3, float:9.91E-43)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedValues.TransitionType.getId(java.lang.String):int");
        }
    }

    public interface OnSwipe {
        public static final String AUTOCOMPLETE_MODE = "autocompletemode";
        public static final String[] AUTOCOMPLETE_MODE_ENUM;
        public static final String DRAG_DIRECTION = "dragdirection";
        public static final String DRAG_SCALE = "dragscale";
        public static final String DRAG_THRESHOLD = "dragthreshold";
        public static final String LIMIT_BOUNDS_TO = "limitboundsto";
        public static final String MAX_ACCELERATION = "maxacceleration";
        public static final String MAX_VELOCITY = "maxvelocity";
        public static final String MOVE_WHEN_SCROLLAT_TOP = "movewhenscrollattop";
        public static final String NESTED_SCROLL_FLAGS = "nestedscrollflags";
        public static final String[] NESTED_SCROLL_FLAGS_ENUM;
        public static final String ON_TOUCH_UP = "ontouchup";
        public static final String[] ON_TOUCH_UP_ENUM;
        public static final String ROTATION_CENTER_ID = "rotationcenterid";
        public static final String SPRINGS_TOP_THRESHOLD = "springstopthreshold";
        public static final String SPRING_BOUNDARY = "springboundary";
        public static final String[] SPRING_BOUNDARY_ENUM;
        public static final String SPRING_DAMPING = "springdamping";
        public static final String SPRING_MASS = "springmass";
        public static final String SPRING_STIFFNESS = "springstiffness";
        public static final String TOUCH_ANCHOR_ID = "touchanchorid";
        public static final String TOUCH_ANCHOR_SIDE = "touchanchorside";
        public static final String TOUCH_REGION_ID = "touchregionid";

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
                java.lang.String[] r0 = new java.lang.String[r0]
                java.lang.String r1 = "autoComplete"
                r2 = 0
                r0[r2] = r1
                java.lang.String r1 = "autoCompleteToStart"
                r3 = 1
                r0[r3] = r1
                java.lang.String r1 = "autoCompleteToEnd"
                r4 = 2
                r0[r4] = r1
                java.lang.String r1 = "stop"
                r5 = 3
                r0[r5] = r1
                java.lang.String r1 = "decelerate"
                r6 = 4
                r0[r6] = r1
                r1 = 5
                java.lang.String r7 = "decelerateAndComplete"
                r0[r1] = r7
                r1 = 6
                java.lang.String r7 = "neverCompleteToStart"
                r0[r1] = r7
                r1 = 7
                java.lang.String r7 = "neverCompleteToEnd"
                r0[r1] = r7
                androidx.constraintlayout.core.motion.utils.TypedValues.OnSwipe.ON_TOUCH_UP_ENUM = r0
                java.lang.String[] r0 = new java.lang.String[r6]
                java.lang.String r1 = "overshoot"
                r0[r2] = r1
                java.lang.String r1 = "bounceStart"
                r0[r3] = r1
                java.lang.String r1 = "bounceEnd"
                r0[r4] = r1
                java.lang.String r1 = "bounceBoth"
                r0[r5] = r1
                androidx.constraintlayout.core.motion.utils.TypedValues.OnSwipe.SPRING_BOUNDARY_ENUM = r0
                java.lang.String[] r0 = new java.lang.String[r4]
                java.lang.String r1 = "continuousVelocity"
                r0[r2] = r1
                java.lang.String r1 = "spring"
                r0[r3] = r1
                androidx.constraintlayout.core.motion.utils.TypedValues.OnSwipe.AUTOCOMPLETE_MODE_ENUM = r0
                java.lang.String[] r0 = new java.lang.String[r6]
                java.lang.String r1 = "none"
                r0[r2] = r1
                java.lang.String r1 = "disablePostScroll"
                r0[r3] = r1
                java.lang.String r1 = "disableScroll"
                r0[r4] = r1
                java.lang.String r1 = "supportScrollUp"
                r0[r5] = r1
                androidx.constraintlayout.core.motion.utils.TypedValues.OnSwipe.NESTED_SCROLL_FLAGS_ENUM = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.TypedValues.OnSwipe.<clinit>():void");
        }
    }
}
