package androidx.core.view;

import android.graphics.Point;
import android.view.Display;

/* JADX INFO: loaded from: classes.dex */
public final class DisplayCompat {
    private static final int DISPLAY_SIZE_4K_HEIGHT = 2160;
    private static final int DISPLAY_SIZE_4K_WIDTH = 3840;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private DisplayCompat() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DisplayCompat.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.core.view.DisplayCompat.ModeCompat getMode(android.content.Context r1, android.view.Display r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.view.DisplayCompat$ModeCompat r1 = androidx.core.view.DisplayCompat.Api23Impl.getMode(r1, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DisplayCompat.getMode(android.content.Context, android.view.Display):androidx.core.view.DisplayCompat$ModeCompat");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static android.graphics.Point getDisplaySize(android.content.Context r1, android.view.Display r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Point r1 = getCurrentDisplaySizeFromWorkarounds(r1, r2)
            if (r1 == 0) goto Lc
            return r1
        Lc:
            android.graphics.Point r1 = new android.graphics.Point
            r1.<init>()
            r2.getRealSize(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DisplayCompat.getDisplaySize(android.content.Context, android.view.Display):android.graphics.Point");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.core.view.DisplayCompat.ModeCompat[] getSupportedModes(android.content.Context r1, android.view.Display r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.view.DisplayCompat$ModeCompat[] r1 = androidx.core.view.DisplayCompat.Api23Impl.getSupportedModes(r1, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DisplayCompat.getSupportedModes(android.content.Context, android.view.Display):androidx.core.view.DisplayCompat$ModeCompat[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static android.graphics.Point parseDisplaySize(java.lang.String r2) throws java.lang.NumberFormatException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r2 = r2.trim()
            java.lang.String r0 = "x"
            r1 = -1
            java.lang.String[] r2 = r2.split(r0, r1)
            int r0 = r2.length
            r1 = 2
            if (r0 != r1) goto L2c
            r0 = 0
            r0 = r2[r0]
            int r0 = java.lang.Integer.parseInt(r0)
            r1 = 1
            r2 = r2[r1]
            int r2 = java.lang.Integer.parseInt(r2)
            if (r0 <= 0) goto L2c
            if (r2 <= 0) goto L2c
            android.graphics.Point r1 = new android.graphics.Point
            r1.<init>(r0, r2)
            return r1
        L2c:
            java.lang.NumberFormatException r2 = new java.lang.NumberFormatException
            r2.<init>()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DisplayCompat.parseDisplaySize(java.lang.String):android.graphics.Point");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String getSystemProperty(java.lang.String r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "android.os.SystemProperties"
            java.lang.Class r0 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r0)     // Catch: java.lang.Exception -> L24
            java.lang.String r1 = "get"
            r2 = 1
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch: java.lang.Exception -> L24
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            r4 = 0
            r2[r4] = r3     // Catch: java.lang.Exception -> L24
            java.lang.reflect.Method r1 = ucu082.y1W6L6.hAAsG3.getMethod(r0, r1, r2)     // Catch: java.lang.Exception -> L24
            java.lang.Object[] r5 = new java.lang.Object[]{r5}     // Catch: java.lang.Exception -> L24
            java.lang.Object r5 = r1.invoke(r0, r5)     // Catch: java.lang.Exception -> L24
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Exception -> L24
            return r5
        L24:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DisplayCompat.getSystemProperty(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isTv(android.content.Context r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "uimode"
            java.lang.Object r1 = r1.getSystemService(r0)
            android.app.UiModeManager r1 = (android.app.UiModeManager) r1
            if (r1 == 0) goto L18
            int r1 = r1.getCurrentModeType()
            r0 = 4
            if (r1 != r0) goto L18
            r1 = 1
            goto L19
        L18:
            r1 = 0
        L19:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DisplayCompat.isTv(android.content.Context):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static android.graphics.Point parsePhysicalDisplaySizeFromSystemProperties(java.lang.String r1, android.view.Display r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2.getDisplayId()
            r0 = 0
            if (r2 == 0) goto Ld
            return r0
        Ld:
            java.lang.String r1 = getSystemProperty(r1)
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L1f
            if (r1 != 0) goto L1a
            goto L1f
        L1a:
            android.graphics.Point r1 = parseDisplaySize(r1)     // Catch: java.lang.NumberFormatException -> L1f
            return r1
        L1f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DisplayCompat.parsePhysicalDisplaySizeFromSystemProperties(java.lang.String, android.view.Display):android.graphics.Point");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static android.graphics.Point getCurrentDisplaySizeFromWorkarounds(android.content.Context r2, android.view.Display r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 >= r1) goto L12
            java.lang.String r0 = "sys.display-size"
            android.graphics.Point r0 = parsePhysicalDisplaySizeFromSystemProperties(r0, r3)
            goto L18
        L12:
            java.lang.String r0 = "vendor.display-size"
            android.graphics.Point r0 = parsePhysicalDisplaySizeFromSystemProperties(r0, r3)
        L18:
            if (r0 == 0) goto L1b
            return r0
        L1b:
            boolean r2 = isSonyBravia4kTv(r2)
            r0 = 0
            if (r2 == 0) goto L31
            boolean r2 = isCurrentModeTheLargestMode(r3)
            if (r2 == 0) goto L31
            android.graphics.Point r0 = new android.graphics.Point
            r2 = 3840(0xf00, float:5.381E-42)
            r3 = 2160(0x870, float:3.027E-42)
            r0.<init>(r2, r3)
        L31:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DisplayCompat.getCurrentDisplaySizeFromWorkarounds(android.content.Context, android.view.Display):android.graphics.Point");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isSonyBravia4kTv(android.content.Context r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = isTv(r2)
            if (r0 == 0) goto L2d
            java.lang.String r0 = "Sony"
            java.lang.String r1 = android.os.Build.MANUFACTURER
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L2d
            java.lang.String r0 = android.os.Build.MODEL
            java.lang.String r1 = "BRAVIA"
            boolean r0 = r0.startsWith(r1)
            if (r0 == 0) goto L2d
            android.content.pm.PackageManager r2 = r2.getPackageManager()
            java.lang.String r0 = "com.sony.dtv.hardware.panel.qfhd"
            boolean r2 = r2.hasSystemFeature(r0)
            if (r2 == 0) goto L2d
            r2 = 1
            goto L2e
        L2d:
            r2 = 0
        L2e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DisplayCompat.isSonyBravia4kTv(android.content.Context):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean isCurrentModeTheLargestMode(android.view.Display r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = androidx.core.view.DisplayCompat.Api23Impl.isCurrentModeTheLargestMode(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DisplayCompat.isCurrentModeTheLargestMode(android.view.Display):boolean");
    }

    static class Api23Impl {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Api23Impl() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DisplayCompat.Api23Impl.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static androidx.core.view.DisplayCompat.ModeCompat getMode(android.content.Context r1, android.view.Display r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.view.Display$Mode r0 = r2.getMode()
                android.graphics.Point r1 = androidx.core.view.DisplayCompat.getCurrentDisplaySizeFromWorkarounds(r1, r2)
                if (r1 == 0) goto L1c
                boolean r2 = physicalSizeEquals(r0, r1)
                if (r2 == 0) goto L16
                goto L1c
            L16:
                androidx.core.view.DisplayCompat$ModeCompat r2 = new androidx.core.view.DisplayCompat$ModeCompat
                r2.<init>(r0, r1)
                goto L22
            L1c:
                androidx.core.view.DisplayCompat$ModeCompat r2 = new androidx.core.view.DisplayCompat$ModeCompat
                r1 = 1
                r2.<init>(r0, r1)
            L22:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DisplayCompat.Api23Impl.getMode(android.content.Context, android.view.Display):androidx.core.view.DisplayCompat$ModeCompat");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static androidx.core.view.DisplayCompat.ModeCompat[] getSupportedModes(android.content.Context r6, android.view.Display r7) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.view.Display$Mode[] r0 = r7.getSupportedModes()
                int r1 = r0.length
                androidx.core.view.DisplayCompat$ModeCompat[] r1 = new androidx.core.view.DisplayCompat.ModeCompat[r1]
                android.view.Display$Mode r2 = r7.getMode()
                android.graphics.Point r6 = androidx.core.view.DisplayCompat.getCurrentDisplaySizeFromWorkarounds(r6, r7)
                r7 = 0
                if (r6 == 0) goto L3e
                boolean r3 = physicalSizeEquals(r2, r6)
                if (r3 == 0) goto L1e
                goto L3e
            L1e:
                r3 = r7
            L1f:
                int r4 = r0.length
                if (r3 >= r4) goto L53
                r4 = r0[r3]
                boolean r4 = physicalSizeEquals(r4, r2)
                if (r4 == 0) goto L32
                androidx.core.view.DisplayCompat$ModeCompat r4 = new androidx.core.view.DisplayCompat$ModeCompat
                r5 = r0[r3]
                r4.<init>(r5, r6)
                goto L39
            L32:
                androidx.core.view.DisplayCompat$ModeCompat r4 = new androidx.core.view.DisplayCompat$ModeCompat
                r5 = r0[r3]
                r4.<init>(r5, r7)
            L39:
                r1[r3] = r4
                int r3 = r3 + 1
                goto L1f
            L3e:
                int r6 = r0.length
                if (r7 >= r6) goto L53
                r6 = r0[r7]
                boolean r6 = physicalSizeEquals(r6, r2)
                androidx.core.view.DisplayCompat$ModeCompat r3 = new androidx.core.view.DisplayCompat$ModeCompat
                r4 = r0[r7]
                r3.<init>(r4, r6)
                r1[r7] = r3
                int r7 = r7 + 1
                goto L3e
            L53:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DisplayCompat.Api23Impl.getSupportedModes(android.content.Context, android.view.Display):androidx.core.view.DisplayCompat$ModeCompat[]");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static boolean isCurrentModeTheLargestMode(android.view.Display r7) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.view.Display$Mode r0 = r7.getMode()
                android.view.Display$Mode[] r7 = r7.getSupportedModes()
                int r1 = r7.length
                r2 = 0
                r3 = r2
            L10:
                if (r3 >= r1) goto L2d
                r4 = r7[r3]
                int r5 = r0.getPhysicalHeight()
                int r6 = r4.getPhysicalHeight()
                if (r5 < r6) goto L2c
                int r5 = r0.getPhysicalWidth()
                int r4 = r4.getPhysicalWidth()
                if (r5 >= r4) goto L29
                goto L2c
            L29:
                int r3 = r3 + 1
                goto L10
            L2c:
                return r2
            L2d:
                r7 = 1
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DisplayCompat.Api23Impl.isCurrentModeTheLargestMode(android.view.Display):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static boolean physicalSizeEquals(android.view.Display.Mode r2, android.graphics.Point r3) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.getPhysicalWidth()
                int r1 = r3.x
                if (r0 != r1) goto L15
                int r0 = r2.getPhysicalHeight()
                int r1 = r3.y
                if (r0 == r1) goto L25
            L15:
                int r0 = r2.getPhysicalWidth()
                int r1 = r3.y
                if (r0 != r1) goto L27
                int r2 = r2.getPhysicalHeight()
                int r3 = r3.x
                if (r2 != r3) goto L27
            L25:
                r2 = 1
                goto L28
            L27:
                r2 = 0
            L28:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DisplayCompat.Api23Impl.physicalSizeEquals(android.view.Display$Mode, android.graphics.Point):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static boolean physicalSizeEquals(android.view.Display.Mode r2, android.view.Display.Mode r3) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.getPhysicalWidth()
                int r1 = r3.getPhysicalWidth()
                if (r0 != r1) goto L1b
                int r2 = r2.getPhysicalHeight()
                int r3 = r3.getPhysicalHeight()
                if (r2 != r3) goto L1b
                r2 = 1
                goto L1c
            L1b:
                r2 = 0
            L1c:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DisplayCompat.Api23Impl.physicalSizeEquals(android.view.Display$Mode, android.view.Display$Mode):boolean");
        }
    }

    public static final class ModeCompat {
        private final boolean mIsNative;
        private final Display.Mode mMode;
        private final Point mPhysicalSize;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        ModeCompat(android.graphics.Point r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                java.lang.String r0 = "physicalSize == null"
                androidx.core.util.Preconditions.checkNotNull(r2, r0)
                r1.mPhysicalSize = r2
                r2 = 0
                r1.mMode = r2
                r2 = 1
                r1.mIsNative = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DisplayCompat.ModeCompat.<init>(android.graphics.Point):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        ModeCompat(android.view.Display.Mode r4, boolean r5) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r3.<init>()
                java.lang.String r0 = "mode == null, can't wrap a null reference"
                androidx.core.util.Preconditions.checkNotNull(r4, r0)
                android.graphics.Point r0 = new android.graphics.Point
                int r1 = androidx.core.view.DisplayCompat.ModeCompat.Api23Impl.getPhysicalWidth(r4)
                int r2 = androidx.core.view.DisplayCompat.ModeCompat.Api23Impl.getPhysicalHeight(r4)
                r0.<init>(r1, r2)
                r3.mPhysicalSize = r0
                r3.mMode = r4
                r3.mIsNative = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DisplayCompat.ModeCompat.<init>(android.view.Display$Mode, boolean):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        ModeCompat(android.view.Display.Mode r2, android.graphics.Point r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                java.lang.String r0 = "mode == null, can't wrap a null reference"
                androidx.core.util.Preconditions.checkNotNull(r2, r0)
                java.lang.String r0 = "physicalSize == null"
                androidx.core.util.Preconditions.checkNotNull(r3, r0)
                r1.mPhysicalSize = r3
                r1.mMode = r2
                r2 = 1
                r1.mIsNative = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DisplayCompat.ModeCompat.<init>(android.view.Display$Mode, android.graphics.Point):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getPhysicalWidth() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.graphics.Point r0 = r1.mPhysicalSize
                int r0 = r0.x
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DisplayCompat.ModeCompat.getPhysicalWidth():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getPhysicalHeight() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.graphics.Point r0 = r1.mPhysicalSize
                int r0 = r0.y
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DisplayCompat.ModeCompat.getPhysicalHeight():int");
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
        public boolean isNative() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.mIsNative
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DisplayCompat.ModeCompat.isNative():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public android.view.Display.Mode toMode() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.view.Display$Mode r0 = r1.mMode
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DisplayCompat.ModeCompat.toMode():android.view.Display$Mode");
        }

        static class Api23Impl {
            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            private Api23Impl() {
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
                throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DisplayCompat.ModeCompat.Api23Impl.<init>():void");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            static int getPhysicalWidth(android.view.Display.Mode r1) {
                /*
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    int r1 = r1.getPhysicalWidth()
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DisplayCompat.ModeCompat.Api23Impl.getPhysicalWidth(android.view.Display$Mode):int");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            static int getPhysicalHeight(android.view.Display.Mode r1) {
                /*
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    int r1 = r1.getPhysicalHeight()
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DisplayCompat.ModeCompat.Api23Impl.getPhysicalHeight(android.view.Display$Mode):int");
            }
        }
    }
}
