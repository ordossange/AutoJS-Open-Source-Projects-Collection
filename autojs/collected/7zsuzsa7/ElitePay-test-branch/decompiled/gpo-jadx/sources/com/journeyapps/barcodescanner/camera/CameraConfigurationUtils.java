package com.journeyapps.barcodescanner.camera;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class CameraConfigurationUtils {
    private static final int AREA_PER_1000 = 400;
    private static final float MAX_EXPOSURE_COMPENSATION = 1.5f;
    private static final int MAX_FPS = 20;
    private static final float MIN_EXPOSURE_COMPENSATION = 0.0f;
    private static final int MIN_FPS = 10;
    private static final Pattern SEMICOLON;
    private static final String TAG = "CameraConfiguration";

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
            java.lang.String r0 = ";"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.SEMICOLON = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private CameraConfigurationUtils() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setFocus(android.hardware.Camera.Parameters r8, com.journeyapps.barcodescanner.camera.CameraSettings.FocusMode r9, boolean r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r0 = r8.getSupportedFocusModes()
            java.lang.String r1 = "macro"
            r2 = 2
            java.lang.String r3 = "auto"
            r4 = 0
            r5 = 1
            java.lang.String r6 = "focus mode"
            if (r10 != 0) goto L4d
            com.journeyapps.barcodescanner.camera.CameraSettings$FocusMode r7 = com.journeyapps.barcodescanner.camera.CameraSettings.FocusMode.AUTO
            if (r9 != r7) goto L19
            goto L4d
        L19:
            com.journeyapps.barcodescanner.camera.CameraSettings$FocusMode r7 = com.journeyapps.barcodescanner.camera.CameraSettings.FocusMode.CONTINUOUS
            if (r9 != r7) goto L2f
            r9 = 3
            java.lang.String[] r9 = new java.lang.String[r9]
            java.lang.String r7 = "continuous-picture"
            r9[r4] = r7
            java.lang.String r7 = "continuous-video"
            r9[r5] = r7
            r9[r2] = r3
            java.lang.String r9 = findSettableValue(r6, r0, r9)
            goto L55
        L2f:
            com.journeyapps.barcodescanner.camera.CameraSettings$FocusMode r3 = com.journeyapps.barcodescanner.camera.CameraSettings.FocusMode.INFINITY
            if (r9 != r3) goto L3e
            java.lang.String[] r9 = new java.lang.String[r5]
            java.lang.String r3 = "infinity"
            r9[r4] = r3
            java.lang.String r9 = findSettableValue(r6, r0, r9)
            goto L55
        L3e:
            com.journeyapps.barcodescanner.camera.CameraSettings$FocusMode r3 = com.journeyapps.barcodescanner.camera.CameraSettings.FocusMode.MACRO
            if (r9 != r3) goto L4b
            java.lang.String[] r9 = new java.lang.String[r5]
            r9[r4] = r1
            java.lang.String r9 = findSettableValue(r6, r0, r9)
            goto L55
        L4b:
            r9 = 0
            goto L55
        L4d:
            java.lang.String[] r9 = new java.lang.String[r5]
            r9[r4] = r3
            java.lang.String r9 = findSettableValue(r6, r0, r9)
        L55:
            if (r10 != 0) goto L65
            if (r9 != 0) goto L65
            java.lang.String[] r9 = new java.lang.String[r2]
            r9[r4] = r1
            java.lang.String r10 = "edof"
            r9[r5] = r10
            java.lang.String r9 = findSettableValue(r6, r0, r9)
        L65:
            if (r9 == 0) goto L89
            java.lang.String r10 = r8.getFocusMode()
            boolean r10 = r9.equals(r10)
            if (r10 == 0) goto L86
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r10 = "Focus mode already set to "
            r8.<init>(r10)
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.String r8 = r8.toString()
            java.lang.String r9 = "CameraConfiguration"
            android.util.Log.i(r9, r8)
            goto L89
        L86:
            r8.setFocusMode(r9)
        L89:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.setFocus(android.hardware.Camera$Parameters, com.journeyapps.barcodescanner.camera.CameraSettings$FocusMode, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setTorch(android.hardware.Camera.Parameters r5, boolean r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r0 = r5.getSupportedFlashModes()
            r1 = 0
            r2 = 1
            java.lang.String r3 = "flash mode"
            if (r6 == 0) goto L1f
            r6 = 2
            java.lang.String[] r6 = new java.lang.String[r6]
            java.lang.String r4 = "torch"
            r6[r1] = r4
            java.lang.String r1 = "on"
            r6[r2] = r1
            java.lang.String r6 = findSettableValue(r3, r0, r6)
            goto L29
        L1f:
            java.lang.String[] r6 = new java.lang.String[r2]
            java.lang.String r2 = "off"
            r6[r1] = r2
            java.lang.String r6 = findSettableValue(r3, r0, r6)
        L29:
            if (r6 == 0) goto L5f
            java.lang.String r0 = r5.getFlashMode()
            boolean r0 = r6.equals(r0)
            java.lang.String r1 = "CameraConfiguration"
            if (r0 == 0) goto L4a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Flash mode already set to "
            r5.<init>(r0)
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r5 = r5.toString()
            android.util.Log.i(r1, r5)
            goto L5f
        L4a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Setting flash mode to "
            r0.<init>(r2)
            java.lang.StringBuilder r0 = r0.append(r6)
            java.lang.String r0 = r0.toString()
            android.util.Log.i(r1, r0)
            r5.setFlashMode(r6)
        L5f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.setTorch(android.hardware.Camera$Parameters, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setBestExposure(android.hardware.Camera.Parameters r6, boolean r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.getMinExposureCompensation()
            int r1 = r6.getMaxExposureCompensation()
            float r2 = r6.getExposureCompensationStep()
            java.lang.String r3 = "CameraConfiguration"
            if (r0 != 0) goto L17
            if (r1 == 0) goto L71
        L17:
            r4 = 0
            int r5 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r5 <= 0) goto L71
            if (r7 == 0) goto L1f
            goto L21
        L1f:
            r4 = 1069547520(0x3fc00000, float:1.5)
        L21:
            float r4 = r4 / r2
            int r7 = java.lang.Math.round(r4)
            float r4 = (float) r7
            float r2 = r2 * r4
            int r7 = java.lang.Math.min(r7, r1)
            int r7 = java.lang.Math.max(r7, r0)
            int r0 = r6.getExposureCompensation()
            java.lang.String r1 = " / "
            if (r0 != r7) goto L53
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "Exposure compensation already set to "
            r6.<init>(r0)
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r6 = r6.append(r1)
            java.lang.StringBuilder r6 = r6.append(r2)
            java.lang.String r6 = r6.toString()
            android.util.Log.i(r3, r6)
            goto L76
        L53:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "Setting exposure compensation to "
            r0.<init>(r4)
            java.lang.StringBuilder r0 = r0.append(r7)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            android.util.Log.i(r3, r0)
            r6.setExposureCompensation(r7)
            goto L76
        L71:
            java.lang.String r6 = "Camera does not support exposure compensation"
            android.util.Log.i(r3, r6)
        L76:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.setBestExposure(android.hardware.Camera$Parameters, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setBestPreviewFPS(android.hardware.Camera.Parameters r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 10
            r1 = 20
            setBestPreviewFPS(r2, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.setBestPreviewFPS(android.hardware.Camera$Parameters):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setBestPreviewFPS(android.hardware.Camera.Parameters r8, int r9, int r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r0 = r8.getSupportedPreviewFpsRange()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Supported FPS ranges: "
            r1.<init>(r2)
            java.lang.String r2 = toString(r0)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "CameraConfiguration"
            android.util.Log.i(r2, r1)
            if (r0 == 0) goto L91
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L91
            java.util.Iterator r0 = r0.iterator()
        L2d:
            boolean r1 = r0.hasNext()
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L48
            java.lang.Object r1 = r0.next()
            int[] r1 = (int[]) r1
            r5 = r1[r4]
            r6 = r1[r3]
            int r7 = r9 * 1000
            if (r5 < r7) goto L2d
            int r5 = r10 * 1000
            if (r6 > r5) goto L2d
            goto L49
        L48:
            r1 = 0
        L49:
            if (r1 != 0) goto L51
            java.lang.String r8 = "No suitable FPS range?"
            android.util.Log.i(r2, r8)
            goto L91
        L51:
            r9 = 2
            int[] r9 = new int[r9]
            r8.getPreviewFpsRange(r9)
            boolean r9 = java.util.Arrays.equals(r9, r1)
            if (r9 == 0) goto L74
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "FPS range already set to "
            r8.<init>(r9)
            java.lang.String r9 = java.util.Arrays.toString(r1)
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.String r8 = r8.toString()
            android.util.Log.i(r2, r8)
            goto L91
        L74:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Setting FPS range to "
            r9.<init>(r10)
            java.lang.String r10 = java.util.Arrays.toString(r1)
            java.lang.StringBuilder r9 = r9.append(r10)
            java.lang.String r9 = r9.toString()
            android.util.Log.i(r2, r9)
            r9 = r1[r4]
            r10 = r1[r3]
            r8.setPreviewFpsRange(r9, r10)
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.setBestPreviewFPS(android.hardware.Camera$Parameters, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setFocusArea(android.hardware.Camera.Parameters r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.getMaxNumFocusAreas()
            java.lang.String r1 = "CameraConfiguration"
            if (r0 <= 0) goto L47
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Old focus areas: "
            r0.<init>(r2)
            java.util.List r2 = r4.getFocusAreas()
            java.lang.String r2 = toString(r2)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            android.util.Log.i(r1, r0)
            r0 = 400(0x190, float:5.6E-43)
            java.util.List r0 = buildMiddleArea(r0)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Setting focus area to : "
            r2.<init>(r3)
            java.lang.String r3 = toString(r0)
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            android.util.Log.i(r1, r2)
            r4.setFocusAreas(r0)
            goto L4c
        L47:
            java.lang.String r4 = "Device does not support focus areas"
            android.util.Log.i(r1, r4)
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.setFocusArea(android.hardware.Camera$Parameters):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setMetering(android.hardware.Camera.Parameters r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.getMaxNumMeteringAreas()
            java.lang.String r1 = "CameraConfiguration"
            if (r0 <= 0) goto L43
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Old metering areas: "
            r0.<init>(r2)
            java.util.List r2 = r4.getMeteringAreas()
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            android.util.Log.i(r1, r0)
            r0 = 400(0x190, float:5.6E-43)
            java.util.List r0 = buildMiddleArea(r0)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Setting metering area to : "
            r2.<init>(r3)
            java.lang.String r3 = toString(r0)
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            android.util.Log.i(r1, r2)
            r4.setMeteringAreas(r0)
            goto L48
        L43:
            java.lang.String r4 = "Device does not support metering areas"
            android.util.Log.i(r1, r4)
        L48:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.setMetering(android.hardware.Camera$Parameters):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.util.List<android.hardware.Camera.Area> buildMiddleArea(int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.hardware.Camera$Area r0 = new android.hardware.Camera$Area
            android.graphics.Rect r1 = new android.graphics.Rect
            int r2 = -r3
            r1.<init>(r2, r2, r3, r3)
            r3 = 1
            r0.<init>(r1, r3)
            java.util.List r3 = java.util.Collections.singletonList(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.buildMiddleArea(int):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setVideoStabilization(android.hardware.Camera.Parameters r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.isVideoStabilizationSupported()
            java.lang.String r1 = "CameraConfiguration"
            if (r0 == 0) goto L23
            boolean r0 = r2.getVideoStabilization()
            if (r0 == 0) goto L19
            java.lang.String r2 = "Video stabilization already enabled"
            android.util.Log.i(r1, r2)
            goto L28
        L19:
            java.lang.String r0 = "Enabling video stabilization..."
            android.util.Log.i(r1, r0)
            r0 = 1
            r2.setVideoStabilization(r0)
            goto L28
        L23:
            java.lang.String r2 = "This device does not support video stabilization"
            android.util.Log.i(r1, r2)
        L28:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.setVideoStabilization(android.hardware.Camera$Parameters):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setBarcodeSceneMode(android.hardware.Camera.Parameters r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r4.getSceneMode()
            java.lang.String r1 = "barcode"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L19
            java.lang.String r4 = "CameraConfiguration"
            java.lang.String r0 = "Barcode scene mode already set"
            android.util.Log.i(r4, r0)
            return
        L19:
            java.util.List r0 = r4.getSupportedSceneModes()
            r2 = 1
            java.lang.String[] r2 = new java.lang.String[r2]
            r3 = 0
            r2[r3] = r1
            java.lang.String r1 = "scene mode"
            java.lang.String r0 = findSettableValue(r1, r0, r2)
            if (r0 == 0) goto L2e
            r4.setSceneMode(r0)
        L2e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.setBarcodeSceneMode(android.hardware.Camera$Parameters):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setZoom(android.hardware.Camera.Parameters r2, double r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.isZoomSupported()
            java.lang.String r1 = "CameraConfiguration"
            if (r0 == 0) goto L4b
            java.lang.Integer r3 = indexOfClosestZoom(r2, r3)
            if (r3 != 0) goto L14
            return
        L14:
            int r4 = r2.getZoom()
            int r0 = r3.intValue()
            if (r4 != r0) goto L31
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "Zoom is already set to "
            r2.<init>(r4)
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            android.util.Log.i(r1, r2)
            goto L50
        L31:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "Setting zoom to "
            r4.<init>(r0)
            java.lang.StringBuilder r4 = r4.append(r3)
            java.lang.String r4 = r4.toString()
            android.util.Log.i(r1, r4)
            int r3 = r3.intValue()
            r2.setZoom(r3)
            goto L50
        L4b:
            java.lang.String r2 = "Zoom is not supported"
            android.util.Log.i(r1, r2)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.setZoom(android.hardware.Camera$Parameters, double):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.Integer indexOfClosestZoom(android.hardware.Camera.Parameters r10, double r11) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r0 = r10.getZoomRatios()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Zoom ratios: "
            r1.<init>(r2)
            java.lang.StringBuilder r1 = r1.append(r0)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "CameraConfiguration"
            android.util.Log.i(r2, r1)
            int r10 = r10.getMaxZoom()
            if (r0 == 0) goto L7b
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L7b
            int r1 = r0.size()
            int r10 = r10 + 1
            if (r1 == r10) goto L32
            goto L7b
        L32:
            r3 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r11 = r11 * r3
            r10 = 0
            r5 = 9218868437227405312(0x7ff0000000000000, double:Infinity)
            r1 = r10
        L39:
            int r7 = r0.size()
            if (r10 >= r7) goto L58
            java.lang.Object r7 = r0.get(r10)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            double r7 = (double) r7
            double r7 = r7 - r11
            double r7 = java.lang.Math.abs(r7)
            int r9 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r9 >= 0) goto L55
            r1 = r10
            r5 = r7
        L55:
            int r10 = r10 + 1
            goto L39
        L58:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Chose zoom ratio of "
            r10.<init>(r11)
            java.lang.Object r11 = r0.get(r1)
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r11 = r11.intValue()
            double r11 = (double) r11
            double r11 = r11 / r3
            java.lang.StringBuilder r10 = r10.append(r11)
            java.lang.String r10 = r10.toString()
            android.util.Log.i(r2, r10)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r1)
            return r10
        L7b:
            java.lang.String r10 = "Invalid zoom ratios!"
            android.util.Log.w(r2, r10)
            r10 = 0
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.indexOfClosestZoom(android.hardware.Camera$Parameters, double):java.lang.Integer");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setInvertColor(android.hardware.Camera.Parameters r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r4.getColorEffect()
            java.lang.String r1 = "negative"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L19
            java.lang.String r4 = "CameraConfiguration"
            java.lang.String r0 = "Negative effect already set"
            android.util.Log.i(r4, r0)
            return
        L19:
            java.util.List r0 = r4.getSupportedColorEffects()
            r2 = 1
            java.lang.String[] r2 = new java.lang.String[r2]
            r3 = 0
            r2[r3] = r1
            java.lang.String r1 = "color effect"
            java.lang.String r0 = findSettableValue(r1, r0, r2)
            if (r0 == 0) goto L2e
            r4.setColorEffect(r0)
        L2e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.setInvertColor(android.hardware.Camera$Parameters):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String findSettableValue(java.lang.String r5, java.util.Collection<java.lang.String> r6, java.lang.String... r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Requesting "
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r1 = " value from among: "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = java.util.Arrays.toString(r7)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "CameraConfiguration"
            android.util.Log.i(r1, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Supported "
            r0.<init>(r2)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r2 = " values: "
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r6)
            java.lang.String r0 = r0.toString()
            android.util.Log.i(r1, r0)
            if (r6 == 0) goto L71
            int r0 = r7.length
            r2 = 0
        L47:
            if (r2 >= r0) goto L71
            r3 = r7[r2]
            boolean r4 = r6.contains(r3)
            if (r4 == 0) goto L6e
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Can set "
            r6.<init>(r7)
            java.lang.StringBuilder r5 = r6.append(r5)
            java.lang.String r6 = " to: "
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r5 = r5.append(r3)
            java.lang.String r5 = r5.toString()
            android.util.Log.i(r1, r5)
            return r3
        L6e:
            int r2 = r2 + 1
            goto L47
        L71:
            java.lang.String r5 = "No supported values match"
            android.util.Log.i(r1, r5)
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.findSettableValue(java.lang.String, java.util.Collection, java.lang.String[]):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String toString(java.util.Collection<int[]> r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L42
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto Le
            goto L42
        Le:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "["
            r0.<init>(r1)
            java.util.Iterator r2 = r2.iterator()
        L19:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L38
            java.lang.Object r1 = r2.next()
            int[] r1 = (int[]) r1
            java.lang.String r1 = java.util.Arrays.toString(r1)
            r0.append(r1)
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L19
            java.lang.String r1 = ", "
            r0.append(r1)
            goto L19
        L38:
            r2 = 93
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
        L42:
            java.lang.String r2 = "[]"
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.toString(java.util.Collection):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String toString(java.lang.Iterable<android.hardware.Camera.Area> r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 != 0) goto L9
            r4 = 0
            return r4
        L9:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.Iterator r4 = r4.iterator()
        L12:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L36
            java.lang.Object r1 = r4.next()
            android.hardware.Camera$Area r1 = (android.hardware.Camera.Area) r1
            android.graphics.Rect r2 = r1.rect
            java.lang.StringBuilder r2 = r0.append(r2)
            r3 = 58
            java.lang.StringBuilder r2 = r2.append(r3)
            int r1 = r1.weight
            java.lang.StringBuilder r1 = r2.append(r1)
            r2 = 32
            r1.append(r2)
            goto L12
        L36:
            java.lang.String r4 = r0.toString()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.toString(java.lang.Iterable):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String collectStats(android.hardware.Camera.Parameters r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r1 = r1.flatten()
            java.lang.String r1 = collectStats(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.collectStats(android.hardware.Camera$Parameters):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String collectStats(java.lang.CharSequence r5) {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraConfigurationUtils.collectStats(java.lang.CharSequence):java.lang.String");
    }
}
