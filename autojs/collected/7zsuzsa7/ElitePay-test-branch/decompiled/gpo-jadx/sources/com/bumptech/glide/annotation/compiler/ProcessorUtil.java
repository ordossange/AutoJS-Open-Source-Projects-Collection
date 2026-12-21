package com.bumptech.glide.annotation.compiler;

import com.bumptech.glide.repackaged.com.google.common.base.Function;
import com.bumptech.glide.repackaged.com.google.common.base.Predicate;
import com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName;
import javax.annotation.processing.ProcessingEnvironment;
import javax.lang.model.element.Element;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.TypeElement;
import javax.lang.model.type.TypeMirror;

/* JADX INFO: loaded from: classes.dex */
final class ProcessorUtil {
    private static final ClassName ANDROIDX_CHECK_RESULT_ANNOTATION;
    private static final ClassName ANDROIDX_NONNULL_ANNOTATION;
    private static final ClassName CHECK_RESULT_ANNOTATION;
    private static final String COMPILER_PACKAGE_NAME;
    private static final ClassName JETBRAINS_NOTNULL_ANNOTATION;
    private static final ClassName NONNULL_ANNOTATION;
    private final TypeElement appGlideModuleType;
    private final TypeElement libraryGlideModuleType;
    private final ProcessingEnvironment processingEnv;
    private int round;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void debugLog(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.debugLog(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName access$000(com.bumptech.glide.annotation.compiler.ProcessorUtil r1, javax.lang.model.element.Element r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r1 = r1.getJavadocSafeName(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.access$000(com.bumptech.glide.annotation.compiler.ProcessorUtil, javax.lang.model.element.Element):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ boolean access$200(com.bumptech.glide.annotation.compiler.ProcessorUtil r1, javax.lang.model.element.ExecutableElement r2, javax.lang.model.type.TypeMirror r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = r1.isReturnValueTypeMatching(r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.access$200(com.bumptech.glide.annotation.compiler.ProcessorUtil, javax.lang.model.element.ExecutableElement, javax.lang.model.type.TypeMirror):boolean");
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
            java.lang.Class<com.bumptech.glide.annotation.compiler.GlideAnnotationProcessor> r0 = com.bumptech.glide.annotation.compiler.GlideAnnotationProcessor.class
            java.lang.Package r0 = r0.getPackage()
            java.lang.String r0 = r0.getName()
            com.bumptech.glide.annotation.compiler.ProcessorUtil.COMPILER_PACKAGE_NAME = r0
            r0 = 0
            java.lang.String[] r1 = new java.lang.String[r0]
            java.lang.String r2 = "android.support.annotation"
            java.lang.String r3 = "NonNull"
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r2, r3, r1)
            com.bumptech.glide.annotation.compiler.ProcessorUtil.NONNULL_ANNOTATION = r1
            java.lang.String r1 = "NotNull"
            java.lang.String[] r4 = new java.lang.String[r0]
            java.lang.String r5 = "org.jetbrains.annotations"
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r5, r1, r4)
            com.bumptech.glide.annotation.compiler.ProcessorUtil.JETBRAINS_NOTNULL_ANNOTATION = r1
            java.lang.String[] r1 = new java.lang.String[r0]
            java.lang.String r4 = "androidx.annotation"
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r4, r3, r1)
            com.bumptech.glide.annotation.compiler.ProcessorUtil.ANDROIDX_NONNULL_ANNOTATION = r1
            java.lang.String[] r1 = new java.lang.String[r0]
            java.lang.String r3 = "CheckResult"
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r2, r3, r1)
            com.bumptech.glide.annotation.compiler.ProcessorUtil.CHECK_RESULT_ANNOTATION = r1
            java.lang.String[] r0 = new java.lang.String[r0]
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r4, r3, r0)
            com.bumptech.glide.annotation.compiler.ProcessorUtil.ANDROIDX_CHECK_RESULT_ANNOTATION = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    ProcessorUtil(javax.annotation.processing.ProcessingEnvironment r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            r2.processingEnv = r3
            javax.lang.model.util.Elements r0 = r3.getElementUtils()
            java.lang.String r1 = "com.bumptech.glide.module.AppGlideModule"
            javax.lang.model.element.TypeElement r0 = r0.getTypeElement(r1)
            r2.appGlideModuleType = r0
            javax.lang.model.util.Elements r3 = r3.getElementUtils()
            java.lang.String r0 = "com.bumptech.glide.module.LibraryGlideModule"
            javax.lang.model.element.TypeElement r3 = r3.getTypeElement(r0)
            r2.libraryGlideModuleType = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.<init>(javax.annotation.processing.ProcessingEnvironment):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void process() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.round
            int r0 = r0 + 1
            r1.round = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.process():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean isAppGlideModule(javax.lang.model.element.TypeElement r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            javax.annotation.processing.ProcessingEnvironment r0 = r2.processingEnv
            javax.lang.model.util.Types r0 = r0.getTypeUtils()
            javax.lang.model.type.TypeMirror r3 = r3.asType()
            javax.lang.model.element.TypeElement r1 = r2.appGlideModuleType
            javax.lang.model.type.TypeMirror r1 = r1.asType()
            boolean r3 = r0.isAssignable(r3, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.isAppGlideModule(javax.lang.model.element.TypeElement):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean isLibraryGlideModule(javax.lang.model.element.TypeElement r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            javax.annotation.processing.ProcessingEnvironment r0 = r2.processingEnv
            javax.lang.model.util.Types r0 = r0.getTypeUtils()
            javax.lang.model.type.TypeMirror r3 = r3.asType()
            javax.lang.model.element.TypeElement r1 = r2.libraryGlideModuleType
            javax.lang.model.type.TypeMirror r1 = r1.asType()
            boolean r3 = r0.isAssignable(r3, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.isLibraryGlideModule(javax.lang.model.element.TypeElement):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean isExtension(javax.lang.model.element.TypeElement r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.bumptech.glide.annotation.GlideExtension> r0 = com.bumptech.glide.annotation.GlideExtension.class
            java.lang.annotation.Annotation r2 = r2.getAnnotation(r0)
            if (r2 == 0) goto Lf
            r2 = 1
            goto L10
        Lf:
            r2 = 0
        L10:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.isExtension(javax.lang.model.element.TypeElement):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int getOverrideType(javax.lang.model.element.ExecutableElement r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.bumptech.glide.annotation.GlideOption> r0 = com.bumptech.glide.annotation.GlideOption.class
            java.lang.annotation.Annotation r2 = r2.getAnnotation(r0)
            com.bumptech.glide.annotation.GlideOption r2 = (com.bumptech.glide.annotation.GlideOption) r2
            int r2 = r2.override()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.getOverrideType(javax.lang.model.element.ExecutableElement):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void writeIndexer(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = com.bumptech.glide.annotation.compiler.ProcessorUtil.COMPILER_PACKAGE_NAME
            r1.writeClass(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.writeIndexer(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void writeClass(java.lang.String r3, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Writing class:\n"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L29
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L29
            java.lang.StringBuilder r0 = r1.append(r4)     // Catch: java.lang.Throwable -> L29
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L29
            r2.debugLog(r0)     // Catch: java.lang.Throwable -> L29
            com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile$Builder r3 = com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.builder(r3, r4)     // Catch: java.lang.Throwable -> L29
            com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile r3 = r3.build()     // Catch: java.lang.Throwable -> L29
            javax.annotation.processing.ProcessingEnvironment r4 = r2.processingEnv     // Catch: java.lang.Throwable -> L29
            javax.annotation.processing.Filer r4 = r4.getFiler()     // Catch: java.lang.Throwable -> L29
            r3.writeTo(r4)     // Catch: java.lang.Throwable -> L29
            return
        L29:
            r3 = move-exception
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            r4.<init>(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.writeClass(java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.util.List<javax.lang.model.element.ExecutableElement> findAnnotatedElementsInClasses(java.util.Set<java.lang.String> r5, java.lang.Class<? extends java.lang.annotation.Annotation> r6) {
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
            java.util.Iterator r5 = r5.iterator()
        Le:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L44
            java.lang.Object r1 = r5.next()
            java.lang.String r1 = (java.lang.String) r1
            javax.annotation.processing.ProcessingEnvironment r2 = r4.processingEnv
            javax.lang.model.util.Elements r2 = r2.getElementUtils()
            javax.lang.model.element.TypeElement r1 = r2.getTypeElement(r1)
            java.util.List r1 = r1.getEnclosedElements()
            java.util.Iterator r1 = r1.iterator()
        L2c:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Le
            java.lang.Object r2 = r1.next()
            javax.lang.model.element.Element r2 = (javax.lang.model.element.Element) r2
            java.lang.annotation.Annotation r3 = r2.getAnnotation(r6)
            if (r3 == 0) goto L2c
            javax.lang.model.element.ExecutableElement r2 = (javax.lang.model.element.ExecutableElement) r2
            r0.add(r2)
            goto L2c
        L44:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.findAnnotatedElementsInClasses(java.util.Set, java.lang.Class):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.util.List<javax.lang.model.element.TypeElement> getElementsFor(java.lang.Class<? extends java.lang.annotation.Annotation> r2, javax.annotation.processing.RoundEnvironment r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set r2 = r3.getElementsAnnotatedWith(r2)
            java.util.List r2 = javax.lang.model.util.ElementFilter.typesIn(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.getElementsFor(java.lang.Class, javax.annotation.processing.RoundEnvironment):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock generateSeeMethodJavadoc(javax.lang.model.element.ExecutableElement r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            javax.lang.model.element.Element r0 = r3.getEnclosingElement()
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r0 = r2.getJavadocSafeName(r0)
            javax.lang.model.element.Name r1 = r3.getSimpleName()
            java.lang.String r1 = r1.toString()
            java.util.List r3 = r3.getParameters()
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r3 = r2.generateSeeMethodJavadoc(r0, r1, r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.generateSeeMethodJavadoc(javax.lang.model.element.ExecutableElement):com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock generateSeeMethodJavadoc(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r2, java.lang.String r3, java.util.List<? extends javax.lang.model.element.VariableElement> r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.annotation.compiler.ProcessorUtil$1 r0 = new com.bumptech.glide.annotation.compiler.ProcessorUtil$1
            r0.<init>(r1)
            java.util.List r4 = com.bumptech.glide.repackaged.com.google.common.collect.Lists.transform(r4, r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r2 = r1.generateSeeMethodJavadocInternal(r2, r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.generateSeeMethodJavadoc(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName, java.lang.String, java.util.List):com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock generateSeeMethodJavadoc(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r3, com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r4.name
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec> r4 = r4.parameters
            com.bumptech.glide.annotation.compiler.ProcessorUtil$2 r1 = new com.bumptech.glide.annotation.compiler.ProcessorUtil$2
            r1.<init>(r2)
            java.util.List r4 = com.bumptech.glide.repackaged.com.google.common.collect.Lists.transform(r4, r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r3 = r2.generateSeeMethodJavadocInternal(r3, r0, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.generateSeeMethodJavadoc(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName, com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec):com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock generateSeeMethodJavadocInternal(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r4, java.lang.String r5, java.util.List<java.lang.Object> r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "@see $T#$L("
            r0.<init>(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r1.add(r4)
            r1.add(r5)
            java.util.Iterator r4 = r6.iterator()
        L1b:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L2e
            java.lang.Object r5 = r4.next()
            java.lang.String r6 = "$T, "
            r0.append(r6)
            r1.add(r5)
            goto L1b
        L2e:
            int r4 = r1.size()
            r5 = 0
            r6 = 2
            if (r4 <= r6) goto L45
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            int r2 = r0.length()
            int r2 = r2 - r6
            java.lang.String r6 = r0.substring(r5, r2)
            r4.<init>(r6)
            r0 = r4
        L45:
            java.lang.String r4 = ")\n"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.Object[] r5 = r1.toArray(r5)
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r4 = com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock.of(r4, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.generateSeeMethodJavadocInternal(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName, java.lang.String, java.util.List):com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName getJavadocSafeName(javax.lang.model.element.Element r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            javax.annotation.processing.ProcessingEnvironment r0 = r3.processingEnv
            javax.lang.model.util.Types r0 = r0.getTypeUtils()
            javax.lang.model.type.TypeMirror r1 = r4.asType()
            javax.lang.model.element.Element r2 = r0.asElement(r1)
            if (r2 != 0) goto L1e
            javax.lang.model.type.TypeMirror r4 = r4.asType()
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r4 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r4)
            return r4
        L1e:
            javax.lang.model.element.Element r4 = r0.asElement(r1)
            javax.lang.model.element.Name r4 = r4.getSimpleName()
            java.lang.String r4 = r4.toString()
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r4 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.bestGuess(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.getJavadocSafeName(javax.lang.model.element.Element):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void infoLog(java.lang.String r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            javax.annotation.processing.ProcessingEnvironment r0 = r4.processingEnv
            javax.annotation.processing.Messager r0 = r0.getMessager()
            javax.tools.Diagnostic$Kind r1 = javax.tools.Diagnostic.Kind.NOTE
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "["
            r2.<init>(r3)
            int r3 = r4.round
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = "] "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r5 = r2.append(r5)
            java.lang.String r5 = r5.toString()
            r0.printMessage(r1, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.infoLog(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock generateCastingSuperCall(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r2, com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock.builder()
            java.lang.String r1 = r3.name
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r1}
            java.lang.String r1 = "return ($T) super.$N("
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r2 = r0.add(r1, r2)
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec> r3 = r3.parameters
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r3 = com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable.from(r3)
            com.bumptech.glide.annotation.compiler.ProcessorUtil$3 r0 = new com.bumptech.glide.annotation.compiler.ProcessorUtil$3
            r0.<init>()
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r3 = r3.transform(r0)
            java.lang.String r0 = ","
            com.bumptech.glide.repackaged.com.google.common.base.Joiner r0 = com.bumptech.glide.repackaged.com.google.common.base.Joiner.on(r0)
            java.lang.String r3 = r3.join(r0)
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r2 = r2.add(r3, r1)
            java.lang.String r3 = ");\n"
            java.lang.Object[] r0 = new java.lang.Object[r0]
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r2 = r2.add(r3, r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r2 = r2.build()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.generateCastingSuperCall(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName, com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec):com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec.Builder overriding(javax.lang.model.element.ExecutableElement r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            javax.lang.model.element.Name r0 = r3.getSimpleName()
            java.lang.String r0 = r0.toString()
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec.methodBuilder(r0)
            java.lang.Class<java.lang.Override> r1 = java.lang.Override.class
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = r0.addAnnotation(r1)
            java.util.Set r1 = r3.getModifiers()
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>(r1)
            javax.lang.model.element.Modifier r1 = javax.lang.model.element.Modifier.ABSTRACT
            r2.remove(r1)
            java.lang.String r1 = "DEFAULT"
            javax.lang.model.element.Modifier r1 = javax.lang.model.element.Modifier.valueOf(r1)     // Catch: java.lang.IllegalArgumentException -> L2c
            goto L2d
        L2c:
            r1 = 0
        L2d:
            r2.remove(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = r0.addModifiers(r2)
            java.util.List r1 = r3.getTypeParameters()
            java.util.Iterator r1 = r1.iterator()
        L3c:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L57
            java.lang.Object r2 = r1.next()
            javax.lang.model.element.TypeParameterElement r2 = (javax.lang.model.element.TypeParameterElement) r2
            javax.lang.model.type.TypeMirror r2 = r2.asType()
            javax.lang.model.type.TypeVariable r2 = (javax.lang.model.type.TypeVariable) r2
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName.get(r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = r0.addTypeVariable(r2)
            goto L3c
        L57:
            javax.lang.model.type.TypeMirror r1 = r3.getReturnType()
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.get(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = r0.returns(r1)
            java.util.List r1 = getParameters(r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = r0.addParameters(r1)
            boolean r1 = r3.isVarArgs()
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = r0.varargs(r1)
            java.util.List r3 = r3.getThrownTypes()
            java.util.Iterator r3 = r3.iterator()
        L7b:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L90
            java.lang.Object r1 = r3.next()
            javax.lang.model.type.TypeMirror r1 = (javax.lang.model.type.TypeMirror) r1
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.get(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = r0.addException(r1)
            goto L7b
        L90:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.overriding(javax.lang.model.element.ExecutableElement):com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec> getParameters(javax.lang.model.element.ExecutableElement r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r1 = r1.getParameters()
            java.util.List r1 = getParameters(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.getParameters(javax.lang.model.element.ExecutableElement):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec> getParameters(java.util.List<? extends javax.lang.model.element.VariableElement> r2) {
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
            if (r1 == 0) goto L22
            java.lang.Object r1 = r2.next()
            javax.lang.model.element.VariableElement r1 = (javax.lang.model.element.VariableElement) r1
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec r1 = getParameter(r1)
            r0.add(r1)
            goto Le
        L22:
            java.util.List r2 = dedupedParameters(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.getParameters(java.util.List):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec> dedupedParameters(java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec> r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.util.Iterator r1 = r7.iterator()
            r2 = 0
            r3 = r2
        L10:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L2a
            java.lang.Object r4 = r1.next()
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec r4 = (com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec) r4
            java.lang.String r4 = r4.name
            boolean r5 = r0.contains(r4)
            if (r5 == 0) goto L26
            r3 = 1
            goto L10
        L26:
            r0.add(r4)
            goto L10
        L2a:
            if (r3 == 0) goto L70
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = r2
        L32:
            int r3 = r7.size()
            if (r1 >= r3) goto L6f
            java.lang.Object r3 = r7.get(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec r3 = (com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec) r3
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r4 = r3.type
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r3.name
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r5 = r5.append(r1)
            java.lang.String r5 = r5.toString()
            javax.lang.model.element.Modifier[] r6 = new javax.lang.model.element.Modifier[r2]
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder r4 = com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.builder(r4, r5, r6)
            java.util.Set<javax.lang.model.element.Modifier> r5 = r3.modifiers
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder r4 = r4.addModifiers(r5)
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec> r3 = r3.annotations
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder r3 = r4.addAnnotations(r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec r3 = r3.build()
            r0.add(r3)
            int r1 = r1 + 1
            goto L32
        L6f:
            r7 = r0
        L70:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.dedupedParameters(java.util.List):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec getParameter(javax.lang.model.element.VariableElement r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            javax.lang.model.type.TypeMirror r0 = r3.asType()
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.get(r0)
            java.lang.String r1 = computeParameterName(r3, r0)
            r2 = 0
            javax.lang.model.element.Modifier[] r2 = new javax.lang.model.element.Modifier[r2]
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.builder(r0, r1, r2)
            java.util.Set r1 = r3.getModifiers()
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder r0 = r0.addModifiers(r1)
            java.util.List r3 = getAnnotations(r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder r3 = r0.addAnnotations(r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec r3 = r3.build()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.getParameter(javax.lang.model.element.VariableElement):com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String computeParameterName(javax.lang.model.element.VariableElement r6, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r0 = r7.withoutAnnotations()
            java.lang.String r0 = r0.toString()
            boolean r1 = r7.isPrimitive()
            if (r1 != 0) goto Lb6
            boolean r7 = r7.isBoxedPrimitive()
            if (r7 == 0) goto L1b
            goto Lb6
        L1b:
            java.lang.String r6 = "<"
            boolean r7 = r0.contains(r6)
            r1 = 0
            r2 = 1
            if (r7 == 0) goto L51
            java.lang.String r7 = ">"
            boolean r3 = r0.contains(r7)
            if (r3 == 0) goto L51
            java.lang.String[] r6 = r0.split(r6)
            r6 = r6[r1]
            java.lang.String[] r7 = r0.split(r7)
            int r0 = r7.length
            int r0 = r0 - r2
            r0 = r7[r0]
            int r7 = r7.length
            if (r7 <= r2) goto L50
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.StringBuilder r6 = r7.append(r6)
            java.lang.StringBuilder r6 = r6.append(r0)
            java.lang.String r0 = r6.toString()
            goto L51
        L50:
            r0 = r6
        L51:
            java.lang.String r6 = "\\."
            java.lang.String[] r6 = r0.split(r6)
            int r7 = r6.length
            int r7 = r7 - r2
            r6 = r6[r7]
            java.lang.String r6 = applySmartParameterNameReplacements(r6)
            char[] r7 = r6.toCharArray()
            int r0 = r7.length
            r3 = r1
        L65:
            if (r3 >= r0) goto Lb1
            char r4 = r7[r3]
            boolean r4 = java.lang.Character.isLowerCase(r4)
            if (r4 == 0) goto Lae
            char[] r7 = r6.toCharArray()
            int r0 = r7.length
            r3 = r1
            r4 = r3
        L76:
            if (r3 >= r0) goto L84
            char r5 = r7[r3]
            boolean r5 = java.lang.Character.isUpperCase(r5)
            if (r5 == 0) goto L81
            r4 = r3
        L81:
            int r3 = r3 + 1
            goto L76
        L84:
            int r7 = r6.length()
            java.lang.String r6 = r6.substring(r4, r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            char r0 = r6.charAt(r1)
            char r0 = java.lang.Character.toLowerCase(r0)
            java.lang.StringBuilder r7 = r7.append(r0)
            int r0 = r6.length()
            java.lang.String r6 = r6.substring(r2, r0)
            java.lang.StringBuilder r6 = r7.append(r6)
            java.lang.String r6 = r6.toString()
            goto Lba
        Lae:
            int r3 = r3 + 1
            goto L65
        Lb1:
            java.lang.String r6 = r6.toLowerCase()
            goto Lba
        Lb6:
            java.lang.String r6 = getSmartPrimitiveParameterName(r6)
        Lba:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.computeParameterName(javax.lang.model.element.VariableElement, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String getSmartPrimitiveParameterName(javax.lang.model.element.VariableElement r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r0 = r3.getAnnotationMirrors()
            java.util.Iterator r0 = r0.iterator()
        Ld:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3b
            java.lang.Object r1 = r0.next()
            javax.lang.model.element.AnnotationMirror r1 = (javax.lang.model.element.AnnotationMirror) r1
            javax.lang.model.type.DeclaredType r1 = r1.getAnnotationType()
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.toUpperCase()
            java.lang.String r2 = "RES"
            boolean r2 = r1.endsWith(r2)
            if (r2 == 0) goto L30
            java.lang.String r3 = "id"
            return r3
        L30:
            java.lang.String r2 = "RANGE"
            boolean r1 = r1.endsWith(r2)
            if (r1 == 0) goto Ld
            java.lang.String r3 = "value"
            return r3
        L3b:
            javax.lang.model.element.Name r3 = r3.getSimpleName()
            java.lang.String r3 = r3.toString()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.getSmartPrimitiveParameterName(javax.lang.model.element.VariableElement):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String applySmartParameterNameReplacements(java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "[]"
            java.lang.String r1 = "s"
            java.lang.String r2 = r2.replace(r0, r1)
            java.lang.Class<java.lang.Class> r0 = java.lang.Class.class
            java.lang.String r0 = r0.getSimpleName()
            java.lang.String r1 = "clazz"
            java.lang.String r2 = r2.replace(r0, r1)
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r0 = r0.getSimpleName()
            java.lang.String r1 = "o"
            java.lang.String r2 = r2.replace(r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.applySmartParameterNameReplacements(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec> getAnnotations(javax.lang.model.element.VariableElement r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r2 = r2.getAnnotationMirrors()
            java.util.Iterator r2 = r2.iterator()
        L12:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L26
            java.lang.Object r1 = r2.next()
            javax.lang.model.element.AnnotationMirror r1 = (javax.lang.model.element.AnnotationMirror) r1
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.get(r1)
            r0.add(r1)
            goto L12
        L26:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.getAnnotations(javax.lang.model.element.VariableElement):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName nonNull() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = com.bumptech.glide.annotation.compiler.ProcessorUtil.ANDROIDX_NONNULL_ANNOTATION     // Catch: java.lang.ClassNotFoundException -> Lf
            java.lang.String r1 = r0.reflectionName()     // Catch: java.lang.ClassNotFoundException -> Lf
            ucu082.hLCCf3.fsTFw1.uHXDQ6(r1)     // Catch: java.lang.ClassNotFoundException -> Lf
            return r0
        Lf:
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = com.bumptech.glide.annotation.compiler.ProcessorUtil.NONNULL_ANNOTATION
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.nonNull():com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName checkResult() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = com.bumptech.glide.annotation.compiler.ProcessorUtil.ANDROIDX_CHECK_RESULT_ANNOTATION     // Catch: java.lang.ClassNotFoundException -> Lf
            java.lang.String r1 = r0.reflectionName()     // Catch: java.lang.ClassNotFoundException -> Lf
            ucu082.hLCCf3.fsTFw1.uHXDQ6(r1)     // Catch: java.lang.ClassNotFoundException -> Lf
            return r0
        Lf:
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = com.bumptech.glide.annotation.compiler.ProcessorUtil.CHECK_RESULT_ANNOTATION
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.checkResult():com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName> nonNulls() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 3
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName[] r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName[r0]
            r1 = 0
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r2 = com.bumptech.glide.annotation.compiler.ProcessorUtil.NONNULL_ANNOTATION
            r0[r1] = r2
            r1 = 1
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r2 = com.bumptech.glide.annotation.compiler.ProcessorUtil.JETBRAINS_NOTNULL_ANNOTATION
            r0[r1] = r2
            r1 = 2
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r2 = com.bumptech.glide.annotation.compiler.ProcessorUtil.ANDROIDX_NONNULL_ANNOTATION
            r0[r1] = r2
            java.util.List r0 = java.util.Arrays.asList(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.nonNulls():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.util.List<javax.lang.model.element.ExecutableElement> findInstanceMethodsReturning(javax.lang.model.element.TypeElement r3, javax.lang.model.type.TypeMirror r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r3 = r3.getEnclosedElements()
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r3 = com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable.from(r3)
            com.bumptech.glide.annotation.compiler.ProcessorUtil$FilterPublicMethods r0 = new com.bumptech.glide.annotation.compiler.ProcessorUtil$FilterPublicMethods
            com.bumptech.glide.annotation.compiler.ProcessorUtil$MethodType r1 = com.bumptech.glide.annotation.compiler.ProcessorUtil.MethodType.INSTANCE
            r0.<init>(r2, r4, r1)
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r3 = r3.filter(r0)
            com.bumptech.glide.annotation.compiler.ProcessorUtil$ToMethod r4 = new com.bumptech.glide.annotation.compiler.ProcessorUtil$ToMethod
            r0 = 0
            r4.<init>(r0)
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r3 = r3.transform(r4)
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList r3 = r3.toList()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.findInstanceMethodsReturning(javax.lang.model.element.TypeElement, javax.lang.model.type.TypeMirror):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.util.List<javax.lang.model.element.ExecutableElement> findInstanceMethodsReturning(javax.lang.model.element.TypeElement r3, javax.lang.model.element.TypeElement r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r3 = r3.getEnclosedElements()
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r3 = com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable.from(r3)
            com.bumptech.glide.annotation.compiler.ProcessorUtil$FilterPublicMethods r0 = new com.bumptech.glide.annotation.compiler.ProcessorUtil$FilterPublicMethods
            com.bumptech.glide.annotation.compiler.ProcessorUtil$MethodType r1 = com.bumptech.glide.annotation.compiler.ProcessorUtil.MethodType.INSTANCE
            r0.<init>(r2, r4, r1)
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r3 = r3.filter(r0)
            com.bumptech.glide.annotation.compiler.ProcessorUtil$ToMethod r4 = new com.bumptech.glide.annotation.compiler.ProcessorUtil$ToMethod
            r0 = 0
            r4.<init>(r0)
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r3 = r3.transform(r4)
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList r3 = r3.toList()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.findInstanceMethodsReturning(javax.lang.model.element.TypeElement, javax.lang.model.element.TypeElement):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.util.List<javax.lang.model.element.ExecutableElement> findStaticMethodsReturning(javax.lang.model.element.TypeElement r3, javax.lang.model.element.TypeElement r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r3 = r3.getEnclosedElements()
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r3 = com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable.from(r3)
            com.bumptech.glide.annotation.compiler.ProcessorUtil$FilterPublicMethods r0 = new com.bumptech.glide.annotation.compiler.ProcessorUtil$FilterPublicMethods
            com.bumptech.glide.annotation.compiler.ProcessorUtil$MethodType r1 = com.bumptech.glide.annotation.compiler.ProcessorUtil.MethodType.STATIC
            r0.<init>(r2, r4, r1)
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r3 = r3.filter(r0)
            com.bumptech.glide.annotation.compiler.ProcessorUtil$ToMethod r4 = new com.bumptech.glide.annotation.compiler.ProcessorUtil$ToMethod
            r0 = 0
            r4.<init>(r0)
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r3 = r3.transform(r4)
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList r3 = r3.toList()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.findStaticMethodsReturning(javax.lang.model.element.TypeElement, javax.lang.model.element.TypeElement):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.util.List<javax.lang.model.element.ExecutableElement> findStaticMethods(javax.lang.model.element.TypeElement r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r4 = r4.getEnclosedElements()
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r4 = com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable.from(r4)
            com.bumptech.glide.annotation.compiler.ProcessorUtil$FilterPublicMethods r0 = new com.bumptech.glide.annotation.compiler.ProcessorUtil$FilterPublicMethods
            r1 = 0
            r2 = r1
            javax.lang.model.type.TypeMirror r2 = (javax.lang.model.type.TypeMirror) r2
            com.bumptech.glide.annotation.compiler.ProcessorUtil$MethodType r2 = com.bumptech.glide.annotation.compiler.ProcessorUtil.MethodType.STATIC
            r0.<init>(r3, r1, r2)
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r4 = r4.filter(r0)
            com.bumptech.glide.annotation.compiler.ProcessorUtil$ToMethod r0 = new com.bumptech.glide.annotation.compiler.ProcessorUtil$ToMethod
            r0.<init>(r1)
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r4 = r4.transform(r0)
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList r4 = r4.toList()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.findStaticMethods(javax.lang.model.element.TypeElement):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.util.Set<java.lang.String> findClassValuesFromAnnotationOnClassAsNames(javax.lang.model.element.Element r6, java.lang.Class<? extends java.lang.annotation.Annotation> r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r7.getName()
            java.util.List r1 = r6.getAnnotationMirrors()
            java.util.Iterator r1 = r1.iterator()
            r2 = 0
        L12:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L8b
            java.lang.Object r3 = r1.next()
            javax.lang.model.element.AnnotationMirror r3 = (javax.lang.model.element.AnnotationMirror) r3
            javax.lang.model.type.DeclaredType r4 = r3.getAnnotationType()
            java.lang.String r4 = r4.toString()
            boolean r4 = r0.equals(r4)
            if (r4 != 0) goto L2d
            goto L12
        L2d:
            java.util.Map r2 = r3.getElementValues()
            java.util.Set r2 = r2.entrySet()
            int r3 = r2.size()
            r4 = 1
            if (r3 != r4) goto L76
            java.util.Iterator r2 = r2.iterator()
            java.lang.Object r2 = r2.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getValue()
            javax.lang.model.element.AnnotationValue r2 = (javax.lang.model.element.AnnotationValue) r2
            if (r2 == 0) goto L53
            boolean r3 = r2 instanceof com.sun.tools.javac.code.Attribute.UnresolvedClass
            if (r3 != 0) goto L53
            goto L12
        L53:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to find value for: "
            r1.<init>(r2)
            java.lang.StringBuilder r7 = r1.append(r7)
            java.lang.String r1 = " from mirrors: "
            java.lang.StringBuilder r7 = r7.append(r1)
            java.util.List r6 = r6.getAnnotationMirrors()
            java.lang.StringBuilder r6 = r7.append(r6)
            java.lang.String r6 = r6.toString()
            r0.<init>(r6)
            throw r0
        L76:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "Expected single value, but found: "
            r7.<init>(r0)
            java.lang.StringBuilder r7 = r7.append(r2)
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L8b:
            if (r2 != 0) goto L92
            java.util.Set r6 = java.util.Collections.emptySet()
            return r6
        L92:
            java.lang.Object r7 = r2.getValue()
            boolean r0 = r7 instanceof java.util.List
            if (r0 == 0) goto Lbc
            java.util.List r7 = (java.util.List) r7
            java.util.HashSet r0 = new java.util.HashSet
            int r1 = r7.size()
            r0.<init>(r1)
            java.util.Iterator r7 = r7.iterator()
        La9:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto Lbb
            java.lang.Object r1 = r7.next()
            java.lang.String r1 = getExcludedModuleClassFromAnnotationAttribute(r6, r1)
            r0.add(r1)
            goto La9
        Lbb:
            return r0
        Lbc:
            com.sun.tools.javac.code.Type$ClassType r7 = (com.sun.tools.javac.code.Type.ClassType) r7
            java.lang.String r6 = r7.toString()
            java.util.Set r6 = java.util.Collections.singleton(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.findClassValuesFromAnnotationOnClassAsNames(javax.lang.model.element.Element, java.lang.Class):java.util.Set");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String getExcludedModuleClassFromAnnotationAttribute(javax.lang.model.element.Element r8, java.lang.Object r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class r0 = r9.getClass()
            java.lang.String r0 = r0.getSimpleName()
            java.lang.String r1 = "UnresolvedClass"
            boolean r0 = r0.equals(r1)
            java.lang.String r1 = "Failed to parse @Excludes for: "
            if (r0 != 0) goto L8b
            java.lang.Class r0 = r9.getClass()
            java.lang.reflect.Method[] r0 = r0.getDeclaredMethods()
            if (r0 == 0) goto L6e
            int r2 = r0.length
            if (r2 == 0) goto L6e
            int r2 = r0.length
            r3 = 0
            r4 = r3
        L27:
            if (r4 >= r2) goto L5b
            r5 = r0[r4]
            java.lang.String r6 = r5.getName()
            java.lang.String r7 = "getValue"
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L58
            java.lang.Object[] r0 = new java.lang.Object[r3]     // Catch: java.lang.reflect.InvocationTargetException -> L42 java.lang.IllegalAccessException -> L44
            java.lang.Object r9 = r5.invoke(r9, r0)     // Catch: java.lang.reflect.InvocationTargetException -> L42 java.lang.IllegalAccessException -> L44
            java.lang.String r8 = r9.toString()     // Catch: java.lang.reflect.InvocationTargetException -> L42 java.lang.IllegalAccessException -> L44
            return r8
        L42:
            r9 = move-exception
            goto L45
        L44:
            r9 = move-exception
        L45:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            java.lang.StringBuilder r8 = r2.append(r8)
            java.lang.String r8 = r8.toString()
            r0.<init>(r8, r9)
            throw r0
        L58:
            int r4 = r4 + 1
            goto L27
        L5b:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            java.lang.StringBuilder r8 = r0.append(r8)
            java.lang.String r8 = r8.toString()
            r9.<init>(r8)
            throw r9
        L6e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            java.lang.StringBuilder r8 = r2.append(r8)
            java.lang.String r1 = ", invalid exclude: "
            java.lang.StringBuilder r8 = r8.append(r1)
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.String r8 = r8.toString()
            r0.<init>(r8)
            throw r0
        L8b:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            java.lang.StringBuilder r8 = r0.append(r8)
            java.lang.String r0 = ", one or more excluded Modules could not be found at compile time. Ensure that allexcluded Modules are included in your classpath."
            java.lang.StringBuilder r8 = r8.append(r0)
            java.lang.String r8 = r8.toString()
            r9.<init>(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.getExcludedModuleClassFromAnnotationAttribute(javax.lang.model.element.Element, java.lang.Object):java.lang.String");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    private static final class MethodType {
        private static final /* synthetic */ MethodType[] $VALUES;
        public static final MethodType INSTANCE;
        public static final MethodType STATIC;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private MethodType(java.lang.String r2, int r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.MethodType.<init>(java.lang.String, int):void");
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
                com.bumptech.glide.annotation.compiler.ProcessorUtil$MethodType r0 = new com.bumptech.glide.annotation.compiler.ProcessorUtil$MethodType
                java.lang.String r1 = "STATIC"
                r2 = 0
                r0.<init>(r1, r2)
                com.bumptech.glide.annotation.compiler.ProcessorUtil.MethodType.STATIC = r0
                com.bumptech.glide.annotation.compiler.ProcessorUtil$MethodType r1 = new com.bumptech.glide.annotation.compiler.ProcessorUtil$MethodType
                java.lang.String r2 = "INSTANCE"
                r3 = 1
                r1.<init>(r2, r3)
                com.bumptech.glide.annotation.compiler.ProcessorUtil.MethodType.INSTANCE = r1
                com.bumptech.glide.annotation.compiler.ProcessorUtil$MethodType[] r0 = new com.bumptech.glide.annotation.compiler.ProcessorUtil.MethodType[]{r0, r1}
                com.bumptech.glide.annotation.compiler.ProcessorUtil.MethodType.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.MethodType.<clinit>():void");
        }
    }

    private final class FilterPublicMethods implements Predicate<Element> {
        private final MethodType methodType;
        private final TypeMirror returnType;
        final /* synthetic */ ProcessorUtil this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.bumptech.glide.repackaged.com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(javax.lang.model.element.Element r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                javax.lang.model.element.Element r2 = (javax.lang.model.element.Element) r2
                boolean r2 = r1.apply2(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.FilterPublicMethods.apply(java.lang.Object):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        FilterPublicMethods(com.bumptech.glide.annotation.compiler.ProcessorUtil r2, javax.lang.model.type.TypeMirror r3, com.bumptech.glide.annotation.compiler.ProcessorUtil.MethodType r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.this$0 = r2
                r1.<init>()
                r1.returnType = r3
                r1.methodType = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.FilterPublicMethods.<init>(com.bumptech.glide.annotation.compiler.ProcessorUtil, javax.lang.model.type.TypeMirror, com.bumptech.glide.annotation.compiler.ProcessorUtil$MethodType):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        FilterPublicMethods(com.bumptech.glide.annotation.compiler.ProcessorUtil r2, javax.lang.model.element.TypeElement r3, com.bumptech.glide.annotation.compiler.ProcessorUtil.MethodType r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r3 == 0) goto Lc
                javax.lang.model.type.TypeMirror r3 = r3.asType()
                goto Ld
            Lc:
                r3 = 0
            Ld:
                r1.<init>(r2, r3, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.FilterPublicMethods.<init>(com.bumptech.glide.annotation.compiler.ProcessorUtil, javax.lang.model.element.TypeElement, com.bumptech.glide.annotation.compiler.ProcessorUtil$MethodType):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: apply, reason: avoid collision after fix types in other method */
        public boolean apply2(javax.lang.model.element.Element r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                if (r5 == 0) goto L48
                javax.lang.model.element.ElementKind r1 = r5.getKind()
                javax.lang.model.element.ElementKind r2 = javax.lang.model.element.ElementKind.METHOD
                if (r1 != r2) goto L48
                java.util.Set r1 = r5.getModifiers()
                javax.lang.model.element.Modifier r2 = javax.lang.model.element.Modifier.PUBLIC
                boolean r1 = r1.contains(r2)
                if (r1 != 0) goto L1d
                goto L48
            L1d:
                java.util.Set r1 = r5.getModifiers()
                javax.lang.model.element.Modifier r2 = javax.lang.model.element.Modifier.STATIC
                boolean r1 = r1.contains(r2)
                com.bumptech.glide.annotation.compiler.ProcessorUtil$MethodType r2 = r4.methodType
                com.bumptech.glide.annotation.compiler.ProcessorUtil$MethodType r3 = com.bumptech.glide.annotation.compiler.ProcessorUtil.MethodType.STATIC
                if (r2 != r3) goto L30
                if (r1 != 0) goto L30
                return r0
            L30:
                com.bumptech.glide.annotation.compiler.ProcessorUtil$MethodType r2 = r4.methodType
                com.bumptech.glide.annotation.compiler.ProcessorUtil$MethodType r3 = com.bumptech.glide.annotation.compiler.ProcessorUtil.MethodType.INSTANCE
                if (r2 != r3) goto L39
                if (r1 == 0) goto L39
                return r0
            L39:
                javax.lang.model.element.ExecutableElement r5 = (javax.lang.model.element.ExecutableElement) r5
                javax.lang.model.type.TypeMirror r1 = r4.returnType
                if (r1 == 0) goto L47
                com.bumptech.glide.annotation.compiler.ProcessorUtil r2 = r4.this$0
                boolean r5 = com.bumptech.glide.annotation.compiler.ProcessorUtil.access$200(r2, r5, r1)
                if (r5 == 0) goto L48
            L47:
                r0 = 1
            L48:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.FilterPublicMethods.apply2(javax.lang.model.element.Element):boolean");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean isReturnValueTypeMatching(javax.lang.model.element.ExecutableElement r2, javax.lang.model.element.TypeElement r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            javax.lang.model.type.TypeMirror r3 = r3.asType()
            boolean r2 = r1.isReturnValueTypeMatching(r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.isReturnValueTypeMatching(javax.lang.model.element.ExecutableElement, javax.lang.model.element.TypeElement):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isReturnValueTypeMatching(javax.lang.model.element.ExecutableElement r2, javax.lang.model.type.TypeMirror r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            javax.annotation.processing.ProcessingEnvironment r0 = r1.processingEnv
            javax.lang.model.util.Types r0 = r0.getTypeUtils()
            javax.lang.model.type.TypeMirror r2 = r2.getReturnType()
            boolean r2 = r0.isAssignable(r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.isReturnValueTypeMatching(javax.lang.model.element.ExecutableElement, javax.lang.model.type.TypeMirror):boolean");
    }

    private static final class ToMethod implements Function<Element, ExecutableElement> {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private ToMethod() {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.ToMethod.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ ToMethod(com.bumptech.glide.annotation.compiler.ProcessorUtil.AnonymousClass1 r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.ToMethod.<init>(com.bumptech.glide.annotation.compiler.ProcessorUtil$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.bumptech.glide.repackaged.com.google.common.base.Function
        public /* bridge */ /* synthetic */ javax.lang.model.element.ExecutableElement apply(javax.lang.model.element.Element r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                javax.lang.model.element.Element r2 = (javax.lang.model.element.Element) r2
                javax.lang.model.element.ExecutableElement r2 = r1.apply2(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.ToMethod.apply(java.lang.Object):java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: apply, reason: avoid collision after fix types in other method */
        public javax.lang.model.element.ExecutableElement apply2(javax.lang.model.element.Element r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                javax.lang.model.element.ExecutableElement r2 = (javax.lang.model.element.ExecutableElement) r2
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.ProcessorUtil.ToMethod.apply2(javax.lang.model.element.Element):javax.lang.model.element.ExecutableElement");
        }
    }
}
