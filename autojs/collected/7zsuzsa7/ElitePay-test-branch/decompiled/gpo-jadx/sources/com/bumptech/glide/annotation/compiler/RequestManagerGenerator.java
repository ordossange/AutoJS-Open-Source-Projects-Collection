package com.bumptech.glide.annotation.compiler;

import com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName;
import javax.annotation.processing.ProcessingEnvironment;
import javax.lang.model.element.TypeElement;

/* JADX INFO: loaded from: classes.dex */
final class RequestManagerGenerator {
    private static final ClassName CONTEXT_CLASS_NAME;
    private ClassName generatedRequestBuilderClassName;
    private final TypeElement glideType;
    private final TypeElement lifecycleType;
    private ProcessingEnvironment processingEnv;
    private final ProcessorUtil processorUtil;
    private final TypeElement requestBuilderType;
    private final ClassName requestManagerClassName;
    private final TypeElement requestManagerTreeNodeType;
    private final TypeElement requestManagerType;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec access$000(com.bumptech.glide.annotation.compiler.RequestManagerGenerator r1, java.lang.String r2, javax.lang.model.element.ExecutableElement r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r1 = r1.generateRequestManagerRequestManagerMethodOverride(r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestManagerGenerator.access$000(com.bumptech.glide.annotation.compiler.RequestManagerGenerator, java.lang.String, javax.lang.model.element.ExecutableElement):com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec access$100(com.bumptech.glide.annotation.compiler.RequestManagerGenerator r1, javax.lang.model.element.ExecutableElement r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r1 = r1.generateRequestManagerRequestBuilderMethodOverride(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestManagerGenerator.access$100(com.bumptech.glide.annotation.compiler.RequestManagerGenerator, javax.lang.model.element.ExecutableElement):com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec access$200(com.bumptech.glide.annotation.compiler.RequestManagerGenerator r1, javax.lang.model.element.ExecutableElement r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r1 = r1.generateAdditionalRequestManagerMethod(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestManagerGenerator.access$200(com.bumptech.glide.annotation.compiler.RequestManagerGenerator, javax.lang.model.element.ExecutableElement):com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec");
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
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]
            java.lang.String r1 = "android.content"
            java.lang.String r2 = "Context"
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r1, r2, r0)
            com.bumptech.glide.annotation.compiler.RequestManagerGenerator.CONTEXT_CLASS_NAME = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestManagerGenerator.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    RequestManagerGenerator(javax.annotation.processing.ProcessingEnvironment r2, com.bumptech.glide.annotation.compiler.ProcessorUtil r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.processingEnv = r2
            r1.processorUtil = r3
            javax.lang.model.util.Elements r2 = r2.getElementUtils()
            java.lang.String r3 = "com.bumptech.glide.RequestManager"
            javax.lang.model.element.TypeElement r3 = r2.getTypeElement(r3)
            r1.requestManagerType = r3
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r3 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r3)
            r1.requestManagerClassName = r3
            java.lang.String r3 = "com.bumptech.glide.manager.Lifecycle"
            javax.lang.model.element.TypeElement r3 = r2.getTypeElement(r3)
            r1.lifecycleType = r3
            java.lang.String r3 = "com.bumptech.glide.manager.RequestManagerTreeNode"
            javax.lang.model.element.TypeElement r3 = r2.getTypeElement(r3)
            r1.requestManagerTreeNodeType = r3
            java.lang.String r3 = "com.bumptech.glide.RequestBuilder"
            javax.lang.model.element.TypeElement r3 = r2.getTypeElement(r3)
            r1.requestBuilderType = r3
            java.lang.String r3 = "com.bumptech.glide.Glide"
            javax.lang.model.element.TypeElement r2 = r2.getTypeElement(r3)
            r1.glideType = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestManagerGenerator.<init>(javax.annotation.processing.ProcessingEnvironment, com.bumptech.glide.annotation.compiler.ProcessorUtil):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec generate(java.lang.String r7, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r8, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r9, java.util.Set<java.lang.String> r10) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r9.name
            r1 = 0
            java.lang.String[] r2 = new java.lang.String[r1]
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r7, r0, r2)
            r6.generatedRequestBuilderClassName = r0
            java.lang.String r0 = "GlideRequests"
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.classBuilder(r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r2 = r6.requestManagerClassName
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder r0 = r0.superclass(r2)
            java.lang.Class<com.bumptech.glide.annotation.GlideExtension> r2 = com.bumptech.glide.annotation.GlideExtension.class
            java.lang.Class<com.bumptech.glide.annotation.GlideType> r3 = com.bumptech.glide.annotation.GlideType.class
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
            java.lang.String r3 = "Includes all additions from methods in {@link $T}s\nannotated with {@link $T}\n\n<p>Generated code, do not modify\n"
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder r0 = r0.addJavadoc(r3, r2)
            java.lang.Class<java.lang.SuppressWarnings> r2 = java.lang.SuppressWarnings.class
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.builder(r2)
            java.lang.String r3 = "deprecation"
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "value"
            java.lang.String r5 = "$S"
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r2 = r2.addMember(r4, r5, r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec r2 = r2.build()
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder r0 = r0.addAnnotation(r2)
            r2 = 1
            javax.lang.model.element.Modifier[] r2 = new javax.lang.model.element.Modifier[r2]
            javax.lang.model.element.Modifier r3 = javax.lang.model.element.Modifier.PUBLIC
            r2[r1] = r3
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder r0 = r0.addModifiers(r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r9 = r6.generateAsMethod(r7, r9)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder r9 = r0.addMethod(r9)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r0 = r6.generateCallSuperConstructor()
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder r9 = r9.addMethod(r0)
            java.util.List r10 = r6.generateExtensionRequestManagerMethods(r10)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder r9 = r9.addMethods(r10)
            java.util.List r10 = r6.generateRequestManagerRequestManagerMethodOverrides(r7)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder r9 = r9.addMethods(r10)
            java.util.List r10 = r6.generateRequestManagerRequestBuilderMethodOverrides()
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder r9 = r9.addMethods(r10)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r7 = r6.generateOverrideSetRequestOptions(r7, r8)
            java.util.List r7 = java.util.Collections.singletonList(r7)
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r7 = com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable.from(r7)
            com.bumptech.glide.repackaged.com.google.common.base.Predicate r8 = com.bumptech.glide.repackaged.com.google.common.base.Predicates.notNull()
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r7 = r7.filter(r8)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder r7 = r9.addMethods(r7)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r7 = r7.build()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestManagerGenerator.generate(java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec, java.util.Set):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec generateCallSuperConstructor() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec.constructorBuilder()
            r1 = 1
            javax.lang.model.element.Modifier[] r1 = new javax.lang.model.element.Modifier[r1]
            javax.lang.model.element.Modifier r2 = javax.lang.model.element.Modifier.PUBLIC
            r3 = 0
            r1[r3] = r2
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = r0.addModifiers(r1)
            javax.lang.model.element.TypeElement r1 = r5.glideType
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r1)
            java.lang.String r2 = "glide"
            javax.lang.model.element.Modifier[] r4 = new javax.lang.model.element.Modifier[r3]
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.builder(r1, r2, r4)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r2 = com.bumptech.glide.annotation.compiler.ProcessorUtil.nonNull()
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder r1 = r1.addAnnotation(r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec r1 = r1.build()
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = r0.addParameter(r1)
            javax.lang.model.element.TypeElement r1 = r5.lifecycleType
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r1)
            java.lang.String r2 = "lifecycle"
            javax.lang.model.element.Modifier[] r4 = new javax.lang.model.element.Modifier[r3]
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.builder(r1, r2, r4)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r2 = com.bumptech.glide.annotation.compiler.ProcessorUtil.nonNull()
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder r1 = r1.addAnnotation(r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec r1 = r1.build()
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = r0.addParameter(r1)
            javax.lang.model.element.TypeElement r1 = r5.requestManagerTreeNodeType
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r1)
            java.lang.String r2 = "treeNode"
            javax.lang.model.element.Modifier[] r4 = new javax.lang.model.element.Modifier[r3]
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.builder(r1, r2, r4)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r2 = com.bumptech.glide.annotation.compiler.ProcessorUtil.nonNull()
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder r1 = r1.addAnnotation(r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec r1 = r1.build()
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = r0.addParameter(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.annotation.compiler.RequestManagerGenerator.CONTEXT_CLASS_NAME
            java.lang.String r2 = "context"
            javax.lang.model.element.Modifier[] r4 = new javax.lang.model.element.Modifier[r3]
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.builder(r1, r2, r4)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r2 = com.bumptech.glide.annotation.compiler.ProcessorUtil.nonNull()
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder r1 = r1.addAnnotation(r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec r1 = r1.build()
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = r0.addParameter(r1)
            java.lang.String r1 = "super(glide, lifecycle, treeNode, context)"
            java.lang.Object[] r2 = new java.lang.Object[r3]
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = r0.addStatement(r1, r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r0 = r0.build()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestManagerGenerator.generateCallSuperConstructor():com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec generateAsMethod(java.lang.String r7, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "ResourceType"
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName.get(r0)
            java.lang.Class<java.lang.Class> r2 = java.lang.Class.class
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r2)
            r3 = 1
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName[] r4 = new com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName[r3]
            r5 = 0
            r4[r5] = r1
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName.get(r2, r4)
            java.lang.String r8 = r8.name
            java.lang.String[] r4 = new java.lang.String[r5]
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r7 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r7, r8, r4)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName[] r8 = new com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName[r3]
            r8[r5] = r1
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName r7 = com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName.get(r7, r8)
            java.lang.String r8 = "as"
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r8 = com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec.methodBuilder(r8)
            javax.lang.model.element.Modifier[] r1 = new javax.lang.model.element.Modifier[r3]
            javax.lang.model.element.Modifier r4 = javax.lang.model.element.Modifier.PUBLIC
            r1[r5] = r4
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r8 = r8.addModifiers(r1)
            java.lang.Class<java.lang.Override> r1 = java.lang.Override.class
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r8 = r8.addAnnotation(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.annotation.compiler.ProcessorUtil.checkResult()
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r8 = r8.addAnnotation(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.annotation.compiler.ProcessorUtil.nonNull()
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r8 = r8.addAnnotation(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName.get(r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r8 = r8.addTypeVariable(r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r7 = r8.returns(r7)
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec[] r8 = new com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec[r3]
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = com.bumptech.glide.annotation.compiler.ProcessorUtil.nonNull()
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.builder(r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec r0 = r0.build()
            r8[r5] = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r8 = r2.annotated(r8)
            java.lang.String r0 = "resourceClass"
            javax.lang.model.element.Modifier[] r1 = new javax.lang.model.element.Modifier[r5]
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r7 = r7.addParameter(r8, r0, r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r8 = r6.generatedRequestBuilderClassName
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            java.lang.String r0 = "return new $T<>(glide, this, resourceClass, context)"
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r7 = r7.addStatement(r0, r8)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r7 = r7.build()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestManagerGenerator.generateAsMethod(java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec):com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec> generateRequestManagerRequestManagerMethodOverrides(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.annotation.compiler.ProcessorUtil r0 = r2.processorUtil
            javax.lang.model.element.TypeElement r1 = r2.requestManagerType
            java.util.List r0 = r0.findInstanceMethodsReturning(r1, r1)
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r0 = com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable.from(r0)
            com.bumptech.glide.annotation.compiler.RequestManagerGenerator$1 r1 = new com.bumptech.glide.annotation.compiler.RequestManagerGenerator$1
            r1.<init>(r2, r3)
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r3 = r0.transform(r1)
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList r3 = r3.toList()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestManagerGenerator.generateRequestManagerRequestManagerMethodOverrides(java.lang.String):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec generateRequestManagerRequestManagerMethodOverride(java.lang.String r3, javax.lang.model.element.ExecutableElement r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]
            java.lang.String r1 = "GlideRequests"
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r3 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r3, r1, r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r4 = com.bumptech.glide.annotation.compiler.ProcessorUtil.overriding(r4)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = com.bumptech.glide.annotation.compiler.ProcessorUtil.nonNull()
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r4 = r4.addAnnotation(r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r4 = r4.returns(r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r0 = r4.build()
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r3 = com.bumptech.glide.annotation.compiler.ProcessorUtil.generateCastingSuperCall(r3, r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r3 = r4.addCode(r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r3 = r3.build()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestManagerGenerator.generateRequestManagerRequestManagerMethodOverride(java.lang.String, javax.lang.model.element.ExecutableElement):com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec> generateRequestManagerRequestBuilderMethodOverrides() {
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
            javax.lang.model.element.TypeElement r1 = r3.requestBuilderType
            javax.lang.model.type.TypeMirror r1 = r1.asType()
            javax.lang.model.type.TypeMirror r0 = r0.erasure(r1)
            com.bumptech.glide.annotation.compiler.ProcessorUtil r1 = r3.processorUtil
            javax.lang.model.element.TypeElement r2 = r3.requestManagerType
            java.util.List r0 = r1.findInstanceMethodsReturning(r2, r0)
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r0 = com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable.from(r0)
            com.bumptech.glide.annotation.compiler.RequestManagerGenerator$3 r1 = new com.bumptech.glide.annotation.compiler.RequestManagerGenerator$3
            r1.<init>(r3)
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r0 = r0.filter(r1)
            com.bumptech.glide.annotation.compiler.RequestManagerGenerator$2 r1 = new com.bumptech.glide.annotation.compiler.RequestManagerGenerator$2
            r1.<init>(r3)
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r0 = r0.transform(r1)
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList r0 = r0.toList()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestManagerGenerator.generateRequestManagerRequestBuilderMethodOverrides():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec generateRequestManagerRequestBuilderMethodOverride(javax.lang.model.element.ExecutableElement r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            javax.lang.model.type.TypeMirror r0 = r5.getReturnType()
            javax.lang.model.type.DeclaredType r0 = (javax.lang.model.type.DeclaredType) r0
            java.util.List r0 = r0.getTypeArguments()
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            javax.lang.model.type.TypeMirror r0 = (javax.lang.model.type.TypeMirror) r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r2 = r4.generatedRequestBuilderClassName
            r3 = 1
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName[] r3 = new com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName[r3]
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r0)
            r3[r1] = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName.get(r2, r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r1 = com.bumptech.glide.annotation.compiler.ProcessorUtil.overriding(r5)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r1 = r1.returns(r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r2 = r1.build()
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r0 = com.bumptech.glide.annotation.compiler.ProcessorUtil.generateCastingSuperCall(r0, r2)
            r1.addCode(r0)
            java.util.List r5 = r5.getAnnotationMirrors()
            java.util.Iterator r5 = r5.iterator()
        L40:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L54
            java.lang.Object r0 = r5.next()
            javax.lang.model.element.AnnotationMirror r0 = (javax.lang.model.element.AnnotationMirror) r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.get(r0)
            r1.addAnnotation(r0)
            goto L40
        L54:
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r5 = r1.build()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestManagerGenerator.generateRequestManagerRequestBuilderMethodOverride(javax.lang.model.element.ExecutableElement):com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec> generateExtensionRequestManagerMethods(java.util.Set<java.lang.String> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.annotation.compiler.ProcessorUtil r0 = r2.processorUtil
            java.lang.Class<com.bumptech.glide.annotation.GlideType> r1 = com.bumptech.glide.annotation.GlideType.class
            java.util.List r3 = r0.findAnnotatedElementsInClasses(r3, r1)
            com.bumptech.glide.annotation.compiler.RequestManagerGenerator$4 r0 = new com.bumptech.glide.annotation.compiler.RequestManagerGenerator$4
            r0.<init>(r2)
            java.util.List r3 = com.bumptech.glide.repackaged.com.google.common.collect.Lists.transform(r3, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestManagerGenerator.generateExtensionRequestManagerMethods(java.util.Set):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec generateAdditionalRequestManagerMethod(javax.lang.model.element.ExecutableElement r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            javax.lang.model.type.TypeMirror r0 = r3.getReturnType()
            javax.lang.model.type.TypeKind r0 = r0.getKind()
            javax.lang.model.type.TypeKind r1 = javax.lang.model.type.TypeKind.VOID
            if (r0 != r1) goto L16
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r3 = r2.generateAdditionalRequestManagerMethodLegacy(r3)
            return r3
        L16:
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r3 = r2.generateAdditionalRequestManagerMethodNew(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestManagerGenerator.generateAdditionalRequestManagerMethod(javax.lang.model.element.ExecutableElement):com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec generateAdditionalRequestManagerMethodLegacy(javax.lang.model.element.ExecutableElement r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.annotation.compiler.ProcessorUtil r0 = r6.processorUtil
            java.lang.Class<com.bumptech.glide.annotation.GlideType> r1 = com.bumptech.glide.annotation.GlideType.class
            java.util.Set r0 = r0.findClassValuesFromAnnotationOnClassAsNames(r7, r1)
            java.util.Iterator r0 = r0.iterator()
            java.lang.Object r0 = r0.next()
            java.lang.String r0 = (java.lang.String) r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.bestGuess(r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = r6.generatedRequestBuilderClassName
            r2 = 1
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName[] r3 = new com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName[r2]
            r4 = 0
            r3[r4] = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName.get(r1, r3)
            javax.lang.model.element.Name r3 = r7.getSimpleName()
            java.lang.String r3 = r3.toString()
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r3 = com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec.methodBuilder(r3)
            javax.lang.model.element.Modifier[] r2 = new javax.lang.model.element.Modifier[r2]
            javax.lang.model.element.Modifier r5 = javax.lang.model.element.Modifier.PUBLIC
            r2[r4] = r5
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r2 = r3.addModifiers(r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r2 = r2.returns(r1)
            com.bumptech.glide.annotation.compiler.ProcessorUtil r3 = r6.processorUtil
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r3 = r3.generateSeeMethodJavadoc(r7)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r2 = r2.addJavadoc(r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r3 = com.bumptech.glide.annotation.compiler.ProcessorUtil.nonNull()
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r2 = r2.addAnnotation(r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r3 = com.bumptech.glide.annotation.compiler.ProcessorUtil.checkResult()
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r2 = r2.addAnnotation(r3)
            java.lang.String r3 = "$T requestBuilder = this.as($T.class)"
            java.lang.Object[] r0 = new java.lang.Object[]{r1, r0}
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = r2.addStatement(r3, r0)
            javax.lang.model.element.Element r1 = r7.getEnclosingElement()
            javax.lang.model.element.Name r7 = r7.getSimpleName()
            java.lang.Object[] r7 = new java.lang.Object[]{r1, r7}
            java.lang.String r1 = "$T.$N(requestBuilder)"
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r7 = r0.addStatement(r1, r7)
            java.lang.String r0 = "return requestBuilder"
            java.lang.Object[] r1 = new java.lang.Object[r4]
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r7 = r7.addStatement(r0, r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r7 = r7.build()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestManagerGenerator.generateAdditionalRequestManagerMethodLegacy(javax.lang.model.element.ExecutableElement):com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec generateAdditionalRequestManagerMethodNew(javax.lang.model.element.ExecutableElement r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.annotation.compiler.ProcessorUtil r0 = r6.processorUtil
            java.lang.Class<com.bumptech.glide.annotation.GlideType> r1 = com.bumptech.glide.annotation.GlideType.class
            java.util.Set r0 = r0.findClassValuesFromAnnotationOnClassAsNames(r7, r1)
            java.util.Iterator r0 = r0.iterator()
            java.lang.Object r0 = r0.next()
            java.lang.String r0 = (java.lang.String) r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.bestGuess(r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = r6.generatedRequestBuilderClassName
            r2 = 1
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName[] r3 = new com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName[r2]
            r4 = 0
            r3[r4] = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName.get(r1, r3)
            javax.lang.model.element.Name r3 = r7.getSimpleName()
            java.lang.String r3 = r3.toString()
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r3 = com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec.methodBuilder(r3)
            javax.lang.model.element.Modifier[] r2 = new javax.lang.model.element.Modifier[r2]
            javax.lang.model.element.Modifier r5 = javax.lang.model.element.Modifier.PUBLIC
            r2[r4] = r5
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r2 = r3.addModifiers(r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r2 = r2.returns(r1)
            com.bumptech.glide.annotation.compiler.ProcessorUtil r3 = r6.processorUtil
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r3 = r3.generateSeeMethodJavadoc(r7)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r2 = r2.addJavadoc(r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r3 = com.bumptech.glide.annotation.compiler.ProcessorUtil.nonNull()
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r2 = r2.addAnnotation(r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r3 = com.bumptech.glide.annotation.compiler.ProcessorUtil.checkResult()
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r2 = r2.addAnnotation(r3)
            javax.lang.model.element.Element r3 = r7.getEnclosingElement()
            javax.lang.model.element.Name r7 = r7.getSimpleName()
            java.lang.Object[] r7 = new java.lang.Object[]{r1, r3, r7, r0}
            java.lang.String r0 = "return ($T) $T.$N(this.as($T.class))"
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r7 = r2.addStatement(r0, r7)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r7 = r7.build()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestManagerGenerator.generateAdditionalRequestManagerMethodNew(javax.lang.model.element.ExecutableElement):com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec generateOverrideSetRequestOptions(java.lang.String r6, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r7 != 0) goto L9
            r6 = 0
            return r6
        L9:
            javax.annotation.processing.ProcessingEnvironment r0 = r5.processingEnv
            javax.lang.model.util.Elements r0 = r0.getElementUtils()
            java.lang.String r1 = "com.bumptech.glide.request.RequestOptions"
            javax.lang.model.element.TypeElement r0 = r0.getTypeElement(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r6 = r1.append(r6)
            java.lang.String r1 = "."
            java.lang.StringBuilder r6 = r6.append(r1)
            java.lang.String r7 = r7.name
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.String r7 = "setRequestOptions"
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec.methodBuilder(r7)
            java.lang.Class<java.lang.Override> r2 = java.lang.Override.class
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r1 = r1.addAnnotation(r2)
            r2 = 1
            javax.lang.model.element.Modifier[] r2 = new javax.lang.model.element.Modifier[r2]
            javax.lang.model.element.Modifier r3 = javax.lang.model.element.Modifier.PROTECTED
            r4 = 0
            r2[r4] = r3
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r1 = r1.addModifiers(r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r0)
            javax.lang.model.element.Modifier[] r2 = new javax.lang.model.element.Modifier[r4]
            java.lang.String r3 = "toSet"
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.builder(r0, r3, r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r2 = com.bumptech.glide.annotation.compiler.ProcessorUtil.nonNull()
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder r0 = r0.addAnnotation(r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec r0 = r0.build()
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = r1.addParameter(r0)
            java.lang.String r1 = "if ($N instanceof $L)"
            java.lang.Object[] r2 = new java.lang.Object[]{r3, r6}
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = r0.beginControlFlow(r1, r2)
            java.lang.String r1 = "super.$N($N)"
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r3}
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r7 = r0.addStatement(r1, r7)
            java.lang.String r0 = "else"
            java.lang.Object[] r1 = new java.lang.Object[r4]
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r7 = r7.nextControlFlow(r0, r1)
            java.lang.String r0 = "super.setRequestOptions(new $L().apply($N))"
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r3}
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r6 = r7.addStatement(r0, r6)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r6 = r6.endControlFlow()
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r6 = r6.build()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestManagerGenerator.generateOverrideSetRequestOptions(java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec):com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec");
    }
}
