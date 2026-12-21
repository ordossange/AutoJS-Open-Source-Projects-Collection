package com.google.firebase.tracing;

import com.google.firebase.components.ComponentRegistrarProcessor;

/* JADX INFO: loaded from: classes.dex */
public class ComponentMonitor implements ComponentRegistrarProcessor {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ComponentMonitor() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.tracing.ComponentMonitor.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.components.ComponentRegistrarProcessor
    public java.util.List<com.google.firebase.components.Component<?>> processRegistrar(com.google.firebase.components.ComponentRegistrar r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r5 = r5.getComponents()
            java.util.Iterator r5 = r5.iterator()
        L12:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L31
            java.lang.Object r1 = r5.next()
            com.google.firebase.components.Component r1 = (com.google.firebase.components.Component) r1
            java.lang.String r2 = r1.getName()
            if (r2 == 0) goto L2d
            com.google.firebase.tracing.ComponentMonitor$$ExternalSyntheticLambda0 r3 = new com.google.firebase.tracing.ComponentMonitor$$ExternalSyntheticLambda0
            r3.<init>(r2, r1)
            com.google.firebase.components.Component r1 = r1.withFactory(r3)
        L2d:
            r0.add(r1)
            goto L12
        L31:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.tracing.ComponentMonitor.processRegistrar(com.google.firebase.components.ComponentRegistrar):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.lang.Object lambda$processRegistrar$0(java.lang.String r1, com.google.firebase.components.Component r2, com.google.firebase.components.ComponentContainer r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.tracing.FirebaseTrace.pushTrace(r1)     // Catch: java.lang.Throwable -> L14
            com.google.firebase.components.ComponentFactory r1 = r2.getFactory()     // Catch: java.lang.Throwable -> L14
            java.lang.Object r1 = r1.create(r3)     // Catch: java.lang.Throwable -> L14
            com.google.firebase.tracing.FirebaseTrace.popTrace()
            return r1
        L14:
            r1 = move-exception
            com.google.firebase.tracing.FirebaseTrace.popTrace()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.tracing.ComponentMonitor.lambda$processRegistrar$0(java.lang.String, com.google.firebase.components.Component, com.google.firebase.components.ComponentContainer):java.lang.Object");
    }
}
