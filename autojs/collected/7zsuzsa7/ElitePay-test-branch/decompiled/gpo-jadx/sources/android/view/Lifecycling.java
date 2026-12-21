package android.view;

import java.lang.reflect.Constructor;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: Lifecycling.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\b\u0010\tJ%\u0010\f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0005\u0018\u00010\u00042\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\u00020\u00122\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u00020\u00152\f\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001b\u001a\u00020\u00122\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0004\b\u001b\u0010\u0014R\u0014\u0010\u001c\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR$\u0010 \u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n\u0012\u0004\u0012\u00020\u00120\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R2\u0010#\u001a \u0012\b\u0012\u0006\u0012\u0002\b\u00030\n\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00040\"0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!¨\u0006$"}, d2 = {"Landroidx/lifecycle/Lifecycling;", "", "<init>", "()V", "Ljava/lang/reflect/Constructor;", "Landroidx/lifecycle/GeneratedAdapter;", "constructor", "object", "createGeneratedAdapter", "(Ljava/lang/reflect/Constructor;Ljava/lang/Object;)Landroidx/lifecycle/GeneratedAdapter;", "Ljava/lang/Class;", "klass", "generatedConstructor", "(Ljava/lang/Class;)Ljava/lang/reflect/Constructor;", "", "className", "getAdapterName", "(Ljava/lang/String;)Ljava/lang/String;", "", "getObserverConstructorType", "(Ljava/lang/Class;)I", "", "isLifecycleParent", "(Ljava/lang/Class;)Z", "Landroidx/lifecycle/LifecycleEventObserver;", "lifecycleEventObserver", "(Ljava/lang/Object;)Landroidx/lifecycle/LifecycleEventObserver;", "resolveObserverCallbackType", "GENERATED_CALLBACK", "I", "REFLECTIVE_CALLBACK", "", "callbackCache", "Ljava/util/Map;", "", "classToAdapters", "lifecycle-common"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Lifecycling {
    private static final int GENERATED_CALLBACK = 2;
    public static final Lifecycling INSTANCE;
    private static final int REFLECTIVE_CALLBACK = 1;
    private static final Map<Class<?>, Integer> callbackCache;
    private static final Map<Class<?>, List<Constructor<? extends GeneratedAdapter>>> classToAdapters;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private Lifecycling() {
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
        throw new UnsupportedOperationException("Method not decompiled: android.view.Lifecycling.<init>():void");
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
            androidx.lifecycle.Lifecycling r0 = new androidx.lifecycle.Lifecycling
            r0.<init>()
            android.view.Lifecycling.INSTANCE = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.Map r0 = (java.util.Map) r0
            android.view.Lifecycling.callbackCache = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.Map r0 = (java.util.Map) r0
            android.view.Lifecycling.classToAdapters = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.Lifecycling.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @kotlin.jvm.JvmStatic
    public static final android.view.LifecycleEventObserver lifecycleEventObserver(java.lang.Object r6) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.InstantiationException, java.lang.ClassNotFoundException, java.lang.reflect.InvocationTargetException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "object"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r6 instanceof android.view.LifecycleEventObserver
            boolean r1 = r6 instanceof android.view.DefaultLifecycleObserver
            if (r0 == 0) goto L1f
            if (r1 == 0) goto L1f
            androidx.lifecycle.DefaultLifecycleObserverAdapter r0 = new androidx.lifecycle.DefaultLifecycleObserverAdapter
            r1 = r6
            androidx.lifecycle.DefaultLifecycleObserver r1 = (android.view.DefaultLifecycleObserver) r1
            androidx.lifecycle.LifecycleEventObserver r6 = (android.view.LifecycleEventObserver) r6
            r0.<init>(r1, r6)
            androidx.lifecycle.LifecycleEventObserver r0 = (android.view.LifecycleEventObserver) r0
            return r0
        L1f:
            if (r1 == 0) goto L2c
            androidx.lifecycle.DefaultLifecycleObserverAdapter r0 = new androidx.lifecycle.DefaultLifecycleObserverAdapter
            androidx.lifecycle.DefaultLifecycleObserver r6 = (android.view.DefaultLifecycleObserver) r6
            r1 = 0
            r0.<init>(r6, r1)
            androidx.lifecycle.LifecycleEventObserver r0 = (android.view.LifecycleEventObserver) r0
            return r0
        L2c:
            if (r0 == 0) goto L31
            androidx.lifecycle.LifecycleEventObserver r6 = (android.view.LifecycleEventObserver) r6
            return r6
        L31:
            java.lang.Class r0 = r6.getClass()
            androidx.lifecycle.Lifecycling r1 = android.view.Lifecycling.INSTANCE
            int r2 = r1.getObserverConstructorType(r0)
            r3 = 2
            if (r2 != r3) goto L84
            java.util.Map<java.lang.Class<?>, java.util.List<java.lang.reflect.Constructor<? extends androidx.lifecycle.GeneratedAdapter>>> r2 = android.view.Lifecycling.classToAdapters
            java.lang.Object r0 = r2.get(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.List r0 = (java.util.List) r0
            int r2 = r0.size()
            r3 = 0
            r4 = 1
            if (r2 != r4) goto L63
            java.lang.Object r0 = r0.get(r3)
            java.lang.reflect.Constructor r0 = (java.lang.reflect.Constructor) r0
            androidx.lifecycle.GeneratedAdapter r6 = r1.createGeneratedAdapter(r0, r6)
            androidx.lifecycle.SingleGeneratedAdapterObserver r0 = new androidx.lifecycle.SingleGeneratedAdapterObserver
            r0.<init>(r6)
            androidx.lifecycle.LifecycleEventObserver r0 = (android.view.LifecycleEventObserver) r0
            return r0
        L63:
            int r1 = r0.size()
            androidx.lifecycle.GeneratedAdapter[] r2 = new android.view.GeneratedAdapter[r1]
        L69:
            if (r3 >= r1) goto L7c
            androidx.lifecycle.Lifecycling r4 = android.view.Lifecycling.INSTANCE
            java.lang.Object r5 = r0.get(r3)
            java.lang.reflect.Constructor r5 = (java.lang.reflect.Constructor) r5
            androidx.lifecycle.GeneratedAdapter r4 = r4.createGeneratedAdapter(r5, r6)
            r2[r3] = r4
            int r3 = r3 + 1
            goto L69
        L7c:
            androidx.lifecycle.CompositeGeneratedAdaptersObserver r6 = new androidx.lifecycle.CompositeGeneratedAdaptersObserver
            r6.<init>(r2)
            androidx.lifecycle.LifecycleEventObserver r6 = (android.view.LifecycleEventObserver) r6
            return r6
        L84:
            androidx.lifecycle.ReflectiveGenericLifecycleObserver r0 = new androidx.lifecycle.ReflectiveGenericLifecycleObserver
            r0.<init>(r6)
            androidx.lifecycle.LifecycleEventObserver r0 = (android.view.LifecycleEventObserver) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.Lifecycling.lifecycleEventObserver(java.lang.Object):androidx.lifecycle.LifecycleEventObserver");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final android.view.GeneratedAdapter createGeneratedAdapter(java.lang.reflect.Constructor<? extends android.view.GeneratedAdapter> r2, java.lang.Object r3) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.reflect.InvocationTargetException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch: java.lang.reflect.InvocationTargetException -> L15 java.lang.InstantiationException -> L1e java.lang.IllegalAccessException -> L27
            java.lang.Object r2 = r2.newInstance(r3)     // Catch: java.lang.reflect.InvocationTargetException -> L15 java.lang.InstantiationException -> L1e java.lang.IllegalAccessException -> L27
            java.lang.String r3 = "{\n            constructo…tance(`object`)\n        }"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)     // Catch: java.lang.reflect.InvocationTargetException -> L15 java.lang.InstantiationException -> L1e java.lang.IllegalAccessException -> L27
            androidx.lifecycle.GeneratedAdapter r2 = (android.view.GeneratedAdapter) r2     // Catch: java.lang.reflect.InvocationTargetException -> L15 java.lang.InstantiationException -> L1e java.lang.IllegalAccessException -> L27
            return r2
        L15:
            r2 = move-exception
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            r3.<init>(r2)
            throw r3
        L1e:
            r2 = move-exception
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            r3.<init>(r2)
            throw r3
        L27:
            r2 = move-exception
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            r3.<init>(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.Lifecycling.createGeneratedAdapter(java.lang.reflect.Constructor, java.lang.Object):androidx.lifecycle.GeneratedAdapter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final java.lang.reflect.Constructor<? extends android.view.GeneratedAdapter> generatedConstructor(java.lang.Class<?> r5) throws java.lang.NoSuchMethodException, java.lang.ClassNotFoundException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Package r0 = r5.getPackage()     // Catch: java.lang.NoSuchMethodException -> L7f java.lang.ClassNotFoundException -> L88
            java.lang.String r1 = r5.getCanonicalName()     // Catch: java.lang.NoSuchMethodException -> L7f java.lang.ClassNotFoundException -> L88
            if (r0 == 0) goto L14
            java.lang.String r0 = r0.getName()     // Catch: java.lang.NoSuchMethodException -> L7f java.lang.ClassNotFoundException -> L88
            goto L16
        L14:
            java.lang.String r0 = ""
        L16:
            java.lang.String r2 = "fullPackage"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)     // Catch: java.lang.NoSuchMethodException -> L7f java.lang.ClassNotFoundException -> L88
            r2 = r0
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2     // Catch: java.lang.NoSuchMethodException -> L7f java.lang.ClassNotFoundException -> L88
            int r2 = r2.length()     // Catch: java.lang.NoSuchMethodException -> L7f java.lang.ClassNotFoundException -> L88
            r3 = 1
            if (r2 != 0) goto L26
            goto L39
        L26:
            java.lang.String r2 = "name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)     // Catch: java.lang.NoSuchMethodException -> L7f java.lang.ClassNotFoundException -> L88
            int r2 = r0.length()     // Catch: java.lang.NoSuchMethodException -> L7f java.lang.ClassNotFoundException -> L88
            int r2 = r2 + r3
            java.lang.String r1 = r1.substring(r2)     // Catch: java.lang.NoSuchMethodException -> L7f java.lang.ClassNotFoundException -> L88
            java.lang.String r2 = "this as java.lang.String).substring(startIndex)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)     // Catch: java.lang.NoSuchMethodException -> L7f java.lang.ClassNotFoundException -> L88
        L39:
            java.lang.String r2 = "if (fullPackage.isEmpty(…g(fullPackage.length + 1)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)     // Catch: java.lang.NoSuchMethodException -> L7f java.lang.ClassNotFoundException -> L88
            java.lang.String r1 = getAdapterName(r1)     // Catch: java.lang.NoSuchMethodException -> L7f java.lang.ClassNotFoundException -> L88
            r2 = r0
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2     // Catch: java.lang.NoSuchMethodException -> L7f java.lang.ClassNotFoundException -> L88
            int r2 = r2.length()     // Catch: java.lang.NoSuchMethodException -> L7f java.lang.ClassNotFoundException -> L88
            if (r2 != 0) goto L4c
            goto L63
        L4c:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.NoSuchMethodException -> L7f java.lang.ClassNotFoundException -> L88
            r2.<init>()     // Catch: java.lang.NoSuchMethodException -> L7f java.lang.ClassNotFoundException -> L88
            java.lang.StringBuilder r0 = r2.append(r0)     // Catch: java.lang.NoSuchMethodException -> L7f java.lang.ClassNotFoundException -> L88
            r2 = 46
            java.lang.StringBuilder r0 = r0.append(r2)     // Catch: java.lang.NoSuchMethodException -> L7f java.lang.ClassNotFoundException -> L88
            java.lang.StringBuilder r0 = r0.append(r1)     // Catch: java.lang.NoSuchMethodException -> L7f java.lang.ClassNotFoundException -> L88
            java.lang.String r1 = r0.toString()     // Catch: java.lang.NoSuchMethodException -> L7f java.lang.ClassNotFoundException -> L88
        L63:
            java.lang.Class r0 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r1)     // Catch: java.lang.NoSuchMethodException -> L7f java.lang.ClassNotFoundException -> L88
            java.lang.String r1 = "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)     // Catch: java.lang.NoSuchMethodException -> L7f java.lang.ClassNotFoundException -> L88
            java.lang.Class[] r1 = new java.lang.Class[r3]     // Catch: java.lang.NoSuchMethodException -> L7f java.lang.ClassNotFoundException -> L88
            r2 = 0
            r1[r2] = r5     // Catch: java.lang.NoSuchMethodException -> L7f java.lang.ClassNotFoundException -> L88
            java.lang.reflect.Constructor r5 = r0.getDeclaredConstructor(r1)     // Catch: java.lang.NoSuchMethodException -> L7f java.lang.ClassNotFoundException -> L88
            boolean r0 = r5.isAccessible()     // Catch: java.lang.NoSuchMethodException -> L7f java.lang.ClassNotFoundException -> L88
            if (r0 != 0) goto L89
            r5.setAccessible(r3)     // Catch: java.lang.NoSuchMethodException -> L7f java.lang.ClassNotFoundException -> L88
            goto L89
        L7f:
            r5 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            r0.<init>(r5)
            throw r0
        L88:
            r5 = 0
        L89:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.Lifecycling.generatedConstructor(java.lang.Class):java.lang.reflect.Constructor");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final int getObserverConstructorType(java.lang.Class<?> r4) throws java.lang.NoSuchMethodException, java.lang.ClassNotFoundException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<java.lang.Class<?>, java.lang.Integer> r0 = android.view.Lifecycling.callbackCache
            java.lang.Object r1 = r0.get(r4)
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L14
            int r4 = r1.intValue()
            return r4
        L14:
            int r1 = r3.resolveObserverCallbackType(r4)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            r0.put(r4, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.Lifecycling.getObserverConstructorType(java.lang.Class):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final int resolveObserverCallbackType(java.lang.Class<?> r9) throws java.lang.NoSuchMethodException, java.lang.ClassNotFoundException {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r9.getCanonicalName()
            r1 = 1
            if (r0 != 0) goto Ld
            return r1
        Ld:
            java.lang.reflect.Constructor r0 = r8.generatedConstructor(r9)
            r2 = 2
            if (r0 == 0) goto L1e
            java.util.Map<java.lang.Class<?>, java.util.List<java.lang.reflect.Constructor<? extends androidx.lifecycle.GeneratedAdapter>>> r1 = android.view.Lifecycling.classToAdapters
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            r1.put(r9, r0)
            return r2
        L1e:
            androidx.lifecycle.ClassesInfoCache r0 = android.view.ClassesInfoCache.sInstance
            boolean r0 = r0.hasLifecycleMethods(r9)
            if (r0 == 0) goto L27
            return r1
        L27:
            java.lang.Class r0 = r9.getSuperclass()
            boolean r3 = r8.isLifecycleParent(r0)
            if (r3 == 0) goto L50
            java.lang.String r3 = "superclass"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            int r3 = r8.getObserverConstructorType(r0)
            if (r3 != r1) goto L3d
            return r1
        L3d:
            java.util.ArrayList r3 = new java.util.ArrayList
            java.util.Map<java.lang.Class<?>, java.util.List<java.lang.reflect.Constructor<? extends androidx.lifecycle.GeneratedAdapter>>> r4 = android.view.Lifecycling.classToAdapters
            java.lang.Object r0 = r4.get(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.Collection r0 = (java.util.Collection) r0
            r3.<init>(r0)
            java.util.List r3 = (java.util.List) r3
            goto L51
        L50:
            r3 = 0
        L51:
            java.lang.Class[] r0 = r9.getInterfaces()
            java.lang.String r4 = "klass.interfaces"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            int r4 = r0.length
            r5 = 0
        L5c:
            if (r5 >= r4) goto L8d
            r6 = r0[r5]
            boolean r7 = r8.isLifecycleParent(r6)
            if (r7 != 0) goto L67
            goto L8a
        L67:
            java.lang.String r7 = "intrface"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)
            int r7 = r8.getObserverConstructorType(r6)
            if (r7 != r1) goto L73
            return r1
        L73:
            if (r3 != 0) goto L7c
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.List r3 = (java.util.List) r3
        L7c:
            java.util.Map<java.lang.Class<?>, java.util.List<java.lang.reflect.Constructor<? extends androidx.lifecycle.GeneratedAdapter>>> r7 = android.view.Lifecycling.classToAdapters
            java.lang.Object r6 = r7.get(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            java.util.Collection r6 = (java.util.Collection) r6
            r3.addAll(r6)
        L8a:
            int r5 = r5 + 1
            goto L5c
        L8d:
            if (r3 == 0) goto L95
            java.util.Map<java.lang.Class<?>, java.util.List<java.lang.reflect.Constructor<? extends androidx.lifecycle.GeneratedAdapter>>> r0 = android.view.Lifecycling.classToAdapters
            r0.put(r9, r3)
            return r2
        L95:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.Lifecycling.resolveObserverCallbackType(java.lang.Class):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final boolean isLifecycleParent(java.lang.Class<?> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L11
            java.lang.Class<androidx.lifecycle.LifecycleObserver> r0 = android.view.LifecycleObserver.class
            boolean r2 = r0.isAssignableFrom(r2)
            if (r2 == 0) goto L11
            r2 = 1
            goto L12
        L11:
            r2 = 0
        L12:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.Lifecycling.isLifecycleParent(java.lang.Class):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @kotlin.jvm.JvmStatic
    public static final java.lang.String getAdapterName(java.lang.String r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "className"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r5 = 4
            r6 = 0
            java.lang.String r2 = "."
            java.lang.String r3 = "_"
            r4 = 0
            r1 = r7
            java.lang.String r7 = kotlin.text.StringsKt.replace$default(r1, r2, r3, r4, r5, r6)
            java.lang.StringBuilder r7 = r0.append(r7)
            java.lang.String r0 = "_LifecycleAdapter"
            java.lang.StringBuilder r7 = r7.append(r0)
            java.lang.String r7 = r7.toString()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.Lifecycling.getAdapterName(java.lang.String):java.lang.String");
    }
}
