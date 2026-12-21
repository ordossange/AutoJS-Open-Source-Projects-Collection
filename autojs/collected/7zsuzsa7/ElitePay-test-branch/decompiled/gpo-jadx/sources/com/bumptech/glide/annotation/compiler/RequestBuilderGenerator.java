package com.bumptech.glide.annotation.compiler;

import com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSet;
import com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec;
import com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName;
import com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName;
import com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName;
import javax.annotation.processing.ProcessingEnvironment;
import javax.lang.model.element.TypeElement;

/* JADX INFO: loaded from: classes.dex */
final class RequestBuilderGenerator {
    private static final AnnotationSpec CHECK_RESULT;
    private static final ImmutableSet<String> EXCLUDED_METHODS_FROM_BASE_REQUEST_OPTIONS;
    private static final AnnotationSpec NON_NULL;
    private ClassName generatedRequestBuilderClassName;
    private ParameterizedTypeName generatedRequestBuilderOfTranscodeType;
    private final ProcessingEnvironment processingEnv;
    private final ProcessorUtil processorUtil;
    private final TypeElement requestBuilderType;
    private ClassName requestOptionsClassName;
    private final TypeElement requestOptionsType;
    private final TypeVariableName transcodeTypeName;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec access$000(com.bumptech.glide.annotation.compiler.RequestBuilderGenerator r1, com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r1 = r1.generateGeneratedRequestOptionEquivalent(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestBuilderGenerator.access$000(com.bumptech.glide.annotation.compiler.RequestBuilderGenerator, com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec):com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ boolean access$100(com.bumptech.glide.annotation.compiler.RequestBuilderGenerator r1, java.util.List r2, com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = r1.isUsefulGeneratedRequestOption(r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestBuilderGenerator.access$100(com.bumptech.glide.annotation.compiler.RequestBuilderGenerator, java.util.List, com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec access$200(com.bumptech.glide.annotation.compiler.RequestBuilderGenerator r1, javax.lang.model.element.ExecutableElement r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r1 = r1.generateRequestBuilderOverride(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestBuilderGenerator.access$200(com.bumptech.glide.annotation.compiler.RequestBuilderGenerator, javax.lang.model.element.ExecutableElement):com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec");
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
            java.lang.String r0 = "lock"
            java.lang.String r1 = "autoClone"
            java.lang.String r2 = "clone"
            java.lang.String r3 = "apply"
            java.lang.String r4 = "autoLock"
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSet r0 = com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSet.of(r2, r3, r4, r0, r1)
            com.bumptech.glide.annotation.compiler.RequestBuilderGenerator.EXCLUDED_METHODS_FROM_BASE_REQUEST_OPTIONS = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = com.bumptech.glide.annotation.compiler.ProcessorUtil.nonNull()
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.builder(r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec r0 = r0.build()
            com.bumptech.glide.annotation.compiler.RequestBuilderGenerator.NON_NULL = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = com.bumptech.glide.annotation.compiler.ProcessorUtil.checkResult()
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.builder(r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec r0 = r0.build()
            com.bumptech.glide.annotation.compiler.RequestBuilderGenerator.CHECK_RESULT = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestBuilderGenerator.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    RequestBuilderGenerator(javax.annotation.processing.ProcessingEnvironment r2, com.bumptech.glide.annotation.compiler.ProcessorUtil r3) {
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
            javax.lang.model.util.Elements r3 = r2.getElementUtils()
            java.lang.String r0 = "com.bumptech.glide.RequestBuilder"
            javax.lang.model.element.TypeElement r3 = r3.getTypeElement(r0)
            r1.requestBuilderType = r3
            java.lang.String r3 = "TranscodeType"
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName r3 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName.get(r3)
            r1.transcodeTypeName = r3
            javax.lang.model.util.Elements r2 = r2.getElementUtils()
            java.lang.String r3 = "com.bumptech.glide.request.RequestOptions"
            javax.lang.model.element.TypeElement r2 = r2.getTypeElement(r3)
            r1.requestOptionsType = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestBuilderGenerator.<init>(javax.annotation.processing.ProcessingEnvironment, com.bumptech.glide.annotation.compiler.ProcessorUtil):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec generate(java.lang.String r8, java.util.Set<java.lang.String> r9, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r10) {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestBuilderGenerator.generate(java.lang.String, java.util.Set, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec> generateGeneratedRequestOptionsEquivalents(java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec> r2, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 != 0) goto Lc
            java.util.List r2 = java.util.Collections.emptyList()
            return r2
        Lc:
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec> r3 = r3.methodSpecs
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r3 = com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable.from(r3)
            com.bumptech.glide.annotation.compiler.RequestBuilderGenerator$2 r0 = new com.bumptech.glide.annotation.compiler.RequestBuilderGenerator$2
            r0.<init>(r1, r2)
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r2 = r3.filter(r0)
            com.bumptech.glide.annotation.compiler.RequestBuilderGenerator$1 r3 = new com.bumptech.glide.annotation.compiler.RequestBuilderGenerator$1
            r3.<init>(r1)
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r2 = r2.transform(r3)
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList r2 = r2.toList()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestBuilderGenerator.generateGeneratedRequestOptionsEquivalents(java.util.List, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isUsefulGeneratedRequestOption(java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec> r3, com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSet<java.lang.String> r0 = com.bumptech.glide.annotation.compiler.RequestBuilderGenerator.EXCLUDED_METHODS_FROM_BASE_REQUEST_OPTIONS
            java.lang.String r1 = r4.name
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L39
            javax.lang.model.element.Modifier r0 = javax.lang.model.element.Modifier.PUBLIC
            boolean r0 = r4.hasModifier(r0)
            if (r0 == 0) goto L39
            javax.lang.model.element.Modifier r0 = javax.lang.model.element.Modifier.STATIC
            boolean r0 = r4.hasModifier(r0)
            if (r0 != 0) goto L39
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r0 = r4.returnType
            java.lang.String r0 = r0.toString()
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = r2.requestOptionsClassName
            java.lang.String r1 = r1.toString()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L39
            boolean r3 = r2.isExtensionMethod(r3, r4)
            if (r3 != 0) goto L39
            r3 = 1
            goto L3a
        L39:
            r3 = 0
        L3a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestBuilderGenerator.isUsefulGeneratedRequestOption(java.util.List, com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isExtensionMethod(java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec> r2, com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r2 = com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable.from(r2)
            com.bumptech.glide.annotation.compiler.RequestBuilderGenerator$3 r0 = new com.bumptech.glide.annotation.compiler.RequestBuilderGenerator$3
            r0.<init>(r1, r3)
            boolean r2 = r2.anyMatch(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestBuilderGenerator.isExtensionMethod(java.util.List, com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec generateGeneratedRequestOptionEquivalent(com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock.builder()
            java.lang.String r1 = r6.name
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = ".$N("
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r0 = r0.add(r2, r1)
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec> r1 = r6.parameters
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r1 = com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable.from(r1)
            com.bumptech.glide.annotation.compiler.RequestBuilderGenerator$4 r2 = new com.bumptech.glide.annotation.compiler.RequestBuilderGenerator$4
            r2.<init>(r5)
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r1 = r1.transform(r2)
            java.lang.String r2 = ", "
            com.bumptech.glide.repackaged.com.google.common.base.Joiner r2 = com.bumptech.glide.repackaged.com.google.common.base.Joiner.on(r2)
            java.lang.String r1 = r1.join(r2)
            r2 = 0
            java.lang.Object[] r3 = new java.lang.Object[r2]
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r0 = r0.add(r1, r3)
            java.lang.String r1 = ");\n"
            java.lang.Object[] r3 = new java.lang.Object[r2]
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r0 = r0.add(r1, r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r0 = r0.build()
            java.lang.String r1 = r6.name
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec.methodBuilder(r1)
            com.bumptech.glide.annotation.compiler.ProcessorUtil r3 = r5.processorUtil
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r4 = r5.requestOptionsClassName
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r3 = r3.generateSeeMethodJavadoc(r4, r6)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r1 = r1.addJavadoc(r3)
            r3 = 1
            javax.lang.model.element.Modifier[] r3 = new javax.lang.model.element.Modifier[r3]
            javax.lang.model.element.Modifier r4 = javax.lang.model.element.Modifier.PUBLIC
            r3[r2] = r4
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r1 = r1.addModifiers(r3)
            boolean r2 = r6.varargs
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r1 = r1.varargs(r2)
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec> r2 = r6.annotations
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r2 = com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable.from(r2)
            com.bumptech.glide.annotation.compiler.RequestBuilderGenerator$5 r3 = new com.bumptech.glide.annotation.compiler.RequestBuilderGenerator$5
            r3.<init>(r5)
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r2 = r2.filter(r3)
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList r2 = r2.toList()
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r1 = r1.addAnnotations(r2)
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName> r2 = r6.typeVariables
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r1 = r1.addTypeVariables(r2)
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec> r2 = r6.parameters
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r1 = r1.addParameters(r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName r2 = r5.generatedRequestBuilderOfTranscodeType
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r1 = r1.returns(r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName r2 = r5.generatedRequestBuilderOfTranscodeType
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "return ($T) super"
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r1 = r1.addCode(r3, r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = r1.addCode(r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec r6 = r5.buildSuppressWarnings(r6)
            if (r6 == 0) goto La6
            r0.addAnnotation(r6)
        La6:
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r6 = r0.build()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestBuilderGenerator.generateGeneratedRequestOptionEquivalent(com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec):com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec buildSuppressWarnings(com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec> r1 = r7.annotations
            java.lang.Class<java.lang.SuppressWarnings> r2 = java.lang.SuppressWarnings.class
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.builder(r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec r2 = r2.build()
            boolean r1 = r1.contains(r2)
            java.lang.String r2 = "value"
            if (r1 == 0) goto L5b
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec> r1 = r7.annotations
            java.util.Iterator r1 = r1.iterator()
        L24:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L5b
            java.lang.Object r3 = r1.next()
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec r3 = (com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec) r3
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r4 = r3.type
            java.lang.Class<java.lang.SuppressWarnings> r5 = java.lang.SuppressWarnings.class
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r5 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.get(r5)
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L24
            java.util.Map<java.lang.String, java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock>> r3 = r3.members
            java.lang.Object r3 = r3.get(r2)
            java.util.List r3 = (java.util.List) r3
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r3 = com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable.from(r3)
            com.bumptech.glide.annotation.compiler.RequestBuilderGenerator$6 r4 = new com.bumptech.glide.annotation.compiler.RequestBuilderGenerator$6
            r4.<init>(r6)
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r3 = r3.transform(r4)
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSet r3 = r3.toSet()
            r0.addAll(r3)
            goto L24
        L5b:
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec> r7 = r7.annotations
            java.lang.Class<java.lang.SafeVarargs> r1 = java.lang.SafeVarargs.class
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.builder(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec r1 = r1.build()
            boolean r7 = r7.contains(r1)
            if (r7 == 0) goto L77
            java.lang.String r7 = "unchecked"
            r0.add(r7)
            java.lang.String r7 = "varargs"
            r0.add(r7)
        L77:
            boolean r7 = r0.isEmpty()
            if (r7 == 0) goto L7f
            r7 = 0
            return r7
        L7f:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>(r0)
            java.util.Collections.sort(r7)
            java.lang.Class<java.lang.SuppressWarnings> r0 = java.lang.SuppressWarnings.class
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.builder(r0)
            java.util.Iterator r7 = r7.iterator()
        L91:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto La7
            java.lang.Object r1 = r7.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r3 = "$S"
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r0.addMember(r2, r3, r1)
            goto L91
        La7:
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec r7 = r0.build()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestBuilderGenerator.buildSuppressWarnings(com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec):com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec> generateRequestBuilderOverrides() {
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
            javax.lang.model.element.TypeElement r2 = r3.requestBuilderType
            java.util.List r0 = r1.findInstanceMethodsReturning(r2, r0)
            com.bumptech.glide.annotation.compiler.RequestBuilderGenerator$7 r1 = new com.bumptech.glide.annotation.compiler.RequestBuilderGenerator$7
            r1.<init>(r3)
            java.util.List r0 = com.bumptech.glide.repackaged.com.google.common.collect.Lists.transform(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestBuilderGenerator.generateRequestBuilderOverrides():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec generateRequestBuilderOverride(javax.lang.model.element.ExecutableElement r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            javax.lang.model.type.TypeMirror r0 = r7.getReturnType()
            javax.lang.model.type.DeclaredType r0 = (javax.lang.model.type.DeclaredType) r0
            java.util.List r0 = r0.getTypeArguments()
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            javax.lang.model.type.TypeMirror r0 = (javax.lang.model.type.TypeMirror) r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r2 = r6.generatedRequestBuilderClassName
            r3 = 1
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName[] r4 = new com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName[r3]
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r0)
            r4[r1] = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName.get(r2, r4)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r2 = com.bumptech.glide.annotation.compiler.ProcessorUtil.overriding(r7)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r2 = r2.returns(r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r4 = com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock.builder()
            javax.lang.model.element.Name r5 = r7.getSimpleName()
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r5}
            java.lang.String r5 = "return ($T) super.$N("
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r0 = r4.add(r5, r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r4 = r2.build()
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec> r4 = r4.parameters
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r4 = com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable.from(r4)
            com.bumptech.glide.annotation.compiler.RequestBuilderGenerator$8 r5 = new com.bumptech.glide.annotation.compiler.RequestBuilderGenerator$8
            r5.<init>(r6)
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r4 = r4.transform(r5)
            java.lang.String r5 = ", "
            com.bumptech.glide.repackaged.com.google.common.base.Joiner r5 = com.bumptech.glide.repackaged.com.google.common.base.Joiner.on(r5)
            java.lang.String r4 = r4.join(r5)
            java.lang.Object[] r5 = new java.lang.Object[r1]
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r0 = r0.add(r4, r5)
            java.lang.String r4 = ");\n"
            java.lang.Object[] r5 = new java.lang.Object[r1]
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r0 = r0.add(r4, r5)
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r0 = r0.build()
            r2.addCode(r0)
            java.util.List r0 = r7.getAnnotationMirrors()
            java.util.Iterator r0 = r0.iterator()
        L79:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L8e
            java.lang.Object r4 = r0.next()
            javax.lang.model.element.AnnotationMirror r4 = (javax.lang.model.element.AnnotationMirror) r4
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec r4 = com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.get(r4)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r2 = r2.addAnnotation(r4)
            goto L79
        L8e:
            boolean r7 = r7.isVarArgs()
            if (r7 == 0) goto Lc0
            javax.lang.model.element.Modifier[] r7 = new javax.lang.model.element.Modifier[r3]
            javax.lang.model.element.Modifier r0 = javax.lang.model.element.Modifier.FINAL
            r7[r1] = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r7 = r2.addModifiers(r7)
            java.lang.Class<java.lang.SafeVarargs> r0 = java.lang.SafeVarargs.class
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r7 = r7.addAnnotation(r0)
            java.lang.Class<java.lang.SuppressWarnings> r0 = java.lang.SuppressWarnings.class
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.builder(r0)
            java.lang.String r1 = "varargs"
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "value"
            java.lang.String r3 = "$S"
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r0 = r0.addMember(r2, r3, r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec r0 = r0.build()
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r2 = r7.addAnnotation(r0)
        Lc0:
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r7 = r2.build()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestBuilderGenerator.generateRequestBuilderOverride(javax.lang.model.element.ExecutableElement):com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec> generateConstructors() {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestBuilderGenerator.generateConstructors():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec generateDownloadOnlyRequestMethod() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = r5.generatedRequestBuilderClassName
            r1 = 1
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName[] r2 = new com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName[r1]
            java.lang.Class<java.io.File> r3 = java.io.File.class
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r3 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r3)
            r4 = 0
            r2[r4] = r3
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName.get(r0, r2)
            java.lang.String r2 = "getDownloadOnlyRequest"
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec.methodBuilder(r2)
            java.lang.Class<java.lang.Override> r3 = java.lang.Override.class
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r2 = r2.addAnnotation(r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec r3 = com.bumptech.glide.annotation.compiler.RequestBuilderGenerator.CHECK_RESULT
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r2 = r2.addAnnotation(r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec r3 = com.bumptech.glide.annotation.compiler.RequestBuilderGenerator.NON_NULL
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r2 = r2.addAnnotation(r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = r2.returns(r0)
            javax.lang.model.element.Modifier[] r1 = new javax.lang.model.element.Modifier[r1]
            javax.lang.model.element.Modifier r2 = javax.lang.model.element.Modifier.PROTECTED
            r1[r4] = r2
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = r0.addModifiers(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = r5.generatedRequestBuilderClassName
            java.lang.Class<java.io.File> r2 = java.io.File.class
            java.lang.String r3 = "this"
            java.lang.String r4 = "DOWNLOAD_ONLY_OPTIONS"
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2, r3, r4}
            java.lang.String r2 = "return new $T<>($T.class, $N).apply($N)"
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = r0.addStatement(r2, r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r0 = r0.build()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestBuilderGenerator.generateDownloadOnlyRequestMethod():com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec");
    }
}
