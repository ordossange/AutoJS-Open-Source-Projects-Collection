package ucu082.vkyT34;

/* JADX INFO: loaded from: classes3.dex */
public class g3kKM5 {
    private static final int ANTI_OVERLAY_THRESHOLD_DEFAULT_VALUE = 3;
    private static final int FLAG_WINDOW_IS_PARTIALLY_OBSCURED = 2;
    private static int antiOverlayThreshold;
    private static boolean hidingNonSystemOverlays;
    private static boolean initialized;
    private static boolean isAntiOverlayEventSent;
    private static boolean isAntiOverlayPartialEventSent;
    private static int overlayDetectedCounter;
    private static boolean registered;
    private static String[] whitelistedActivities;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: -$$iiRPU3$cXUIn1, reason: not valid java name */
    static /* bridge */ /* synthetic */ java.lang.String[] m1725$$iiRPU3$cXUIn1() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String[] r0 = ucu082.vkyT34.g3kKM5.whitelistedActivities
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.vkyT34.g3kKM5.m1725$$iiRPU3$cXUIn1():java.lang.String[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: -$$iiRPU3$eZ3Wu9, reason: not valid java name */
    static /* bridge */ /* synthetic */ int m1726$$iiRPU3$eZ3Wu9() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = ucu082.vkyT34.g3kKM5.overlayDetectedCounter
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.vkyT34.g3kKM5.m1726$$iiRPU3$eZ3Wu9():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: -$$iiRPU3$fEM5c5, reason: not valid java name */
    static /* bridge */ /* synthetic */ boolean m1727$$iiRPU3$fEM5c5() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = ucu082.vkyT34.g3kKM5.isAntiOverlayEventSent
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.vkyT34.g3kKM5.m1727$$iiRPU3$fEM5c5():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: -$$iiRPU3$gERq48, reason: not valid java name */
    static /* bridge */ /* synthetic */ void m1728$$iiRPU3$gERq48(boolean r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            ucu082.vkyT34.g3kKM5.isAntiOverlayPartialEventSent = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.vkyT34.g3kKM5.m1728$$iiRPU3$gERq48(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: -$$iiRPU3$theaL2, reason: not valid java name */
    static /* bridge */ /* synthetic */ void m1729$$iiRPU3$theaL2(android.app.Activity r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            fsACo9(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.vkyT34.g3kKM5.m1729$$iiRPU3$theaL2(android.app.Activity):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: -$$iiRPU3$uw0tW7, reason: not valid java name */
    static /* bridge */ /* synthetic */ boolean m1730$$iiRPU3$uw0tW7() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = ucu082.vkyT34.g3kKM5.isAntiOverlayPartialEventSent
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.vkyT34.g3kKM5.m1730$$iiRPU3$uw0tW7():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: -$$iiRPU3$xVmdk5, reason: not valid java name */
    static /* bridge */ /* synthetic */ void m1731$$iiRPU3$xVmdk5(boolean r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            ucu082.vkyT34.g3kKM5.isAntiOverlayEventSent = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.vkyT34.g3kKM5.m1731$$iiRPU3$xVmdk5(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: -$$iiRPU3$xdTtF7, reason: not valid java name */
    static /* bridge */ /* synthetic */ boolean m1732$$iiRPU3$xdTtF7() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = ucu082.vkyT34.g3kKM5.hidingNonSystemOverlays
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.vkyT34.g3kKM5.m1732$$iiRPU3$xdTtF7():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: -$$iiRPU3$ygF2S9, reason: not valid java name */
    static /* bridge */ /* synthetic */ int m1733$$iiRPU3$ygF2S9() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = ucu082.vkyT34.g3kKM5.antiOverlayThreshold
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.vkyT34.g3kKM5.m1733$$iiRPU3$ygF2S9():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: -$$iiRPU3$yhniU4, reason: not valid java name */
    static /* bridge */ /* synthetic */ void m1734$$iiRPU3$yhniU4(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            ucu082.vkyT34.g3kKM5.overlayDetectedCounter = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.vkyT34.g3kKM5.m1734$$iiRPU3$yhniU4(int):void");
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
            r0 = 0
            ucu082.vkyT34.g3kKM5.isAntiOverlayEventSent = r0
            ucu082.vkyT34.g3kKM5.isAntiOverlayPartialEventSent = r0
            ucu082.vkyT34.g3kKM5.hidingNonSystemOverlays = r0
            r1 = 0
            ucu082.vkyT34.g3kKM5.whitelistedActivities = r1
            ucu082.vkyT34.g3kKM5.overlayDetectedCounter = r0
            ucu082.vkyT34.g3kKM5.initialized = r0
            ucu082.vkyT34.g3kKM5.registered = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.vkyT34.g3kKM5.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public g3kKM5() {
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
        throw new UnsupportedOperationException("Method not decompiled: ucu082.vkyT34.g3kKM5.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void fsACo9(android.app.Activity r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.vkyT34.g3kKM5.fsACo9(android.app.Activity):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void init() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = ucu082.vkyT34.g3kKM5.initialized
            if (r0 == 0) goto La
            return
        La:
            java.lang.String r0 = "Dnxt"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String[] r0 = ucu082.bbvhp7.zQOAa7.o30I09.getStringArray(r0)
            ucu082.vkyT34.g3kKM5.whitelistedActivities = r0
            java.lang.String r0 = "Dnxx"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r1 = 3
            int r0 = ucu082.bbvhp7.zQOAa7.o30I09.getInt(r0, r1)
            ucu082.vkyT34.g3kKM5.antiOverlayThreshold = r0
            r0 = 1
            ucu082.vkyT34.g3kKM5.initialized = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.vkyT34.g3kKM5.init():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void wtCTY7() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = ucu082.vkyT34.g3kKM5.registered
            if (r0 == 0) goto La
            return
        La:
            ucu082.yVE3a9.jcUT21 r0 = ucu082.yVE3a9.jcUT21.getInstance()
            ucu082.vkyT34.g3kKM5$1 r1 = new ucu082.vkyT34.g3kKM5$1
            r1.<init>()
            r0.registerForMotionEvents(r1)
            r0 = 1
            ucu082.vkyT34.g3kKM5.registered = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.vkyT34.g3kKM5.wtCTY7():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int y5udw9(android.view.MotionEvent r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.getFlags()
            r1 = 1
            r0 = r0 & r1
            r2 = 2
            if (r0 == 0) goto L23
            int r0 = r4.getAction()
            if (r0 != r1) goto L15
            return r1
        L15:
            int r0 = r4.getAction()
            if (r0 != 0) goto L1c
            return r1
        L1c:
            int r0 = r4.getAction()
            if (r0 != r2) goto L23
            return r1
        L23:
            int r0 = android.os.Build.VERSION.SDK_INT
            r3 = 29
            if (r0 < r3) goto L45
            int r0 = r4.getFlags()
            r0 = r0 & r2
            if (r0 == 0) goto L45
            int r0 = r4.getAction()
            if (r0 != r1) goto L37
            return r2
        L37:
            int r0 = r4.getAction()
            if (r0 != 0) goto L3e
            return r2
        L3e:
            int r4 = r4.getAction()
            if (r4 != r2) goto L45
            return r2
        L45:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.vkyT34.g3kKM5.y5udw9(android.view.MotionEvent):int");
    }
}
