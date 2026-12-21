package androidx.core.graphics;

import android.graphics.Typeface;
import android.util.SparseArray;
import androidx.collection.LongSparseArray;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
final class WeightTypefaceApi26 {
    private static final String NATIVE_CREATE_FROM_TYPEFACE_WITH_EXACT_STYLE_METHOD = "nativeCreateFromTypefaceWithExactStyle";
    private static final String NATIVE_INSTANCE_FIELD = "native_instance";
    private static final String TAG = "WeightTypeface";
    private static final Constructor<Typeface> sConstructor;
    private static final Method sNativeCreateFromTypefaceWithExactStyle;
    private static final Field sNativeInstance;
    private static final Object sWeightCacheLock;
    private static final LongSparseArray<SparseArray<Typeface>> sWeightTypefaceCache;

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
            r0 = 3
            java.lang.Class<android.graphics.Typeface> r1 = android.graphics.Typeface.class
            java.lang.String r2 = "native_instance"
            java.lang.reflect.Field r1 = r1.getDeclaredField(r2)     // Catch: java.lang.NoSuchMethodException -> L3a java.lang.NoSuchFieldException -> L3c
            java.lang.Class<android.graphics.Typeface> r2 = android.graphics.Typeface.class
            java.lang.String r3 = "nativeCreateFromTypefaceWithExactStyle"
            java.lang.Class[] r4 = new java.lang.Class[r0]     // Catch: java.lang.NoSuchMethodException -> L3a java.lang.NoSuchFieldException -> L3c
            java.lang.Class r5 = java.lang.Long.TYPE     // Catch: java.lang.NoSuchMethodException -> L3a java.lang.NoSuchFieldException -> L3c
            r6 = 0
            r4[r6] = r5     // Catch: java.lang.NoSuchMethodException -> L3a java.lang.NoSuchFieldException -> L3c
            java.lang.Class r5 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchMethodException -> L3a java.lang.NoSuchFieldException -> L3c
            r7 = 1
            r4[r7] = r5     // Catch: java.lang.NoSuchMethodException -> L3a java.lang.NoSuchFieldException -> L3c
            java.lang.Class r5 = java.lang.Boolean.TYPE     // Catch: java.lang.NoSuchMethodException -> L3a java.lang.NoSuchFieldException -> L3c
            r8 = 2
            r4[r8] = r5     // Catch: java.lang.NoSuchMethodException -> L3a java.lang.NoSuchFieldException -> L3c
            java.lang.reflect.Method r2 = ucu082.y1W6L6.hAAsG3.f6ISi2(r2, r3, r4)     // Catch: java.lang.NoSuchMethodException -> L3a java.lang.NoSuchFieldException -> L3c
            r2.setAccessible(r7)     // Catch: java.lang.NoSuchMethodException -> L3a java.lang.NoSuchFieldException -> L3c
            java.lang.Class<android.graphics.Typeface> r3 = android.graphics.Typeface.class
            java.lang.Class[] r4 = new java.lang.Class[r7]     // Catch: java.lang.NoSuchMethodException -> L3a java.lang.NoSuchFieldException -> L3c
            java.lang.Class r5 = java.lang.Long.TYPE     // Catch: java.lang.NoSuchMethodException -> L3a java.lang.NoSuchFieldException -> L3c
            r4[r6] = r5     // Catch: java.lang.NoSuchMethodException -> L3a java.lang.NoSuchFieldException -> L3c
            java.lang.reflect.Constructor r3 = r3.getDeclaredConstructor(r4)     // Catch: java.lang.NoSuchMethodException -> L3a java.lang.NoSuchFieldException -> L3c
            r3.setAccessible(r7)     // Catch: java.lang.NoSuchMethodException -> L3a java.lang.NoSuchFieldException -> L3c
            goto L4d
        L3a:
            r1 = move-exception
            goto L3d
        L3c:
            r1 = move-exception
        L3d:
            java.lang.Class r2 = r1.getClass()
            java.lang.String r2 = r2.getName()
            java.lang.String r3 = "WeightTypeface"
            android.util.Log.e(r3, r2, r1)
            r1 = 0
            r2 = r1
            r3 = r2
        L4d:
            androidx.core.graphics.WeightTypefaceApi26.sNativeInstance = r1
            androidx.core.graphics.WeightTypefaceApi26.sNativeCreateFromTypefaceWithExactStyle = r2
            androidx.core.graphics.WeightTypefaceApi26.sConstructor = r3
            androidx.collection.LongSparseArray r1 = new androidx.collection.LongSparseArray
            r1.<init>(r0)
            androidx.core.graphics.WeightTypefaceApi26.sWeightTypefaceCache = r1
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            androidx.core.graphics.WeightTypefaceApi26.sWeightCacheLock = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.WeightTypefaceApi26.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isPrivateApiAvailable() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.reflect.Field r0 = androidx.core.graphics.WeightTypefaceApi26.sNativeInstance
            if (r0 == 0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.WeightTypefaceApi26.isPrivateApiAvailable():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static android.graphics.Typeface createWeightStyle(android.graphics.Typeface r6, int r7, boolean r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = isPrivateApiAvailable()
            if (r0 != 0) goto Ld
            r6 = 0
            return r6
        Ld:
            int r0 = r7 << 1
            r0 = r0 | r8
            java.lang.Object r1 = androidx.core.graphics.WeightTypefaceApi26.sWeightCacheLock
            monitor-enter(r1)
            long r2 = getNativeInstance(r6)     // Catch: java.lang.Throwable -> L42
            androidx.collection.LongSparseArray<android.util.SparseArray<android.graphics.Typeface>> r6 = androidx.core.graphics.WeightTypefaceApi26.sWeightTypefaceCache     // Catch: java.lang.Throwable -> L42
            java.lang.Object r4 = r6.get(r2)     // Catch: java.lang.Throwable -> L42
            android.util.SparseArray r4 = (android.util.SparseArray) r4     // Catch: java.lang.Throwable -> L42
            if (r4 != 0) goto L2b
            android.util.SparseArray r4 = new android.util.SparseArray     // Catch: java.lang.Throwable -> L42
            r5 = 4
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L42
            r6.put(r2, r4)     // Catch: java.lang.Throwable -> L42
            goto L35
        L2b:
            java.lang.Object r6 = r4.get(r0)     // Catch: java.lang.Throwable -> L42
            android.graphics.Typeface r6 = (android.graphics.Typeface) r6     // Catch: java.lang.Throwable -> L42
            if (r6 == 0) goto L35
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L42
            return r6
        L35:
            long r6 = nativeCreateFromTypefaceWithExactStyle(r2, r7, r8)     // Catch: java.lang.Throwable -> L42
            android.graphics.Typeface r6 = create(r6)     // Catch: java.lang.Throwable -> L42
            r4.put(r0, r6)     // Catch: java.lang.Throwable -> L42
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L42
            return r6
        L42:
            r6 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L42
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.WeightTypefaceApi26.createWeightStyle(android.graphics.Typeface, int, boolean):android.graphics.Typeface");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static long getNativeInstance(android.graphics.Typeface r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.reflect.Field r0 = androidx.core.graphics.WeightTypefaceApi26.sNativeInstance     // Catch: java.lang.IllegalAccessException -> Lc
            long r0 = r0.getLong(r2)     // Catch: java.lang.IllegalAccessException -> Lc
            return r0
        Lc:
            r2 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.WeightTypefaceApi26.getNativeInstance(android.graphics.Typeface):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static long nativeCreateFromTypefaceWithExactStyle(long r1, int r3, boolean r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.reflect.Method r0 = androidx.core.graphics.WeightTypefaceApi26.sNativeCreateFromTypefaceWithExactStyle     // Catch: java.lang.reflect.InvocationTargetException -> L23 java.lang.IllegalAccessException -> L2a
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.reflect.InvocationTargetException -> L23 java.lang.IllegalAccessException -> L2a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.reflect.InvocationTargetException -> L23 java.lang.IllegalAccessException -> L2a
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.reflect.InvocationTargetException -> L23 java.lang.IllegalAccessException -> L2a
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2, r3}     // Catch: java.lang.reflect.InvocationTargetException -> L23 java.lang.IllegalAccessException -> L2a
            r2 = 0
            java.lang.Object r1 = r0.invoke(r2, r1)     // Catch: java.lang.reflect.InvocationTargetException -> L23 java.lang.IllegalAccessException -> L2a
            java.lang.Long r1 = (java.lang.Long) r1     // Catch: java.lang.reflect.InvocationTargetException -> L23 java.lang.IllegalAccessException -> L2a
            long r1 = r1.longValue()     // Catch: java.lang.reflect.InvocationTargetException -> L23 java.lang.IllegalAccessException -> L2a
            return r1
        L23:
            r1 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            r2.<init>(r1)
            throw r2
        L2a:
            r1 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            r2.<init>(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.WeightTypefaceApi26.nativeCreateFromTypefaceWithExactStyle(long, int, boolean):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static android.graphics.Typeface create(long r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.reflect.Constructor<android.graphics.Typeface> r1 = androidx.core.graphics.WeightTypefaceApi26.sConstructor     // Catch: java.lang.Throwable -> L17
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L17
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.Throwable -> L17
            java.lang.Object r2 = r1.newInstance(r2)     // Catch: java.lang.Throwable -> L17
            android.graphics.Typeface r2 = (android.graphics.Typeface) r2     // Catch: java.lang.Throwable -> L17
            return r2
        L17:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.WeightTypefaceApi26.create(long):android.graphics.Typeface");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private WeightTypefaceApi26() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.WeightTypefaceApi26.<init>():void");
    }
}
