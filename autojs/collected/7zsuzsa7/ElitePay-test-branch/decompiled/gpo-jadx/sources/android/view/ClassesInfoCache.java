package android.view;

import android.view.Lifecycle;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
final class ClassesInfoCache {
    private static final int CALL_TYPE_NO_ARG = 0;
    private static final int CALL_TYPE_PROVIDER = 1;
    private static final int CALL_TYPE_PROVIDER_WITH_EVENT = 2;
    static ClassesInfoCache sInstance;
    private final Map<Class<?>, CallbackInfo> mCallbackMap;
    private final Map<Class<?>, Boolean> mHasLifecycleMethods;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    ClassesInfoCache() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.mCallbackMap = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.mHasLifecycleMethods = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.ClassesInfoCache.<init>():void");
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
            androidx.lifecycle.ClassesInfoCache r0 = new androidx.lifecycle.ClassesInfoCache
            r0.<init>()
            android.view.ClassesInfoCache.sInstance = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.ClassesInfoCache.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean hasLifecycleMethods(java.lang.Class<?> r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<java.lang.Class<?>, java.lang.Boolean> r0 = r6.mHasLifecycleMethods
            java.lang.Object r0 = r0.get(r7)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L14
            boolean r7 = r0.booleanValue()
            return r7
        L14:
            java.lang.reflect.Method[] r0 = r6.getDeclaredMethods(r7)
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L1b:
            if (r3 >= r1) goto L31
            r4 = r0[r3]
            java.lang.Class<androidx.lifecycle.OnLifecycleEvent> r5 = android.view.OnLifecycleEvent.class
            java.lang.annotation.Annotation r4 = r4.getAnnotation(r5)
            androidx.lifecycle.OnLifecycleEvent r4 = (android.view.OnLifecycleEvent) r4
            if (r4 == 0) goto L2e
            r6.createInfo(r7, r0)
            r7 = 1
            return r7
        L2e:
            int r3 = r3 + 1
            goto L1b
        L31:
            java.util.Map<java.lang.Class<?>, java.lang.Boolean> r0 = r6.mHasLifecycleMethods
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)
            r0.put(r7, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.ClassesInfoCache.hasLifecycleMethods(java.lang.Class):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.reflect.Method[] getDeclaredMethods(java.lang.Class<?> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.reflect.Method[] r3 = r3.getDeclaredMethods()     // Catch: java.lang.NoClassDefFoundError -> La
            return r3
        La:
            r3 = move-exception
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor."
            r0.<init>(r1, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.ClassesInfoCache.getDeclaredMethods(java.lang.Class):java.lang.reflect.Method[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    androidx.lifecycle.ClassesInfoCache.CallbackInfo getInfo(java.lang.Class<?> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<java.lang.Class<?>, androidx.lifecycle.ClassesInfoCache$CallbackInfo> r0 = r1.mCallbackMap
            java.lang.Object r0 = r0.get(r2)
            androidx.lifecycle.ClassesInfoCache$CallbackInfo r0 = (androidx.lifecycle.ClassesInfoCache.CallbackInfo) r0
            if (r0 == 0) goto L10
            return r0
        L10:
            r0 = 0
            androidx.lifecycle.ClassesInfoCache$CallbackInfo r2 = r1.createInfo(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.ClassesInfoCache.getInfo(java.lang.Class):androidx.lifecycle.ClassesInfoCache$CallbackInfo");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void verifyAndPutHandler(java.util.Map<androidx.lifecycle.ClassesInfoCache.MethodReference, androidx.lifecycle.Lifecycle.Event> r4, androidx.lifecycle.ClassesInfoCache.MethodReference r5, androidx.lifecycle.Lifecycle.Event r6, java.lang.Class<?> r7) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r4.get(r5)
            androidx.lifecycle.Lifecycle$Event r0 = (androidx.lifecycle.Lifecycle.Event) r0
            if (r0 == 0) goto L4d
            if (r6 != r0) goto L10
            goto L4d
        L10:
            java.lang.reflect.Method r4 = r5.mMethod
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Method "
            r1.<init>(r2)
            java.lang.String r4 = r4.getName()
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = " in "
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.String r7 = r7.getName()
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.String r7 = " already declared with different @OnLifecycleEvent value: previous value "
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r7 = ", new value "
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.StringBuilder r4 = r4.append(r6)
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
        L4d:
            if (r0 != 0) goto L52
            r4.put(r5, r6)
        L52:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.ClassesInfoCache.verifyAndPutHandler(java.util.Map, androidx.lifecycle.ClassesInfoCache$MethodReference, androidx.lifecycle.Lifecycle$Event, java.lang.Class):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private androidx.lifecycle.ClassesInfoCache.CallbackInfo createInfo(java.lang.Class<?> r12, java.lang.reflect.Method[] r13) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.ClassesInfoCache.createInfo(java.lang.Class, java.lang.reflect.Method[]):androidx.lifecycle.ClassesInfoCache$CallbackInfo");
    }

    @Deprecated
    static class CallbackInfo {
        final Map<Lifecycle.Event, List<MethodReference>> mEventToHandlers;
        final Map<MethodReference, Lifecycle.Event> mHandlerToEvent;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        CallbackInfo(java.util.Map<androidx.lifecycle.ClassesInfoCache.MethodReference, androidx.lifecycle.Lifecycle.Event> r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r4.<init>()
                r4.mHandlerToEvent = r5
                java.util.HashMap r0 = new java.util.HashMap
                r0.<init>()
                r4.mEventToHandlers = r0
                java.util.Set r5 = r5.entrySet()
                java.util.Iterator r5 = r5.iterator()
            L19:
                boolean r0 = r5.hasNext()
                if (r0 == 0) goto L49
                java.lang.Object r0 = r5.next()
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                java.lang.Object r1 = r0.getValue()
                androidx.lifecycle.Lifecycle$Event r1 = (androidx.lifecycle.Lifecycle.Event) r1
                java.util.Map<androidx.lifecycle.Lifecycle$Event, java.util.List<androidx.lifecycle.ClassesInfoCache$MethodReference>> r2 = r4.mEventToHandlers
                java.lang.Object r2 = r2.get(r1)
                java.util.List r2 = (java.util.List) r2
                if (r2 != 0) goto L3f
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                java.util.Map<androidx.lifecycle.Lifecycle$Event, java.util.List<androidx.lifecycle.ClassesInfoCache$MethodReference>> r3 = r4.mEventToHandlers
                r3.put(r1, r2)
            L3f:
                java.lang.Object r0 = r0.getKey()
                androidx.lifecycle.ClassesInfoCache$MethodReference r0 = (androidx.lifecycle.ClassesInfoCache.MethodReference) r0
                r2.add(r0)
                goto L19
            L49:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.ClassesInfoCache.CallbackInfo.<init>(java.util.Map):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void invokeCallbacks(android.view.LifecycleOwner r3, androidx.lifecycle.Lifecycle.Event r4, java.lang.Object r5) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Map<androidx.lifecycle.Lifecycle$Event, java.util.List<androidx.lifecycle.ClassesInfoCache$MethodReference>> r0 = r2.mEventToHandlers
                java.lang.Object r0 = r0.get(r4)
                java.util.List r0 = (java.util.List) r0
                invokeMethodsForEvent(r0, r3, r4, r5)
                java.util.Map<androidx.lifecycle.Lifecycle$Event, java.util.List<androidx.lifecycle.ClassesInfoCache$MethodReference>> r0 = r2.mEventToHandlers
                androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_ANY
                java.lang.Object r0 = r0.get(r1)
                java.util.List r0 = (java.util.List) r0
                invokeMethodsForEvent(r0, r3, r4, r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.ClassesInfoCache.CallbackInfo.invokeCallbacks(androidx.lifecycle.LifecycleOwner, androidx.lifecycle.Lifecycle$Event, java.lang.Object):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static void invokeMethodsForEvent(java.util.List<androidx.lifecycle.ClassesInfoCache.MethodReference> r2, android.view.LifecycleOwner r3, androidx.lifecycle.Lifecycle.Event r4, java.lang.Object r5) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r2 == 0) goto L1b
                int r0 = r2.size()
                int r0 = r0 + (-1)
            Ld:
                if (r0 < 0) goto L1b
                java.lang.Object r1 = r2.get(r0)
                androidx.lifecycle.ClassesInfoCache$MethodReference r1 = (androidx.lifecycle.ClassesInfoCache.MethodReference) r1
                r1.invokeCallback(r3, r4, r5)
                int r0 = r0 + (-1)
                goto Ld
            L1b:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.ClassesInfoCache.CallbackInfo.invokeMethodsForEvent(java.util.List, androidx.lifecycle.LifecycleOwner, androidx.lifecycle.Lifecycle$Event, java.lang.Object):void");
        }
    }

    @Deprecated
    static final class MethodReference {
        final int mCallType;
        final Method mMethod;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        MethodReference(int r2, java.lang.reflect.Method r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.mCallType = r2
                r1.mMethod = r3
                r2 = 1
                r3.setAccessible(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.ClassesInfoCache.MethodReference.<init>(int, java.lang.reflect.Method):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void invokeCallback(android.view.LifecycleOwner r3, androidx.lifecycle.Lifecycle.Event r4, java.lang.Object r5) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.mCallType     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L34
                if (r0 == 0) goto L24
                r1 = 1
                if (r0 == r1) goto L1a
                r1 = 2
                if (r0 == r1) goto L10
                goto L2c
            L10:
                java.lang.reflect.Method r0 = r2.mMethod     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L34
                java.lang.Object[] r3 = new java.lang.Object[]{r3, r4}     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L34
                r0.invoke(r5, r3)     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L34
                goto L2c
            L1a:
                java.lang.reflect.Method r4 = r2.mMethod     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L34
                java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L34
                r4.invoke(r5, r3)     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L34
                goto L2c
            L24:
                java.lang.reflect.Method r3 = r2.mMethod     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L34
                r4 = 0
                java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L34
                r3.invoke(r5, r4)     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L34
            L2c:
                return
            L2d:
                r3 = move-exception
                java.lang.RuntimeException r4 = new java.lang.RuntimeException
                r4.<init>(r3)
                throw r4
            L34:
                r3 = move-exception
                java.lang.RuntimeException r4 = new java.lang.RuntimeException
                java.lang.String r5 = "Failed to call observer method"
                java.lang.Throwable r3 = r3.getCause()
                r4.<init>(r5, r3)
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.ClassesInfoCache.MethodReference.invokeCallback(androidx.lifecycle.LifecycleOwner, androidx.lifecycle.Lifecycle$Event, java.lang.Object):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean equals(java.lang.Object r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1
                if (r4 != r5) goto L9
                return r0
            L9:
                boolean r1 = r5 instanceof androidx.lifecycle.ClassesInfoCache.MethodReference
                r2 = 0
                if (r1 != 0) goto Lf
                return r2
            Lf:
                androidx.lifecycle.ClassesInfoCache$MethodReference r5 = (androidx.lifecycle.ClassesInfoCache.MethodReference) r5
                int r1 = r4.mCallType
                int r3 = r5.mCallType
                if (r1 != r3) goto L2a
                java.lang.reflect.Method r1 = r4.mMethod
                java.lang.String r1 = r1.getName()
                java.lang.reflect.Method r5 = r5.mMethod
                java.lang.String r5 = r5.getName()
                boolean r5 = r1.equals(r5)
                if (r5 == 0) goto L2a
                goto L2b
            L2a:
                r0 = r2
            L2b:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.ClassesInfoCache.MethodReference.equals(java.lang.Object):boolean");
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
                int r0 = r2.mCallType
                int r0 = r0 * 31
                java.lang.reflect.Method r1 = r2.mMethod
                java.lang.String r1 = r1.getName()
                int r1 = r1.hashCode()
                int r0 = r0 + r1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.ClassesInfoCache.MethodReference.hashCode():int");
        }
    }
}
