package androidx.core.location;

import android.location.GnssMeasurementsEvent;
import android.location.GnssStatus;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Handler;
import androidx.collection.SimpleArrayMap;
import androidx.core.location.GnssStatusCompat;
import androidx.core.util.Consumer;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class LocationManagerCompat {
    private static final long GET_CURRENT_LOCATION_TIMEOUT_MS = 30000;
    private static final long MAX_CURRENT_LOCATION_AGE_MS = 10000;
    private static final long PRE_N_LOOPER_TIMEOUT_S = 5;
    private static Field sContextField;
    private static Method sGnssRequestBuilderBuildMethod;
    private static Class<?> sGnssRequestBuilderClass;
    static final WeakHashMap<LocationListenerKey, WeakReference<LocationListenerTransport>> sLocationListeners;
    private static Method sRegisterGnssMeasurementsCallbackMethod;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean isLocationEnabled(android.location.LocationManager r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L10
            boolean r2 = androidx.core.location.LocationManagerCompat.Api28Impl.isLocationEnabled(r2)
            return r2
        L10:
            java.lang.String r0 = "network"
            boolean r0 = r2.isProviderEnabled(r0)
            if (r0 != 0) goto L23
            java.lang.String r0 = "gps"
            boolean r2 = r2.isProviderEnabled(r0)
            if (r2 == 0) goto L21
            goto L23
        L21:
            r2 = 0
            goto L24
        L23:
            r2 = 1
        L24:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.isLocationEnabled(android.location.LocationManager):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean hasProvider(android.location.LocationManager r2, java.lang.String r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L10
            boolean r2 = androidx.core.location.LocationManagerCompat.Api31Impl.hasProvider(r2, r3)
            return r2
        L10:
            java.util.List r0 = r2.getAllProviders()
            boolean r0 = r0.contains(r3)
            r1 = 1
            if (r0 == 0) goto L1c
            return r1
        L1c:
            r0 = 0
            android.location.LocationProvider r2 = r2.getProvider(r3)     // Catch: java.lang.SecurityException -> L26
            if (r2 == 0) goto L24
            goto L25
        L24:
            r1 = r0
        L25:
            return r1
        L26:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.hasProvider(android.location.LocationManager, java.lang.String):boolean");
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
    public static void getCurrentLocation(android.location.LocationManager r1, java.lang.String r2, androidx.core.os.CancellationSignal r3, java.util.concurrent.Executor r4, androidx.core.util.Consumer<android.location.Location> r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto Le
            java.lang.Object r3 = r3.getCancellationSignalObject()
            android.os.CancellationSignal r3 = (android.os.CancellationSignal) r3
            goto Lf
        Le:
            r3 = 0
        Lf:
            getCurrentLocation(r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.getCurrentLocation(android.location.LocationManager, java.lang.String, androidx.core.os.CancellationSignal, java.util.concurrent.Executor, androidx.core.util.Consumer):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void getCurrentLocation(android.location.LocationManager r8, java.lang.String r9, android.os.CancellationSignal r10, java.util.concurrent.Executor r11, androidx.core.util.Consumer<android.location.Location> r12) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 < r1) goto Lf
            androidx.core.location.LocationManagerCompat.Api30Impl.getCurrentLocation(r8, r9, r10, r11, r12)
            return
        Lf:
            if (r10 == 0) goto L14
            r10.throwIfCanceled()
        L14:
            android.location.Location r0 = r8.getLastKnownLocation(r9)
            if (r0 == 0) goto L32
            long r1 = android.os.SystemClock.elapsedRealtime()
            long r3 = androidx.core.location.LocationCompat.getElapsedRealtimeMillis(r0)
            long r1 = r1 - r3
            r3 = 10000(0x2710, double:4.9407E-320)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L32
            androidx.core.location.LocationManagerCompat$$ExternalSyntheticLambda0 r8 = new androidx.core.location.LocationManagerCompat$$ExternalSyntheticLambda0
            r8.<init>(r12, r0)
            r11.execute(r8)
            return
        L32:
            androidx.core.location.LocationManagerCompat$CancellableLocationListener r0 = new androidx.core.location.LocationManagerCompat$CancellableLocationListener
            r0.<init>(r8, r11, r12)
            r5 = 0
            android.os.Looper r7 = android.os.Looper.getMainLooper()
            r3 = 0
            r1 = r8
            r2 = r9
            r6 = r0
            r1.requestLocationUpdates(r2, r3, r5, r6, r7)
            if (r10 == 0) goto L51
            java.util.Objects.requireNonNull(r0)
            androidx.core.location.LocationManagerCompat$$ExternalSyntheticLambda1 r8 = new androidx.core.location.LocationManagerCompat$$ExternalSyntheticLambda1
            r8.<init>(r0)
            r10.setOnCancelListener(r8)
        L51:
            r8 = 30000(0x7530, double:1.4822E-319)
            r0.startTimeout(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.getCurrentLocation(android.location.LocationManager, java.lang.String, android.os.CancellationSignal, java.util.concurrent.Executor, androidx.core.util.Consumer):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void lambda$getCurrentLocation$0(androidx.core.util.Consumer r1, android.location.Location r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.accept(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.lambda$getCurrentLocation$0(androidx.core.util.Consumer, android.location.Location):void");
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
            java.util.WeakHashMap r0 = new java.util.WeakHashMap
            r0.<init>()
            androidx.core.location.LocationManagerCompat.sLocationListeners = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void requestLocationUpdates(android.location.LocationManager r8, java.lang.String r9, androidx.core.location.LocationRequestCompat r10, java.util.concurrent.Executor r11, androidx.core.location.LocationListenerCompat r12) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L13
            android.location.LocationRequest r10 = r10.toLocationRequest()
            androidx.core.location.LocationManagerCompat.Api31Impl.requestLocationUpdates(r8, r9, r10, r11, r12)
            return
        L13:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 < r1) goto L20
            boolean r0 = androidx.core.location.LocationManagerCompat.Api30Impl.tryRequestLocationUpdates(r8, r9, r10, r11, r12)
            if (r0 == 0) goto L20
            return
        L20:
            androidx.core.location.LocationManagerCompat$LocationListenerTransport r0 = new androidx.core.location.LocationManagerCompat$LocationListenerTransport
            androidx.core.location.LocationManagerCompat$LocationListenerKey r1 = new androidx.core.location.LocationManagerCompat$LocationListenerKey
            r1.<init>(r9, r12)
            r0.<init>(r1, r11)
            boolean r11 = androidx.core.location.LocationManagerCompat.Api19Impl.tryRequestLocationUpdates(r8, r9, r10, r0)
            if (r11 == 0) goto L31
            return
        L31:
            java.util.WeakHashMap<androidx.core.location.LocationManagerCompat$LocationListenerKey, java.lang.ref.WeakReference<androidx.core.location.LocationManagerCompat$LocationListenerTransport>> r11 = androidx.core.location.LocationManagerCompat.sLocationListeners
            monitor-enter(r11)
            long r3 = r10.getIntervalMillis()     // Catch: java.lang.Throwable -> L4b
            float r5 = r10.getMinUpdateDistanceMeters()     // Catch: java.lang.Throwable -> L4b
            android.os.Looper r7 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L4b
            r1 = r8
            r2 = r9
            r6 = r0
            r1.requestLocationUpdates(r2, r3, r5, r6, r7)     // Catch: java.lang.Throwable -> L4b
            registerLocationListenerTransport(r8, r0)     // Catch: java.lang.Throwable -> L4b
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L4b
            return
        L4b:
            r8 = move-exception
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L4b
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.requestLocationUpdates(android.location.LocationManager, java.lang.String, androidx.core.location.LocationRequestCompat, java.util.concurrent.Executor, androidx.core.location.LocationListenerCompat):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void registerLocationListenerTransport(android.location.LocationManager r3, androidx.core.location.LocationManagerCompat.LocationListenerTransport r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.WeakHashMap<androidx.core.location.LocationManagerCompat$LocationListenerKey, java.lang.ref.WeakReference<androidx.core.location.LocationManagerCompat$LocationListenerTransport>> r0 = androidx.core.location.LocationManagerCompat.sLocationListeners
            androidx.core.location.LocationManagerCompat$LocationListenerKey r1 = r4.getKey()
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            r2.<init>(r4)
            java.lang.Object r4 = r0.put(r1, r2)
            java.lang.ref.WeakReference r4 = (java.lang.ref.WeakReference) r4
            if (r4 == 0) goto L1f
            java.lang.Object r4 = r4.get()
            androidx.core.location.LocationManagerCompat$LocationListenerTransport r4 = (androidx.core.location.LocationManagerCompat.LocationListenerTransport) r4
            goto L20
        L1f:
            r4 = 0
        L20:
            if (r4 == 0) goto L28
            r4.unregister()
            r3.removeUpdates(r4)
        L28:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.registerLocationListenerTransport(android.location.LocationManager, androidx.core.location.LocationManagerCompat$LocationListenerTransport):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void requestLocationUpdates(android.location.LocationManager r8, java.lang.String r9, androidx.core.location.LocationRequestCompat r10, androidx.core.location.LocationListenerCompat r11, android.os.Looper r12) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L1c
            android.location.LocationRequest r10 = r10.toLocationRequest()
            android.os.Handler r0 = new android.os.Handler
            r0.<init>(r12)
            java.util.concurrent.Executor r12 = androidx.core.os.ExecutorCompat.create(r0)
            androidx.core.location.LocationManagerCompat.Api31Impl.requestLocationUpdates(r8, r9, r10, r12, r11)
            return
        L1c:
            boolean r0 = androidx.core.location.LocationManagerCompat.Api19Impl.tryRequestLocationUpdates(r8, r9, r10, r11, r12)
            if (r0 == 0) goto L23
            return
        L23:
            long r3 = r10.getIntervalMillis()
            float r5 = r10.getMinUpdateDistanceMeters()
            r1 = r8
            r2 = r9
            r6 = r11
            r7 = r12
            r1.requestLocationUpdates(r2, r3, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.requestLocationUpdates(android.location.LocationManager, java.lang.String, androidx.core.location.LocationRequestCompat, androidx.core.location.LocationListenerCompat, android.os.Looper):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void removeUpdates(android.location.LocationManager r6, androidx.core.location.LocationListenerCompat r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.WeakHashMap<androidx.core.location.LocationManagerCompat$LocationListenerKey, java.lang.ref.WeakReference<androidx.core.location.LocationManagerCompat$LocationListenerTransport>> r0 = androidx.core.location.LocationManagerCompat.sLocationListeners
            monitor-enter(r0)
            java.util.Collection r1 = r0.values()     // Catch: java.lang.Throwable -> L5c
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L5c
            r2 = 0
        L11:
            boolean r3 = r1.hasNext()     // Catch: java.lang.Throwable -> L5c
            if (r3 == 0) goto L3f
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Throwable -> L5c
            java.lang.ref.WeakReference r3 = (java.lang.ref.WeakReference) r3     // Catch: java.lang.Throwable -> L5c
            java.lang.Object r3 = r3.get()     // Catch: java.lang.Throwable -> L5c
            androidx.core.location.LocationManagerCompat$LocationListenerTransport r3 = (androidx.core.location.LocationManagerCompat.LocationListenerTransport) r3     // Catch: java.lang.Throwable -> L5c
            if (r3 != 0) goto L26
            goto L11
        L26:
            androidx.core.location.LocationManagerCompat$LocationListenerKey r4 = r3.getKey()     // Catch: java.lang.Throwable -> L5c
            androidx.core.location.LocationListenerCompat r5 = r4.mListener     // Catch: java.lang.Throwable -> L5c
            if (r5 != r7) goto L11
            if (r2 != 0) goto L35
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L5c
            r2.<init>()     // Catch: java.lang.Throwable -> L5c
        L35:
            r2.add(r4)     // Catch: java.lang.Throwable -> L5c
            r3.unregister()     // Catch: java.lang.Throwable -> L5c
            r6.removeUpdates(r3)     // Catch: java.lang.Throwable -> L5c
            goto L11
        L3f:
            if (r2 == 0) goto L57
            java.util.Iterator r1 = r2.iterator()     // Catch: java.lang.Throwable -> L5c
        L45:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L5c
            if (r2 == 0) goto L57
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L5c
            androidx.core.location.LocationManagerCompat$LocationListenerKey r2 = (androidx.core.location.LocationManagerCompat.LocationListenerKey) r2     // Catch: java.lang.Throwable -> L5c
            java.util.WeakHashMap<androidx.core.location.LocationManagerCompat$LocationListenerKey, java.lang.ref.WeakReference<androidx.core.location.LocationManagerCompat$LocationListenerTransport>> r3 = androidx.core.location.LocationManagerCompat.sLocationListeners     // Catch: java.lang.Throwable -> L5c
            r3.remove(r2)     // Catch: java.lang.Throwable -> L5c
            goto L45
        L57:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5c
            r6.removeUpdates(r7)
            return
        L5c:
            r6 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5c
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.removeUpdates(android.location.LocationManager, androidx.core.location.LocationListenerCompat):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String getGnssHardwareModelName(android.location.LocationManager r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L10
            java.lang.String r2 = androidx.core.location.LocationManagerCompat.Api28Impl.getGnssHardwareModelName(r2)
            return r2
        L10:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.getGnssHardwareModelName(android.location.LocationManager):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int getGnssYearOfHardware(android.location.LocationManager r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L10
            int r2 = androidx.core.location.LocationManagerCompat.Api28Impl.getGnssYearOfHardware(r2)
            return r2
        L10:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.getGnssYearOfHardware(android.location.LocationManager):int");
    }

    private static class GnssListenersHolder {
        static final SimpleArrayMap<GnssMeasurementsEvent.Callback, GnssMeasurementsEvent.Callback> sGnssMeasurementListeners;
        static final SimpleArrayMap<Object, Object> sGnssStatusListeners;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private GnssListenersHolder() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.GnssListenersHolder.<init>():void");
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
                androidx.collection.SimpleArrayMap r0 = new androidx.collection.SimpleArrayMap
                r0.<init>()
                androidx.core.location.LocationManagerCompat.GnssListenersHolder.sGnssStatusListeners = r0
                androidx.collection.SimpleArrayMap r0 = new androidx.collection.SimpleArrayMap
                r0.<init>()
                androidx.core.location.LocationManagerCompat.GnssListenersHolder.sGnssMeasurementListeners = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.GnssListenersHolder.<clinit>():void");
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
    public static boolean registerGnssMeasurementsCallback(android.location.LocationManager r2, android.location.GnssMeasurementsEvent.Callback r3, android.os.Handler r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 <= r1) goto L10
            boolean r2 = androidx.core.location.LocationManagerCompat.Api24Impl.registerGnssMeasurementsCallback(r2, r3, r4)
            return r2
        L10:
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 != r1) goto L1d
            java.util.concurrent.Executor r4 = androidx.core.os.ExecutorCompat.create(r4)
            boolean r2 = registerGnssMeasurementsCallbackOnR(r2, r4, r3)
            return r2
        L1d:
            androidx.collection.SimpleArrayMap<android.location.GnssMeasurementsEvent$Callback, android.location.GnssMeasurementsEvent$Callback> r0 = androidx.core.location.LocationManagerCompat.GnssListenersHolder.sGnssMeasurementListeners
            monitor-enter(r0)
            unregisterGnssMeasurementsCallback(r2, r3)     // Catch: java.lang.Throwable -> L34
            boolean r2 = androidx.core.location.LocationManagerCompat.Api24Impl.registerGnssMeasurementsCallback(r2, r3, r4)     // Catch: java.lang.Throwable -> L34
            if (r2 == 0) goto L31
            androidx.collection.SimpleArrayMap<android.location.GnssMeasurementsEvent$Callback, android.location.GnssMeasurementsEvent$Callback> r2 = androidx.core.location.LocationManagerCompat.GnssListenersHolder.sGnssMeasurementListeners     // Catch: java.lang.Throwable -> L34
            r2.put(r3, r3)     // Catch: java.lang.Throwable -> L34
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L34
            r2 = 1
            return r2
        L31:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L34
            r2 = 0
            return r2
        L34:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L34
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.registerGnssMeasurementsCallback(android.location.LocationManager, android.location.GnssMeasurementsEvent$Callback, android.os.Handler):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean registerGnssMeasurementsCallback(android.location.LocationManager r2, java.util.concurrent.Executor r3, android.location.GnssMeasurementsEvent.Callback r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 <= r1) goto L10
            boolean r2 = androidx.core.location.LocationManagerCompat.Api31Impl.registerGnssMeasurementsCallback(r2, r3, r4)
            return r2
        L10:
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 != r1) goto L19
            boolean r2 = registerGnssMeasurementsCallbackOnR(r2, r3, r4)
            return r2
        L19:
            androidx.collection.SimpleArrayMap<android.location.GnssMeasurementsEvent$Callback, android.location.GnssMeasurementsEvent$Callback> r0 = androidx.core.location.LocationManagerCompat.GnssListenersHolder.sGnssMeasurementListeners
            monitor-enter(r0)
            androidx.core.location.LocationManagerCompat$GnssMeasurementsTransport r1 = new androidx.core.location.LocationManagerCompat$GnssMeasurementsTransport     // Catch: java.lang.Throwable -> L35
            r1.<init>(r4, r3)     // Catch: java.lang.Throwable -> L35
            unregisterGnssMeasurementsCallback(r2, r4)     // Catch: java.lang.Throwable -> L35
            boolean r2 = androidx.core.location.LocationManagerCompat.Api24Impl.registerGnssMeasurementsCallback(r2, r1)     // Catch: java.lang.Throwable -> L35
            if (r2 == 0) goto L32
            androidx.collection.SimpleArrayMap<android.location.GnssMeasurementsEvent$Callback, android.location.GnssMeasurementsEvent$Callback> r2 = androidx.core.location.LocationManagerCompat.GnssListenersHolder.sGnssMeasurementListeners     // Catch: java.lang.Throwable -> L35
            r2.put(r4, r1)     // Catch: java.lang.Throwable -> L35
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L35
            r2 = 1
            return r2
        L32:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L35
            r2 = 0
            return r2
        L35:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L35
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.registerGnssMeasurementsCallback(android.location.LocationManager, java.util.concurrent.Executor, android.location.GnssMeasurementsEvent$Callback):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void unregisterGnssMeasurementsCallback(android.location.LocationManager r2, android.location.GnssMeasurementsEvent.Callback r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 < r1) goto Lf
            androidx.core.location.LocationManagerCompat.Api24Impl.unregisterGnssMeasurementsCallback(r2, r3)
            goto L2a
        Lf:
            androidx.collection.SimpleArrayMap<android.location.GnssMeasurementsEvent$Callback, android.location.GnssMeasurementsEvent$Callback> r0 = androidx.core.location.LocationManagerCompat.GnssListenersHolder.sGnssMeasurementListeners
            monitor-enter(r0)
            androidx.collection.SimpleArrayMap<android.location.GnssMeasurementsEvent$Callback, android.location.GnssMeasurementsEvent$Callback> r1 = androidx.core.location.LocationManagerCompat.GnssListenersHolder.sGnssMeasurementListeners     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r3 = r1.remove(r3)     // Catch: java.lang.Throwable -> L2b
            android.location.GnssMeasurementsEvent$Callback r3 = (android.location.GnssMeasurementsEvent.Callback) r3     // Catch: java.lang.Throwable -> L2b
            if (r3 == 0) goto L29
            boolean r1 = r3 instanceof androidx.core.location.LocationManagerCompat.GnssMeasurementsTransport     // Catch: java.lang.Throwable -> L2b
            if (r1 == 0) goto L26
            r1 = r3
            androidx.core.location.LocationManagerCompat$GnssMeasurementsTransport r1 = (androidx.core.location.LocationManagerCompat.GnssMeasurementsTransport) r1     // Catch: java.lang.Throwable -> L2b
            r1.unregister()     // Catch: java.lang.Throwable -> L2b
        L26:
            androidx.core.location.LocationManagerCompat.Api24Impl.unregisterGnssMeasurementsCallback(r2, r3)     // Catch: java.lang.Throwable -> L2b
        L29:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2b
        L2a:
            return
        L2b:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2b
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.unregisterGnssMeasurementsCallback(android.location.LocationManager, android.location.GnssMeasurementsEvent$Callback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean registerGnssMeasurementsCallbackOnR(android.location.LocationManager r7, java.util.concurrent.Executor r8, android.location.GnssMeasurementsEvent.Callback r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 != r1) goto L7d
            r0 = 0
            java.lang.Class<?> r1 = androidx.core.location.LocationManagerCompat.sGnssRequestBuilderClass     // Catch: java.lang.Throwable -> L7c
            if (r1 != 0) goto L18
            java.lang.String r1 = "android.location.GnssRequest$Builder"
            java.lang.Class r1 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r1)     // Catch: java.lang.Throwable -> L7c
            androidx.core.location.LocationManagerCompat.sGnssRequestBuilderClass = r1     // Catch: java.lang.Throwable -> L7c
        L18:
            java.lang.reflect.Method r1 = androidx.core.location.LocationManagerCompat.sGnssRequestBuilderBuildMethod     // Catch: java.lang.Throwable -> L7c
            r2 = 1
            if (r1 != 0) goto L2c
            java.lang.Class<?> r1 = androidx.core.location.LocationManagerCompat.sGnssRequestBuilderClass     // Catch: java.lang.Throwable -> L7c
            java.lang.String r3 = "build"
            java.lang.Class[] r4 = new java.lang.Class[r0]     // Catch: java.lang.Throwable -> L7c
            java.lang.reflect.Method r1 = ucu082.y1W6L6.hAAsG3.f6ISi2(r1, r3, r4)     // Catch: java.lang.Throwable -> L7c
            androidx.core.location.LocationManagerCompat.sGnssRequestBuilderBuildMethod = r1     // Catch: java.lang.Throwable -> L7c
            r1.setAccessible(r2)     // Catch: java.lang.Throwable -> L7c
        L2c:
            java.lang.reflect.Method r1 = androidx.core.location.LocationManagerCompat.sRegisterGnssMeasurementsCallbackMethod     // Catch: java.lang.Throwable -> L7c
            if (r1 != 0) goto L51
            java.lang.Class<android.location.LocationManager> r1 = android.location.LocationManager.class
            java.lang.String r3 = "registerGnssMeasurementsCallback"
            r4 = 3
            java.lang.Class[] r4 = new java.lang.Class[r4]     // Catch: java.lang.Throwable -> L7c
            java.lang.String r5 = "android.location.GnssRequest"
            java.lang.Class r5 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r5)     // Catch: java.lang.Throwable -> L7c
            r4[r0] = r5     // Catch: java.lang.Throwable -> L7c
            java.lang.Class<java.util.concurrent.Executor> r5 = java.util.concurrent.Executor.class
            r4[r2] = r5     // Catch: java.lang.Throwable -> L7c
            java.lang.Class<android.location.GnssMeasurementsEvent$Callback> r5 = android.location.GnssMeasurementsEvent.Callback.class
            r6 = 2
            r4[r6] = r5     // Catch: java.lang.Throwable -> L7c
            java.lang.reflect.Method r1 = ucu082.y1W6L6.hAAsG3.f6ISi2(r1, r3, r4)     // Catch: java.lang.Throwable -> L7c
            androidx.core.location.LocationManagerCompat.sRegisterGnssMeasurementsCallbackMethod = r1     // Catch: java.lang.Throwable -> L7c
            r1.setAccessible(r2)     // Catch: java.lang.Throwable -> L7c
        L51:
            java.lang.reflect.Method r1 = androidx.core.location.LocationManagerCompat.sRegisterGnssMeasurementsCallbackMethod     // Catch: java.lang.Throwable -> L7c
            java.lang.reflect.Method r3 = androidx.core.location.LocationManagerCompat.sGnssRequestBuilderBuildMethod     // Catch: java.lang.Throwable -> L7c
            java.lang.Class<?> r4 = androidx.core.location.LocationManagerCompat.sGnssRequestBuilderClass     // Catch: java.lang.Throwable -> L7c
            java.lang.Class[] r5 = new java.lang.Class[r0]     // Catch: java.lang.Throwable -> L7c
            java.lang.reflect.Constructor r4 = r4.getDeclaredConstructor(r5)     // Catch: java.lang.Throwable -> L7c
            java.lang.Object[] r5 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L7c
            java.lang.Object r4 = r4.newInstance(r5)     // Catch: java.lang.Throwable -> L7c
            java.lang.Object[] r5 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L7c
            java.lang.Object r3 = r3.invoke(r4, r5)     // Catch: java.lang.Throwable -> L7c
            java.lang.Object[] r8 = new java.lang.Object[]{r3, r8, r9}     // Catch: java.lang.Throwable -> L7c
            java.lang.Object r7 = r1.invoke(r7, r8)     // Catch: java.lang.Throwable -> L7c
            if (r7 == 0) goto L7c
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L7c
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L7c
            if (r7 == 0) goto L7c
            r0 = r2
        L7c:
            return r0
        L7d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.registerGnssMeasurementsCallbackOnR(android.location.LocationManager, java.util.concurrent.Executor, android.location.GnssMeasurementsEvent$Callback):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean registerGnssStatusCallback(android.location.LocationManager r2, androidx.core.location.GnssStatusCompat.Callback r3, android.os.Handler r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 < r1) goto L14
            java.util.concurrent.Executor r4 = androidx.core.os.ExecutorCompat.create(r4)
            boolean r2 = registerGnssStatusCallback(r2, r4, r3)
            return r2
        L14:
            androidx.core.location.LocationManagerCompat$InlineHandlerExecutor r0 = new androidx.core.location.LocationManagerCompat$InlineHandlerExecutor
            r0.<init>(r4)
            boolean r2 = registerGnssStatusCallback(r2, r0, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.registerGnssStatusCallback(android.location.LocationManager, androidx.core.location.GnssStatusCompat$Callback, android.os.Handler):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean registerGnssStatusCallback(android.location.LocationManager r2, java.util.concurrent.Executor r3, androidx.core.location.GnssStatusCompat.Callback r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 < r1) goto L11
            r0 = 0
            boolean r2 = registerGnssStatusCallback(r2, r0, r3, r4)
            return r2
        L11:
            android.os.Looper r0 = android.os.Looper.myLooper()
            if (r0 != 0) goto L1b
            android.os.Looper r0 = android.os.Looper.getMainLooper()
        L1b:
            android.os.Handler r1 = new android.os.Handler
            r1.<init>(r0)
            boolean r2 = registerGnssStatusCallback(r2, r1, r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.registerGnssStatusCallback(android.location.LocationManager, java.util.concurrent.Executor, androidx.core.location.GnssStatusCompat$Callback):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean registerGnssStatusCallback(android.location.LocationManager r2, android.os.Handler r3, java.util.concurrent.Executor r4, androidx.core.location.GnssStatusCompat.Callback r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 < r1) goto L10
            boolean r2 = androidx.core.location.LocationManagerCompat.Api30Impl.registerGnssStatusCallback(r2, r3, r4, r5)
            return r2
        L10:
            boolean r2 = androidx.core.location.LocationManagerCompat.Api24Impl.registerGnssStatusCallback(r2, r3, r4, r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.registerGnssStatusCallback(android.location.LocationManager, android.os.Handler, java.util.concurrent.Executor, androidx.core.location.GnssStatusCompat$Callback):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.lang.Boolean lambda$registerGnssStatusCallback$1(android.location.LocationManager r1, androidx.core.location.LocationManagerCompat.GpsStatusTransport r2) throws java.lang.Exception {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = r1.addGpsStatusListener(r2)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.lambda$registerGnssStatusCallback$1(android.location.LocationManager, androidx.core.location.LocationManagerCompat$GpsStatusTransport):java.lang.Boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void unregisterGnssStatusCallback(android.location.LocationManager r2, androidx.core.location.GnssStatusCompat.Callback r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.collection.SimpleArrayMap<java.lang.Object, java.lang.Object> r0 = androidx.core.location.LocationManagerCompat.GnssListenersHolder.sGnssStatusListeners
            monitor-enter(r0)
            androidx.collection.SimpleArrayMap<java.lang.Object, java.lang.Object> r1 = androidx.core.location.LocationManagerCompat.GnssListenersHolder.sGnssStatusListeners     // Catch: java.lang.Throwable -> L15
            java.lang.Object r3 = r1.remove(r3)     // Catch: java.lang.Throwable -> L15
            if (r3 == 0) goto L13
            androidx.core.location.LocationManagerCompat.Api24Impl.unregisterGnssStatusCallback(r2, r3)     // Catch: java.lang.Throwable -> L15
        L13:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
            return
        L15:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.unregisterGnssStatusCallback(android.location.LocationManager, androidx.core.location.GnssStatusCompat$Callback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private LocationManagerCompat() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.<init>():void");
    }

    private static class LocationListenerKey {
        final LocationListenerCompat mListener;
        final String mProvider;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        LocationListenerKey(java.lang.String r2, androidx.core.location.LocationListenerCompat r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                java.lang.String r0 = "invalid null provider"
                java.lang.Object r2 = androidx.core.util.ObjectsCompat.requireNonNull(r2, r0)
                java.lang.String r2 = (java.lang.String) r2
                r1.mProvider = r2
                java.lang.String r2 = "invalid null listener"
                java.lang.Object r2 = androidx.core.util.ObjectsCompat.requireNonNull(r3, r2)
                androidx.core.location.LocationListenerCompat r2 = (androidx.core.location.LocationListenerCompat) r2
                r1.mListener = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.LocationListenerKey.<init>(java.lang.String, androidx.core.location.LocationListenerCompat):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean equals(java.lang.Object r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r4 instanceof androidx.core.location.LocationManagerCompat.LocationListenerKey
                r1 = 0
                if (r0 != 0) goto Lb
                return r1
            Lb:
                androidx.core.location.LocationManagerCompat$LocationListenerKey r4 = (androidx.core.location.LocationManagerCompat.LocationListenerKey) r4
                java.lang.String r0 = r3.mProvider
                java.lang.String r2 = r4.mProvider
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L22
                androidx.core.location.LocationListenerCompat r0 = r3.mListener
                androidx.core.location.LocationListenerCompat r4 = r4.mListener
                boolean r4 = r0.equals(r4)
                if (r4 == 0) goto L22
                r1 = 1
            L22:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.LocationListenerKey.equals(java.lang.Object):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int hashCode() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = r2.mProvider
                androidx.core.location.LocationListenerCompat r1 = r2.mListener
                java.lang.Object[] r0 = new java.lang.Object[]{r0, r1}
                int r0 = androidx.core.util.ObjectsCompat.hash(r0)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.LocationListenerKey.hashCode():int");
        }
    }

    private static class LocationListenerTransport implements LocationListener {
        final Executor mExecutor;
        volatile LocationListenerKey mKey;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        LocationListenerTransport(androidx.core.location.LocationManagerCompat.LocationListenerKey r2, java.util.concurrent.Executor r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.mKey = r2
                r1.mExecutor = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.LocationListenerTransport.<init>(androidx.core.location.LocationManagerCompat$LocationListenerKey, java.util.concurrent.Executor):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.core.location.LocationManagerCompat.LocationListenerKey getKey() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.location.LocationManagerCompat$LocationListenerKey r0 = r1.mKey
                java.lang.Object r0 = androidx.core.util.ObjectsCompat.requireNonNull(r0)
                androidx.core.location.LocationManagerCompat$LocationListenerKey r0 = (androidx.core.location.LocationManagerCompat.LocationListenerKey) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.LocationListenerTransport.getKey():androidx.core.location.LocationManagerCompat$LocationListenerKey");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void unregister() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r1.mKey = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.LocationListenerTransport.unregister():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.location.LocationListener
        public void onLocationChanged(android.location.Location r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.location.LocationManagerCompat$LocationListenerKey r0 = r2.mKey
                if (r0 != 0) goto La
                return
            La:
                java.util.concurrent.Executor r0 = r2.mExecutor
                androidx.core.location.LocationManagerCompat$LocationListenerTransport$$ExternalSyntheticLambda3 r1 = new androidx.core.location.LocationManagerCompat$LocationListenerTransport$$ExternalSyntheticLambda3
                r1.<init>(r2, r3)
                r0.execute(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.LocationListenerTransport.onLocationChanged(android.location.Location):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: lambda$onLocationChanged$0$androidx-core-location-LocationManagerCompat$LocationListenerTransport, reason: not valid java name */
        /* synthetic */ void m28xa8d50b3d(android.location.Location r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.location.LocationManagerCompat$LocationListenerKey r0 = r1.mKey
                if (r0 != 0) goto La
                return
            La:
                androidx.core.location.LocationListenerCompat r0 = r0.mListener
                r0.onLocationChanged(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.LocationListenerTransport.m28xa8d50b3d(android.location.Location):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.location.LocationListener
        public void onLocationChanged(java.util.List<android.location.Location> r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.location.LocationManagerCompat$LocationListenerKey r0 = r2.mKey
                if (r0 != 0) goto La
                return
            La:
                java.util.concurrent.Executor r0 = r2.mExecutor
                androidx.core.location.LocationManagerCompat$LocationListenerTransport$$ExternalSyntheticLambda2 r1 = new androidx.core.location.LocationManagerCompat$LocationListenerTransport$$ExternalSyntheticLambda2
                r1.<init>(r2, r3)
                r0.execute(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.LocationListenerTransport.onLocationChanged(java.util.List):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: lambda$onLocationChanged$1$androidx-core-location-LocationManagerCompat$LocationListenerTransport, reason: not valid java name */
        /* synthetic */ void m29x2b1fc01c(java.util.List r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.location.LocationManagerCompat$LocationListenerKey r0 = r1.mKey
                if (r0 != 0) goto La
                return
            La:
                androidx.core.location.LocationListenerCompat r0 = r0.mListener
                r0.onLocationChanged(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.LocationListenerTransport.m29x2b1fc01c(java.util.List):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.location.LocationListener
        public void onFlushComplete(int r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.location.LocationManagerCompat$LocationListenerKey r0 = r2.mKey
                if (r0 != 0) goto La
                return
            La:
                java.util.concurrent.Executor r0 = r2.mExecutor
                androidx.core.location.LocationManagerCompat$LocationListenerTransport$$ExternalSyntheticLambda4 r1 = new androidx.core.location.LocationManagerCompat$LocationListenerTransport$$ExternalSyntheticLambda4
                r1.<init>(r2, r3)
                r0.execute(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.LocationListenerTransport.onFlushComplete(int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: lambda$onFlushComplete$2$androidx-core-location-LocationManagerCompat$LocationListenerTransport, reason: not valid java name */
        /* synthetic */ void m27xf04cfe9d(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.location.LocationManagerCompat$LocationListenerKey r0 = r1.mKey
                if (r0 != 0) goto La
                return
            La:
                androidx.core.location.LocationListenerCompat r0 = r0.mListener
                r0.onFlushComplete(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.LocationListenerTransport.m27xf04cfe9d(int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.location.LocationListener
        public void onStatusChanged(java.lang.String r3, int r4, android.os.Bundle r5) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.location.LocationManagerCompat$LocationListenerKey r0 = r2.mKey
                if (r0 != 0) goto La
                return
            La:
                java.util.concurrent.Executor r0 = r2.mExecutor
                androidx.core.location.LocationManagerCompat$LocationListenerTransport$$ExternalSyntheticLambda5 r1 = new androidx.core.location.LocationManagerCompat$LocationListenerTransport$$ExternalSyntheticLambda5
                r1.<init>(r2, r3, r4, r5)
                r0.execute(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.LocationListenerTransport.onStatusChanged(java.lang.String, int, android.os.Bundle):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: lambda$onStatusChanged$3$androidx-core-location-LocationManagerCompat$LocationListenerTransport, reason: not valid java name */
        /* synthetic */ void m32xdbe6a717(java.lang.String r2, int r3, android.os.Bundle r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.location.LocationManagerCompat$LocationListenerKey r0 = r1.mKey
                if (r0 != 0) goto La
                return
            La:
                androidx.core.location.LocationListenerCompat r0 = r0.mListener
                r0.onStatusChanged(r2, r3, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.LocationListenerTransport.m32xdbe6a717(java.lang.String, int, android.os.Bundle):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.location.LocationListener
        public void onProviderEnabled(java.lang.String r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.location.LocationManagerCompat$LocationListenerKey r0 = r2.mKey
                if (r0 != 0) goto La
                return
            La:
                java.util.concurrent.Executor r0 = r2.mExecutor
                androidx.core.location.LocationManagerCompat$LocationListenerTransport$$ExternalSyntheticLambda0 r1 = new androidx.core.location.LocationManagerCompat$LocationListenerTransport$$ExternalSyntheticLambda0
                r1.<init>(r2, r3)
                r0.execute(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.LocationListenerTransport.onProviderEnabled(java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: lambda$onProviderEnabled$4$androidx-core-location-LocationManagerCompat$LocationListenerTransport, reason: not valid java name */
        /* synthetic */ void m31x5a2a7b08(java.lang.String r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.location.LocationManagerCompat$LocationListenerKey r0 = r1.mKey
                if (r0 != 0) goto La
                return
            La:
                androidx.core.location.LocationListenerCompat r0 = r0.mListener
                r0.onProviderEnabled(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.LocationListenerTransport.m31x5a2a7b08(java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.location.LocationListener
        public void onProviderDisabled(java.lang.String r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.location.LocationManagerCompat$LocationListenerKey r0 = r2.mKey
                if (r0 != 0) goto La
                return
            La:
                java.util.concurrent.Executor r0 = r2.mExecutor
                androidx.core.location.LocationManagerCompat$LocationListenerTransport$$ExternalSyntheticLambda1 r1 = new androidx.core.location.LocationManagerCompat$LocationListenerTransport$$ExternalSyntheticLambda1
                r1.<init>(r2, r3)
                r0.execute(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.LocationListenerTransport.onProviderDisabled(java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: lambda$onProviderDisabled$5$androidx-core-location-LocationManagerCompat$LocationListenerTransport, reason: not valid java name */
        /* synthetic */ void m30x442abc92(java.lang.String r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.location.LocationManagerCompat$LocationListenerKey r0 = r1.mKey
                if (r0 != 0) goto La
                return
            La:
                androidx.core.location.LocationListenerCompat r0 = r0.mListener
                r0.onProviderDisabled(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.LocationListenerTransport.m30x442abc92(java.lang.String):void");
        }
    }

    private static class GnssMeasurementsTransport extends GnssMeasurementsEvent.Callback {
        final GnssMeasurementsEvent.Callback mCallback;
        volatile Executor mExecutor;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        GnssMeasurementsTransport(android.location.GnssMeasurementsEvent.Callback r2, java.util.concurrent.Executor r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.mCallback = r2
                r1.mExecutor = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.GnssMeasurementsTransport.<init>(android.location.GnssMeasurementsEvent$Callback, java.util.concurrent.Executor):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void unregister() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r1.mExecutor = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.GnssMeasurementsTransport.unregister():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.location.GnssMeasurementsEvent.Callback
        public void onGnssMeasurementsReceived(android.location.GnssMeasurementsEvent r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.concurrent.Executor r0 = r2.mExecutor
                if (r0 != 0) goto La
                return
            La:
                androidx.core.location.LocationManagerCompat$GnssMeasurementsTransport$$ExternalSyntheticLambda0 r1 = new androidx.core.location.LocationManagerCompat$GnssMeasurementsTransport$$ExternalSyntheticLambda0
                r1.<init>(r2, r0, r3)
                r0.execute(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.GnssMeasurementsTransport.onGnssMeasurementsReceived(android.location.GnssMeasurementsEvent):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: lambda$onGnssMeasurementsReceived$0$androidx-core-location-LocationManagerCompat$GnssMeasurementsTransport, reason: not valid java name */
        /* synthetic */ void m21xb1484c70(java.util.concurrent.Executor r2, android.location.GnssMeasurementsEvent r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.concurrent.Executor r0 = r1.mExecutor
                if (r0 == r2) goto La
                return
            La:
                android.location.GnssMeasurementsEvent$Callback r2 = r1.mCallback
                r2.onGnssMeasurementsReceived(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.GnssMeasurementsTransport.m21xb1484c70(java.util.concurrent.Executor, android.location.GnssMeasurementsEvent):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.location.GnssMeasurementsEvent.Callback
        public void onStatusChanged(int r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.concurrent.Executor r0 = r2.mExecutor
                if (r0 != 0) goto La
                return
            La:
                androidx.core.location.LocationManagerCompat$GnssMeasurementsTransport$$ExternalSyntheticLambda1 r1 = new androidx.core.location.LocationManagerCompat$GnssMeasurementsTransport$$ExternalSyntheticLambda1
                r1.<init>(r2, r0, r3)
                r0.execute(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.GnssMeasurementsTransport.onStatusChanged(int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: lambda$onStatusChanged$1$androidx-core-location-LocationManagerCompat$GnssMeasurementsTransport, reason: not valid java name */
        /* synthetic */ void m22xdc872524(java.util.concurrent.Executor r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.concurrent.Executor r0 = r1.mExecutor
                if (r0 == r2) goto La
                return
            La:
                android.location.GnssMeasurementsEvent$Callback r2 = r1.mCallback
                r2.onStatusChanged(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.GnssMeasurementsTransport.m22xdc872524(java.util.concurrent.Executor, int):void");
        }
    }

    private static class GnssStatusTransport extends GnssStatus.Callback {
        final GnssStatusCompat.Callback mCallback;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        GnssStatusTransport(androidx.core.location.GnssStatusCompat.Callback r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.<init>()
                if (r3 == 0) goto Lc
                r0 = 1
                goto Ld
            Lc:
                r0 = 0
            Ld:
                java.lang.String r1 = "invalid null callback"
                androidx.core.util.Preconditions.checkArgument(r0, r1)
                r2.mCallback = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.GnssStatusTransport.<init>(androidx.core.location.GnssStatusCompat$Callback):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.location.GnssStatus.Callback
        public void onStarted() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.location.GnssStatusCompat$Callback r0 = r1.mCallback
                r0.onStarted()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.GnssStatusTransport.onStarted():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.location.GnssStatus.Callback
        public void onStopped() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.location.GnssStatusCompat$Callback r0 = r1.mCallback
                r0.onStopped()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.GnssStatusTransport.onStopped():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.location.GnssStatus.Callback
        public void onFirstFix(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.location.GnssStatusCompat$Callback r0 = r1.mCallback
                r0.onFirstFix(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.GnssStatusTransport.onFirstFix(int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.location.GnssStatus.Callback
        public void onSatelliteStatusChanged(android.location.GnssStatus r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.location.GnssStatusCompat$Callback r0 = r1.mCallback
                androidx.core.location.GnssStatusCompat r2 = androidx.core.location.GnssStatusCompat.wrap(r2)
                r0.onSatelliteStatusChanged(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.GnssStatusTransport.onSatelliteStatusChanged(android.location.GnssStatus):void");
        }
    }

    private static class PreRGnssStatusTransport extends GnssStatus.Callback {
        final GnssStatusCompat.Callback mCallback;
        volatile Executor mExecutor;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        PreRGnssStatusTransport(androidx.core.location.GnssStatusCompat.Callback r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.<init>()
                if (r3 == 0) goto Lc
                r0 = 1
                goto Ld
            Lc:
                r0 = 0
            Ld:
                java.lang.String r1 = "invalid null callback"
                androidx.core.util.Preconditions.checkArgument(r0, r1)
                r2.mCallback = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.PreRGnssStatusTransport.<init>(androidx.core.location.GnssStatusCompat$Callback):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void register(java.util.concurrent.Executor r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1
                r1 = 0
                if (r5 == 0) goto Lb
                r2 = r0
                goto Lc
            Lb:
                r2 = r1
            Lc:
                java.lang.String r3 = "invalid null executor"
                androidx.core.util.Preconditions.checkArgument(r2, r3)
                java.util.concurrent.Executor r2 = r4.mExecutor
                if (r2 != 0) goto L16
                goto L17
            L16:
                r0 = r1
            L17:
                androidx.core.util.Preconditions.checkState(r0)
                r4.mExecutor = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.PreRGnssStatusTransport.register(java.util.concurrent.Executor):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void unregister() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r1.mExecutor = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.PreRGnssStatusTransport.unregister():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.location.GnssStatus.Callback
        public void onStarted() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.concurrent.Executor r0 = r2.mExecutor
                if (r0 != 0) goto La
                return
            La:
                androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport$$ExternalSyntheticLambda3 r1 = new androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport$$ExternalSyntheticLambda3
                r1.<init>(r2, r0)
                r0.execute(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.PreRGnssStatusTransport.onStarted():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: lambda$onStarted$0$androidx-core-location-LocationManagerCompat$PreRGnssStatusTransport, reason: not valid java name */
        /* synthetic */ void m35x7ba12b9c(java.util.concurrent.Executor r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.concurrent.Executor r0 = r1.mExecutor
                if (r0 == r2) goto La
                return
            La:
                androidx.core.location.GnssStatusCompat$Callback r2 = r1.mCallback
                r2.onStarted()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.PreRGnssStatusTransport.m35x7ba12b9c(java.util.concurrent.Executor):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.location.GnssStatus.Callback
        public void onStopped() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.concurrent.Executor r0 = r2.mExecutor
                if (r0 != 0) goto La
                return
            La:
                androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport$$ExternalSyntheticLambda2 r1 = new androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport$$ExternalSyntheticLambda2
                r1.<init>(r2, r0)
                r0.execute(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.PreRGnssStatusTransport.onStopped():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: lambda$onStopped$1$androidx-core-location-LocationManagerCompat$PreRGnssStatusTransport, reason: not valid java name */
        /* synthetic */ void m36x80a5cd6f(java.util.concurrent.Executor r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.concurrent.Executor r0 = r1.mExecutor
                if (r0 == r2) goto La
                return
            La:
                androidx.core.location.GnssStatusCompat$Callback r2 = r1.mCallback
                r2.onStopped()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.PreRGnssStatusTransport.m36x80a5cd6f(java.util.concurrent.Executor):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.location.GnssStatus.Callback
        public void onFirstFix(int r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.concurrent.Executor r0 = r2.mExecutor
                if (r0 != 0) goto La
                return
            La:
                androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport$$ExternalSyntheticLambda0 r1 = new androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport$$ExternalSyntheticLambda0
                r1.<init>(r2, r0, r3)
                r0.execute(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.PreRGnssStatusTransport.onFirstFix(int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: lambda$onFirstFix$2$androidx-core-location-LocationManagerCompat$PreRGnssStatusTransport, reason: not valid java name */
        /* synthetic */ void m33x4191f1e(java.util.concurrent.Executor r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.concurrent.Executor r0 = r1.mExecutor
                if (r0 == r2) goto La
                return
            La:
                androidx.core.location.GnssStatusCompat$Callback r2 = r1.mCallback
                r2.onFirstFix(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.PreRGnssStatusTransport.m33x4191f1e(java.util.concurrent.Executor, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.location.GnssStatus.Callback
        public void onSatelliteStatusChanged(android.location.GnssStatus r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.concurrent.Executor r0 = r2.mExecutor
                if (r0 != 0) goto La
                return
            La:
                androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport$$ExternalSyntheticLambda1 r1 = new androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport$$ExternalSyntheticLambda1
                r1.<init>(r2, r0, r3)
                r0.execute(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.PreRGnssStatusTransport.onSatelliteStatusChanged(android.location.GnssStatus):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: lambda$onSatelliteStatusChanged$3$androidx-core-location-LocationManagerCompat$PreRGnssStatusTransport, reason: not valid java name */
        /* synthetic */ void m34xdecf6cdb(java.util.concurrent.Executor r2, android.location.GnssStatus r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.concurrent.Executor r0 = r1.mExecutor
                if (r0 == r2) goto La
                return
            La:
                androidx.core.location.GnssStatusCompat$Callback r2 = r1.mCallback
                androidx.core.location.GnssStatusCompat r3 = androidx.core.location.GnssStatusCompat.wrap(r3)
                r2.onSatelliteStatusChanged(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.PreRGnssStatusTransport.m34xdecf6cdb(java.util.concurrent.Executor, android.location.GnssStatus):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class GpsStatusTransport implements GpsStatus.Listener {
        final GnssStatusCompat.Callback mCallback;
        volatile Executor mExecutor;
        private final LocationManager mLocationManager;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        GpsStatusTransport(android.location.LocationManager r3, androidx.core.location.GnssStatusCompat.Callback r4) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.<init>()
                if (r4 == 0) goto Lc
                r0 = 1
                goto Ld
            Lc:
                r0 = 0
            Ld:
                java.lang.String r1 = "invalid null callback"
                androidx.core.util.Preconditions.checkArgument(r0, r1)
                r2.mLocationManager = r3
                r2.mCallback = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.GpsStatusTransport.<init>(android.location.LocationManager, androidx.core.location.GnssStatusCompat$Callback):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void register(java.util.concurrent.Executor r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.concurrent.Executor r0 = r1.mExecutor
                if (r0 != 0) goto Lb
                r0 = 1
                goto Lc
            Lb:
                r0 = 0
            Lc:
                androidx.core.util.Preconditions.checkState(r0)
                r1.mExecutor = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.GpsStatusTransport.register(java.util.concurrent.Executor):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void unregister() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r1.mExecutor = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.GpsStatusTransport.unregister():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.location.GpsStatus.Listener
        public void onGpsStatusChanged(int r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.concurrent.Executor r0 = r3.mExecutor
                if (r0 != 0) goto La
                return
            La:
                r1 = 1
                if (r4 == r1) goto L4b
                r1 = 2
                if (r4 == r1) goto L42
                r1 = 3
                r2 = 0
                if (r4 == r1) goto L2d
                r1 = 4
                if (r4 == r1) goto L18
                goto L53
            L18:
                android.location.LocationManager r4 = r3.mLocationManager
                android.location.GpsStatus r4 = r4.getGpsStatus(r2)
                if (r4 == 0) goto L53
                androidx.core.location.GnssStatusCompat r4 = androidx.core.location.GnssStatusCompat.wrap(r4)
                androidx.core.location.LocationManagerCompat$GpsStatusTransport$$ExternalSyntheticLambda3 r1 = new androidx.core.location.LocationManagerCompat$GpsStatusTransport$$ExternalSyntheticLambda3
                r1.<init>(r3, r0, r4)
                r0.execute(r1)
                goto L53
            L2d:
                android.location.LocationManager r4 = r3.mLocationManager
                android.location.GpsStatus r4 = r4.getGpsStatus(r2)
                if (r4 == 0) goto L53
                int r4 = r4.getTimeToFirstFix()
                androidx.core.location.LocationManagerCompat$GpsStatusTransport$$ExternalSyntheticLambda2 r1 = new androidx.core.location.LocationManagerCompat$GpsStatusTransport$$ExternalSyntheticLambda2
                r1.<init>(r3, r0, r4)
                r0.execute(r1)
                goto L53
            L42:
                androidx.core.location.LocationManagerCompat$GpsStatusTransport$$ExternalSyntheticLambda1 r4 = new androidx.core.location.LocationManagerCompat$GpsStatusTransport$$ExternalSyntheticLambda1
                r4.<init>(r3, r0)
                r0.execute(r4)
                goto L53
            L4b:
                androidx.core.location.LocationManagerCompat$GpsStatusTransport$$ExternalSyntheticLambda0 r4 = new androidx.core.location.LocationManagerCompat$GpsStatusTransport$$ExternalSyntheticLambda0
                r4.<init>(r3, r0)
                r0.execute(r4)
            L53:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.GpsStatusTransport.onGpsStatusChanged(int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: lambda$onGpsStatusChanged$0$androidx-core-location-LocationManagerCompat$GpsStatusTransport, reason: not valid java name */
        /* synthetic */ void m23x75e92221(java.util.concurrent.Executor r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.concurrent.Executor r0 = r1.mExecutor
                if (r0 == r2) goto La
                return
            La:
                androidx.core.location.GnssStatusCompat$Callback r2 = r1.mCallback
                r2.onStarted()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.GpsStatusTransport.m23x75e92221(java.util.concurrent.Executor):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: lambda$onGpsStatusChanged$1$androidx-core-location-LocationManagerCompat$GpsStatusTransport, reason: not valid java name */
        /* synthetic */ void m24xc3a89a22(java.util.concurrent.Executor r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.concurrent.Executor r0 = r1.mExecutor
                if (r0 == r2) goto La
                return
            La:
                androidx.core.location.GnssStatusCompat$Callback r2 = r1.mCallback
                r2.onStopped()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.GpsStatusTransport.m24xc3a89a22(java.util.concurrent.Executor):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: lambda$onGpsStatusChanged$2$androidx-core-location-LocationManagerCompat$GpsStatusTransport, reason: not valid java name */
        /* synthetic */ void m25x11681223(java.util.concurrent.Executor r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.concurrent.Executor r0 = r1.mExecutor
                if (r0 == r2) goto La
                return
            La:
                androidx.core.location.GnssStatusCompat$Callback r2 = r1.mCallback
                r2.onFirstFix(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.GpsStatusTransport.m25x11681223(java.util.concurrent.Executor, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: lambda$onGpsStatusChanged$3$androidx-core-location-LocationManagerCompat$GpsStatusTransport, reason: not valid java name */
        /* synthetic */ void m26x5f278a24(java.util.concurrent.Executor r2, androidx.core.location.GnssStatusCompat r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.concurrent.Executor r0 = r1.mExecutor
                if (r0 == r2) goto La
                return
            La:
                androidx.core.location.GnssStatusCompat$Callback r2 = r1.mCallback
                r2.onSatelliteStatusChanged(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.GpsStatusTransport.m26x5f278a24(java.util.concurrent.Executor, androidx.core.location.GnssStatusCompat):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class CancellableLocationListener implements LocationListener {
        private Consumer<Location> mConsumer;
        private final Executor mExecutor;
        private final LocationManager mLocationManager;
        private final Handler mTimeoutHandler;
        Runnable mTimeoutRunnable;
        private boolean mTriggered;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.location.LocationListener
        public void onProviderEnabled(java.lang.String r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.CancellableLocationListener.onProviderEnabled(java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.location.LocationListener
        public void onStatusChanged(java.lang.String r2, int r3, android.os.Bundle r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.CancellableLocationListener.onStatusChanged(java.lang.String, int, android.os.Bundle):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        CancellableLocationListener(android.location.LocationManager r2, java.util.concurrent.Executor r3, androidx.core.util.Consumer<android.location.Location> r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.mLocationManager = r2
                r1.mExecutor = r3
                android.os.Handler r2 = new android.os.Handler
                android.os.Looper r3 = android.os.Looper.getMainLooper()
                r2.<init>(r3)
                r1.mTimeoutHandler = r2
                r1.mConsumer = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.CancellableLocationListener.<init>(android.location.LocationManager, java.util.concurrent.Executor, androidx.core.util.Consumer):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void cancel() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                monitor-enter(r1)
                boolean r0 = r1.mTriggered     // Catch: java.lang.Throwable -> L14
                if (r0 == 0) goto Lc
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L14
                return
            Lc:
                r0 = 1
                r1.mTriggered = r0     // Catch: java.lang.Throwable -> L14
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L14
                r1.cleanup()
                return
            L14:
                r0 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L14
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.CancellableLocationListener.cancel():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void startTimeout(long r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                monitor-enter(r2)
                boolean r0 = r2.mTriggered     // Catch: java.lang.Throwable -> L1a
                if (r0 == 0) goto Lc
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L1a
                return
            Lc:
                androidx.core.location.LocationManagerCompat$CancellableLocationListener$$ExternalSyntheticLambda0 r0 = new androidx.core.location.LocationManagerCompat$CancellableLocationListener$$ExternalSyntheticLambda0     // Catch: java.lang.Throwable -> L1a
                r0.<init>(r2)     // Catch: java.lang.Throwable -> L1a
                r2.mTimeoutRunnable = r0     // Catch: java.lang.Throwable -> L1a
                android.os.Handler r1 = r2.mTimeoutHandler     // Catch: java.lang.Throwable -> L1a
                r1.postDelayed(r0, r3)     // Catch: java.lang.Throwable -> L1a
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L1a
                return
            L1a:
                r3 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L1a
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.CancellableLocationListener.startTimeout(long):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: lambda$startTimeout$0$androidx-core-location-LocationManagerCompat$CancellableLocationListener, reason: not valid java name */
        /* synthetic */ void m20x40ccd759() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r2.mTimeoutRunnable = r0
                r1 = r0
                android.location.Location r1 = (android.location.Location) r1
                r2.onLocationChanged(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.CancellableLocationListener.m20x40ccd759():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.location.LocationListener
        public void onProviderDisabled(java.lang.String r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2 = 0
                r0 = r2
                android.location.Location r0 = (android.location.Location) r0
                r1.onLocationChanged(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.CancellableLocationListener.onProviderDisabled(java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.location.LocationListener
        public void onLocationChanged(android.location.Location r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                monitor-enter(r3)
                boolean r0 = r3.mTriggered     // Catch: java.lang.Throwable -> L20
                if (r0 == 0) goto Lc
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L20
                return
            Lc:
                r0 = 1
                r3.mTriggered = r0     // Catch: java.lang.Throwable -> L20
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L20
                androidx.core.util.Consumer<android.location.Location> r0 = r3.mConsumer
                java.util.concurrent.Executor r1 = r3.mExecutor
                androidx.core.location.LocationManagerCompat$CancellableLocationListener$$ExternalSyntheticLambda1 r2 = new androidx.core.location.LocationManagerCompat$CancellableLocationListener$$ExternalSyntheticLambda1
                r2.<init>(r0, r4)
                r1.execute(r2)
                r3.cleanup()
                return
            L20:
                r4 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L20
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.CancellableLocationListener.onLocationChanged(android.location.Location):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ void lambda$onLocationChanged$1(androidx.core.util.Consumer r1, android.location.Location r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.accept(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.CancellableLocationListener.lambda$onLocationChanged$1(androidx.core.util.Consumer, android.location.Location):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void cleanup() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r3.mConsumer = r0
                android.location.LocationManager r1 = r3.mLocationManager
                r1.removeUpdates(r3)
                java.lang.Runnable r1 = r3.mTimeoutRunnable
                if (r1 == 0) goto L18
                android.os.Handler r2 = r3.mTimeoutHandler
                r2.removeCallbacks(r1)
                r3.mTimeoutRunnable = r0
            L18:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.CancellableLocationListener.cleanup():void");
        }
    }

    private static final class InlineHandlerExecutor implements Executor {
        private final Handler mHandler;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        InlineHandlerExecutor(android.os.Handler r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                java.lang.Object r2 = androidx.core.util.Preconditions.checkNotNull(r2)
                android.os.Handler r2 = (android.os.Handler) r2
                r1.mHandler = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.InlineHandlerExecutor.<init>(android.os.Handler):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.util.concurrent.Executor
        public void execute(java.lang.Runnable r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.os.Looper r0 = android.os.Looper.myLooper()
                android.os.Handler r1 = r2.mHandler
                android.os.Looper r1 = r1.getLooper()
                if (r0 != r1) goto L15
                r3.run()
                goto L23
            L15:
                android.os.Handler r0 = r2.mHandler
                java.lang.Object r3 = androidx.core.util.Preconditions.checkNotNull(r3)
                java.lang.Runnable r3 = (java.lang.Runnable) r3
                boolean r3 = r0.post(r3)
                if (r3 == 0) goto L24
            L23:
                return
            L24:
                java.util.concurrent.RejectedExecutionException r3 = new java.util.concurrent.RejectedExecutionException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                android.os.Handler r1 = r2.mHandler
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = " is shutting down"
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                r3.<init>(r0)
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.InlineHandlerExecutor.execute(java.lang.Runnable):void");
        }
    }

    private static class Api31Impl {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Api31Impl() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.Api31Impl.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static boolean hasProvider(android.location.LocationManager r1, java.lang.String r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r1 = r1.hasProvider(r2)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.Api31Impl.hasProvider(android.location.LocationManager, java.lang.String):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void requestLocationUpdates(android.location.LocationManager r1, java.lang.String r2, android.location.LocationRequest r3, java.util.concurrent.Executor r4, android.location.LocationListener r5) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.requestLocationUpdates(r2, r3, r4, r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.Api31Impl.requestLocationUpdates(android.location.LocationManager, java.lang.String, android.location.LocationRequest, java.util.concurrent.Executor, android.location.LocationListener):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static boolean registerGnssMeasurementsCallback(android.location.LocationManager r1, java.util.concurrent.Executor r2, android.location.GnssMeasurementsEvent.Callback r3) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r1 = r1.registerGnssMeasurementsCallback(r2, r3)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.Api31Impl.registerGnssMeasurementsCallback(android.location.LocationManager, java.util.concurrent.Executor, android.location.GnssMeasurementsEvent$Callback):boolean");
        }
    }

    private static class Api30Impl {
        private static Class<?> sLocationRequestClass;
        private static Method sRequestLocationUpdatesExecutorMethod;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Api30Impl() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.Api30Impl.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void getCurrentLocation(android.location.LocationManager r1, java.lang.String r2, android.os.CancellationSignal r3, java.util.concurrent.Executor r4, androidx.core.util.Consumer<android.location.Location> r5) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Objects.requireNonNull(r5)
                androidx.core.location.LocationManagerCompat$Api30Impl$$ExternalSyntheticLambda0 r0 = new androidx.core.location.LocationManagerCompat$Api30Impl$$ExternalSyntheticLambda0
                r0.<init>(r5)
                r1.getCurrentLocation(r2, r3, r4, r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.Api30Impl.getCurrentLocation(android.location.LocationManager, java.lang.String, android.os.CancellationSignal, java.util.concurrent.Executor, androidx.core.util.Consumer):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static boolean tryRequestLocationUpdates(android.location.LocationManager r7, java.lang.String r8, androidx.core.location.LocationRequestCompat r9, java.util.concurrent.Executor r10, androidx.core.location.LocationListenerCompat r11) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = android.os.Build.VERSION.SDK_INT
                r1 = 30
                r2 = 0
                if (r0 < r1) goto L4a
                java.lang.Class<?> r0 = androidx.core.location.LocationManagerCompat.Api30Impl.sLocationRequestClass     // Catch: java.lang.Throwable -> L4a
                if (r0 != 0) goto L18
                java.lang.String r0 = "android.location.LocationRequest"
                java.lang.Class r0 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r0)     // Catch: java.lang.Throwable -> L4a
                androidx.core.location.LocationManagerCompat.Api30Impl.sLocationRequestClass = r0     // Catch: java.lang.Throwable -> L4a
            L18:
                java.lang.reflect.Method r0 = androidx.core.location.LocationManagerCompat.Api30Impl.sRequestLocationUpdatesExecutorMethod     // Catch: java.lang.Throwable -> L4a
                r1 = 1
                if (r0 != 0) goto L3a
                java.lang.Class<android.location.LocationManager> r0 = android.location.LocationManager.class
                java.lang.String r3 = "requestLocationUpdates"
                r4 = 3
                java.lang.Class[] r4 = new java.lang.Class[r4]     // Catch: java.lang.Throwable -> L4a
                java.lang.Class<?> r5 = androidx.core.location.LocationManagerCompat.Api30Impl.sLocationRequestClass     // Catch: java.lang.Throwable -> L4a
                r4[r2] = r5     // Catch: java.lang.Throwable -> L4a
                java.lang.Class<java.util.concurrent.Executor> r5 = java.util.concurrent.Executor.class
                r4[r1] = r5     // Catch: java.lang.Throwable -> L4a
                java.lang.Class<android.location.LocationListener> r5 = android.location.LocationListener.class
                r6 = 2
                r4[r6] = r5     // Catch: java.lang.Throwable -> L4a
                java.lang.reflect.Method r0 = ucu082.y1W6L6.hAAsG3.f6ISi2(r0, r3, r4)     // Catch: java.lang.Throwable -> L4a
                androidx.core.location.LocationManagerCompat.Api30Impl.sRequestLocationUpdatesExecutorMethod = r0     // Catch: java.lang.Throwable -> L4a
                r0.setAccessible(r1)     // Catch: java.lang.Throwable -> L4a
            L3a:
                android.location.LocationRequest r8 = r9.toLocationRequest(r8)     // Catch: java.lang.Throwable -> L4a
                if (r8 == 0) goto L4a
                java.lang.reflect.Method r9 = androidx.core.location.LocationManagerCompat.Api30Impl.sRequestLocationUpdatesExecutorMethod     // Catch: java.lang.Throwable -> L4a
                java.lang.Object[] r8 = new java.lang.Object[]{r8, r10, r11}     // Catch: java.lang.Throwable -> L4a
                r9.invoke(r7, r8)     // Catch: java.lang.Throwable -> L4a
                return r1
            L4a:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.Api30Impl.tryRequestLocationUpdates(android.location.LocationManager, java.lang.String, androidx.core.location.LocationRequestCompat, java.util.concurrent.Executor, androidx.core.location.LocationListenerCompat):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static boolean registerGnssStatusCallback(android.location.LocationManager r1, android.os.Handler r2, java.util.concurrent.Executor r3, androidx.core.location.GnssStatusCompat.Callback r4) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.collection.SimpleArrayMap<java.lang.Object, java.lang.Object> r2 = androidx.core.location.LocationManagerCompat.GnssListenersHolder.sGnssStatusListeners
                monitor-enter(r2)
                androidx.collection.SimpleArrayMap<java.lang.Object, java.lang.Object> r0 = androidx.core.location.LocationManagerCompat.GnssListenersHolder.sGnssStatusListeners     // Catch: java.lang.Throwable -> L28
                java.lang.Object r0 = r0.get(r4)     // Catch: java.lang.Throwable -> L28
                androidx.core.location.LocationManagerCompat$GnssStatusTransport r0 = (androidx.core.location.LocationManagerCompat.GnssStatusTransport) r0     // Catch: java.lang.Throwable -> L28
                if (r0 != 0) goto L17
                androidx.core.location.LocationManagerCompat$GnssStatusTransport r0 = new androidx.core.location.LocationManagerCompat$GnssStatusTransport     // Catch: java.lang.Throwable -> L28
                r0.<init>(r4)     // Catch: java.lang.Throwable -> L28
            L17:
                boolean r1 = r1.registerGnssStatusCallback(r3, r0)     // Catch: java.lang.Throwable -> L28
                if (r1 == 0) goto L25
                androidx.collection.SimpleArrayMap<java.lang.Object, java.lang.Object> r1 = androidx.core.location.LocationManagerCompat.GnssListenersHolder.sGnssStatusListeners     // Catch: java.lang.Throwable -> L28
                r1.put(r4, r0)     // Catch: java.lang.Throwable -> L28
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L28
                r1 = 1
                return r1
            L25:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L28
                r1 = 0
                return r1
            L28:
                r1 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L28
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.Api30Impl.registerGnssStatusCallback(android.location.LocationManager, android.os.Handler, java.util.concurrent.Executor, androidx.core.location.GnssStatusCompat$Callback):boolean");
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.Api28Impl.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static boolean isLocationEnabled(android.location.LocationManager r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r1 = r1.isLocationEnabled()
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.Api28Impl.isLocationEnabled(android.location.LocationManager):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static java.lang.String getGnssHardwareModelName(android.location.LocationManager r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r1 = r1.getGnssHardwareModelName()
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.Api28Impl.getGnssHardwareModelName(android.location.LocationManager):java.lang.String");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static int getGnssYearOfHardware(android.location.LocationManager r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r1 = r1.getGnssYearOfHardware()
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.Api28Impl.getGnssYearOfHardware(android.location.LocationManager):int");
        }
    }

    static class Api19Impl {
        private static Class<?> sLocationRequestClass;
        private static Method sRequestLocationUpdatesLooperMethod;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Api19Impl() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.Api19Impl.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static boolean tryRequestLocationUpdates(android.location.LocationManager r7, java.lang.String r8, androidx.core.location.LocationRequestCompat r9, androidx.core.location.LocationManagerCompat.LocationListenerTransport r10) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                java.lang.Class<?> r1 = androidx.core.location.LocationManagerCompat.Api19Impl.sLocationRequestClass     // Catch: java.lang.Throwable -> L52
                if (r1 != 0) goto L12
                java.lang.String r1 = "android.location.LocationRequest"
                java.lang.Class r1 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r1)     // Catch: java.lang.Throwable -> L52
                androidx.core.location.LocationManagerCompat.Api19Impl.sLocationRequestClass = r1     // Catch: java.lang.Throwable -> L52
            L12:
                java.lang.reflect.Method r1 = androidx.core.location.LocationManagerCompat.Api19Impl.sRequestLocationUpdatesLooperMethod     // Catch: java.lang.Throwable -> L52
                r2 = 1
                if (r1 != 0) goto L34
                java.lang.Class<android.location.LocationManager> r1 = android.location.LocationManager.class
                java.lang.String r3 = "requestLocationUpdates"
                r4 = 3
                java.lang.Class[] r4 = new java.lang.Class[r4]     // Catch: java.lang.Throwable -> L52
                java.lang.Class<?> r5 = androidx.core.location.LocationManagerCompat.Api19Impl.sLocationRequestClass     // Catch: java.lang.Throwable -> L52
                r4[r0] = r5     // Catch: java.lang.Throwable -> L52
                java.lang.Class<android.location.LocationListener> r5 = android.location.LocationListener.class
                r4[r2] = r5     // Catch: java.lang.Throwable -> L52
                java.lang.Class<android.os.Looper> r5 = android.os.Looper.class
                r6 = 2
                r4[r6] = r5     // Catch: java.lang.Throwable -> L52
                java.lang.reflect.Method r1 = ucu082.y1W6L6.hAAsG3.f6ISi2(r1, r3, r4)     // Catch: java.lang.Throwable -> L52
                androidx.core.location.LocationManagerCompat.Api19Impl.sRequestLocationUpdatesLooperMethod = r1     // Catch: java.lang.Throwable -> L52
                r1.setAccessible(r2)     // Catch: java.lang.Throwable -> L52
            L34:
                android.location.LocationRequest r8 = r9.toLocationRequest(r8)     // Catch: java.lang.Throwable -> L52
                if (r8 == 0) goto L52
                java.util.WeakHashMap<androidx.core.location.LocationManagerCompat$LocationListenerKey, java.lang.ref.WeakReference<androidx.core.location.LocationManagerCompat$LocationListenerTransport>> r9 = androidx.core.location.LocationManagerCompat.sLocationListeners     // Catch: java.lang.Throwable -> L52
                monitor-enter(r9)     // Catch: java.lang.Throwable -> L52
                java.lang.reflect.Method r1 = androidx.core.location.LocationManagerCompat.Api19Impl.sRequestLocationUpdatesLooperMethod     // Catch: java.lang.Throwable -> L4f
                android.os.Looper r3 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L4f
                java.lang.Object[] r8 = new java.lang.Object[]{r8, r10, r3}     // Catch: java.lang.Throwable -> L4f
                r1.invoke(r7, r8)     // Catch: java.lang.Throwable -> L4f
                androidx.core.location.LocationManagerCompat.registerLocationListenerTransport(r7, r10)     // Catch: java.lang.Throwable -> L4f
                monitor-exit(r9)     // Catch: java.lang.Throwable -> L4f
                return r2
            L4f:
                r7 = move-exception
                monitor-exit(r9)     // Catch: java.lang.Throwable -> L4f
                throw r7     // Catch: java.lang.Throwable -> L52 java.lang.Throwable -> L52 java.lang.Throwable -> L52 java.lang.Throwable -> L52 java.lang.Throwable -> L52
            L52:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.Api19Impl.tryRequestLocationUpdates(android.location.LocationManager, java.lang.String, androidx.core.location.LocationRequestCompat, androidx.core.location.LocationManagerCompat$LocationListenerTransport):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static boolean tryRequestLocationUpdates(android.location.LocationManager r7, java.lang.String r8, androidx.core.location.LocationRequestCompat r9, androidx.core.location.LocationListenerCompat r10, android.os.Looper r11) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                java.lang.Class<?> r1 = androidx.core.location.LocationManagerCompat.Api19Impl.sLocationRequestClass     // Catch: java.lang.Throwable -> L44
                if (r1 != 0) goto L12
                java.lang.String r1 = "android.location.LocationRequest"
                java.lang.Class r1 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r1)     // Catch: java.lang.Throwable -> L44
                androidx.core.location.LocationManagerCompat.Api19Impl.sLocationRequestClass = r1     // Catch: java.lang.Throwable -> L44
            L12:
                java.lang.reflect.Method r1 = androidx.core.location.LocationManagerCompat.Api19Impl.sRequestLocationUpdatesLooperMethod     // Catch: java.lang.Throwable -> L44
                r2 = 1
                if (r1 != 0) goto L34
                java.lang.Class<android.location.LocationManager> r1 = android.location.LocationManager.class
                java.lang.String r3 = "requestLocationUpdates"
                r4 = 3
                java.lang.Class[] r4 = new java.lang.Class[r4]     // Catch: java.lang.Throwable -> L44
                java.lang.Class<?> r5 = androidx.core.location.LocationManagerCompat.Api19Impl.sLocationRequestClass     // Catch: java.lang.Throwable -> L44
                r4[r0] = r5     // Catch: java.lang.Throwable -> L44
                java.lang.Class<android.location.LocationListener> r5 = android.location.LocationListener.class
                r4[r2] = r5     // Catch: java.lang.Throwable -> L44
                java.lang.Class<android.os.Looper> r5 = android.os.Looper.class
                r6 = 2
                r4[r6] = r5     // Catch: java.lang.Throwable -> L44
                java.lang.reflect.Method r1 = ucu082.y1W6L6.hAAsG3.f6ISi2(r1, r3, r4)     // Catch: java.lang.Throwable -> L44
                androidx.core.location.LocationManagerCompat.Api19Impl.sRequestLocationUpdatesLooperMethod = r1     // Catch: java.lang.Throwable -> L44
                r1.setAccessible(r2)     // Catch: java.lang.Throwable -> L44
            L34:
                android.location.LocationRequest r8 = r9.toLocationRequest(r8)     // Catch: java.lang.Throwable -> L44
                if (r8 == 0) goto L44
                java.lang.reflect.Method r9 = androidx.core.location.LocationManagerCompat.Api19Impl.sRequestLocationUpdatesLooperMethod     // Catch: java.lang.Throwable -> L44
                java.lang.Object[] r8 = new java.lang.Object[]{r8, r10, r11}     // Catch: java.lang.Throwable -> L44
                r9.invoke(r7, r8)     // Catch: java.lang.Throwable -> L44
                return r2
            L44:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.Api19Impl.tryRequestLocationUpdates(android.location.LocationManager, java.lang.String, androidx.core.location.LocationRequestCompat, androidx.core.location.LocationListenerCompat, android.os.Looper):boolean");
        }
    }

    static class Api24Impl {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Api24Impl() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.Api24Impl.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static boolean registerGnssMeasurementsCallback(android.location.LocationManager r1, android.location.GnssMeasurementsEvent.Callback r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r1 = r1.registerGnssMeasurementsCallback(r2)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.Api24Impl.registerGnssMeasurementsCallback(android.location.LocationManager, android.location.GnssMeasurementsEvent$Callback):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static boolean registerGnssMeasurementsCallback(android.location.LocationManager r1, android.location.GnssMeasurementsEvent.Callback r2, android.os.Handler r3) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r1 = r1.registerGnssMeasurementsCallback(r2, r3)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.Api24Impl.registerGnssMeasurementsCallback(android.location.LocationManager, android.location.GnssMeasurementsEvent$Callback, android.os.Handler):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void unregisterGnssMeasurementsCallback(android.location.LocationManager r1, android.location.GnssMeasurementsEvent.Callback r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.unregisterGnssMeasurementsCallback(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.Api24Impl.unregisterGnssMeasurementsCallback(android.location.LocationManager, android.location.GnssMeasurementsEvent$Callback):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static boolean registerGnssStatusCallback(android.location.LocationManager r4, android.os.Handler r5, java.util.concurrent.Executor r6, androidx.core.location.GnssStatusCompat.Callback r7) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1
                r1 = 0
                if (r5 == 0) goto Lb
                r2 = r0
                goto Lc
            Lb:
                r2 = r1
            Lc:
                androidx.core.util.Preconditions.checkArgument(r2)
                androidx.collection.SimpleArrayMap<java.lang.Object, java.lang.Object> r2 = androidx.core.location.LocationManagerCompat.GnssListenersHolder.sGnssStatusListeners
                monitor-enter(r2)
                androidx.collection.SimpleArrayMap<java.lang.Object, java.lang.Object> r3 = androidx.core.location.LocationManagerCompat.GnssListenersHolder.sGnssStatusListeners     // Catch: java.lang.Throwable -> L37
                java.lang.Object r3 = r3.get(r7)     // Catch: java.lang.Throwable -> L37
                androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport r3 = (androidx.core.location.LocationManagerCompat.PreRGnssStatusTransport) r3     // Catch: java.lang.Throwable -> L37
                if (r3 != 0) goto L22
                androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport r3 = new androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport     // Catch: java.lang.Throwable -> L37
                r3.<init>(r7)     // Catch: java.lang.Throwable -> L37
                goto L25
            L22:
                r3.unregister()     // Catch: java.lang.Throwable -> L37
            L25:
                r3.register(r6)     // Catch: java.lang.Throwable -> L37
                boolean r4 = r4.registerGnssStatusCallback(r3, r5)     // Catch: java.lang.Throwable -> L37
                if (r4 == 0) goto L35
                androidx.collection.SimpleArrayMap<java.lang.Object, java.lang.Object> r4 = androidx.core.location.LocationManagerCompat.GnssListenersHolder.sGnssStatusListeners     // Catch: java.lang.Throwable -> L37
                r4.put(r7, r3)     // Catch: java.lang.Throwable -> L37
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L37
                return r0
            L35:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L37
                return r1
            L37:
                r4 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L37
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.Api24Impl.registerGnssStatusCallback(android.location.LocationManager, android.os.Handler, java.util.concurrent.Executor, androidx.core.location.GnssStatusCompat$Callback):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void unregisterGnssStatusCallback(android.location.LocationManager r1, java.lang.Object r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r2 instanceof androidx.core.location.LocationManagerCompat.PreRGnssStatusTransport
                if (r0 == 0) goto Lf
                r0 = r2
                androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport r0 = (androidx.core.location.LocationManagerCompat.PreRGnssStatusTransport) r0
                r0.unregister()
            Lf:
                android.location.GnssStatus$Callback r2 = (android.location.GnssStatus.Callback) r2
                r1.unregisterGnssStatusCallback(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.location.LocationManagerCompat.Api24Impl.unregisterGnssStatusCallback(android.location.LocationManager, java.lang.Object):void");
        }
    }
}
