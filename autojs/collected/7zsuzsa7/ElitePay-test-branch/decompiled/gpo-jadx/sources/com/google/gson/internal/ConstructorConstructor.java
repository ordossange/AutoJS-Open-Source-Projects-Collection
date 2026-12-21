package com.google.gson.internal;

import com.google.gson.InstanceCreator;
import java.lang.reflect.Type;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ConstructorConstructor {
    private final Map<Type, InstanceCreator<?>> instanceCreators;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ConstructorConstructor(java.util.Map<java.lang.reflect.Type, com.google.gson.InstanceCreator<?>> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.instanceCreators = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.ConstructorConstructor.<init>(java.util.Map):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public <T> com.google.gson.internal.ObjectConstructor<T> get(com.google.gson.reflect.TypeToken<T> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.reflect.Type r0 = r3.getType()
            java.lang.Class r3 = r3.getRawType()
            java.util.Map<java.lang.reflect.Type, com.google.gson.InstanceCreator<?>> r1 = r2.instanceCreators
            java.lang.Object r1 = r1.get(r0)
            com.google.gson.InstanceCreator r1 = (com.google.gson.InstanceCreator) r1
            if (r1 == 0) goto L1d
            com.google.gson.internal.ConstructorConstructor$1 r3 = new com.google.gson.internal.ConstructorConstructor$1
            r3.<init>(r2, r1, r0)
            return r3
        L1d:
            java.util.Map<java.lang.reflect.Type, com.google.gson.InstanceCreator<?>> r1 = r2.instanceCreators
            java.lang.Object r1 = r1.get(r3)
            com.google.gson.InstanceCreator r1 = (com.google.gson.InstanceCreator) r1
            if (r1 == 0) goto L2d
            com.google.gson.internal.ConstructorConstructor$2 r3 = new com.google.gson.internal.ConstructorConstructor$2
            r3.<init>(r2, r1, r0)
            return r3
        L2d:
            com.google.gson.internal.ObjectConstructor r1 = r2.newDefaultConstructor(r3)
            if (r1 == 0) goto L34
            return r1
        L34:
            com.google.gson.internal.ObjectConstructor r1 = r2.newDefaultImplementationConstructor(r0, r3)
            if (r1 == 0) goto L3b
            return r1
        L3b:
            com.google.gson.internal.ObjectConstructor r3 = r2.newUnsafeAllocator(r0, r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.ConstructorConstructor.get(com.google.gson.reflect.TypeToken):com.google.gson.internal.ObjectConstructor");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private <T> com.google.gson.internal.ObjectConstructor<T> newDefaultConstructor(java.lang.Class<? super T> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.Class[] r0 = new java.lang.Class[r0]     // Catch: java.lang.NoSuchMethodException -> L1c
            java.lang.reflect.Constructor r2 = r2.getDeclaredConstructor(r0)     // Catch: java.lang.NoSuchMethodException -> L1c
            boolean r0 = r2.isAccessible()     // Catch: java.lang.NoSuchMethodException -> L1c
            if (r0 != 0) goto L16
            r0 = 1
            r2.setAccessible(r0)     // Catch: java.lang.NoSuchMethodException -> L1c
        L16:
            com.google.gson.internal.ConstructorConstructor$3 r0 = new com.google.gson.internal.ConstructorConstructor$3     // Catch: java.lang.NoSuchMethodException -> L1c
            r0.<init>(r1, r2)     // Catch: java.lang.NoSuchMethodException -> L1c
            return r0
        L1c:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.ConstructorConstructor.newDefaultConstructor(java.lang.Class):com.google.gson.internal.ObjectConstructor");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private <T> com.google.gson.internal.ObjectConstructor<T> newDefaultImplementationConstructor(java.lang.reflect.Type r2, java.lang.Class<? super T> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<java.util.Collection> r0 = java.util.Collection.class
            boolean r0 = r0.isAssignableFrom(r3)
            if (r0 == 0) goto L4b
            java.lang.Class<java.util.SortedSet> r0 = java.util.SortedSet.class
            boolean r0 = r0.isAssignableFrom(r3)
            if (r0 == 0) goto L1b
            com.google.gson.internal.ConstructorConstructor$4 r2 = new com.google.gson.internal.ConstructorConstructor$4
            r2.<init>(r1)
            return r2
        L1b:
            java.lang.Class<java.util.EnumSet> r0 = java.util.EnumSet.class
            boolean r0 = r0.isAssignableFrom(r3)
            if (r0 == 0) goto L29
            com.google.gson.internal.ConstructorConstructor$5 r3 = new com.google.gson.internal.ConstructorConstructor$5
            r3.<init>(r1, r2)
            return r3
        L29:
            java.lang.Class<java.util.Set> r2 = java.util.Set.class
            boolean r2 = r2.isAssignableFrom(r3)
            if (r2 == 0) goto L37
            com.google.gson.internal.ConstructorConstructor$6 r2 = new com.google.gson.internal.ConstructorConstructor$6
            r2.<init>(r1)
            return r2
        L37:
            java.lang.Class<java.util.Queue> r2 = java.util.Queue.class
            boolean r2 = r2.isAssignableFrom(r3)
            if (r2 == 0) goto L45
            com.google.gson.internal.ConstructorConstructor$7 r2 = new com.google.gson.internal.ConstructorConstructor$7
            r2.<init>(r1)
            return r2
        L45:
            com.google.gson.internal.ConstructorConstructor$8 r2 = new com.google.gson.internal.ConstructorConstructor$8
            r2.<init>(r1)
            return r2
        L4b:
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            boolean r0 = r0.isAssignableFrom(r3)
            if (r0 == 0) goto La6
            java.lang.Class<java.util.concurrent.ConcurrentNavigableMap> r0 = java.util.concurrent.ConcurrentNavigableMap.class
            boolean r0 = r0.isAssignableFrom(r3)
            if (r0 == 0) goto L61
            com.google.gson.internal.ConstructorConstructor$9 r2 = new com.google.gson.internal.ConstructorConstructor$9
            r2.<init>(r1)
            return r2
        L61:
            java.lang.Class<java.util.concurrent.ConcurrentMap> r0 = java.util.concurrent.ConcurrentMap.class
            boolean r0 = r0.isAssignableFrom(r3)
            if (r0 == 0) goto L6f
            com.google.gson.internal.ConstructorConstructor$10 r2 = new com.google.gson.internal.ConstructorConstructor$10
            r2.<init>(r1)
            return r2
        L6f:
            java.lang.Class<java.util.SortedMap> r0 = java.util.SortedMap.class
            boolean r3 = r0.isAssignableFrom(r3)
            if (r3 == 0) goto L7d
            com.google.gson.internal.ConstructorConstructor$11 r2 = new com.google.gson.internal.ConstructorConstructor$11
            r2.<init>(r1)
            return r2
        L7d:
            boolean r3 = r2 instanceof java.lang.reflect.ParameterizedType
            if (r3 == 0) goto La0
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            java.lang.reflect.ParameterizedType r2 = (java.lang.reflect.ParameterizedType) r2
            java.lang.reflect.Type[] r2 = r2.getActualTypeArguments()
            r0 = 0
            r2 = r2[r0]
            com.google.gson.reflect.TypeToken r2 = com.google.gson.reflect.TypeToken.get(r2)
            java.lang.Class r2 = r2.getRawType()
            boolean r2 = r3.isAssignableFrom(r2)
            if (r2 != 0) goto La0
            com.google.gson.internal.ConstructorConstructor$12 r2 = new com.google.gson.internal.ConstructorConstructor$12
            r2.<init>(r1)
            return r2
        La0:
            com.google.gson.internal.ConstructorConstructor$13 r2 = new com.google.gson.internal.ConstructorConstructor$13
            r2.<init>(r1)
            return r2
        La6:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.ConstructorConstructor.newDefaultImplementationConstructor(java.lang.reflect.Type, java.lang.Class):com.google.gson.internal.ObjectConstructor");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private <T> com.google.gson.internal.ObjectConstructor<T> newUnsafeAllocator(java.lang.reflect.Type r2, java.lang.Class<? super T> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.gson.internal.ConstructorConstructor$14 r0 = new com.google.gson.internal.ConstructorConstructor$14
            r0.<init>(r1, r3, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.ConstructorConstructor.newUnsafeAllocator(java.lang.reflect.Type, java.lang.Class):com.google.gson.internal.ObjectConstructor");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String toString() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<java.lang.reflect.Type, com.google.gson.InstanceCreator<?>> r0 = r1.instanceCreators
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.ConstructorConstructor.toString():java.lang.String");
    }
}
