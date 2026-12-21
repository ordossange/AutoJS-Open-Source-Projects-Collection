package com.bumptech.glide.annotation.compiler;

import javax.annotation.processing.AbstractProcessor;

/* JADX INFO: loaded from: classes.dex */
public final class GlideAnnotationProcessor extends AbstractProcessor {
    private AppModuleProcessor appModuleProcessor;
    private ExtensionProcessor extensionProcessor;
    private boolean isGeneratedAppGlideModuleWritten;
    private LibraryModuleProcessor libraryModuleProcessor;
    private ProcessorUtil processorUtil;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public GlideAnnotationProcessor() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideAnnotationProcessor.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void init(javax.annotation.processing.ProcessingEnvironment r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            super.init(r4)     // Catch: java.lang.Throwable -> L34
            com.bumptech.glide.annotation.compiler.ProcessorUtil r0 = new com.bumptech.glide.annotation.compiler.ProcessorUtil     // Catch: java.lang.Throwable -> L34
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L34
            r3.processorUtil = r0     // Catch: java.lang.Throwable -> L34
            com.bumptech.glide.annotation.compiler.IndexerGenerator r0 = new com.bumptech.glide.annotation.compiler.IndexerGenerator     // Catch: java.lang.Throwable -> L34
            com.bumptech.glide.annotation.compiler.ProcessorUtil r1 = r3.processorUtil     // Catch: java.lang.Throwable -> L34
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L34
            com.bumptech.glide.annotation.compiler.LibraryModuleProcessor r1 = new com.bumptech.glide.annotation.compiler.LibraryModuleProcessor     // Catch: java.lang.Throwable -> L34
            com.bumptech.glide.annotation.compiler.ProcessorUtil r2 = r3.processorUtil     // Catch: java.lang.Throwable -> L34
            r1.<init>(r2, r0)     // Catch: java.lang.Throwable -> L34
            r3.libraryModuleProcessor = r1     // Catch: java.lang.Throwable -> L34
            com.bumptech.glide.annotation.compiler.AppModuleProcessor r1 = new com.bumptech.glide.annotation.compiler.AppModuleProcessor     // Catch: java.lang.Throwable -> L34
            com.bumptech.glide.annotation.compiler.ProcessorUtil r2 = r3.processorUtil     // Catch: java.lang.Throwable -> L34
            r1.<init>(r4, r2)     // Catch: java.lang.Throwable -> L34
            r3.appModuleProcessor = r1     // Catch: java.lang.Throwable -> L34
            com.bumptech.glide.annotation.compiler.ExtensionProcessor r1 = new com.bumptech.glide.annotation.compiler.ExtensionProcessor     // Catch: java.lang.Throwable -> L34
            com.bumptech.glide.annotation.compiler.ProcessorUtil r2 = r3.processorUtil     // Catch: java.lang.Throwable -> L34
            r1.<init>(r4, r2, r0)     // Catch: java.lang.Throwable -> L34
            r3.extensionProcessor = r1     // Catch: java.lang.Throwable -> L34
            monitor-exit(r3)
            return
        L34:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L34
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideAnnotationProcessor.init(javax.annotation.processing.ProcessingEnvironment):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.Set<java.lang.String> getSupportedAnnotationTypes() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            com.bumptech.glide.annotation.compiler.LibraryModuleProcessor r1 = r2.libraryModuleProcessor
            java.util.Set r1 = r1.getSupportedAnnotationTypes()
            r0.addAll(r1)
            com.bumptech.glide.annotation.compiler.ExtensionProcessor r1 = r2.extensionProcessor
            java.util.Set r1 = r1.getSupportedAnnotationTypes()
            r0.addAll(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideAnnotationProcessor.getSupportedAnnotationTypes():java.util.Set");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public javax.lang.model.SourceVersion getSupportedSourceVersion() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            javax.lang.model.SourceVersion r0 = javax.lang.model.SourceVersion.latestSupported()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideAnnotationProcessor.getSupportedSourceVersion():javax.lang.model.SourceVersion");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean process(java.util.Set<? extends javax.lang.model.element.TypeElement> r4, javax.annotation.processing.RoundEnvironment r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.annotation.compiler.ProcessorUtil r0 = r3.processorUtil
            r0.process()
            com.bumptech.glide.annotation.compiler.LibraryModuleProcessor r0 = r3.libraryModuleProcessor
            boolean r0 = r0.processModules(r5)
            com.bumptech.glide.annotation.compiler.ExtensionProcessor r1 = r3.extensionProcessor
            boolean r1 = r1.processExtensions(r5)
            com.bumptech.glide.annotation.compiler.AppModuleProcessor r2 = r3.appModuleProcessor
            r2.processModules(r4, r5)
            r4 = 1
            if (r1 != 0) goto L2e
            if (r0 == 0) goto L21
            goto L2e
        L21:
            boolean r5 = r3.isGeneratedAppGlideModuleWritten
            if (r5 != 0) goto L2d
            com.bumptech.glide.annotation.compiler.AppModuleProcessor r5 = r3.appModuleProcessor
            boolean r5 = r5.maybeWriteAppModule()
            r3.isGeneratedAppGlideModuleWritten = r5
        L2d:
            return r4
        L2e:
            boolean r5 = r3.isGeneratedAppGlideModuleWritten
            if (r5 != 0) goto L33
            return r4
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Cannot process annotations after writing AppGlideModule"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideAnnotationProcessor.process(java.util.Set, javax.annotation.processing.RoundEnvironment):boolean");
    }
}
