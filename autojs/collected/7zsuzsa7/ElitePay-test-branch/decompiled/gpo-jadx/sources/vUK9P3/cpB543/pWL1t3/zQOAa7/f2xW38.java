package vUK9P3.cpB543.pWL1t3.zQOAa7;

import android.view.View;
import ucu082.tv5zP4.jH2Jx5;

/* JADX INFO: loaded from: classes.dex */
public class f2xW38 {
    public static final int DEFAULT_TINT_COLOR = -1728053248;
    private static String sNavBarOverride;
    private final bu5TB6 mConfig;
    private boolean mNavBarAvailable;
    private boolean mNavBarTintEnabled;
    private View mNavBarTintView;
    private boolean mStatusBarAvailable;
    private boolean mStatusBarTintEnabled;
    private View mStatusBarTintView;

    public static class bu5TB6 {
        private static final String NAV_BAR_HEIGHT_LANDSCAPE_RES_NAME = jH2Jx5.s7Rg00("nyk");
        private static final String NAV_BAR_HEIGHT_RES_NAME = jH2Jx5.s7Rg00("nyg");
        private static final String NAV_BAR_WIDTH_RES_NAME = jH2Jx5.s7Rg00("nyd");
        private static final String SHOW_NAV_BAR_RES_NAME = jH2Jx5.s7Rg00("nya");
        private static final String STATUS_BAR_HEIGHT_RES_NAME = jH2Jx5.s7Rg00("nyS");
        private final int mActionBarHeight;
        private final boolean mHasNavigationBar;
        private final boolean mInPortrait;
        private final int mNavigationBarHeight;
        private final int mNavigationBarWidth;
        private final float mSmallestWidthDp;
        private final int mStatusBarHeight;
        private final boolean mTranslucentNavBar;
        private final boolean mTranslucentStatusBar;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private bu5TB6(android.app.Activity r5, boolean r6, boolean r7) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r4.<init>()
                android.content.res.Resources r0 = r5.getResources()
                android.content.res.Configuration r1 = r0.getConfiguration()
                int r1 = r1.orientation
                r2 = 0
                r3 = 1
                if (r1 != r3) goto L18
                r1 = r3
                goto L19
            L18:
                r1 = r2
            L19:
                r4.mInPortrait = r1
                float r1 = r4.aC3Cp7(r5)
                r4.mSmallestWidthDp = r1
                java.lang.String r1 = "nyu"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                int r0 = r4.u57pC6(r0, r1)
                r4.mStatusBarHeight = r0
                int r0 = r4.aHDEY8(r5)
                r4.mActionBarHeight = r0
                int r0 = r4.zXDo91(r5)
                r4.mNavigationBarHeight = r0
                int r5 = r4.pf1F08(r5)
                r4.mNavigationBarWidth = r5
                if (r0 <= 0) goto L42
                r2 = r3
            L42:
                r4.mHasNavigationBar = r2
                r4.mTranslucentStatusBar = r6
                r4.mTranslucentNavBar = r7
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.bu5TB6.<init>(android.app.Activity, boolean, boolean):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ bu5TB6(android.app.Activity r2, boolean r3, boolean r4, vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.AnonymousClass1 r5) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.bu5TB6.<init>(android.app.Activity, boolean, boolean, vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private float aC3Cp7(android.app.Activity r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.util.DisplayMetrics r0 = new android.util.DisplayMetrics
                r0.<init>()
                android.view.WindowManager r3 = r3.getWindowManager()
                android.view.Display r3 = r3.getDefaultDisplay()
                r3.getRealMetrics(r0)
                int r3 = r0.widthPixels
                float r3 = (float) r3
                float r1 = r0.density
                float r3 = r3 / r1
                int r1 = r0.heightPixels
                float r1 = (float) r1
                float r0 = r0.density
                float r1 = r1 / r0
                float r3 = java.lang.Math.min(r3, r1)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.bu5TB6.aC3Cp7(android.app.Activity):float");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private int aHDEY8(android.content.Context r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.util.TypedValue r0 = new android.util.TypedValue
                r0.<init>()
                android.content.res.Resources$Theme r1 = r5.getTheme()
                r2 = 16843499(0x10102eb, float:2.3695652E-38)
                r3 = 1
                r1.resolveAttribute(r2, r0, r3)
                int r0 = r0.data
                android.content.res.Resources r5 = r5.getResources()
                android.util.DisplayMetrics r5 = r5.getDisplayMetrics()
                int r5 = android.util.TypedValue.complexToDimensionPixelSize(r0, r5)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.bu5TB6.aHDEY8(android.content.Context):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private boolean ctLAj6(android.content.Context r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.content.res.Resources r0 = r5.getResources()
                java.lang.String r1 = "ny3"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                java.lang.String r2 = "nyQ"
                java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
                java.lang.String r3 = "nyF"
                java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
                int r1 = r0.getIdentifier(r3, r1, r2)
                r2 = 1
                if (r1 == 0) goto L4b
                boolean r5 = r0.getBoolean(r1)
                java.lang.String r0 = "nyP"
                java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
                java.lang.String r1 = vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.access$100()
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L38
                r2 = 0
                goto L4a
            L38:
                java.lang.String r0 = "nyB"
                java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
                java.lang.String r1 = vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.access$100()
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L49
                goto L4a
            L49:
                r2 = r5
            L4a:
                return r2
            L4b:
                android.view.ViewConfiguration r5 = android.view.ViewConfiguration.get(r5)
                boolean r5 = r5.hasPermanentMenuKey()
                r5 = r5 ^ r2
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.bu5TB6.ctLAj6(android.content.Context):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private int pf1F08(android.content.Context r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.content.res.Resources r0 = r2.getResources()
                boolean r2 = r1.ctLAj6(r2)
                if (r2 == 0) goto L1a
                java.lang.String r2 = "nyC"
                java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
                int r2 = r1.u57pC6(r0, r2)
                return r2
            L1a:
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.bu5TB6.pf1F08(android.content.Context):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private int u57pC6(android.content.res.Resources r3, java.lang.String r4) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = "nyc"
                java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
                java.lang.String r1 = "nyO"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                int r4 = r3.getIdentifier(r4, r0, r1)
                if (r4 <= 0) goto L1c
                int r3 = r3.getDimensionPixelSize(r4)
                goto L1d
            L1c:
                r3 = 0
            L1d:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.bu5TB6.u57pC6(android.content.res.Resources, java.lang.String):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private int zXDo91(android.content.Context r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.content.res.Resources r0 = r2.getResources()
                boolean r2 = r1.ctLAj6(r2)
                if (r2 == 0) goto L25
                boolean r2 = r1.mInPortrait
                if (r2 == 0) goto L1a
                java.lang.String r2 = "nyo"
                java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
                goto L20
            L1a:
                java.lang.String r2 = "nyi"
                java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            L20:
                int r2 = r1.u57pC6(r0, r2)
                return r2
            L25:
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.bu5TB6.zXDo91(android.content.Context):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int aHDEY8() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.mActionBarHeight
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.bu5TB6.aHDEY8():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getPixelInsetBottom() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.mTranslucentNavBar
                if (r0 == 0) goto L12
                boolean r0 = r1.isNavigationAtBottom()
                if (r0 == 0) goto L12
                int r0 = r1.mNavigationBarHeight
                return r0
            L12:
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.bu5TB6.getPixelInsetBottom():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getPixelInsetRight() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.mTranslucentNavBar
                if (r0 == 0) goto L12
                boolean r0 = r1.isNavigationAtBottom()
                if (r0 != 0) goto L12
                int r0 = r1.mNavigationBarWidth
                return r0
            L12:
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.bu5TB6.getPixelInsetRight():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getPixelInsetTop(boolean r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r2.mTranslucentStatusBar
                r1 = 0
                if (r0 == 0) goto Ld
                int r0 = r2.mStatusBarHeight
                goto Le
            Ld:
                r0 = r1
            Le:
                if (r3 == 0) goto L12
                int r1 = r2.mActionBarHeight
            L12:
                int r0 = r0 + r1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.bu5TB6.getPixelInsetTop(boolean):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean hasNavigtionBar() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.mHasNavigationBar
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.bu5TB6.hasNavigtionBar():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean isNavigationAtBottom() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                float r0 = r2.mSmallestWidthDp
                r1 = 1142292480(0x44160000, float:600.0)
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 >= 0) goto L14
                boolean r0 = r2.mInPortrait
                if (r0 == 0) goto L12
                goto L14
            L12:
                r0 = 0
                goto L15
            L14:
                r0 = 1
            L15:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.bu5TB6.isNavigationAtBottom():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int kUbQv2() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.mStatusBarHeight
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.bu5TB6.kUbQv2():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int pf1F08() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.mNavigationBarWidth
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.bu5TB6.pf1F08():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int zXDo91() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.mNavigationBarHeight
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.bu5TB6.zXDo91():int");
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
            r0 = 0
            java.lang.String r1 = "android.os.SystemProperties"
            java.lang.Class r1 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r1)     // Catch: java.lang.Throwable -> L2c
            java.lang.String r2 = "get"
            r3 = 1
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch: java.lang.Throwable -> L2c
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            r6 = 0
            r4[r6] = r5     // Catch: java.lang.Throwable -> L2c
            java.lang.reflect.Method r1 = ucu082.y1W6L6.hAAsG3.f6ISi2(r1, r2, r4)     // Catch: java.lang.Throwable -> L2c
            r1.setAccessible(r3)     // Catch: java.lang.Throwable -> L2c
            java.lang.String r2 = "qemu.hw.mainkeys"
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r1 = r1.invoke(r0, r2)     // Catch: java.lang.Throwable -> L2c
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L2c
            vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.sNavBarOverride = r1     // Catch: java.lang.Throwable -> L2c
            goto L2e
        L2c:
            vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.sNavBarOverride = r0
        L2e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public f2xW38(android.app.Activity r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r6.<init>()
            android.view.Window r0 = r7.getWindow()
            android.view.View r1 = r0.getDecorView()
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r2 = 16843759(0x10103ef, float:2.369638E-38)
            r3 = 16843760(0x10103f0, float:2.3696383E-38)
            int[] r2 = new int[]{r2, r3}
            android.content.res.TypedArray r2 = r7.obtainStyledAttributes(r2)
            r3 = 0
            boolean r4 = r2.getBoolean(r3, r3)     // Catch: java.lang.Throwable -> L6a
            r6.mStatusBarAvailable = r4     // Catch: java.lang.Throwable -> L6a
            r4 = 1
            boolean r5 = r2.getBoolean(r4, r3)     // Catch: java.lang.Throwable -> L6a
            r6.mNavBarAvailable = r5     // Catch: java.lang.Throwable -> L6a
            r2.recycle()
            android.view.WindowManager$LayoutParams r0 = r0.getAttributes()
            r2 = 67108864(0x4000000, float:1.5046328E-36)
            int r5 = r0.flags
            r2 = r2 & r5
            if (r2 == 0) goto L3e
            r6.mStatusBarAvailable = r4
        L3e:
            r2 = 134217728(0x8000000, float:3.85186E-34)
            int r0 = r0.flags
            r0 = r0 & r2
            if (r0 == 0) goto L47
            r6.mNavBarAvailable = r4
        L47:
            vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38$bu5TB6 r0 = new vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38$bu5TB6
            boolean r2 = r6.mStatusBarAvailable
            boolean r4 = r6.mNavBarAvailable
            r5 = 0
            r0.<init>(r7, r2, r4, r5)
            r6.mConfig = r0
            boolean r0 = r0.hasNavigtionBar()
            if (r0 != 0) goto L5b
            r6.mNavBarAvailable = r3
        L5b:
            boolean r0 = r6.mStatusBarAvailable
            if (r0 == 0) goto L62
            r6.nDRyU5(r7, r1)
        L62:
            boolean r0 = r6.mNavBarAvailable
            if (r0 == 0) goto L69
            r6.hk8de4(r7, r1)
        L69:
            return
        L6a:
            r7 = move-exception
            r2.recycle()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.<init>(android.app.Activity):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.lang.String access$100() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.sNavBarOverride
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.access$100():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void hk8de4(android.content.Context r3, android.view.ViewGroup r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = new android.view.View
            r0.<init>(r3)
            r2.mNavBarTintView = r0
            vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38$bu5TB6 r3 = r2.mConfig
            boolean r3 = r3.isNavigationAtBottom()
            r0 = -1
            if (r3 == 0) goto L25
            android.widget.FrameLayout$LayoutParams r3 = new android.widget.FrameLayout$LayoutParams
            vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38$bu5TB6 r1 = r2.mConfig
            int r1 = r1.zXDo91()
            r3.<init>(r0, r1)
            r0 = 80
            r3.gravity = r0
            goto L33
        L25:
            android.widget.FrameLayout$LayoutParams r3 = new android.widget.FrameLayout$LayoutParams
            vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38$bu5TB6 r1 = r2.mConfig
            int r1 = r1.pf1F08()
            r3.<init>(r1, r0)
            r0 = 5
            r3.gravity = r0
        L33:
            android.view.View r0 = r2.mNavBarTintView
            r0.setLayoutParams(r3)
            android.view.View r3 = r2.mNavBarTintView
            r0 = -1728053248(0xffffffff99000000, float:-6.617445E-24)
            r3.setBackgroundColor(r0)
            android.view.View r3 = r2.mNavBarTintView
            r0 = 8
            r3.setVisibility(r0)
            android.view.View r3 = r2.mNavBarTintView
            r4.addView(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.hk8de4(android.content.Context, android.view.ViewGroup):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void nDRyU5(android.content.Context r3, android.view.ViewGroup r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = new android.view.View
            r0.<init>(r3)
            r2.mStatusBarTintView = r0
            android.widget.FrameLayout$LayoutParams r3 = new android.widget.FrameLayout$LayoutParams
            vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38$bu5TB6 r0 = r2.mConfig
            int r0 = r0.kUbQv2()
            r1 = -1
            r3.<init>(r1, r0)
            r0 = 48
            r3.gravity = r0
            boolean r0 = r2.mNavBarAvailable
            if (r0 == 0) goto L30
            vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38$bu5TB6 r0 = r2.mConfig
            boolean r0 = r0.isNavigationAtBottom()
            if (r0 != 0) goto L30
            vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38$bu5TB6 r0 = r2.mConfig
            int r0 = r0.pf1F08()
            r3.rightMargin = r0
        L30:
            android.view.View r0 = r2.mStatusBarTintView
            r0.setLayoutParams(r3)
            android.view.View r3 = r2.mStatusBarTintView
            r0 = -1728053248(0xffffffff99000000, float:-6.617445E-24)
            r3.setBackgroundColor(r0)
            android.view.View r3 = r2.mStatusBarTintView
            r0 = 8
            r3.setVisibility(r0)
            android.view.View r3 = r2.mStatusBarTintView
            r4.addView(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.nDRyU5(android.content.Context, android.view.ViewGroup):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.bu5TB6 getConfig() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38$bu5TB6 r0 = r1.mConfig
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.getConfig():vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38$bu5TB6");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isNavBarTintEnabled() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mNavBarTintEnabled
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.isNavBarTintEnabled():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isStatusBarTintEnabled() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mStatusBarTintEnabled
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.isStatusBarTintEnabled():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setNavigationBarAlpha(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mNavBarAvailable
            if (r0 == 0) goto Le
            android.view.View r0 = r1.mNavBarTintView
            r0.setAlpha(r2)
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.setNavigationBarAlpha(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setNavigationBarTintColor(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mNavBarAvailable
            if (r0 == 0) goto Le
            android.view.View r0 = r1.mNavBarTintView
            r0.setBackgroundColor(r2)
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.setNavigationBarTintColor(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setNavigationBarTintDrawable(android.graphics.drawable.Drawable r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mNavBarAvailable
            if (r0 == 0) goto Le
            android.view.View r0 = r1.mNavBarTintView
            r0.setBackground(r2)
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.setNavigationBarTintDrawable(android.graphics.drawable.Drawable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setNavigationBarTintEnabled(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mNavBarTintEnabled = r2
            boolean r0 = r1.mNavBarAvailable
            if (r0 == 0) goto L16
            android.view.View r0 = r1.mNavBarTintView
            if (r2 == 0) goto L11
            r2 = 0
            goto L13
        L11:
            r2 = 8
        L13:
            r0.setVisibility(r2)
        L16:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.setNavigationBarTintEnabled(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setNavigationBarTintResource(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mNavBarAvailable
            if (r0 == 0) goto Le
            android.view.View r0 = r1.mNavBarTintView
            r0.setBackgroundResource(r2)
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.setNavigationBarTintResource(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setStatusBarAlpha(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mStatusBarAvailable
            if (r0 == 0) goto Le
            android.view.View r0 = r1.mStatusBarTintView
            r0.setAlpha(r2)
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.setStatusBarAlpha(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setStatusBarTintColor(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mStatusBarAvailable
            if (r0 == 0) goto Le
            android.view.View r0 = r1.mStatusBarTintView
            r0.setBackgroundColor(r2)
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.setStatusBarTintColor(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setStatusBarTintDrawable(android.graphics.drawable.Drawable r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mStatusBarAvailable
            if (r0 == 0) goto Le
            android.view.View r0 = r1.mStatusBarTintView
            r0.setBackground(r2)
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.setStatusBarTintDrawable(android.graphics.drawable.Drawable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setStatusBarTintEnabled(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mStatusBarTintEnabled = r2
            boolean r0 = r1.mStatusBarAvailable
            if (r0 == 0) goto L16
            android.view.View r0 = r1.mStatusBarTintView
            if (r2 == 0) goto L11
            r2 = 0
            goto L13
        L11:
            r2 = 8
        L13:
            r0.setVisibility(r2)
        L16:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.setStatusBarTintEnabled(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setStatusBarTintResource(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mStatusBarAvailable
            if (r0 == 0) goto Le
            android.view.View r0 = r1.mStatusBarTintView
            r0.setBackgroundResource(r2)
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.setStatusBarTintResource(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTintAlpha(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.setStatusBarAlpha(r2)
            r1.setNavigationBarAlpha(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.setTintAlpha(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTintColor(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.setStatusBarTintColor(r2)
            r1.setNavigationBarTintColor(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.setTintColor(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTintDrawable(android.graphics.drawable.Drawable r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.setStatusBarTintDrawable(r2)
            r1.setNavigationBarTintDrawable(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.setTintDrawable(android.graphics.drawable.Drawable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTintResource(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.setStatusBarTintResource(r2)
            r1.setNavigationBarTintResource(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.f2xW38.setTintResource(int):void");
    }
}
