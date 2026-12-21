package com.google.firebase.components;

import com.google.firebase.events.Publisher;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class RestrictedComponentContainer extends AbstractComponentContainer {
    private final Set<Class<?>> allowedDeferredInterfaces;
    private final Set<Class<?>> allowedDirectInterfaces;
    private final Set<Class<?>> allowedProviderInterfaces;
    private final Set<Class<?>> allowedPublishedEvents;
    private final Set<Class<?>> allowedSetDirectInterfaces;
    private final Set<Class<?>> allowedSetProviderInterfaces;
    private final ComponentContainer delegateContainer;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    RestrictedComponentContainer(com.google.firebase.components.Component<?> r9, com.google.firebase.components.ComponentContainer r10) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r8.<init>()
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
            java.util.HashSet r4 = new java.util.HashSet
            r4.<init>()
            java.util.Set r5 = r9.getDependencies()
            java.util.Iterator r5 = r5.iterator()
        L29:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L75
            java.lang.Object r6 = r5.next()
            com.google.firebase.components.Dependency r6 = (com.google.firebase.components.Dependency) r6
            boolean r7 = r6.isDirectInjection()
            if (r7 == 0) goto L51
            boolean r7 = r6.isSet()
            if (r7 == 0) goto L49
            java.lang.Class r6 = r6.getInterface()
            r3.add(r6)
            goto L29
        L49:
            java.lang.Class r6 = r6.getInterface()
            r0.add(r6)
            goto L29
        L51:
            boolean r7 = r6.isDeferred()
            if (r7 == 0) goto L5f
            java.lang.Class r6 = r6.getInterface()
            r2.add(r6)
            goto L29
        L5f:
            boolean r7 = r6.isSet()
            if (r7 == 0) goto L6d
            java.lang.Class r6 = r6.getInterface()
            r4.add(r6)
            goto L29
        L6d:
            java.lang.Class r6 = r6.getInterface()
            r1.add(r6)
            goto L29
        L75:
            java.util.Set r5 = r9.getPublishedEvents()
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L84
            java.lang.Class<com.google.firebase.events.Publisher> r5 = com.google.firebase.events.Publisher.class
            r0.add(r5)
        L84:
            java.util.Set r0 = java.util.Collections.unmodifiableSet(r0)
            r8.allowedDirectInterfaces = r0
            java.util.Set r0 = java.util.Collections.unmodifiableSet(r1)
            r8.allowedProviderInterfaces = r0
            java.util.Set r0 = java.util.Collections.unmodifiableSet(r2)
            r8.allowedDeferredInterfaces = r0
            java.util.Set r0 = java.util.Collections.unmodifiableSet(r3)
            r8.allowedSetDirectInterfaces = r0
            java.util.Set r0 = java.util.Collections.unmodifiableSet(r4)
            r8.allowedSetProviderInterfaces = r0
            java.util.Set r9 = r9.getPublishedEvents()
            r8.allowedPublishedEvents = r9
            r8.delegateContainer = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.RestrictedComponentContainer.<init>(com.google.firebase.components.Component, com.google.firebase.components.ComponentContainer):void");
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
    public <T> T get(java.lang.Class<T> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set<java.lang.Class<?>> r0 = r2.allowedDirectInterfaces
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto L26
            com.google.firebase.components.ComponentContainer r0 = r2.delegateContainer
            java.lang.Object r0 = r0.get(r3)
            java.lang.Class<com.google.firebase.events.Publisher> r1 = com.google.firebase.events.Publisher.class
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L1c
            return r0
        L1c:
            com.google.firebase.components.RestrictedComponentContainer$RestrictedPublisher r3 = new com.google.firebase.components.RestrictedComponentContainer$RestrictedPublisher
            java.util.Set<java.lang.Class<?>> r1 = r2.allowedPublishedEvents
            com.google.firebase.events.Publisher r0 = (com.google.firebase.events.Publisher) r0
            r3.<init>(r1, r0)
            return r3
        L26:
            com.google.firebase.components.DependencyException r0 = new com.google.firebase.components.DependencyException
            java.lang.String r1 = "Attempting to request an undeclared dependency %s."
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r3 = java.lang.String.format(r1, r3)
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.RestrictedComponentContainer.get(java.lang.Class):java.lang.Object");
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
    public <T> com.google.firebase.inject.Provider<T> getProvider(java.lang.Class<T> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set<java.lang.Class<?>> r0 = r2.allowedProviderInterfaces
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto L14
            com.google.firebase.components.ComponentContainer r0 = r2.delegateContainer
            com.google.firebase.inject.Provider r3 = r0.getProvider(r3)
            return r3
        L14:
            com.google.firebase.components.DependencyException r0 = new com.google.firebase.components.DependencyException
            java.lang.String r1 = "Attempting to request an undeclared dependency Provider<%s>."
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r3 = java.lang.String.format(r1, r3)
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.RestrictedComponentContainer.getProvider(java.lang.Class):com.google.firebase.inject.Provider");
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
    public <T> com.google.firebase.inject.Deferred<T> getDeferred(java.lang.Class<T> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set<java.lang.Class<?>> r0 = r2.allowedDeferredInterfaces
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto L14
            com.google.firebase.components.ComponentContainer r0 = r2.delegateContainer
            com.google.firebase.inject.Deferred r3 = r0.getDeferred(r3)
            return r3
        L14:
            com.google.firebase.components.DependencyException r0 = new com.google.firebase.components.DependencyException
            java.lang.String r1 = "Attempting to request an undeclared dependency Deferred<%s>."
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r3 = java.lang.String.format(r1, r3)
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.RestrictedComponentContainer.getDeferred(java.lang.Class):com.google.firebase.inject.Deferred");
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
    public <T> com.google.firebase.inject.Provider<java.util.Set<T>> setOfProvider(java.lang.Class<T> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set<java.lang.Class<?>> r0 = r2.allowedSetProviderInterfaces
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto L14
            com.google.firebase.components.ComponentContainer r0 = r2.delegateContainer
            com.google.firebase.inject.Provider r3 = r0.setOfProvider(r3)
            return r3
        L14:
            com.google.firebase.components.DependencyException r0 = new com.google.firebase.components.DependencyException
            java.lang.String r1 = "Attempting to request an undeclared dependency Provider<Set<%s>>."
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r3 = java.lang.String.format(r1, r3)
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.RestrictedComponentContainer.setOfProvider(java.lang.Class):com.google.firebase.inject.Provider");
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
    public <T> java.util.Set<T> setOf(java.lang.Class<T> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set<java.lang.Class<?>> r0 = r2.allowedSetDirectInterfaces
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto L14
            com.google.firebase.components.ComponentContainer r0 = r2.delegateContainer
            java.util.Set r3 = r0.setOf(r3)
            return r3
        L14:
            com.google.firebase.components.DependencyException r0 = new com.google.firebase.components.DependencyException
            java.lang.String r1 = "Attempting to request an undeclared dependency Set<%s>."
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r3 = java.lang.String.format(r1, r3)
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.RestrictedComponentContainer.setOf(java.lang.Class):java.util.Set");
    }

    private static class RestrictedPublisher implements Publisher {
        private final Set<Class<?>> allowedPublishedEvents;
        private final Publisher delegate;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public RestrictedPublisher(java.util.Set<java.lang.Class<?>> r2, com.google.firebase.events.Publisher r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.allowedPublishedEvents = r2
                r1.delegate = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.RestrictedComponentContainer.RestrictedPublisher.<init>(java.util.Set, com.google.firebase.events.Publisher):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.firebase.events.Publisher
        public void publish(com.google.firebase.events.Event<?> r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Set<java.lang.Class<?>> r0 = r2.allowedPublishedEvents
                java.lang.Class r1 = r3.getType()
                boolean r0 = r0.contains(r1)
                if (r0 == 0) goto L17
                com.google.firebase.events.Publisher r0 = r2.delegate
                r0.publish(r3)
                return
            L17:
                com.google.firebase.components.DependencyException r0 = new com.google.firebase.components.DependencyException
                java.lang.String r1 = "Attempting to publish an undeclared event %s."
                java.lang.Object[] r3 = new java.lang.Object[]{r3}
                java.lang.String r3 = java.lang.String.format(r1, r3)
                r0.<init>(r3)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.RestrictedComponentContainer.RestrictedPublisher.publish(com.google.firebase.events.Event):void");
        }
    }
}
