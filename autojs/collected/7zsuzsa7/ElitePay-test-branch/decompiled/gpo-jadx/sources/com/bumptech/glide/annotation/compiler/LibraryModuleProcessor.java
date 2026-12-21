package com.bumptech.glide.annotation.compiler;

/* JADX INFO: loaded from: classes.dex */
final class LibraryModuleProcessor {
    private final IndexerGenerator indexerGenerator;
    private final ProcessorUtil processorUtil;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    LibraryModuleProcessor(com.bumptech.glide.annotation.compiler.ProcessorUtil r2, com.bumptech.glide.annotation.compiler.IndexerGenerator r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.processorUtil = r2
            r1.indexerGenerator = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.LibraryModuleProcessor.<init>(com.bumptech.glide.annotation.compiler.ProcessorUtil, com.bumptech.glide.annotation.compiler.IndexerGenerator):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean processModules(javax.annotation.processing.RoundEnvironment r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.bumptech.glide.annotation.compiler.ProcessorUtil r1 = r3.processorUtil
            java.lang.Class<com.bumptech.glide.annotation.GlideModule> r2 = com.bumptech.glide.annotation.GlideModule.class
            java.util.List r4 = r1.getElementsFor(r2, r4)
            java.util.Iterator r4 = r4.iterator()
        L16:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L4c
            java.lang.Object r1 = r4.next()
            javax.lang.model.element.TypeElement r1 = (javax.lang.model.element.TypeElement) r1
            com.bumptech.glide.annotation.compiler.ProcessorUtil r2 = r3.processorUtil
            boolean r2 = r2.isAppGlideModule(r1)
            if (r2 == 0) goto L2b
            goto L16
        L2b:
            com.bumptech.glide.annotation.compiler.ProcessorUtil r2 = r3.processorUtil
            boolean r2 = r2.isLibraryGlideModule(r1)
            if (r2 == 0) goto L37
            r0.add(r1)
            goto L16
        L37:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "@GlideModule can only be applied to LibraryGlideModule and AppGlideModule implementations, not: "
            r0.<init>(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r4.<init>(r0)
            throw r4
        L4c:
            com.bumptech.glide.annotation.compiler.ProcessorUtil r4 = r3.processorUtil
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "got child modules: "
            r1.<init>(r2)
            java.lang.StringBuilder r1 = r1.append(r0)
            java.lang.String r1 = r1.toString()
            r4.debugLog(r1)
            boolean r4 = r0.isEmpty()
            if (r4 == 0) goto L68
            r4 = 0
            return r4
        L68:
            com.bumptech.glide.annotation.compiler.IndexerGenerator r4 = r3.indexerGenerator
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r4 = r4.generate(r0)
            com.bumptech.glide.annotation.compiler.ProcessorUtil r0 = r3.processorUtil
            r0.writeIndexer(r4)
            com.bumptech.glide.annotation.compiler.ProcessorUtil r4 = r3.processorUtil
            java.lang.String r0 = "Wrote an Indexer this round, skipping the app module to ensure all indexers are found"
            r4.debugLog(r0)
            r4 = 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.LibraryModuleProcessor.processModules(javax.annotation.processing.RoundEnvironment):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.util.Set<java.lang.String> getSupportedAnnotationTypes() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.bumptech.glide.annotation.GlideModule> r0 = com.bumptech.glide.annotation.GlideModule.class
            java.lang.String r0 = r0.getName()
            java.util.Set r0 = java.util.Collections.singleton(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.LibraryModuleProcessor.getSupportedAnnotationTypes():java.util.Set");
    }
}
