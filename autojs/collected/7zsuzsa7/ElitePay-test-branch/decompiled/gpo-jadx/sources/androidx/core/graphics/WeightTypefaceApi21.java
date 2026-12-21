package androidx.core.graphics;

import android.graphics.Typeface;
import android.util.SparseArray;
import androidx.collection.LongSparseArray;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
final class WeightTypefaceApi21 {
    private static final String NATIVE_CREATE_FROM_TYPEFACE_METHOD = "nativeCreateFromTypeface";
    private static final String NATIVE_CREATE_WEIGHT_ALIAS_METHOD = "nativeCreateWeightAlias";
    private static final String NATIVE_INSTANCE_FIELD = "native_instance";
    private static final String TAG = "WeightTypeface";
    private static final Constructor<Typeface> sConstructor;
    private static final Method sNativeCreateFromTypeface;
    private static final Method sNativeCreateWeightAlias;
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
            java.lang.Class<android.graphics.Typeface> r0 = android.graphics.Typeface.class
            java.lang.String r1 = "native_instance"
            java.lang.reflect.Field r0 = r0.getDeclaredField(r1)     // Catch: java.lang.NoSuchMethodException -> L4a java.lang.NoSuchFieldException -> L4c
            java.lang.Class<android.graphics.Typeface> r1 = android.graphics.Typeface.class
            java.lang.String r2 = "nativeCreateFromTypeface"
            r3 = 2
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch: java.lang.NoSuchMethodException -> L4a java.lang.NoSuchFieldException -> L4c
            java.lang.Class r5 = java.lang.Long.TYPE     // Catch: java.lang.NoSuchMethodException -> L4a java.lang.NoSuchFieldException -> L4c
            r6 = 0
            r4[r6] = r5     // Catch: java.lang.NoSuchMethodException -> L4a java.lang.NoSuchFieldException -> L4c
            java.lang.Class r5 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchMethodException -> L4a java.lang.NoSuchFieldException -> L4c
            r7 = 1
            r4[r7] = r5     // Catch: java.lang.NoSuchMethodException -> L4a java.lang.NoSuchFieldException -> L4c
            java.lang.reflect.Method r1 = ucu082.y1W6L6.hAAsG3.f6ISi2(r1, r2, r4)     // Catch: java.lang.NoSuchMethodException -> L4a java.lang.NoSuchFieldException -> L4c
            r1.setAccessible(r7)     // Catch: java.lang.NoSuchMethodException -> L4a java.lang.NoSuchFieldException -> L4c
            java.lang.Class<android.graphics.Typeface> r2 = android.graphics.Typeface.class
            java.lang.String r4 = "nativeCreateWeightAlias"
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch: java.lang.NoSuchMethodException -> L4a java.lang.NoSuchFieldException -> L4c
            java.lang.Class r5 = java.lang.Long.TYPE     // Catch: java.lang.NoSuchMethodException -> L4a java.lang.NoSuchFieldException -> L4c
            r3[r6] = r5     // Catch: java.lang.NoSuchMethodException -> L4a java.lang.NoSuchFieldException -> L4c
            java.lang.Class r5 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchMethodException -> L4a java.lang.NoSuchFieldException -> L4c
            r3[r7] = r5     // Catch: java.lang.NoSuchMethodException -> L4a java.lang.NoSuchFieldException -> L4c
            java.lang.reflect.Method r2 = ucu082.y1W6L6.hAAsG3.f6ISi2(r2, r4, r3)     // Catch: java.lang.NoSuchMethodException -> L4a java.lang.NoSuchFieldException -> L4c
            r2.setAccessible(r7)     // Catch: java.lang.NoSuchMethodException -> L4a java.lang.NoSuchFieldException -> L4c
            java.lang.Class<android.graphics.Typeface> r3 = android.graphics.Typeface.class
            java.lang.Class[] r4 = new java.lang.Class[r7]     // Catch: java.lang.NoSuchMethodException -> L4a java.lang.NoSuchFieldException -> L4c
            java.lang.Class r5 = java.lang.Long.TYPE     // Catch: java.lang.NoSuchMethodException -> L4a java.lang.NoSuchFieldException -> L4c
            r4[r6] = r5     // Catch: java.lang.NoSuchMethodException -> L4a java.lang.NoSuchFieldException -> L4c
            java.lang.reflect.Constructor r3 = r3.getDeclaredConstructor(r4)     // Catch: java.lang.NoSuchMethodException -> L4a java.lang.NoSuchFieldException -> L4c
            r3.setAccessible(r7)     // Catch: java.lang.NoSuchMethodException -> L4a java.lang.NoSuchFieldException -> L4c
            goto L5e
        L4a:
            r0 = move-exception
            goto L4d
        L4c:
            r0 = move-exception
        L4d:
            java.lang.Class r1 = r0.getClass()
            java.lang.String r1 = r1.getName()
            java.lang.String r2 = "WeightTypeface"
            android.util.Log.e(r2, r1, r0)
            r0 = 0
            r1 = r0
            r2 = r1
            r3 = r2
        L5e:
            androidx.core.graphics.WeightTypefaceApi21.sNativeInstance = r0
            androidx.core.graphics.WeightTypefaceApi21.sNativeCreateFromTypeface = r1
            androidx.core.graphics.WeightTypefaceApi21.sNativeCreateWeightAlias = r2
            androidx.core.graphics.WeightTypefaceApi21.sConstructor = r3
            androidx.collection.LongSparseArray r0 = new androidx.collection.LongSparseArray
            r1 = 3
            r0.<init>(r1)
            androidx.core.graphics.WeightTypefaceApi21.sWeightTypefaceCache = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            androidx.core.graphics.WeightTypefaceApi21.sWeightCacheLock = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.WeightTypefaceApi21.<clinit>():void");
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
            java.lang.reflect.Field r0 = androidx.core.graphics.WeightTypefaceApi21.sNativeInstance
            if (r0 == 0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.WeightTypefaceApi21.isPrivateApiAvailable():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static android.graphics.Typeface createWeightStyle(android.graphics.Typeface r7, int r8, boolean r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = isPrivateApiAvailable()
            if (r0 != 0) goto Ld
            r7 = 0
            return r7
        Ld:
            int r0 = r8 << 1
            r0 = r0 | r9
            java.lang.Object r1 = androidx.core.graphics.WeightTypefaceApi21.sWeightCacheLock
            monitor-enter(r1)
            long r2 = getNativeInstance(r7)     // Catch: java.lang.Throwable -> L51
            androidx.collection.LongSparseArray<android.util.SparseArray<android.graphics.Typeface>> r4 = androidx.core.graphics.WeightTypefaceApi21.sWeightTypefaceCache     // Catch: java.lang.Throwable -> L51
            java.lang.Object r5 = r4.get(r2)     // Catch: java.lang.Throwable -> L51
            android.util.SparseArray r5 = (android.util.SparseArray) r5     // Catch: java.lang.Throwable -> L51
            if (r5 != 0) goto L2b
            android.util.SparseArray r5 = new android.util.SparseArray     // Catch: java.lang.Throwable -> L51
            r6 = 4
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L51
            r4.put(r2, r5)     // Catch: java.lang.Throwable -> L51
            goto L35
        L2b:
            java.lang.Object r4 = r5.get(r0)     // Catch: java.lang.Throwable -> L51
            android.graphics.Typeface r4 = (android.graphics.Typeface) r4     // Catch: java.lang.Throwable -> L51
            if (r4 == 0) goto L35
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L51
            return r4
        L35:
            boolean r7 = r7.isItalic()     // Catch: java.lang.Throwable -> L51
            if (r9 != r7) goto L44
            long r7 = nativeCreateWeightAlias(r2, r8)     // Catch: java.lang.Throwable -> L51
            android.graphics.Typeface r7 = create(r7)     // Catch: java.lang.Throwable -> L51
            goto L4c
        L44:
            long r7 = nativeCreateFromTypefaceWithExactStyle(r2, r8, r9)     // Catch: java.lang.Throwable -> L51
            android.graphics.Typeface r7 = create(r7)     // Catch: java.lang.Throwable -> L51
        L4c:
            r5.put(r0, r7)     // Catch: java.lang.Throwable -> L51
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L51
            return r7
        L51:
            r7 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L51
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.WeightTypefaceApi21.createWeightStyle(android.graphics.Typeface, int, boolean):android.graphics.Typeface");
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
            java.lang.reflect.Field r0 = androidx.core.graphics.WeightTypefaceApi21.sNativeInstance     // Catch: java.lang.IllegalAccessException -> Lc
            long r0 = r0.getLong(r2)     // Catch: java.lang.IllegalAccessException -> Lc
            return r0
        Lc:
            r2 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.WeightTypefaceApi21.getNativeInstance(android.graphics.Typeface):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static long nativeCreateFromTypefaceWithExactStyle(long r2, int r4, boolean r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r5 == 0) goto L9
            r5 = 2
            goto La
        L9:
            r5 = 0
        La:
            java.lang.reflect.Method r0 = androidx.core.graphics.WeightTypefaceApi21.sNativeCreateFromTypeface     // Catch: java.lang.reflect.InvocationTargetException -> L3c java.lang.IllegalAccessException -> L43
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.reflect.InvocationTargetException -> L3c java.lang.IllegalAccessException -> L43
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.reflect.InvocationTargetException -> L3c java.lang.IllegalAccessException -> L43
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}     // Catch: java.lang.reflect.InvocationTargetException -> L3c java.lang.IllegalAccessException -> L43
            r3 = 0
            java.lang.Object r2 = r0.invoke(r3, r2)     // Catch: java.lang.reflect.InvocationTargetException -> L3c java.lang.IllegalAccessException -> L43
            java.lang.Long r2 = (java.lang.Long) r2     // Catch: java.lang.reflect.InvocationTargetException -> L3c java.lang.IllegalAccessException -> L43
            long r0 = r2.longValue()     // Catch: java.lang.reflect.InvocationTargetException -> L3c java.lang.IllegalAccessException -> L43
            java.lang.reflect.Method r2 = androidx.core.graphics.WeightTypefaceApi21.sNativeCreateWeightAlias     // Catch: java.lang.reflect.InvocationTargetException -> L3c java.lang.IllegalAccessException -> L43
            java.lang.Long r5 = java.lang.Long.valueOf(r0)     // Catch: java.lang.reflect.InvocationTargetException -> L3c java.lang.IllegalAccessException -> L43
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.reflect.InvocationTargetException -> L3c java.lang.IllegalAccessException -> L43
            java.lang.Object[] r4 = new java.lang.Object[]{r5, r4}     // Catch: java.lang.reflect.InvocationTargetException -> L3c java.lang.IllegalAccessException -> L43
            java.lang.Object r2 = r2.invoke(r3, r4)     // Catch: java.lang.reflect.InvocationTargetException -> L3c java.lang.IllegalAccessException -> L43
            java.lang.Long r2 = (java.lang.Long) r2     // Catch: java.lang.reflect.InvocationTargetException -> L3c java.lang.IllegalAccessException -> L43
            long r2 = r2.longValue()     // Catch: java.lang.reflect.InvocationTargetException -> L3c java.lang.IllegalAccessException -> L43
            return r2
        L3c:
            r2 = move-exception
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            r3.<init>(r2)
            throw r3
        L43:
            r2 = move-exception
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            r3.<init>(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.WeightTypefaceApi21.nativeCreateFromTypefaceWithExactStyle(long, int, boolean):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static long nativeCreateWeightAlias(long r1, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.reflect.Method r0 = androidx.core.graphics.WeightTypefaceApi21.sNativeCreateWeightAlias     // Catch: java.lang.reflect.InvocationTargetException -> L1f java.lang.IllegalAccessException -> L26
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.reflect.InvocationTargetException -> L1f java.lang.IllegalAccessException -> L26
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.reflect.InvocationTargetException -> L1f java.lang.IllegalAccessException -> L26
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}     // Catch: java.lang.reflect.InvocationTargetException -> L1f java.lang.IllegalAccessException -> L26
            r2 = 0
            java.lang.Object r1 = r0.invoke(r2, r1)     // Catch: java.lang.reflect.InvocationTargetException -> L1f java.lang.IllegalAccessException -> L26
            java.lang.Long r1 = (java.lang.Long) r1     // Catch: java.lang.reflect.InvocationTargetException -> L1f java.lang.IllegalAccessException -> L26
            long r1 = r1.longValue()     // Catch: java.lang.reflect.InvocationTargetException -> L1f java.lang.IllegalAccessException -> L26
            return r1
        L1f:
            r1 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            r2.<init>(r1)
            throw r2
        L26:
            r1 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            r2.<init>(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.WeightTypefaceApi21.nativeCreateWeightAlias(long, int):long");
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
            java.lang.reflect.Constructor<android.graphics.Typeface> r1 = androidx.core.graphics.WeightTypefaceApi21.sConstructor     // Catch: java.lang.Throwable -> L17
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L17
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.Throwable -> L17
            java.lang.Object r2 = r1.newInstance(r2)     // Catch: java.lang.Throwable -> L17
            android.graphics.Typeface r2 = (android.graphics.Typeface) r2     // Catch: java.lang.Throwable -> L17
            return r2
        L17:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.WeightTypefaceApi21.create(long):android.graphics.Typeface");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private WeightTypefaceApi21() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.WeightTypefaceApi21.<init>():void");
    }
}
