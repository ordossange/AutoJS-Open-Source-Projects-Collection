package vUK9P3.cpB543.pWL1t3.zQOAa7;

import android.util.DisplayMetrics;

/* JADX INFO: loaded from: classes.dex */
public class ghTPH4 {
    public static final String HOME_CURRENT_TAB_POSITION;
    private static final String KEY_EMUI_API_LEVEL;
    private static final String KEY_EMUI_CONFIG_HW_SYS_VERSION;
    private static final String KEY_EMUI_VERSION;
    private static final String KEY_MIUI_INTERNAL_STORAGE;
    private static final String KEY_MIUI_VERSION_CODE;
    private static final String KEY_MIUI_VERSION_NAME;
    private static DisplayMetrics mMetrics;
    public static int navigationHeight;
    public static int screenHeight;
    public static int screenWidth;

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
            java.lang.String r0 = "nyH"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.HOME_CURRENT_TAB_POSITION = r0
            java.lang.String r0 = "nyK"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.KEY_EMUI_API_LEVEL = r0
            java.lang.String r0 = "nyJ"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.KEY_EMUI_CONFIG_HW_SYS_VERSION = r0
            java.lang.String r0 = "ny4"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.KEY_EMUI_VERSION = r0
            java.lang.String r0 = "nyw"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.KEY_MIUI_INTERNAL_STORAGE = r0
            java.lang.String r0 = "ny1"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.KEY_MIUI_VERSION_CODE = r0
            java.lang.String r0 = "nyR"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.KEY_MIUI_VERSION_NAME = r0
            goto L3e
        L3a:
            r0 = 1
            if (r0 == 0) goto L3a
            goto L3e
        L3e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ghTPH4() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void bZWZm8(android.app.Activity r2, boolean r3, boolean r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.Window r0 = r2.getWindow()
            android.view.View r0 = r0.getDecorView()
            r1 = 1280(0x500, float:1.794E-42)
            r0.setSystemUiVisibility(r1)
            if (r3 == 0) goto L1d
            android.view.Window r3 = r2.getWindow()
            r0 = -1
            r3.setStatusBarColor(r0)
            goto L25
        L1d:
            android.view.Window r3 = r2.getWindow()
            r0 = 0
            r3.setStatusBarColor(r0)
        L25:
            if (r4 != 0) goto L34
            android.view.Window r3 = r2.getWindow()
            android.view.View r3 = r3.getDecorView()
            r4 = 9216(0x2400, float:1.2914E-41)
            r3.setSystemUiVisibility(r4)
        L34:
            r3 = 1
            mBLAL5(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.bZWZm8(android.app.Activity, boolean, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void biAQ23(boolean r3, android.app.Activity r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.Window r4 = r4.getWindow()
            android.view.WindowManager$LayoutParams r4 = r4.getAttributes()
            java.lang.String r0 = "android.view.WindowManager$LayoutParams"
            java.lang.Class r0 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r0)     // Catch: java.lang.Exception -> L41
            java.lang.String r1 = "MEIZU_FLAG_DARK_STATUS_BAR_ICON"
            java.lang.reflect.Field r1 = r0.getDeclaredField(r1)     // Catch: java.lang.Exception -> L41
            int r1 = r1.getInt(r4)     // Catch: java.lang.Exception -> L41
            java.lang.String r2 = "meizuFlags"
            java.lang.reflect.Field r0 = r0.getDeclaredField(r2)     // Catch: java.lang.Exception -> L41
            r2 = 1
            r0.setAccessible(r2)     // Catch: java.lang.Exception -> L41
            int r2 = r0.getInt(r4)     // Catch: java.lang.Exception -> L41
            if (r3 == 0) goto L37
            r3 = r2 | r1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Exception -> L41
            r0.set(r4, r3)     // Catch: java.lang.Exception -> L41
            goto L45
        L37:
            int r3 = ~r1     // Catch: java.lang.Exception -> L41
            r3 = r3 & r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Exception -> L41
            r0.set(r4, r3)     // Catch: java.lang.Exception -> L41
            goto L45
        L41:
            r3 = move-exception
            r3.printStackTrace()
        L45:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.biAQ23(boolean, android.app.Activity):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void cV7V40(android.app.Activity r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.Window r0 = r2.getWindow()
            r1 = 67108864(0x4000000, float:1.5046328E-36)
            r0.clearFlags(r1)
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0.addFlags(r1)
            android.content.res.Resources r2 = r2.getResources()
            int r2 = r2.getColor(r3)
            r0.setStatusBarColor(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.cV7V40(android.app.Activity, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String getSystemProperty(java.lang.String r5, java.lang.String r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "android.os.SystemProperties"
            java.lang.Class r0 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r0)     // Catch: java.lang.Exception -> L29
            java.lang.String r1 = "get"
            r2 = 2
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch: java.lang.Exception -> L29
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            r4 = 0
            r2[r4] = r3     // Catch: java.lang.Exception -> L29
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            r4 = 1
            r2[r4] = r3     // Catch: java.lang.Exception -> L29
            java.lang.reflect.Method r1 = ucu082.y1W6L6.hAAsG3.getMethod(r0, r1, r2)     // Catch: java.lang.Exception -> L29
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6}     // Catch: java.lang.Exception -> L29
            java.lang.Object r5 = r1.invoke(r0, r5)     // Catch: java.lang.Exception -> L29
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Exception -> L29
            return r5
        L29:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.getSystemProperty(java.lang.String, java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean gxnhy0() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "nyh"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = "nyp"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r2 = "nyy"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r3 = 0
            r4 = 1
            vUK9P3.cpB543.pWL1t3.zQOAa7.qeGPO2 r5 = vUK9P3.cpB543.pWL1t3.zQOAa7.qeGPO2.newInstance()     // Catch: java.io.IOException -> L32
            r6 = 0
            java.lang.String r7 = r5.getProperty(r2, r6)     // Catch: java.io.IOException -> L32
            if (r7 != 0) goto L30
            java.lang.String r7 = r5.getProperty(r1, r6)     // Catch: java.io.IOException -> L32
            if (r7 != 0) goto L30
            java.lang.String r0 = r5.getProperty(r0, r6)     // Catch: java.io.IOException -> L32
            if (r0 == 0) goto L31
        L30:
            r3 = r4
        L31:
            return r3
        L32:
            java.lang.String r5 = "nyl"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            java.lang.String r2 = getSystemProperty(r2, r5)
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L58
            java.lang.String r1 = getSystemProperty(r1, r5)
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L58
            java.lang.String r0 = getSystemProperty(r0, r5)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L57
            goto L58
        L57:
            return r3
        L58:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.gxnhy0():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void hHnZz9(android.app.Activity r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.WindowManager r1 = r1.getWindowManager()
            android.view.Display r1 = r1.getDefaultDisplay()
            android.util.DisplayMetrics r0 = new android.util.DisplayMetrics
            r0.<init>()
            vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.mMetrics = r0
            android.util.DisplayMetrics r0 = vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.mMetrics
            r1.getRealMetrics(r0)
            android.util.DisplayMetrics r1 = vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.mMetrics
            int r1 = r1.widthPixels
            vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.screenWidth = r1
            android.util.DisplayMetrics r1 = vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.mMetrics
            int r1 = r1.heightPixels
            vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.screenHeight = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.hHnZz9(android.app.Activity):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int kUbQv2(android.content.Context r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "com.android.internal.R$dimen"
            java.lang.Class r0 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r0)     // Catch: java.lang.Exception -> L2a
            java.lang.Object r1 = r0.newInstance()     // Catch: java.lang.Exception -> L2a
            java.lang.String r2 = "status_bar_height"
            java.lang.reflect.Field r0 = r0.getField(r2)     // Catch: java.lang.Exception -> L2a
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Exception -> L2a
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L2a
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Exception -> L2a
            android.content.res.Resources r3 = r3.getResources()     // Catch: java.lang.Exception -> L2a
            int r3 = r3.getDimensionPixelSize(r0)     // Catch: java.lang.Exception -> L2a
            return r3
        L2a:
            r3 = move-exception
            r3.printStackTrace()
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.kUbQv2(android.content.Context):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void mBLAL5(boolean r1, android.app.Activity r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = yvFoJ9()
            if (r0 == 0) goto Lf
            biAQ23(r1, r2)
            goto L36
        Lf:
            boolean r0 = yXzQU5()
            if (r0 == 0) goto L19
            mZPTm3(r1, r2)
            goto L36
        L19:
            if (r1 == 0) goto L29
            android.view.Window r1 = r2.getWindow()
            android.view.View r1 = r1.getDecorView()
            r2 = 9216(0x2400, float:1.2914E-41)
            r1.setSystemUiVisibility(r2)
            goto L36
        L29:
            android.view.Window r1 = r2.getWindow()
            android.view.View r1 = r1.getDecorView()
            r2 = 1280(0x500, float:1.794E-42)
            r1.setSystemUiVisibility(r2)
        L36:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.mBLAL5(boolean, android.app.Activity):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void mZPTm3(boolean r7, android.app.Activity r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.Window r0 = r8.getWindow()
            java.lang.Class r0 = r0.getClass()
            java.lang.String r1 = "android.view.MiuiWindowManager$LayoutParams"
            java.lang.Class r1 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r1)     // Catch: java.lang.Exception -> L97
            java.lang.String r2 = "EXTRA_FLAG_STATUS_BAR_DARK_MODE"
            java.lang.reflect.Field r2 = r1.getField(r2)     // Catch: java.lang.Exception -> L97
            int r1 = r2.getInt(r1)     // Catch: java.lang.Exception -> L97
            java.lang.String r2 = "setExtraFlags"
            r3 = 2
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch: java.lang.Exception -> L97
            java.lang.Class r4 = java.lang.Integer.TYPE     // Catch: java.lang.Exception -> L97
            r5 = 0
            r3[r5] = r4     // Catch: java.lang.Exception -> L97
            java.lang.Class r4 = java.lang.Integer.TYPE     // Catch: java.lang.Exception -> L97
            r6 = 1
            r3[r6] = r4     // Catch: java.lang.Exception -> L97
            java.lang.reflect.Method r0 = ucu082.y1W6L6.hAAsG3.getMethod(r0, r2, r3)     // Catch: java.lang.Exception -> L97
            android.view.Window r2 = r8.getWindow()     // Catch: java.lang.Exception -> L97
            if (r7 == 0) goto L37
            r5 = r1
        L37:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Exception -> L97
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Exception -> L97
            java.lang.Object[] r1 = new java.lang.Object[]{r3, r1}     // Catch: java.lang.Exception -> L97
            r0.invoke(r2, r1)     // Catch: java.lang.Exception -> L97
            if (r7 == 0) goto L60
            android.view.Window r0 = r8.getWindow()     // Catch: java.lang.Exception -> L97
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0.addFlags(r1)     // Catch: java.lang.Exception -> L97
            r1 = 67108864(0x4000000, float:1.5046328E-36)
            r0.clearFlags(r1)     // Catch: java.lang.Exception -> L97
            android.view.View r0 = r0.getDecorView()     // Catch: java.lang.Exception -> L97
            r1 = 8192(0x2000, float:1.148E-41)
            r0.setSystemUiVisibility(r1)     // Catch: java.lang.Exception -> L97
            goto L79
        L60:
            android.view.Window r0 = r8.getWindow()     // Catch: java.lang.Exception -> L97
            android.view.View r0 = r0.getDecorView()     // Catch: java.lang.Exception -> L97
            int r0 = r0.getSystemUiVisibility()     // Catch: java.lang.Exception -> L97
            r0 = r0 & (-8193(0xffffffffffffdfff, float:NaN))
            android.view.Window r1 = r8.getWindow()     // Catch: java.lang.Exception -> L97
            android.view.View r1 = r1.getDecorView()     // Catch: java.lang.Exception -> L97
            r1.setSystemUiVisibility(r0)     // Catch: java.lang.Exception -> L97
        L79:
            if (r7 == 0) goto L89
            android.view.Window r7 = r8.getWindow()     // Catch: java.lang.Exception -> L97
            android.view.View r7 = r7.getDecorView()     // Catch: java.lang.Exception -> L97
            r8 = 9216(0x2400, float:1.2914E-41)
            r7.setSystemUiVisibility(r8)     // Catch: java.lang.Exception -> L97
            goto L9b
        L89:
            android.view.Window r7 = r8.getWindow()     // Catch: java.lang.Exception -> L97
            android.view.View r7 = r7.getDecorView()     // Catch: java.lang.Exception -> L97
            r8 = 1280(0x500, float:1.794E-42)
            r7.setSystemUiVisibility(r8)     // Catch: java.lang.Exception -> L97
            goto L9b
        L97:
            r7 = move-exception
            r7.printStackTrace()
        L9b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.mZPTm3(boolean, android.app.Activity):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void nCvfi6(android.app.Activity r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.Window r2 = r2.getWindow()
            r0 = 201326592(0xc000000, float:9.8607613E-32)
            r2.clearFlags(r0)
            android.view.View r0 = r2.getDecorView()
            r1 = 1792(0x700, float:2.511E-42)
            r0.setSystemUiVisibility(r1)
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2.addFlags(r0)
            r0 = 0
            r2.setStatusBarColor(r0)
            r2.setNavigationBarColor(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.nCvfi6(android.app.Activity):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean vIvOf1(android.content.Context r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.res.Resources r6 = r6.getResources()
            java.lang.String r0 = "nyW"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = "nyU"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r2 = "nyf"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            int r0 = r6.getIdentifier(r2, r0, r1)
            r1 = 0
            if (r0 <= 0) goto L27
            boolean r6 = r6.getBoolean(r0)
            goto L28
        L27:
            r6 = r1
        L28:
            java.lang.String r0 = "android.os.SystemProperties"
            java.lang.Class r0 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r0)     // Catch: java.lang.Exception -> L5c
            java.lang.String r2 = "get"
            r3 = 1
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch: java.lang.Exception -> L5c
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            r4[r1] = r5     // Catch: java.lang.Exception -> L5c
            java.lang.reflect.Method r2 = ucu082.y1W6L6.hAAsG3.getMethod(r0, r2, r4)     // Catch: java.lang.Exception -> L5c
            java.lang.String r4 = "qemu.hw.mainkeys"
            java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch: java.lang.Exception -> L5c
            java.lang.Object r0 = r2.invoke(r0, r4)     // Catch: java.lang.Exception -> L5c
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L5c
            java.lang.String r2 = "1"
            boolean r2 = r2.equals(r0)     // Catch: java.lang.Exception -> L5c
            if (r2 == 0) goto L50
            goto L5b
        L50:
            java.lang.String r1 = "0"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> L5c
            if (r0 == 0) goto L5a
            r1 = r3
            goto L5b
        L5a:
            r1 = r6
        L5b:
            r6 = r1
        L5c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.vIvOf1(android.content.Context):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean yXzQU5() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "nyq"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = "nyV"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r2 = "nyv"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r3 = 0
            r4 = 1
            vUK9P3.cpB543.pWL1t3.zQOAa7.qeGPO2 r5 = vUK9P3.cpB543.pWL1t3.zQOAa7.qeGPO2.newInstance()     // Catch: java.io.IOException -> L32
            r6 = 0
            java.lang.String r7 = r5.getProperty(r2, r6)     // Catch: java.io.IOException -> L32
            if (r7 != 0) goto L30
            java.lang.String r7 = r5.getProperty(r1, r6)     // Catch: java.io.IOException -> L32
            if (r7 != 0) goto L30
            java.lang.String r0 = r5.getProperty(r0, r6)     // Catch: java.io.IOException -> L32
            if (r0 == 0) goto L31
        L30:
            r3 = r4
        L31:
            return r3
        L32:
            java.lang.String r5 = "nyM"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            java.lang.String r2 = getSystemProperty(r2, r5)
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L58
            java.lang.String r1 = getSystemProperty(r1, r5)
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L58
            java.lang.String r0 = getSystemProperty(r0, r5)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L57
            goto L58
        L57:
            return r3
        L58:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.yXzQU5():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean yvFoJ9() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.Class<android.os.Build> r1 = android.os.Build.class
            java.lang.String r2 = "hasSmartBar"
            java.lang.Class[] r3 = new java.lang.Class[r0]     // Catch: java.lang.Exception -> L13
            java.lang.reflect.Method r1 = ucu082.y1W6L6.hAAsG3.getMethod(r1, r2, r3)     // Catch: java.lang.Exception -> L13
            if (r1 == 0) goto L13
            r0 = 1
        L13:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.yvFoJ9():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int zXDo91(android.content.Context r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.res.Resources r3 = r3.getResources()
            java.lang.String r0 = "nyG"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = "nyZ"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r2 = "nyz"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            int r0 = r3.getIdentifier(r2, r0, r1)
            int r3 = r3.getDimensionPixelSize(r0)
            vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.navigationHeight = r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.zXDo91(android.content.Context):int");
    }
}
