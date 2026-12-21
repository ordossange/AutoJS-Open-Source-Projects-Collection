package com.google.firebase.components;

import com.google.firebase.dynamicloading.ComponentLoader;
import com.google.firebase.inject.Provider;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class ComponentRuntime extends AbstractComponentContainer implements ComponentLoader {
    private static final Provider<Set<Object>> EMPTY_PROVIDER;
    private final ComponentRegistrarProcessor componentRegistrarProcessor;
    private final Map<Component<?>, Provider<?>> components;
    private final AtomicReference<Boolean> eagerComponentsInitializedWith;
    private final EventBus eventBus;
    private final Map<Class<?>, Provider<?>> lazyInstanceMap;
    private final Map<Class<?>, LazySet<?>> lazySetMap;
    private final List<Provider<ComponentRegistrar>> unprocessedRegistrarProviders;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: $r8$lambda$3X6w016WWxhIswJIwX9--9cMPzE, reason: not valid java name */
    public static /* synthetic */ java.util.Set m85$r8$lambda$3X6w016WWxhIswJIwX99cMPzE() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set r0 = java.util.Collections.emptySet()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.m85$r8$lambda$3X6w016WWxhIswJIwX99cMPzE():java.util.Set");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.components.ComponentRegistrar lambda$toProviders$1(com.google.firebase.components.ComponentRegistrar r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.lambda$toProviders$1(com.google.firebase.components.ComponentRegistrar):com.google.firebase.components.ComponentRegistrar");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* synthetic */ ComponentRuntime(java.util.concurrent.Executor r2, java.lang.Iterable r3, java.util.Collection r4, com.google.firebase.components.ComponentRegistrarProcessor r5, com.google.firebase.components.ComponentRuntime.AnonymousClass1 r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.<init>(java.util.concurrent.Executor, java.lang.Iterable, java.util.Collection, com.google.firebase.components.ComponentRegistrarProcessor, com.google.firebase.components.ComponentRuntime$1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.components.AbstractComponentContainer, com.google.firebase.components.ComponentContainer
    public /* bridge */ /* synthetic */ java.lang.Object get(java.lang.Class r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r2 = super.get(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.get(java.lang.Class):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.components.AbstractComponentContainer, com.google.firebase.components.ComponentContainer
    public /* bridge */ /* synthetic */ java.util.Set setOf(java.lang.Class r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set r2 = super.setOf(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.setOf(java.lang.Class):java.util.Set");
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
            com.google.firebase.components.ComponentRuntime$$ExternalSyntheticLambda1 r0 = new com.google.firebase.components.ComponentRuntime$$ExternalSyntheticLambda1
            r0.<init>()
            com.google.firebase.components.ComponentRuntime.EMPTY_PROVIDER = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.<clinit>():void");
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
    public ComponentRuntime(java.util.concurrent.Executor r2, java.lang.Iterable<com.google.firebase.components.ComponentRegistrar> r3, com.google.firebase.components.Component<?>... r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Iterable r3 = toProviders(r3)
            java.util.List r4 = java.util.Arrays.asList(r4)
            com.google.firebase.components.ComponentRegistrarProcessor r0 = com.google.firebase.components.ComponentRegistrarProcessor.NOOP
            r1.<init>(r2, r3, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.<init>(java.util.concurrent.Executor, java.lang.Iterable, com.google.firebase.components.Component[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.components.ComponentRuntime.Builder builder(java.util.concurrent.Executor r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.components.ComponentRuntime$Builder r0 = new com.google.firebase.components.ComponentRuntime$Builder
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.builder(java.util.concurrent.Executor):com.google.firebase.components.ComponentRuntime$Builder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private ComponentRuntime(java.util.concurrent.Executor r6, java.lang.Iterable<com.google.firebase.inject.Provider<com.google.firebase.components.ComponentRegistrar>> r7, java.util.Collection<com.google.firebase.components.Component<?>> r8, com.google.firebase.components.ComponentRegistrarProcessor r9) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r5.components = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r5.lazyInstanceMap = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r5.lazySetMap = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r5.eagerComponentsInitializedWith = r0
            com.google.firebase.components.EventBus r0 = new com.google.firebase.components.EventBus
            r0.<init>(r6)
            r5.eventBus = r0
            r5.componentRegistrarProcessor = r9
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.lang.Class<com.google.firebase.components.EventBus> r9 = com.google.firebase.components.EventBus.class
            r1 = 2
            java.lang.Class[] r1 = new java.lang.Class[r1]
            java.lang.Class<com.google.firebase.events.Subscriber> r2 = com.google.firebase.events.Subscriber.class
            r3 = 0
            r1[r3] = r2
            r2 = 1
            java.lang.Class<com.google.firebase.events.Publisher> r4 = com.google.firebase.events.Publisher.class
            r1[r2] = r4
            com.google.firebase.components.Component r9 = com.google.firebase.components.Component.of(r0, r9, r1)
            r6.add(r9)
            java.lang.Class<com.google.firebase.dynamicloading.ComponentLoader> r9 = com.google.firebase.dynamicloading.ComponentLoader.class
            java.lang.Class[] r0 = new java.lang.Class[r3]
            com.google.firebase.components.Component r9 = com.google.firebase.components.Component.of(r5, r9, r0)
            r6.add(r9)
            java.util.Iterator r8 = r8.iterator()
        L57:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L69
            java.lang.Object r9 = r8.next()
            com.google.firebase.components.Component r9 = (com.google.firebase.components.Component) r9
            if (r9 == 0) goto L57
            r6.add(r9)
            goto L57
        L69:
            java.util.List r7 = iterableToList(r7)
            r5.unprocessedRegistrarProviders = r7
            r5.discoverComponents(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.<init>(java.util.concurrent.Executor, java.lang.Iterable, java.util.Collection, com.google.firebase.components.ComponentRegistrarProcessor):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void discoverComponents(java.util.List<com.google.firebase.components.Component<?>> r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            monitor-enter(r5)
            java.util.List<com.google.firebase.inject.Provider<com.google.firebase.components.ComponentRegistrar>> r1 = r5.unprocessedRegistrarProviders     // Catch: java.lang.Throwable -> La5
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> La5
        L11:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> La5
            if (r2 == 0) goto L3e
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> La5
            com.google.firebase.inject.Provider r2 = (com.google.firebase.inject.Provider) r2     // Catch: java.lang.Throwable -> La5
            java.lang.Object r2 = r2.get()     // Catch: com.google.firebase.components.InvalidRegistrarException -> L32 java.lang.Throwable -> La5
            com.google.firebase.components.ComponentRegistrar r2 = (com.google.firebase.components.ComponentRegistrar) r2     // Catch: com.google.firebase.components.InvalidRegistrarException -> L32 java.lang.Throwable -> La5
            if (r2 == 0) goto L11
            com.google.firebase.components.ComponentRegistrarProcessor r3 = r5.componentRegistrarProcessor     // Catch: com.google.firebase.components.InvalidRegistrarException -> L32 java.lang.Throwable -> La5
            java.util.List r2 = r3.processRegistrar(r2)     // Catch: com.google.firebase.components.InvalidRegistrarException -> L32 java.lang.Throwable -> La5
            r6.addAll(r2)     // Catch: com.google.firebase.components.InvalidRegistrarException -> L32 java.lang.Throwable -> La5
            r1.remove()     // Catch: com.google.firebase.components.InvalidRegistrarException -> L32 java.lang.Throwable -> La5
            goto L11
        L32:
            r2 = move-exception
            r1.remove()     // Catch: java.lang.Throwable -> La5
            java.lang.String r3 = "ComponentDiscovery"
            java.lang.String r4 = "Invalid component registrar."
            android.util.Log.w(r3, r4, r2)     // Catch: java.lang.Throwable -> La5
            goto L11
        L3e:
            java.util.Map<com.google.firebase.components.Component<?>, com.google.firebase.inject.Provider<?>> r1 = r5.components     // Catch: java.lang.Throwable -> La5
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> La5
            if (r1 == 0) goto L4a
            com.google.firebase.components.CycleDetector.detect(r6)     // Catch: java.lang.Throwable -> La5
            goto L5b
        L4a:
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> La5
            java.util.Map<com.google.firebase.components.Component<?>, com.google.firebase.inject.Provider<?>> r2 = r5.components     // Catch: java.lang.Throwable -> La5
            java.util.Set r2 = r2.keySet()     // Catch: java.lang.Throwable -> La5
            r1.<init>(r2)     // Catch: java.lang.Throwable -> La5
            r1.addAll(r6)     // Catch: java.lang.Throwable -> La5
            com.google.firebase.components.CycleDetector.detect(r1)     // Catch: java.lang.Throwable -> La5
        L5b:
            java.util.Iterator r1 = r6.iterator()     // Catch: java.lang.Throwable -> La5
        L5f:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> La5
            if (r2 == 0) goto L7b
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> La5
            com.google.firebase.components.Component r2 = (com.google.firebase.components.Component) r2     // Catch: java.lang.Throwable -> La5
            com.google.firebase.components.Lazy r3 = new com.google.firebase.components.Lazy     // Catch: java.lang.Throwable -> La5
            com.google.firebase.components.ComponentRuntime$$ExternalSyntheticLambda2 r4 = new com.google.firebase.components.ComponentRuntime$$ExternalSyntheticLambda2     // Catch: java.lang.Throwable -> La5
            r4.<init>(r5, r2)     // Catch: java.lang.Throwable -> La5
            r3.<init>(r4)     // Catch: java.lang.Throwable -> La5
            java.util.Map<com.google.firebase.components.Component<?>, com.google.firebase.inject.Provider<?>> r4 = r5.components     // Catch: java.lang.Throwable -> La5
            r4.put(r2, r3)     // Catch: java.lang.Throwable -> La5
            goto L5f
        L7b:
            java.util.List r6 = r5.processInstanceComponents(r6)     // Catch: java.lang.Throwable -> La5
            r0.addAll(r6)     // Catch: java.lang.Throwable -> La5
            java.util.List r6 = r5.processSetComponents()     // Catch: java.lang.Throwable -> La5
            r0.addAll(r6)     // Catch: java.lang.Throwable -> La5
            r5.processDependencies()     // Catch: java.lang.Throwable -> La5
            monitor-exit(r5)     // Catch: java.lang.Throwable -> La5
            java.util.Iterator r6 = r0.iterator()
        L91:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto La1
            java.lang.Object r0 = r6.next()
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r0.run()
            goto L91
        La1:
            r5.maybeInitializeEagerComponents()
            return
        La5:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> La5
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.discoverComponents(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$discoverComponents$0$com-google-firebase-components-ComponentRuntime, reason: not valid java name */
    /* synthetic */ java.lang.Object m86xc080f8d8(com.google.firebase.components.Component r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.components.ComponentFactory r0 = r3.getFactory()
            com.google.firebase.components.RestrictedComponentContainer r1 = new com.google.firebase.components.RestrictedComponentContainer
            r1.<init>(r3, r2)
            java.lang.Object r3 = r0.create(r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.m86xc080f8d8(com.google.firebase.components.Component):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void maybeInitializeEagerComponents() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> r0 = r2.eagerComponentsInitializedWith
            java.lang.Object r0 = r0.get()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L18
            java.util.Map<com.google.firebase.components.Component<?>, com.google.firebase.inject.Provider<?>> r1 = r2.components
            boolean r0 = r0.booleanValue()
            r2.doInitializeEagerComponents(r1, r0)
        L18:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.maybeInitializeEagerComponents():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.Iterable<com.google.firebase.inject.Provider<com.google.firebase.components.ComponentRegistrar>> toProviders(java.lang.Iterable<com.google.firebase.components.ComponentRegistrar> r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r3 = r3.iterator()
        Le:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L23
            java.lang.Object r1 = r3.next()
            com.google.firebase.components.ComponentRegistrar r1 = (com.google.firebase.components.ComponentRegistrar) r1
            com.google.firebase.components.ComponentRuntime$$ExternalSyntheticLambda0 r2 = new com.google.firebase.components.ComponentRuntime$$ExternalSyntheticLambda0
            r2.<init>(r1)
            r0.add(r2)
            goto Le
        L23:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.toProviders(java.lang.Iterable):java.lang.Iterable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static <T> java.util.List<T> iterableToList(java.lang.Iterable<T> r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r2 = r2.iterator()
        Le:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1c
            java.lang.Object r1 = r2.next()
            r0.add(r1)
            goto Le
        L1c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.iterableToList(java.lang.Iterable):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<java.lang.Runnable> processInstanceComponents(java.util.List<com.google.firebase.components.Component<?>> r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r6 = r6.iterator()
        Le:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L5e
            java.lang.Object r1 = r6.next()
            com.google.firebase.components.Component r1 = (com.google.firebase.components.Component) r1
            boolean r2 = r1.isValue()
            if (r2 != 0) goto L21
            goto Le
        L21:
            java.util.Map<com.google.firebase.components.Component<?>, com.google.firebase.inject.Provider<?>> r2 = r5.components
            java.lang.Object r2 = r2.get(r1)
            com.google.firebase.inject.Provider r2 = (com.google.firebase.inject.Provider) r2
            java.util.Set r1 = r1.getProvidedInterfaces()
            java.util.Iterator r1 = r1.iterator()
        L31:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto Le
            java.lang.Object r3 = r1.next()
            java.lang.Class r3 = (java.lang.Class) r3
            java.util.Map<java.lang.Class<?>, com.google.firebase.inject.Provider<?>> r4 = r5.lazyInstanceMap
            boolean r4 = r4.containsKey(r3)
            if (r4 != 0) goto L4b
            java.util.Map<java.lang.Class<?>, com.google.firebase.inject.Provider<?>> r4 = r5.lazyInstanceMap
            r4.put(r3, r2)
            goto L31
        L4b:
            java.util.Map<java.lang.Class<?>, com.google.firebase.inject.Provider<?>> r4 = r5.lazyInstanceMap
            java.lang.Object r3 = r4.get(r3)
            com.google.firebase.inject.Provider r3 = (com.google.firebase.inject.Provider) r3
            com.google.firebase.components.OptionalProvider r3 = (com.google.firebase.components.OptionalProvider) r3
            com.google.firebase.components.ComponentRuntime$$ExternalSyntheticLambda3 r4 = new com.google.firebase.components.ComponentRuntime$$ExternalSyntheticLambda3
            r4.<init>(r3, r2)
            r0.add(r4)
            goto L31
        L5e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.processInstanceComponents(java.util.List):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void lambda$processInstanceComponents$2(com.google.firebase.components.OptionalProvider r1, com.google.firebase.inject.Provider r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.set(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.lambda$processInstanceComponents$2(com.google.firebase.components.OptionalProvider, com.google.firebase.inject.Provider):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<java.lang.Runnable> processSetComponents() {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.util.Map<com.google.firebase.components.Component<?>, com.google.firebase.inject.Provider<?>> r2 = r7.components
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L19:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L64
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            com.google.firebase.components.Component r4 = (com.google.firebase.components.Component) r4
            boolean r5 = r4.isValue()
            if (r5 == 0) goto L32
            goto L19
        L32:
            java.lang.Object r3 = r3.getValue()
            com.google.firebase.inject.Provider r3 = (com.google.firebase.inject.Provider) r3
            java.util.Set r4 = r4.getProvidedInterfaces()
            java.util.Iterator r4 = r4.iterator()
        L40:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L19
            java.lang.Object r5 = r4.next()
            java.lang.Class r5 = (java.lang.Class) r5
            boolean r6 = r1.containsKey(r5)
            if (r6 != 0) goto L5a
            java.util.HashSet r6 = new java.util.HashSet
            r6.<init>()
            r1.put(r5, r6)
        L5a:
            java.lang.Object r5 = r1.get(r5)
            java.util.Set r5 = (java.util.Set) r5
            r5.add(r3)
            goto L40
        L64:
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L6c:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lc5
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.util.Map<java.lang.Class<?>, com.google.firebase.components.LazySet<?>> r3 = r7.lazySetMap
            java.lang.Object r4 = r2.getKey()
            boolean r3 = r3.containsKey(r4)
            if (r3 != 0) goto L9a
            java.util.Map<java.lang.Class<?>, com.google.firebase.components.LazySet<?>> r3 = r7.lazySetMap
            java.lang.Object r4 = r2.getKey()
            java.lang.Class r4 = (java.lang.Class) r4
            java.lang.Object r2 = r2.getValue()
            java.util.Collection r2 = (java.util.Collection) r2
            com.google.firebase.components.LazySet r2 = com.google.firebase.components.LazySet.fromCollection(r2)
            r3.put(r4, r2)
            goto L6c
        L9a:
            java.util.Map<java.lang.Class<?>, com.google.firebase.components.LazySet<?>> r3 = r7.lazySetMap
            java.lang.Object r4 = r2.getKey()
            java.lang.Object r3 = r3.get(r4)
            com.google.firebase.components.LazySet r3 = (com.google.firebase.components.LazySet) r3
            java.lang.Object r2 = r2.getValue()
            java.util.Set r2 = (java.util.Set) r2
            java.util.Iterator r2 = r2.iterator()
        Lb0:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L6c
            java.lang.Object r4 = r2.next()
            com.google.firebase.inject.Provider r4 = (com.google.firebase.inject.Provider) r4
            com.google.firebase.components.ComponentRuntime$$ExternalSyntheticLambda4 r5 = new com.google.firebase.components.ComponentRuntime$$ExternalSyntheticLambda4
            r5.<init>(r3, r4)
            r0.add(r5)
            goto Lb0
        Lc5:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.processSetComponents():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void lambda$processSetComponents$3(com.google.firebase.components.LazySet r1, com.google.firebase.inject.Provider r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.add(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.lambda$processSetComponents$3(com.google.firebase.components.LazySet, com.google.firebase.inject.Provider):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.components.ComponentContainer
    public synchronized <T> com.google.firebase.inject.Provider<T> getProvider(java.lang.Class<T> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            java.lang.String r0 = "Null interface requested."
            com.google.firebase.components.Preconditions.checkNotNull(r2, r0)     // Catch: java.lang.Throwable -> L15
            java.util.Map<java.lang.Class<?>, com.google.firebase.inject.Provider<?>> r0 = r1.lazyInstanceMap     // Catch: java.lang.Throwable -> L15
            java.lang.Object r2 = r0.get(r2)     // Catch: java.lang.Throwable -> L15
            com.google.firebase.inject.Provider r2 = (com.google.firebase.inject.Provider) r2     // Catch: java.lang.Throwable -> L15
            monitor-exit(r1)
            return r2
        L15:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L15
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.getProvider(java.lang.Class):com.google.firebase.inject.Provider");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.components.ComponentContainer
    public <T> com.google.firebase.inject.Deferred<T> getDeferred(java.lang.Class<T> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.inject.Provider r2 = r1.getProvider(r2)
            if (r2 != 0) goto L10
            com.google.firebase.components.OptionalProvider r2 = com.google.firebase.components.OptionalProvider.empty()
            return r2
        L10:
            boolean r0 = r2 instanceof com.google.firebase.components.OptionalProvider
            if (r0 == 0) goto L17
            com.google.firebase.components.OptionalProvider r2 = (com.google.firebase.components.OptionalProvider) r2
            return r2
        L17:
            com.google.firebase.components.OptionalProvider r2 = com.google.firebase.components.OptionalProvider.of(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.getDeferred(java.lang.Class):com.google.firebase.inject.Deferred");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.components.ComponentContainer
    public synchronized <T> com.google.firebase.inject.Provider<java.util.Set<T>> setOfProvider(java.lang.Class<T> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            java.util.Map<java.lang.Class<?>, com.google.firebase.components.LazySet<?>> r0 = r1.lazySetMap     // Catch: java.lang.Throwable -> L16
            java.lang.Object r2 = r0.get(r2)     // Catch: java.lang.Throwable -> L16
            com.google.firebase.components.LazySet r2 = (com.google.firebase.components.LazySet) r2     // Catch: java.lang.Throwable -> L16
            if (r2 == 0) goto L12
            monitor-exit(r1)
            return r2
        L12:
            com.google.firebase.inject.Provider<java.util.Set<java.lang.Object>> r2 = com.google.firebase.components.ComponentRuntime.EMPTY_PROVIDER     // Catch: java.lang.Throwable -> L16
            monitor-exit(r1)
            return r2
        L16:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L16
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.setOfProvider(java.lang.Class):com.google.firebase.inject.Provider");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void initializeEagerComponents(boolean r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> r0 = r3.eagerComponentsInitializedWith
            r1 = 0
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r4)
            boolean r0 = android.view.LifecycleKt$$ExternalSyntheticBackportWithForwarding0.m(r0, r1, r2)
            if (r0 != 0) goto L13
            return
        L13:
            monitor-enter(r3)
            java.util.HashMap r0 = new java.util.HashMap     // Catch: java.lang.Throwable -> L20
            java.util.Map<com.google.firebase.components.Component<?>, com.google.firebase.inject.Provider<?>> r1 = r3.components     // Catch: java.lang.Throwable -> L20
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L20
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L20
            r3.doInitializeEagerComponents(r0, r4)
            return
        L20:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L20
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.initializeEagerComponents(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void doInitializeEagerComponents(java.util.Map<com.google.firebase.components.Component<?>, com.google.firebase.inject.Provider<?>> r4, boolean r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        Ld:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L37
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            com.google.firebase.components.Component r1 = (com.google.firebase.components.Component) r1
            java.lang.Object r0 = r0.getValue()
            com.google.firebase.inject.Provider r0 = (com.google.firebase.inject.Provider) r0
            boolean r2 = r1.isAlwaysEager()
            if (r2 != 0) goto L33
            boolean r1 = r1.isEagerInDefaultApp()
            if (r1 == 0) goto Ld
            if (r5 == 0) goto Ld
        L33:
            r0.get()
            goto Ld
        L37:
            com.google.firebase.components.EventBus r4 = r3.eventBus
            r4.enablePublishingAndFlushPending()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.doInitializeEagerComponents(java.util.Map, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.dynamicloading.ComponentLoader
    public void discoverComponents() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            java.util.List<com.google.firebase.inject.Provider<com.google.firebase.components.ComponentRegistrar>> r0 = r1.unprocessedRegistrarProviders     // Catch: java.lang.Throwable -> L1a
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L1a
            if (r0 == 0) goto L10
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1a
            return
        L10:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1a
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.discoverComponents(r0)
            return
        L1a:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1a
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.discoverComponents():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void initializeAllComponentsForTests() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<com.google.firebase.components.Component<?>, com.google.firebase.inject.Provider<?>> r0 = r2.components
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1f
            java.lang.Object r1 = r0.next()
            com.google.firebase.inject.Provider r1 = (com.google.firebase.inject.Provider) r1
            r1.get()
            goto Lf
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.initializeAllComponentsForTests():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void processDependencies() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<com.google.firebase.components.Component<?>, com.google.firebase.inject.Provider<?>> r0 = r6.components
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L8d
            java.lang.Object r1 = r0.next()
            com.google.firebase.components.Component r1 = (com.google.firebase.components.Component) r1
            java.util.Set r2 = r1.getDependencies()
            java.util.Iterator r2 = r2.iterator()
        L23:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto Lf
            java.lang.Object r3 = r2.next()
            com.google.firebase.components.Dependency r3 = (com.google.firebase.components.Dependency) r3
            boolean r4 = r3.isSet()
            if (r4 == 0) goto L53
            java.util.Map<java.lang.Class<?>, com.google.firebase.components.LazySet<?>> r4 = r6.lazySetMap
            java.lang.Class r5 = r3.getInterface()
            boolean r4 = r4.containsKey(r5)
            if (r4 != 0) goto L53
            java.util.Map<java.lang.Class<?>, com.google.firebase.components.LazySet<?>> r4 = r6.lazySetMap
            java.lang.Class r3 = r3.getInterface()
            java.util.Set r5 = java.util.Collections.emptySet()
            com.google.firebase.components.LazySet r5 = com.google.firebase.components.LazySet.fromCollection(r5)
            r4.put(r3, r5)
            goto L23
        L53:
            java.util.Map<java.lang.Class<?>, com.google.firebase.inject.Provider<?>> r4 = r6.lazyInstanceMap
            java.lang.Class r5 = r3.getInterface()
            boolean r4 = r4.containsKey(r5)
            if (r4 != 0) goto L23
            boolean r4 = r3.isRequired()
            if (r4 != 0) goto L79
            boolean r4 = r3.isSet()
            if (r4 != 0) goto L23
            java.util.Map<java.lang.Class<?>, com.google.firebase.inject.Provider<?>> r4 = r6.lazyInstanceMap
            java.lang.Class r3 = r3.getInterface()
            com.google.firebase.components.OptionalProvider r5 = com.google.firebase.components.OptionalProvider.empty()
            r4.put(r3, r5)
            goto L23
        L79:
            com.google.firebase.components.MissingDependencyException r0 = new com.google.firebase.components.MissingDependencyException
            java.lang.Class r2 = r3.getInterface()
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            java.lang.String r2 = "Unsatisfied dependency for component %s: %s"
            java.lang.String r1 = java.lang.String.format(r2, r1)
            r0.<init>(r1)
            throw r0
        L8d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.processDependencies():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.util.Collection<com.google.firebase.components.Component<?>> getAllComponentsForTest() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<com.google.firebase.components.Component<?>, com.google.firebase.inject.Provider<?>> r0 = r1.components
            java.util.Set r0 = r0.keySet()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.getAllComponentsForTest():java.util.Collection");
    }

    public static final class Builder {
        private final List<Component<?>> additionalComponents;
        private ComponentRegistrarProcessor componentRegistrarProcessor;
        private final Executor defaultExecutor;
        private final List<Provider<ComponentRegistrar>> lazyRegistrars;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.google.firebase.components.ComponentRegistrar lambda$addComponentRegistrar$0(com.google.firebase.components.ComponentRegistrar r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.Builder.lambda$addComponentRegistrar$0(com.google.firebase.components.ComponentRegistrar):com.google.firebase.components.ComponentRegistrar");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Builder(java.util.concurrent.Executor r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.lazyRegistrars = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.additionalComponents = r0
                com.google.firebase.components.ComponentRegistrarProcessor r0 = com.google.firebase.components.ComponentRegistrarProcessor.NOOP
                r1.componentRegistrarProcessor = r0
                r1.defaultExecutor = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.Builder.<init>(java.util.concurrent.Executor):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.google.firebase.components.ComponentRuntime.Builder addLazyComponentRegistrars(java.util.Collection<com.google.firebase.inject.Provider<com.google.firebase.components.ComponentRegistrar>> r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<com.google.firebase.inject.Provider<com.google.firebase.components.ComponentRegistrar>> r0 = r1.lazyRegistrars
                r0.addAll(r2)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.Builder.addLazyComponentRegistrars(java.util.Collection):com.google.firebase.components.ComponentRuntime$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.google.firebase.components.ComponentRuntime.Builder addComponentRegistrar(com.google.firebase.components.ComponentRegistrar r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<com.google.firebase.inject.Provider<com.google.firebase.components.ComponentRegistrar>> r0 = r2.lazyRegistrars
                com.google.firebase.components.ComponentRuntime$Builder$$ExternalSyntheticLambda0 r1 = new com.google.firebase.components.ComponentRuntime$Builder$$ExternalSyntheticLambda0
                r1.<init>(r3)
                r0.add(r1)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.Builder.addComponentRegistrar(com.google.firebase.components.ComponentRegistrar):com.google.firebase.components.ComponentRuntime$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.google.firebase.components.ComponentRuntime.Builder addComponent(com.google.firebase.components.Component<?> r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<com.google.firebase.components.Component<?>> r0 = r1.additionalComponents
                r0.add(r2)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.Builder.addComponent(com.google.firebase.components.Component):com.google.firebase.components.ComponentRuntime$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.google.firebase.components.ComponentRuntime.Builder setProcessor(com.google.firebase.components.ComponentRegistrarProcessor r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.componentRegistrarProcessor = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.Builder.setProcessor(com.google.firebase.components.ComponentRegistrarProcessor):com.google.firebase.components.ComponentRuntime$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.google.firebase.components.ComponentRuntime build() {
            /*
                r7 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.components.ComponentRuntime r6 = new com.google.firebase.components.ComponentRuntime
                java.util.concurrent.Executor r1 = r7.defaultExecutor
                java.util.List<com.google.firebase.inject.Provider<com.google.firebase.components.ComponentRegistrar>> r2 = r7.lazyRegistrars
                java.util.List<com.google.firebase.components.Component<?>> r3 = r7.additionalComponents
                com.google.firebase.components.ComponentRegistrarProcessor r4 = r7.componentRegistrarProcessor
                r5 = 0
                r0 = r6
                r0.<init>(r1, r2, r3, r4, r5)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentRuntime.Builder.build():com.google.firebase.components.ComponentRuntime");
        }
    }
}
