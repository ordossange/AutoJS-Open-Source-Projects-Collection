package com.bumptech.glide.annotation.compiler;

/* JADX INFO: loaded from: classes.dex */
final class ExtensionProcessor {
    private final GlideExtensionValidator extensionValidator;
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
    ExtensionProcessor(javax.annotation.processing.ProcessingEnvironment r2, com.bumptech.glide.annotation.compiler.ProcessorUtil r3, com.bumptech.glide.annotation.compiler.IndexerGenerator r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.processorUtil = r3
            r1.indexerGenerator = r4
            com.bumptech.glide.annotation.compiler.GlideExtensionValidator r4 = new com.bumptech.glide.annotation.compiler.GlideExtensionValidator
            r4.<init>(r2, r3)
            r1.extensionValidator = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ExtensionProcessor.<init>(javax.annotation.processing.ProcessingEnvironment, com.bumptech.glide.annotation.compiler.ProcessorUtil, com.bumptech.glide.annotation.compiler.IndexerGenerator):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean processExtensions(javax.annotation.processing.RoundEnvironment r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.annotation.compiler.ProcessorUtil r0 = r5.processorUtil
            java.lang.Class<com.bumptech.glide.annotation.GlideExtension> r1 = com.bumptech.glide.annotation.GlideExtension.class
            java.util.List r6 = r0.getElementsFor(r1, r6)
            com.bumptech.glide.annotation.compiler.ProcessorUtil r0 = r5.processorUtil
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Processing types : "
            r1.<init>(r2)
            java.lang.StringBuilder r1 = r1.append(r6)
            java.lang.String r1 = r1.toString()
            r0.debugLog(r1)
            java.util.Iterator r0 = r6.iterator()
        L25:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L4f
            java.lang.Object r1 = r0.next()
            javax.lang.model.element.TypeElement r1 = (javax.lang.model.element.TypeElement) r1
            com.bumptech.glide.annotation.compiler.GlideExtensionValidator r2 = r5.extensionValidator
            r2.validateExtension(r1)
            com.bumptech.glide.annotation.compiler.ProcessorUtil r2 = r5.processorUtil
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Processing elements: "
            r3.<init>(r4)
            java.util.List r1 = r1.getEnclosedElements()
            java.lang.StringBuilder r1 = r3.append(r1)
            java.lang.String r1 = r1.toString()
            r2.debugLog(r1)
            goto L25
        L4f:
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L57
            r6 = 0
            return r6
        L57:
            com.bumptech.glide.annotation.compiler.IndexerGenerator r0 = r5.indexerGenerator
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r6 = r0.generate(r6)
            com.bumptech.glide.annotation.compiler.ProcessorUtil r0 = r5.processorUtil
            r0.writeIndexer(r6)
            r6 = 1
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ExtensionProcessor.processExtensions(javax.annotation.processing.RoundEnvironment):boolean");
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
            java.lang.Class<com.bumptech.glide.annotation.GlideExtension> r0 = com.bumptech.glide.annotation.GlideExtension.class
            java.lang.String r0 = r0.getName()
            java.util.Set r0 = java.util.Collections.singleton(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ExtensionProcessor.getSupportedAnnotationTypes():java.util.Set");
    }
}
