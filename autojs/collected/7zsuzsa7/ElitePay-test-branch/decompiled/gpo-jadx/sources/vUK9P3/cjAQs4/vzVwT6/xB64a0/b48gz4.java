package vUK9P3.cjAQs4.vzVwT6.xB64a0;

import android.content.Context;
import android.graphics.Point;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
final class b48gz4 {
    private static final Pattern COMMA_PATTERN;
    private static final int DESIRED_SHARPNESS = 30;
    private static final String TAG;
    private static final int TEN_DESIRED_ZOOM = 5;
    private Point cameraResolution;
    private final Context context;
    private Point screenResolution;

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
            java.lang.String r0 = "DDTn"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4.TAG = r0
            goto Le
        La:
            r0 = 1
            if (r0 == 0) goto La
            goto Le
        Le:
            java.lang.String r0 = "DDTD"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4.COMMA_PATTERN = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    b48gz4(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.context = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static android.graphics.Point eYxzo5(android.hardware.Camera.Parameters r3, android.graphics.Point r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DDT8"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r0 = r3.get(r0)
            if (r0 != 0) goto L1b
            java.lang.String r0 = "DDTe"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r0 = r3.get(r0)
        L1b:
            if (r0 == 0) goto L3a
            java.lang.String r3 = vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4.TAG
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "DDTm"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.<init>(r2)
            java.lang.StringBuilder r1 = r1.append(r0)
            java.lang.String r1 = r1.toString()
            android.util.Log.d(r3, r1)
            android.graphics.Point r3 = mVYsW7(r0, r4)
            goto L3b
        L3a:
            r3 = 0
        L3b:
            if (r3 != 0) goto L4e
            android.graphics.Point r3 = new android.graphics.Point
            int r0 = r4.x
            int r0 = r0 >> 3
            int r0 = r0 << 3
            int r4 = r4.y
            int r4 = r4 >> 3
            int r4 = r4 << 3
            r3.<init>(r0, r4)
        L4e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4.eYxzo5(android.hardware.Camera$Parameters, android.graphics.Point):android.graphics.Point");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int fMETg6() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 30
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4.fMETg6():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static android.graphics.Point mVYsW7(java.lang.CharSequence r10, android.graphics.Point r11) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.regex.Pattern r0 = vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4.COMMA_PATTERN
            java.lang.String[] r10 = r0.split(r10)
            int r0 = r10.length
            r1 = 0
            r2 = 2147483647(0x7fffffff, float:NaN)
            r3 = r1
            r4 = r3
            r5 = r4
        L13:
            if (r3 >= r0) goto L7f
            r6 = r10[r3]
            java.lang.String r6 = r6.trim()
            r7 = 120(0x78, float:1.68E-43)
            int r7 = r6.indexOf(r7)
            java.lang.String r8 = "DDT7"
            java.lang.String r8 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r8)
            if (r7 >= 0) goto L3c
            java.lang.String r7 = vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4.TAG
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r8)
            java.lang.StringBuilder r6 = r9.append(r6)
            java.lang.String r6 = r6.toString()
            android.util.Log.w(r7, r6)
            goto L7c
        L3c:
            java.lang.String r9 = r6.substring(r1, r7)     // Catch: java.lang.NumberFormatException -> L6a
            int r9 = java.lang.Integer.parseInt(r9)     // Catch: java.lang.NumberFormatException -> L6a
            int r7 = r7 + 1
            java.lang.String r7 = r6.substring(r7)     // Catch: java.lang.NumberFormatException -> L6a
            int r6 = java.lang.Integer.parseInt(r7)     // Catch: java.lang.NumberFormatException -> L6a
            int r7 = r11.x
            int r7 = r9 - r7
            int r7 = java.lang.Math.abs(r7)
            int r8 = r11.y
            int r8 = r6 - r8
            int r8 = java.lang.Math.abs(r8)
            int r7 = r7 + r8
            if (r7 != 0) goto L64
            r5 = r6
            r4 = r9
            goto L7f
        L64:
            if (r7 >= r2) goto L7c
            r5 = r6
            r2 = r7
            r4 = r9
            goto L7c
        L6a:
            java.lang.String r7 = vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4.TAG
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r8)
            java.lang.StringBuilder r6 = r9.append(r6)
            java.lang.String r6 = r6.toString()
            android.util.Log.w(r7, r6)
        L7c:
            int r3 = r3 + 1
            goto L13
        L7f:
            if (r4 <= 0) goto L89
            if (r5 <= 0) goto L89
            android.graphics.Point r10 = new android.graphics.Point
            r10.<init>(r4, r5)
            return r10
        L89:
            r10 = 0
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4.mVYsW7(java.lang.CharSequence, android.graphics.Point):android.graphics.Point");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setZoom(android.hardware.Camera.Parameters r9) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DDTI"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r0 = r9.get(r0)
            if (r0 == 0) goto L18
            boolean r0 = java.lang.Boolean.parseBoolean(r0)
            if (r0 != 0) goto L18
            return
        L18:
            java.lang.String r0 = "DDT0"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r0 = r9.get(r0)
            r1 = 4621819117588971520(0x4024000000000000, double:10.0)
            r3 = 5
            if (r0 == 0) goto L49
            double r4 = java.lang.Double.parseDouble(r0)     // Catch: java.lang.NumberFormatException -> L31
            double r4 = r4 * r1
            int r4 = (int) r4
            if (r3 <= r4) goto L49
            r3 = r4
            goto L49
        L31:
            java.lang.String r4 = vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4.TAG
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "DDTL"
            java.lang.String r6 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r6)
            r5.<init>(r6)
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r5 = r5.toString()
            android.util.Log.w(r4, r5)
        L49:
            java.lang.String r4 = "DDTt"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            java.lang.String r4 = r9.get(r4)
            if (r4 == 0) goto L75
            int r5 = java.lang.Integer.parseInt(r4)     // Catch: java.lang.NumberFormatException -> L5d
            if (r3 <= r5) goto L75
            r3 = r5
            goto L75
        L5d:
            java.lang.String r5 = vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4.TAG
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "DDTx"
            java.lang.String r7 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r7)
            r6.<init>(r7)
            java.lang.StringBuilder r6 = r6.append(r4)
            java.lang.String r6 = r6.toString()
            android.util.Log.w(r5, r6)
        L75:
            java.lang.String r5 = "DDT2"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            java.lang.String r5 = r9.get(r5)
            if (r5 == 0) goto L85
            int r3 = uxoXx4(r5, r3)
        L85:
            java.lang.String r6 = "DDTT"
            java.lang.String r6 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r6)
            java.lang.String r6 = r9.get(r6)
            if (r6 == 0) goto La1
            java.lang.String r6 = r6.trim()     // Catch: java.lang.NumberFormatException -> La1
            double r6 = java.lang.Double.parseDouble(r6)     // Catch: java.lang.NumberFormatException -> La1
            double r6 = r6 * r1
            int r6 = (int) r6     // Catch: java.lang.NumberFormatException -> La1
            r7 = 1
            if (r6 <= r7) goto La1
            int r6 = r3 % r6
            int r3 = r3 - r6
        La1:
            if (r0 != 0) goto La5
            if (r5 == 0) goto Lb4
        La5:
            double r5 = (double) r3
            double r5 = r5 / r1
            java.lang.String r0 = java.lang.String.valueOf(r5)
            java.lang.String r1 = "DDTY"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r9.set(r1, r0)
        Lb4:
            if (r4 == 0) goto Lbf
            java.lang.String r0 = "DDTE"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r9.set(r0, r3)
        Lbf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4.setZoom(android.hardware.Camera$Parameters):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int uxoXx4(java.lang.CharSequence r8, int r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.regex.Pattern r0 = vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4.COMMA_PATTERN
            java.lang.String[] r8 = r0.split(r8)
            int r0 = r8.length
            r1 = 0
            r2 = r1
        Le:
            if (r1 >= r0) goto L34
            r3 = r8[r1]
            java.lang.String r3 = r3.trim()
            double r3 = java.lang.Double.parseDouble(r3)     // Catch: java.lang.NumberFormatException -> L33
            r5 = 4621819117588971520(0x4024000000000000, double:10.0)
            double r5 = r5 * r3
            int r5 = (int) r5
            double r6 = (double) r9
            double r6 = r6 - r3
            double r3 = java.lang.Math.abs(r6)
            int r6 = r9 - r2
            int r6 = java.lang.Math.abs(r6)
            double r6 = (double) r6
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 >= 0) goto L30
            r2 = r5
        L30:
            int r1 = r1 + 1
            goto Le
        L33:
            return r9
        L34:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4.uxoXx4(java.lang.CharSequence, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    android.graphics.Point eYxzo5() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Point r0 = r1.cameraResolution
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4.eYxzo5():android.graphics.Point");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    android.graphics.Point getScreenResolution() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Point r0 = r1.screenResolution
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4.getScreenResolution():android.graphics.Point");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void initFromCameraParameters(android.hardware.Camera r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.hardware.Camera$Parameters r4 = r4.getParameters()
            android.content.Context r0 = r3.context
            java.lang.String r1 = "DDTA"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.Object r0 = r0.getSystemService(r1)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            android.view.Display r0 = r0.getDefaultDisplay()
            android.graphics.Point r1 = new android.graphics.Point
            int r2 = r0.getWidth()
            int r0 = r0.getHeight()
            r1.<init>(r2, r0)
            r3.screenResolution = r1
            java.lang.String r0 = vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4.TAG
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "DDT6"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.<init>(r2)
            android.graphics.Point r2 = r3.screenResolution
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            android.util.Log.d(r0, r1)
            android.graphics.Point r0 = new android.graphics.Point
            r0.<init>()
            android.graphics.Point r1 = r3.screenResolution
            int r1 = r1.x
            r0.x = r1
            android.graphics.Point r1 = r3.screenResolution
            int r1 = r1.y
            r0.y = r1
            android.graphics.Point r1 = r3.screenResolution
            int r1 = r1.x
            android.graphics.Point r2 = r3.screenResolution
            int r2 = r2.y
            if (r1 >= r2) goto L6b
            android.graphics.Point r1 = r3.screenResolution
            int r1 = r1.y
            r0.x = r1
            android.graphics.Point r1 = r3.screenResolution
            int r1 = r1.x
            r0.y = r1
        L6b:
            android.graphics.Point r4 = eYxzo5(r4, r0)
            r3.cameraResolution = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4.initFromCameraParameters(android.hardware.Camera):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void setDesiredCameraParameters(android.hardware.Camera r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.hardware.Camera$Parameters r0 = r5.getParameters()
            java.lang.String r1 = vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4.TAG
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "DDT5"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r2.<init>(r3)
            android.graphics.Point r3 = r4.cameraResolution
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            android.util.Log.d(r1, r2)
            android.graphics.Point r1 = r4.cameraResolution
            int r1 = r1.x
            android.graphics.Point r2 = r4.cameraResolution
            int r2 = r2.y
            r0.setPreviewSize(r1, r2)
            r4.setZoom(r0)
            r1 = 90
            r5.setDisplayOrientation(r1)
            r5.setParameters(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.xB64a0.b48gz4.setDesiredCameraParameters(android.hardware.Camera):void");
    }
}
