package com.bumptech.glide.annotation.compiler;

import java.util.List;
import java.util.Set;
import javax.annotation.processing.ProcessingEnvironment;
import javax.lang.model.element.TypeElement;

/* JADX INFO: loaded from: classes.dex */
final class AppModuleProcessor {
    private static final String COMPILER_PACKAGE_NAME;
    private final List<TypeElement> appGlideModules;
    private final AppModuleGenerator appModuleGenerator;
    private final GlideGenerator glideGenerator;
    private final ProcessingEnvironment processingEnv;
    private final ProcessorUtil processorUtil;
    private final RequestBuilderGenerator requestBuilderGenerator;
    private final RequestManagerFactoryGenerator requestManagerFactoryGenerator;
    private final RequestManagerGenerator requestManagerGenerator;
    private final RequestOptionsGenerator requestOptionsGenerator;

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
            java.lang.Class<com.bumptech.glide.annotation.compiler.GlideAnnotationProcessor> r0 = com.bumptech.glide.annotation.compiler.GlideAnnotationProcessor.class
            java.lang.Package r0 = r0.getPackage()
            java.lang.String r0 = r0.getName()
            com.bumptech.glide.annotation.compiler.AppModuleProcessor.COMPILER_PACKAGE_NAME = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.AppModuleProcessor.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    AppModuleProcessor(javax.annotation.processing.ProcessingEnvironment r2, com.bumptech.glide.annotation.compiler.ProcessorUtil r3) {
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
            r1.appGlideModules = r0
            r1.processingEnv = r2
            r1.processorUtil = r3
            com.bumptech.glide.annotation.compiler.AppModuleGenerator r0 = new com.bumptech.glide.annotation.compiler.AppModuleGenerator
            r0.<init>(r3)
            r1.appModuleGenerator = r0
            com.bumptech.glide.annotation.compiler.RequestOptionsGenerator r0 = new com.bumptech.glide.annotation.compiler.RequestOptionsGenerator
            r0.<init>(r2, r3)
            r1.requestOptionsGenerator = r0
            com.bumptech.glide.annotation.compiler.RequestManagerGenerator r0 = new com.bumptech.glide.annotation.compiler.RequestManagerGenerator
            r0.<init>(r2, r3)
            r1.requestManagerGenerator = r0
            com.bumptech.glide.annotation.compiler.RequestManagerFactoryGenerator r0 = new com.bumptech.glide.annotation.compiler.RequestManagerFactoryGenerator
            r0.<init>(r2)
            r1.requestManagerFactoryGenerator = r0
            com.bumptech.glide.annotation.compiler.GlideGenerator r0 = new com.bumptech.glide.annotation.compiler.GlideGenerator
            r0.<init>(r2, r3)
            r1.glideGenerator = r0
            com.bumptech.glide.annotation.compiler.RequestBuilderGenerator r0 = new com.bumptech.glide.annotation.compiler.RequestBuilderGenerator
            r0.<init>(r2, r3)
            r1.requestBuilderGenerator = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.AppModuleProcessor.<init>(javax.annotation.processing.ProcessingEnvironment, com.bumptech.glide.annotation.compiler.ProcessorUtil):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void processModules(java.util.Set<? extends javax.lang.model.element.TypeElement> r2, javax.annotation.processing.RoundEnvironment r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.annotation.compiler.ProcessorUtil r2 = r1.processorUtil
            java.lang.Class<com.bumptech.glide.annotation.GlideModule> r0 = com.bumptech.glide.annotation.GlideModule.class
            java.util.List r2 = r2.getElementsFor(r0, r3)
            java.util.Iterator r2 = r2.iterator()
        L11:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L2b
            java.lang.Object r3 = r2.next()
            javax.lang.model.element.TypeElement r3 = (javax.lang.model.element.TypeElement) r3
            com.bumptech.glide.annotation.compiler.ProcessorUtil r0 = r1.processorUtil
            boolean r0 = r0.isAppGlideModule(r3)
            if (r0 == 0) goto L11
            java.util.List<javax.lang.model.element.TypeElement> r0 = r1.appGlideModules
            r0.add(r3)
            goto L11
        L2b:
            com.bumptech.glide.annotation.compiler.ProcessorUtil r2 = r1.processorUtil
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "got app modules: "
            r3.<init>(r0)
            java.util.List<javax.lang.model.element.TypeElement> r0 = r1.appGlideModules
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            r2.debugLog(r3)
            java.util.List<javax.lang.model.element.TypeElement> r2 = r1.appGlideModules
            int r2 = r2.size()
            r3 = 1
            if (r2 > r3) goto L4b
            return
        L4b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "You cannot have more than one AppGlideModule, found: "
            r3.<init>(r0)
            java.util.List<javax.lang.model.element.TypeElement> r0 = r1.appGlideModules
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.AppModuleProcessor.processModules(java.util.Set, javax.annotation.processing.RoundEnvironment):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean maybeWriteAppModule() {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<javax.lang.model.element.TypeElement> r0 = r7.appGlideModules
            boolean r0 = r0.isEmpty()
            r1 = 0
            if (r0 == 0) goto Lf
            return r1
        Lf:
            java.util.List<javax.lang.model.element.TypeElement> r0 = r7.appGlideModules
            java.lang.Object r0 = r0.get(r1)
            javax.lang.model.element.TypeElement r0 = (javax.lang.model.element.TypeElement) r0
            com.bumptech.glide.annotation.compiler.ProcessorUtil r1 = r7.processorUtil
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Processing app module: "
            r2.<init>(r3)
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            r1.debugLog(r2)
            javax.annotation.processing.ProcessingEnvironment r1 = r7.processingEnv
            javax.lang.model.util.Elements r1 = r1.getElementUtils()
            java.lang.String r2 = com.bumptech.glide.annotation.compiler.AppModuleProcessor.COMPILER_PACKAGE_NAME
            javax.lang.model.element.PackageElement r1 = r1.getPackageElement(r2)
            com.bumptech.glide.annotation.compiler.AppModuleProcessor$FoundIndexedClassNames r1 = r7.getIndexedClassNames(r1)
            javax.lang.model.element.Element r2 = r0.getEnclosingElement()
            java.lang.String r2 = r2.toString()
            com.bumptech.glide.annotation.compiler.RequestOptionsGenerator r3 = r7.requestOptionsGenerator
            java.util.Set r4 = com.bumptech.glide.annotation.compiler.AppModuleProcessor.FoundIndexedClassNames.access$000(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r3 = r3.generate(r2, r4)
            r7.writeRequestOptions(r2, r3)
            com.bumptech.glide.annotation.compiler.RequestBuilderGenerator r4 = r7.requestBuilderGenerator
            java.util.Set r5 = com.bumptech.glide.annotation.compiler.AppModuleProcessor.FoundIndexedClassNames.access$000(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r4 = r4.generate(r2, r5, r3)
            r7.writeRequestBuilder(r2, r4)
            com.bumptech.glide.annotation.compiler.RequestManagerGenerator r5 = r7.requestManagerGenerator
            java.util.Set r6 = com.bumptech.glide.annotation.compiler.AppModuleProcessor.FoundIndexedClassNames.access$000(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r3 = r5.generate(r2, r3, r4, r6)
            r7.writeRequestManager(r2, r3)
            com.bumptech.glide.annotation.compiler.RequestManagerFactoryGenerator r4 = r7.requestManagerFactoryGenerator
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r4 = r4.generate(r2, r3)
            r7.writeRequestManagerFactory(r4)
            com.bumptech.glide.annotation.compiler.GlideGenerator r4 = r7.glideGenerator
            java.lang.String r5 = r7.getGlideName(r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r3 = r4.generate(r2, r5, r3)
            r7.writeGlide(r2, r3)
            com.bumptech.glide.annotation.compiler.AppModuleGenerator r2 = r7.appModuleGenerator
            java.util.Set r3 = com.bumptech.glide.annotation.compiler.AppModuleProcessor.FoundIndexedClassNames.access$100(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r0 = r2.generate(r0, r3)
            r7.writeAppModule(r0)
            com.bumptech.glide.annotation.compiler.ProcessorUtil r0 = r7.processorUtil
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Wrote GeneratedAppGlideModule with: "
            r2.<init>(r3)
            java.util.Set r1 = com.bumptech.glide.annotation.compiler.AppModuleProcessor.FoundIndexedClassNames.access$100(r1)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r1 = r1.toString()
            r0.infoLog(r1)
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.AppModuleProcessor.maybeWriteAppModule():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.String getGlideName(javax.lang.model.element.TypeElement r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.bumptech.glide.annotation.GlideModule> r0 = com.bumptech.glide.annotation.GlideModule.class
            java.lang.annotation.Annotation r2 = r2.getAnnotation(r0)
            com.bumptech.glide.annotation.GlideModule r2 = (com.bumptech.glide.annotation.GlideModule) r2
            java.lang.String r2 = r2.glideName()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.AppModuleProcessor.getGlideName(javax.lang.model.element.TypeElement):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.annotation.compiler.AppModuleProcessor.FoundIndexedClassNames getIndexedClassNames(javax.lang.model.element.PackageElement r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            java.util.List r5 = r5.getEnclosedElements()
            java.util.Iterator r5 = r5.iterator()
        L17:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L3c
            java.lang.Object r2 = r5.next()
            javax.lang.model.element.Element r2 = (javax.lang.model.element.Element) r2
            java.lang.Class<com.bumptech.glide.annotation.compiler.Index> r3 = com.bumptech.glide.annotation.compiler.Index.class
            java.lang.annotation.Annotation r2 = r2.getAnnotation(r3)
            com.bumptech.glide.annotation.compiler.Index r2 = (com.bumptech.glide.annotation.compiler.Index) r2
            if (r2 == 0) goto L17
            java.lang.String[] r3 = r2.modules()
            java.util.Collections.addAll(r0, r3)
            java.lang.String[] r2 = r2.extensions()
            java.util.Collections.addAll(r1, r2)
            goto L17
        L3c:
            com.bumptech.glide.annotation.compiler.ProcessorUtil r5 = r4.processorUtil
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Found GlideModules: "
            r2.<init>(r3)
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            r5.debugLog(r2)
            com.bumptech.glide.annotation.compiler.AppModuleProcessor$FoundIndexedClassNames r5 = new com.bumptech.glide.annotation.compiler.AppModuleProcessor$FoundIndexedClassNames
            r2 = 0
            r5.<init>(r0, r1, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.AppModuleProcessor.getIndexedClassNames(javax.lang.model.element.PackageElement):com.bumptech.glide.annotation.compiler.AppModuleProcessor$FoundIndexedClassNames");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void writeGlide(java.lang.String r2, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.annotation.compiler.ProcessorUtil r0 = r1.processorUtil
            r0.writeClass(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.AppModuleProcessor.writeGlide(java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void writeRequestManager(java.lang.String r2, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.annotation.compiler.ProcessorUtil r0 = r1.processorUtil
            r0.writeClass(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.AppModuleProcessor.writeRequestManager(java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void writeRequestManagerFactory(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.annotation.compiler.ProcessorUtil r0 = r2.processorUtil
            java.lang.String r1 = "com.bumptech.glide"
            r0.writeClass(r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.AppModuleProcessor.writeRequestManagerFactory(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void writeAppModule(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.annotation.compiler.ProcessorUtil r0 = r2.processorUtil
            java.lang.String r1 = "com.bumptech.glide"
            r0.writeClass(r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.AppModuleProcessor.writeAppModule(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void writeRequestOptions(java.lang.String r2, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.annotation.compiler.ProcessorUtil r0 = r1.processorUtil
            r0.writeClass(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.AppModuleProcessor.writeRequestOptions(java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void writeRequestBuilder(java.lang.String r2, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.annotation.compiler.ProcessorUtil r0 = r1.processorUtil
            r0.writeClass(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.AppModuleProcessor.writeRequestBuilder(java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec):void");
    }

    private static final class FoundIndexedClassNames {
        private final Set<String> extensions;
        private final Set<String> glideModules;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ FoundIndexedClassNames(java.util.Set r2, java.util.Set r3, com.bumptech.glide.annotation.compiler.AppModuleProcessor.AnonymousClass1 r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.AppModuleProcessor.FoundIndexedClassNames.<init>(java.util.Set, java.util.Set, com.bumptech.glide.annotation.compiler.AppModuleProcessor$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.util.Set access$000(com.bumptech.glide.annotation.compiler.AppModuleProcessor.FoundIndexedClassNames r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Set<java.lang.String> r1 = r1.extensions
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.AppModuleProcessor.FoundIndexedClassNames.access$000(com.bumptech.glide.annotation.compiler.AppModuleProcessor$FoundIndexedClassNames):java.util.Set");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.util.Set access$100(com.bumptech.glide.annotation.compiler.AppModuleProcessor.FoundIndexedClassNames r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Set<java.lang.String> r1 = r1.glideModules
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.AppModuleProcessor.FoundIndexedClassNames.access$100(com.bumptech.glide.annotation.compiler.AppModuleProcessor$FoundIndexedClassNames):java.util.Set");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private FoundIndexedClassNames(java.util.Set<java.lang.String> r2, java.util.Set<java.lang.String> r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.glideModules = r2
                r1.extensions = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.AppModuleProcessor.FoundIndexedClassNames.<init>(java.util.Set, java.util.Set):void");
        }
    }
}
