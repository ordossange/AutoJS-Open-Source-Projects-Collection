package androidx.core.location;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class LocationCompat {
    public static final String EXTRA_BEARING_ACCURACY = "bearingAccuracy";
    public static final String EXTRA_IS_MOCK = "mockLocation";
    public static final String EXTRA_MSL_ALTITUDE = "androidx.core.location.extra.MSL_ALTITUDE";
    public static final String EXTRA_MSL_ALTITUDE_ACCURACY = "androidx.core.location.extra.MSL_ALTITUDE_ACCURACY";
    public static final String EXTRA_SPEED_ACCURACY = "speedAccuracy";
    public static final String EXTRA_VERTICAL_ACCURACY = "verticalAccuracy";
    private static Field sFieldsMaskField;
    private static Integer sHasBearingAccuracyMask;
    private static Integer sHasSpeedAccuracyMask;
    private static Integer sHasVerticalAccuracyMask;
    private static Method sSetIsFromMockProviderMethod;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private LocationCompat() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static long getElapsedRealtimeNanos(android.location.Location r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r2.getElapsedRealtimeNanos()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.getElapsedRealtimeNanos(android.location.Location):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static long getElapsedRealtimeMillis(android.location.Location r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r1 = r3.getElapsedRealtimeNanos()
            long r0 = r0.toMillis(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.getElapsedRealtimeMillis(android.location.Location):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean hasVerticalAccuracy(android.location.Location r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = androidx.core.location.LocationCompat.Api26Impl.hasVerticalAccuracy(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.hasVerticalAccuracy(android.location.Location):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static float getVerticalAccuracyMeters(android.location.Location r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r1 = androidx.core.location.LocationCompat.Api26Impl.getVerticalAccuracyMeters(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.getVerticalAccuracyMeters(android.location.Location):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setVerticalAccuracyMeters(android.location.Location r1, float r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.location.LocationCompat.Api26Impl.setVerticalAccuracyMeters(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.setVerticalAccuracyMeters(android.location.Location, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void removeVerticalAccuracy(android.location.Location r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto Lf
            androidx.core.location.LocationCompat.Api33Impl.removeVerticalAccuracy(r2)
            goto L26
        Lf:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto L19
            androidx.core.location.LocationCompat.Api29Impl.removeVerticalAccuracy(r2)
            goto L26
        L19:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L23
            androidx.core.location.LocationCompat.Api28Impl.removeVerticalAccuracy(r2)
            goto L26
        L23:
            androidx.core.location.LocationCompat.Api26Impl.removeVerticalAccuracy(r2)
        L26:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.removeVerticalAccuracy(android.location.Location):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean hasSpeedAccuracy(android.location.Location r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = androidx.core.location.LocationCompat.Api26Impl.hasSpeedAccuracy(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.hasSpeedAccuracy(android.location.Location):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static float getSpeedAccuracyMetersPerSecond(android.location.Location r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r1 = androidx.core.location.LocationCompat.Api26Impl.getSpeedAccuracyMetersPerSecond(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.getSpeedAccuracyMetersPerSecond(android.location.Location):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setSpeedAccuracyMetersPerSecond(android.location.Location r1, float r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.location.LocationCompat.Api26Impl.setSpeedAccuracyMetersPerSecond(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.setSpeedAccuracyMetersPerSecond(android.location.Location, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void removeSpeedAccuracy(android.location.Location r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto Lf
            androidx.core.location.LocationCompat.Api33Impl.removeSpeedAccuracy(r2)
            goto L26
        Lf:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto L19
            androidx.core.location.LocationCompat.Api29Impl.removeSpeedAccuracy(r2)
            goto L26
        L19:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L23
            androidx.core.location.LocationCompat.Api28Impl.removeSpeedAccuracy(r2)
            goto L26
        L23:
            androidx.core.location.LocationCompat.Api26Impl.removeSpeedAccuracy(r2)
        L26:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.removeSpeedAccuracy(android.location.Location):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean hasBearingAccuracy(android.location.Location r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = androidx.core.location.LocationCompat.Api26Impl.hasBearingAccuracy(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.hasBearingAccuracy(android.location.Location):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static float getBearingAccuracyDegrees(android.location.Location r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r1 = androidx.core.location.LocationCompat.Api26Impl.getBearingAccuracyDegrees(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.getBearingAccuracyDegrees(android.location.Location):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setBearingAccuracyDegrees(android.location.Location r1, float r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.location.LocationCompat.Api26Impl.setBearingAccuracyDegrees(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.setBearingAccuracyDegrees(android.location.Location, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void removeBearingAccuracy(android.location.Location r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto Lf
            androidx.core.location.LocationCompat.Api33Impl.removeBearingAccuracy(r2)
            goto L26
        Lf:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto L19
            androidx.core.location.LocationCompat.Api29Impl.removeBearingAccuracy(r2)
            goto L26
        L19:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L23
            androidx.core.location.LocationCompat.Api28Impl.removeBearingAccuracy(r2)
            goto L26
        L23:
            androidx.core.location.LocationCompat.Api26Impl.removeBearingAccuracy(r2)
        L26:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.removeBearingAccuracy(android.location.Location):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static double getMslAltitudeMeters(android.location.Location r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L10
            double r0 = androidx.core.location.LocationCompat.Api34Impl.getMslAltitudeMeters(r2)
            return r0
        L10:
            android.os.Bundle r2 = getOrCreateExtras(r2)
            java.lang.String r0 = "androidx.core.location.extra.MSL_ALTITUDE"
            double r0 = r2.getDouble(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.getMslAltitudeMeters(android.location.Location):double");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setMslAltitudeMeters(android.location.Location r2, double r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto Lf
            androidx.core.location.LocationCompat.Api34Impl.setMslAltitudeMeters(r2, r3)
            goto L18
        Lf:
            android.os.Bundle r2 = getOrCreateExtras(r2)
            java.lang.String r0 = "androidx.core.location.extra.MSL_ALTITUDE"
            r2.putDouble(r0, r3)
        L18:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.setMslAltitudeMeters(android.location.Location, double):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean hasMslAltitude(android.location.Location r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L10
            boolean r2 = androidx.core.location.LocationCompat.Api34Impl.hasMslAltitude(r2)
            return r2
        L10:
            java.lang.String r0 = "androidx.core.location.extra.MSL_ALTITUDE"
            boolean r2 = containsExtra(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.hasMslAltitude(android.location.Location):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void removeMslAltitude(android.location.Location r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto Lf
            androidx.core.location.LocationCompat.Api34Impl.removeMslAltitude(r2)
            goto L14
        Lf:
            java.lang.String r0 = "androidx.core.location.extra.MSL_ALTITUDE"
            removeExtra(r2, r0)
        L14:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.removeMslAltitude(android.location.Location):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static float getMslAltitudeAccuracyMeters(android.location.Location r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L10
            float r2 = androidx.core.location.LocationCompat.Api34Impl.getMslAltitudeAccuracyMeters(r2)
            return r2
        L10:
            android.os.Bundle r2 = getOrCreateExtras(r2)
            java.lang.String r0 = "androidx.core.location.extra.MSL_ALTITUDE_ACCURACY"
            float r2 = r2.getFloat(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.getMslAltitudeAccuracyMeters(android.location.Location):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setMslAltitudeAccuracyMeters(android.location.Location r2, float r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto Lf
            androidx.core.location.LocationCompat.Api34Impl.setMslAltitudeAccuracyMeters(r2, r3)
            goto L18
        Lf:
            android.os.Bundle r2 = getOrCreateExtras(r2)
            java.lang.String r0 = "androidx.core.location.extra.MSL_ALTITUDE_ACCURACY"
            r2.putFloat(r0, r3)
        L18:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.setMslAltitudeAccuracyMeters(android.location.Location, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean hasMslAltitudeAccuracy(android.location.Location r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L10
            boolean r2 = androidx.core.location.LocationCompat.Api34Impl.hasMslAltitudeAccuracy(r2)
            return r2
        L10:
            java.lang.String r0 = "androidx.core.location.extra.MSL_ALTITUDE_ACCURACY"
            boolean r2 = containsExtra(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.hasMslAltitudeAccuracy(android.location.Location):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void removeMslAltitudeAccuracy(android.location.Location r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto Lf
            androidx.core.location.LocationCompat.Api34Impl.removeMslAltitudeAccuracy(r2)
            goto L14
        Lf:
            java.lang.String r0 = "androidx.core.location.extra.MSL_ALTITUDE_ACCURACY"
            removeExtra(r2, r0)
        L14:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.removeMslAltitudeAccuracy(android.location.Location):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean isMock(android.location.Location r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = r1.isFromMockProvider()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.isMock(android.location.Location):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setMock(android.location.Location r1, boolean r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.reflect.Method r0 = getSetIsFromMockProviderMethod()     // Catch: java.lang.reflect.InvocationTargetException -> L15 java.lang.IllegalAccessException -> L1c java.lang.NoSuchMethodException -> L26
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.reflect.InvocationTargetException -> L15 java.lang.IllegalAccessException -> L1c java.lang.NoSuchMethodException -> L26
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.reflect.InvocationTargetException -> L15 java.lang.IllegalAccessException -> L1c java.lang.NoSuchMethodException -> L26
            r0.invoke(r1, r2)     // Catch: java.lang.reflect.InvocationTargetException -> L15 java.lang.IllegalAccessException -> L1c java.lang.NoSuchMethodException -> L26
            return
        L15:
            r1 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            r2.<init>(r1)
            throw r2
        L1c:
            r1 = move-exception
            java.lang.IllegalAccessError r2 = new java.lang.IllegalAccessError
            r2.<init>()
            r2.initCause(r1)
            throw r2
        L26:
            r1 = move-exception
            java.lang.NoSuchMethodError r2 = new java.lang.NoSuchMethodError
            r2.<init>()
            r2.initCause(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.setMock(android.location.Location, boolean):void");
    }

    private static class Api34Impl {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Api34Impl() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api34Impl.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static double getMslAltitudeMeters(android.location.Location r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                double r0 = r2.getMslAltitudeMeters()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api34Impl.getMslAltitudeMeters(android.location.Location):double");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void setMslAltitudeMeters(android.location.Location r1, double r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.setMslAltitudeMeters(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api34Impl.setMslAltitudeMeters(android.location.Location, double):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static boolean hasMslAltitude(android.location.Location r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r1 = r1.hasMslAltitude()
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api34Impl.hasMslAltitude(android.location.Location):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void removeMslAltitude(android.location.Location r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.removeMslAltitude()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api34Impl.removeMslAltitude(android.location.Location):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static float getMslAltitudeAccuracyMeters(android.location.Location r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                float r1 = r1.getMslAltitudeAccuracyMeters()
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api34Impl.getMslAltitudeAccuracyMeters(android.location.Location):float");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void setMslAltitudeAccuracyMeters(android.location.Location r1, float r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.setMslAltitudeAccuracyMeters(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api34Impl.setMslAltitudeAccuracyMeters(android.location.Location, float):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static boolean hasMslAltitudeAccuracy(android.location.Location r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r1 = r1.hasMslAltitudeAccuracy()
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api34Impl.hasMslAltitudeAccuracy(android.location.Location):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void removeMslAltitudeAccuracy(android.location.Location r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.removeMslAltitudeAccuracy()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api34Impl.removeMslAltitudeAccuracy(android.location.Location):void");
        }
    }

    private static class Api33Impl {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Api33Impl() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api33Impl.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void removeVerticalAccuracy(android.location.Location r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.removeVerticalAccuracy()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api33Impl.removeVerticalAccuracy(android.location.Location):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void removeSpeedAccuracy(android.location.Location r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.removeSpeedAccuracy()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api33Impl.removeSpeedAccuracy(android.location.Location):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void removeBearingAccuracy(android.location.Location r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.removeBearingAccuracy()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api33Impl.removeBearingAccuracy(android.location.Location):void");
        }
    }

    private static class Api29Impl {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Api29Impl() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api29Impl.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void removeVerticalAccuracy(android.location.Location r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r2.hasVerticalAccuracy()
                if (r0 != 0) goto Lc
                return
            Lc:
                double r0 = r2.getElapsedRealtimeUncertaintyNanos()
                androidx.core.location.LocationCompat.Api28Impl.removeVerticalAccuracy(r2)
                r2.setElapsedRealtimeUncertaintyNanos(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api29Impl.removeVerticalAccuracy(android.location.Location):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void removeSpeedAccuracy(android.location.Location r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r2.hasSpeedAccuracy()
                if (r0 != 0) goto Lc
                return
            Lc:
                double r0 = r2.getElapsedRealtimeUncertaintyNanos()
                androidx.core.location.LocationCompat.Api28Impl.removeSpeedAccuracy(r2)
                r2.setElapsedRealtimeUncertaintyNanos(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api29Impl.removeSpeedAccuracy(android.location.Location):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void removeBearingAccuracy(android.location.Location r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r2.hasBearingAccuracy()
                if (r0 != 0) goto Lc
                return
            Lc:
                double r0 = r2.getElapsedRealtimeUncertaintyNanos()
                androidx.core.location.LocationCompat.Api28Impl.removeBearingAccuracy(r2)
                r2.setElapsedRealtimeUncertaintyNanos(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api29Impl.removeBearingAccuracy(android.location.Location):void");
        }
    }

    private static class Api28Impl {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Api28Impl() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api28Impl.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void removeVerticalAccuracy(android.location.Location r24) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = r24
                boolean r1 = r24.hasVerticalAccuracy()
                if (r1 != 0) goto Le
                return
            Le:
                java.lang.String r1 = r24.getProvider()
                long r2 = r24.getTime()
                long r4 = r24.getElapsedRealtimeNanos()
                double r6 = r24.getLatitude()
                double r8 = r24.getLongitude()
                boolean r10 = r24.hasAltitude()
                double r11 = r24.getAltitude()
                boolean r13 = r24.hasSpeed()
                float r14 = r24.getSpeed()
                boolean r15 = r24.hasBearing()
                r16 = r15
                float r15 = r24.getBearing()
                boolean r17 = r24.hasAccuracy()
                r18 = r15
                float r15 = r24.getAccuracy()
                boolean r19 = r24.hasSpeedAccuracy()
                r20 = r15
                float r15 = r24.getSpeedAccuracyMetersPerSecond()
                boolean r21 = r24.hasBearingAccuracy()
                r22 = r15
                float r15 = r24.getBearingAccuracyDegrees()
                r23 = r15
                android.os.Bundle r15 = r24.getExtras()
                r24.reset()
                r0.setProvider(r1)
                r0.setTime(r2)
                r0.setElapsedRealtimeNanos(r4)
                r0.setLatitude(r6)
                r0.setLongitude(r8)
                if (r10 == 0) goto L77
                r0.setAltitude(r11)
            L77:
                if (r13 == 0) goto L7c
                r0.setSpeed(r14)
            L7c:
                if (r16 == 0) goto L83
                r1 = r18
                r0.setBearing(r1)
            L83:
                if (r17 == 0) goto L8a
                r1 = r20
                r0.setAccuracy(r1)
            L8a:
                if (r19 == 0) goto L91
                r1 = r22
                r0.setSpeedAccuracyMetersPerSecond(r1)
            L91:
                if (r21 == 0) goto L98
                r1 = r23
                r0.setBearingAccuracyDegrees(r1)
            L98:
                if (r15 == 0) goto L9d
                r0.setExtras(r15)
            L9d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api28Impl.removeVerticalAccuracy(android.location.Location):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void removeSpeedAccuracy(android.location.Location r24) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = r24
                boolean r1 = r24.hasSpeedAccuracy()
                if (r1 != 0) goto Le
                return
            Le:
                java.lang.String r1 = r24.getProvider()
                long r2 = r24.getTime()
                long r4 = r24.getElapsedRealtimeNanos()
                double r6 = r24.getLatitude()
                double r8 = r24.getLongitude()
                boolean r10 = r24.hasAltitude()
                double r11 = r24.getAltitude()
                boolean r13 = r24.hasSpeed()
                float r14 = r24.getSpeed()
                boolean r15 = r24.hasBearing()
                r16 = r15
                float r15 = r24.getBearing()
                boolean r17 = r24.hasAccuracy()
                r18 = r15
                float r15 = r24.getAccuracy()
                boolean r19 = r24.hasVerticalAccuracy()
                r20 = r15
                float r15 = r24.getVerticalAccuracyMeters()
                boolean r21 = r24.hasBearingAccuracy()
                r22 = r15
                float r15 = r24.getBearingAccuracyDegrees()
                r23 = r15
                android.os.Bundle r15 = r24.getExtras()
                r24.reset()
                r0.setProvider(r1)
                r0.setTime(r2)
                r0.setElapsedRealtimeNanos(r4)
                r0.setLatitude(r6)
                r0.setLongitude(r8)
                if (r10 == 0) goto L77
                r0.setAltitude(r11)
            L77:
                if (r13 == 0) goto L7c
                r0.setSpeed(r14)
            L7c:
                if (r16 == 0) goto L83
                r1 = r18
                r0.setBearing(r1)
            L83:
                if (r17 == 0) goto L8a
                r1 = r20
                r0.setAccuracy(r1)
            L8a:
                if (r19 == 0) goto L91
                r1 = r22
                r0.setVerticalAccuracyMeters(r1)
            L91:
                if (r21 == 0) goto L98
                r1 = r23
                r0.setBearingAccuracyDegrees(r1)
            L98:
                if (r15 == 0) goto L9d
                r0.setExtras(r15)
            L9d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api28Impl.removeSpeedAccuracy(android.location.Location):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void removeBearingAccuracy(android.location.Location r24) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = r24
                boolean r1 = r24.hasBearingAccuracy()
                if (r1 != 0) goto Le
                return
            Le:
                java.lang.String r1 = r24.getProvider()
                long r2 = r24.getTime()
                long r4 = r24.getElapsedRealtimeNanos()
                double r6 = r24.getLatitude()
                double r8 = r24.getLongitude()
                boolean r10 = r24.hasAltitude()
                double r11 = r24.getAltitude()
                boolean r13 = r24.hasSpeed()
                float r14 = r24.getSpeed()
                boolean r15 = r24.hasBearing()
                r16 = r15
                float r15 = r24.getBearing()
                boolean r17 = r24.hasAccuracy()
                r18 = r15
                float r15 = r24.getAccuracy()
                boolean r19 = r24.hasVerticalAccuracy()
                r20 = r15
                float r15 = r24.getVerticalAccuracyMeters()
                boolean r21 = r24.hasSpeedAccuracy()
                r22 = r15
                float r15 = r24.getSpeedAccuracyMetersPerSecond()
                r23 = r15
                android.os.Bundle r15 = r24.getExtras()
                r24.reset()
                r0.setProvider(r1)
                r0.setTime(r2)
                r0.setElapsedRealtimeNanos(r4)
                r0.setLatitude(r6)
                r0.setLongitude(r8)
                if (r10 == 0) goto L77
                r0.setAltitude(r11)
            L77:
                if (r13 == 0) goto L7c
                r0.setSpeed(r14)
            L7c:
                if (r16 == 0) goto L83
                r1 = r18
                r0.setBearing(r1)
            L83:
                if (r17 == 0) goto L8a
                r1 = r20
                r0.setAccuracy(r1)
            L8a:
                if (r19 == 0) goto L91
                r1 = r22
                r0.setVerticalAccuracyMeters(r1)
            L91:
                if (r21 == 0) goto L98
                r1 = r23
                r0.setBearingAccuracyDegrees(r1)
            L98:
                if (r15 == 0) goto L9d
                r0.setExtras(r15)
            L9d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api28Impl.removeBearingAccuracy(android.location.Location):void");
        }
    }

    private static class Api26Impl {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Api26Impl() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api26Impl.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static boolean hasVerticalAccuracy(android.location.Location r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r1 = r1.hasVerticalAccuracy()
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api26Impl.hasVerticalAccuracy(android.location.Location):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static float getVerticalAccuracyMeters(android.location.Location r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                float r1 = r1.getVerticalAccuracyMeters()
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api26Impl.getVerticalAccuracyMeters(android.location.Location):float");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void setVerticalAccuracyMeters(android.location.Location r1, float r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.setVerticalAccuracyMeters(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api26Impl.setVerticalAccuracyMeters(android.location.Location, float):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void removeVerticalAccuracy(android.location.Location r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.reflect.Field r0 = androidx.core.location.LocationCompat.getFieldsMaskField()     // Catch: java.lang.IllegalAccessException -> L1c java.lang.NoSuchFieldException -> L1e
                byte r0 = r0.getByte(r2)     // Catch: java.lang.IllegalAccessException -> L1c java.lang.NoSuchFieldException -> L1e
                int r1 = androidx.core.location.LocationCompat.getHasVerticalAccuracyMask()     // Catch: java.lang.IllegalAccessException -> L1c java.lang.NoSuchFieldException -> L1e
                int r1 = ~r1     // Catch: java.lang.IllegalAccessException -> L1c java.lang.NoSuchFieldException -> L1e
                r0 = r0 & r1
                byte r0 = (byte) r0     // Catch: java.lang.IllegalAccessException -> L1c java.lang.NoSuchFieldException -> L1e
                java.lang.reflect.Field r1 = androidx.core.location.LocationCompat.getFieldsMaskField()     // Catch: java.lang.IllegalAccessException -> L1c java.lang.NoSuchFieldException -> L1e
                r1.setByte(r2, r0)     // Catch: java.lang.IllegalAccessException -> L1c java.lang.NoSuchFieldException -> L1e
                return
            L1c:
                r2 = move-exception
                goto L1f
            L1e:
                r2 = move-exception
            L1f:
                java.lang.IllegalAccessError r0 = new java.lang.IllegalAccessError
                r0.<init>()
                r0.initCause(r2)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api26Impl.removeVerticalAccuracy(android.location.Location):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static boolean hasSpeedAccuracy(android.location.Location r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r1 = r1.hasSpeedAccuracy()
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api26Impl.hasSpeedAccuracy(android.location.Location):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static float getSpeedAccuracyMetersPerSecond(android.location.Location r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                float r1 = r1.getSpeedAccuracyMetersPerSecond()
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api26Impl.getSpeedAccuracyMetersPerSecond(android.location.Location):float");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void setSpeedAccuracyMetersPerSecond(android.location.Location r1, float r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.setSpeedAccuracyMetersPerSecond(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api26Impl.setSpeedAccuracyMetersPerSecond(android.location.Location, float):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void removeSpeedAccuracy(android.location.Location r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.reflect.Field r0 = androidx.core.location.LocationCompat.getFieldsMaskField()     // Catch: java.lang.IllegalAccessException -> L1c java.lang.NoSuchFieldException -> L26
                byte r0 = r0.getByte(r2)     // Catch: java.lang.IllegalAccessException -> L1c java.lang.NoSuchFieldException -> L26
                int r1 = androidx.core.location.LocationCompat.getHasSpeedAccuracyMask()     // Catch: java.lang.IllegalAccessException -> L1c java.lang.NoSuchFieldException -> L26
                int r1 = ~r1     // Catch: java.lang.IllegalAccessException -> L1c java.lang.NoSuchFieldException -> L26
                r0 = r0 & r1
                byte r0 = (byte) r0     // Catch: java.lang.IllegalAccessException -> L1c java.lang.NoSuchFieldException -> L26
                java.lang.reflect.Field r1 = androidx.core.location.LocationCompat.getFieldsMaskField()     // Catch: java.lang.IllegalAccessException -> L1c java.lang.NoSuchFieldException -> L26
                r1.setByte(r2, r0)     // Catch: java.lang.IllegalAccessException -> L1c java.lang.NoSuchFieldException -> L26
                return
            L1c:
                r2 = move-exception
                java.lang.IllegalAccessError r0 = new java.lang.IllegalAccessError
                r0.<init>()
                r0.initCause(r2)
                throw r0
            L26:
                r2 = move-exception
                java.lang.NoSuchFieldError r0 = new java.lang.NoSuchFieldError
                r0.<init>()
                r0.initCause(r2)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api26Impl.removeSpeedAccuracy(android.location.Location):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static boolean hasBearingAccuracy(android.location.Location r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r1 = r1.hasBearingAccuracy()
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api26Impl.hasBearingAccuracy(android.location.Location):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static float getBearingAccuracyDegrees(android.location.Location r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                float r1 = r1.getBearingAccuracyDegrees()
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api26Impl.getBearingAccuracyDegrees(android.location.Location):float");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void setBearingAccuracyDegrees(android.location.Location r1, float r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.setBearingAccuracyDegrees(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api26Impl.setBearingAccuracyDegrees(android.location.Location, float):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void removeBearingAccuracy(android.location.Location r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.reflect.Field r0 = androidx.core.location.LocationCompat.getFieldsMaskField()     // Catch: java.lang.IllegalAccessException -> L1c java.lang.NoSuchFieldException -> L26
                byte r0 = r0.getByte(r2)     // Catch: java.lang.IllegalAccessException -> L1c java.lang.NoSuchFieldException -> L26
                int r1 = androidx.core.location.LocationCompat.getHasBearingAccuracyMask()     // Catch: java.lang.IllegalAccessException -> L1c java.lang.NoSuchFieldException -> L26
                int r1 = ~r1     // Catch: java.lang.IllegalAccessException -> L1c java.lang.NoSuchFieldException -> L26
                r0 = r0 & r1
                byte r0 = (byte) r0     // Catch: java.lang.IllegalAccessException -> L1c java.lang.NoSuchFieldException -> L26
                java.lang.reflect.Field r1 = androidx.core.location.LocationCompat.getFieldsMaskField()     // Catch: java.lang.IllegalAccessException -> L1c java.lang.NoSuchFieldException -> L26
                r1.setByte(r2, r0)     // Catch: java.lang.IllegalAccessException -> L1c java.lang.NoSuchFieldException -> L26
                return
            L1c:
                r2 = move-exception
                java.lang.IllegalAccessError r0 = new java.lang.IllegalAccessError
                r0.<init>()
                r0.initCause(r2)
                throw r0
            L26:
                r2 = move-exception
                java.lang.NoSuchFieldError r0 = new java.lang.NoSuchFieldError
                r0.<init>()
                r0.initCause(r2)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.Api26Impl.removeBearingAccuracy(android.location.Location):void");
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
    private static java.lang.reflect.Method getSetIsFromMockProviderMethod() throws java.lang.NoSuchMethodException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.reflect.Method r0 = androidx.core.location.LocationCompat.sSetIsFromMockProviderMethod
            if (r0 != 0) goto L1e
            java.lang.Class<android.location.Location> r0 = android.location.Location.class
            r1 = 1
            java.lang.Class[] r2 = new java.lang.Class[r1]
            r3 = 0
            java.lang.Class r4 = java.lang.Boolean.TYPE
            r2[r3] = r4
            java.lang.String r3 = "setIsFromMockProvider"
            java.lang.reflect.Method r0 = ucu082.y1W6L6.hAAsG3.f6ISi2(r0, r3, r2)
            androidx.core.location.LocationCompat.sSetIsFromMockProviderMethod = r0
            r0.setAccessible(r1)
        L1e:
            java.lang.reflect.Method r0 = androidx.core.location.LocationCompat.sSetIsFromMockProviderMethod
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.getSetIsFromMockProviderMethod():java.lang.reflect.Method");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.lang.reflect.Field getFieldsMaskField() throws java.lang.NoSuchFieldException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.reflect.Field r0 = androidx.core.location.LocationCompat.sFieldsMaskField
            if (r0 != 0) goto L17
            java.lang.Class<android.location.Location> r0 = android.location.Location.class
            java.lang.String r1 = "mFieldsMask"
            java.lang.reflect.Field r0 = r0.getDeclaredField(r1)
            androidx.core.location.LocationCompat.sFieldsMaskField = r0
            r1 = 1
            r0.setAccessible(r1)
        L17:
            java.lang.reflect.Field r0 = androidx.core.location.LocationCompat.sFieldsMaskField
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.getFieldsMaskField():java.lang.reflect.Field");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int getHasSpeedAccuracyMask() throws java.lang.NoSuchFieldException, java.lang.IllegalAccessException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Integer r0 = androidx.core.location.LocationCompat.sHasSpeedAccuracyMask
            if (r0 != 0) goto L20
            java.lang.Class<android.location.Location> r0 = android.location.Location.class
            java.lang.String r1 = "HAS_SPEED_ACCURACY_MASK"
            java.lang.reflect.Field r0 = r0.getDeclaredField(r1)
            r1 = 1
            r0.setAccessible(r1)
            r1 = 0
            int r0 = r0.getInt(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            androidx.core.location.LocationCompat.sHasSpeedAccuracyMask = r0
        L20:
            java.lang.Integer r0 = androidx.core.location.LocationCompat.sHasSpeedAccuracyMask
            int r0 = r0.intValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.getHasSpeedAccuracyMask():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int getHasBearingAccuracyMask() throws java.lang.NoSuchFieldException, java.lang.IllegalAccessException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Integer r0 = androidx.core.location.LocationCompat.sHasBearingAccuracyMask
            if (r0 != 0) goto L20
            java.lang.Class<android.location.Location> r0 = android.location.Location.class
            java.lang.String r1 = "HAS_BEARING_ACCURACY_MASK"
            java.lang.reflect.Field r0 = r0.getDeclaredField(r1)
            r1 = 1
            r0.setAccessible(r1)
            r1 = 0
            int r0 = r0.getInt(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            androidx.core.location.LocationCompat.sHasBearingAccuracyMask = r0
        L20:
            java.lang.Integer r0 = androidx.core.location.LocationCompat.sHasBearingAccuracyMask
            int r0 = r0.intValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.getHasBearingAccuracyMask():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int getHasVerticalAccuracyMask() throws java.lang.NoSuchFieldException, java.lang.IllegalAccessException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Integer r0 = androidx.core.location.LocationCompat.sHasVerticalAccuracyMask
            if (r0 != 0) goto L20
            java.lang.Class<android.location.Location> r0 = android.location.Location.class
            java.lang.String r1 = "HAS_VERTICAL_ACCURACY_MASK"
            java.lang.reflect.Field r0 = r0.getDeclaredField(r1)
            r1 = 1
            r0.setAccessible(r1)
            r1 = 0
            int r0 = r0.getInt(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            androidx.core.location.LocationCompat.sHasVerticalAccuracyMask = r0
        L20:
            java.lang.Integer r0 = androidx.core.location.LocationCompat.sHasVerticalAccuracyMask
            int r0 = r0.intValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.getHasVerticalAccuracyMask():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static android.os.Bundle getOrCreateExtras(android.location.Location r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Bundle r0 = r1.getExtras()
            if (r0 != 0) goto L17
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r1.setExtras(r0)
            android.os.Bundle r0 = r1.getExtras()
        L17:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.getOrCreateExtras(android.location.Location):android.os.Bundle");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean containsExtra(android.location.Location r1, java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Bundle r1 = r1.getExtras()
            if (r1 == 0) goto L13
            boolean r1 = r1.containsKey(r2)
            if (r1 == 0) goto L13
            r1 = 1
            goto L14
        L13:
            r1 = 0
        L14:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.containsExtra(android.location.Location, java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void removeExtra(android.location.Location r1, java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Bundle r0 = r1.getExtras()
            if (r0 == 0) goto L18
            r0.remove(r2)
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L18
            r2 = 0
            r1.setExtras(r2)
        L18:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationCompat.removeExtra(android.location.Location, java.lang.String):void");
    }
}
