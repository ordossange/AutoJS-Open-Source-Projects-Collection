package com.bumptech.glide.annotation.compiler;

import javax.lang.model.element.TypeElement;

/* JADX INFO: loaded from: classes.dex */
final class RequestOptionsOverrideGenerator {
    private final TypeElement baseRequestOptionsType;
    private ProcessorUtil processorUtil;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec access$000(com.bumptech.glide.annotation.compiler.RequestOptionsOverrideGenerator r1, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r2, javax.lang.model.element.ExecutableElement r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r1 = r1.generateRequestOptionOverride(r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestOptionsOverrideGenerator.access$000(com.bumptech.glide.annotation.compiler.RequestOptionsOverrideGenerator, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName, javax.lang.model.element.ExecutableElement):com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    RequestOptionsOverrideGenerator(javax.annotation.processing.ProcessingEnvironment r2, com.bumptech.glide.annotation.compiler.ProcessorUtil r3) {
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
            javax.lang.model.util.Elements r2 = r2.getElementUtils()
            java.lang.String r3 = "com.bumptech.glide.request.BaseRequestOptions"
            javax.lang.model.element.TypeElement r2 = r2.getTypeElement(r3)
            r1.baseRequestOptionsType = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestOptionsOverrideGenerator.<init>(javax.annotation.processing.ProcessingEnvironment, com.bumptech.glide.annotation.compiler.ProcessorUtil):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec> generateInstanceMethodOverridesForRequestOptions(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set r0 = java.util.Collections.emptySet()
            java.util.List r2 = r1.generateInstanceMethodOverridesForRequestOptions(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestOptionsOverrideGenerator.generateInstanceMethodOverridesForRequestOptions(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec> generateInstanceMethodOverridesForRequestOptions(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r3, java.util.Set<java.lang.String> r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.annotation.compiler.ProcessorUtil r0 = r2.processorUtil
            javax.lang.model.element.TypeElement r1 = r2.baseRequestOptionsType
            java.util.List r0 = r0.findInstanceMethodsReturning(r1, r1)
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r0 = com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable.from(r0)
            com.bumptech.glide.annotation.compiler.RequestOptionsOverrideGenerator$2 r1 = new com.bumptech.glide.annotation.compiler.RequestOptionsOverrideGenerator$2
            r1.<init>(r2, r4)
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r4 = r0.filter(r1)
            com.bumptech.glide.annotation.compiler.RequestOptionsOverrideGenerator$1 r0 = new com.bumptech.glide.annotation.compiler.RequestOptionsOverrideGenerator$1
            r0.<init>(r2, r3)
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r3 = r4.transform(r0)
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList r3 = r3.toList()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestOptionsOverrideGenerator.generateInstanceMethodOverridesForRequestOptions(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName, java.util.Set):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec generateRequestOptionOverride(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r6, javax.lang.model.element.ExecutableElement r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = com.bumptech.glide.annotation.compiler.ProcessorUtil.overriding(r7)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = r0.returns(r6)
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock.builder()
            javax.lang.model.element.Name r2 = r7.getSimpleName()
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r2}
            java.lang.String r2 = "return ($T) super.$N("
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r6 = r1.add(r2, r6)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r1 = r0.build()
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec> r1 = r1.parameters
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r1 = com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable.from(r1)
            com.bumptech.glide.annotation.compiler.RequestOptionsOverrideGenerator$3 r2 = new com.bumptech.glide.annotation.compiler.RequestOptionsOverrideGenerator$3
            r2.<init>(r5)
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r1 = r1.transform(r2)
            java.lang.String r2 = ", "
            com.bumptech.glide.repackaged.com.google.common.base.Joiner r2 = com.bumptech.glide.repackaged.com.google.common.base.Joiner.on(r2)
            java.lang.String r1 = r1.join(r2)
            r2 = 0
            java.lang.Object[] r3 = new java.lang.Object[r2]
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r6 = r6.add(r1, r3)
            java.lang.String r1 = ");\n"
            java.lang.Object[] r3 = new java.lang.Object[r2]
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r6 = r6.add(r1, r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r6 = r6.build()
            r0.addCode(r6)
            javax.lang.model.element.Name r6 = r7.getSimpleName()
            java.lang.String r6 = r6.toString()
            java.lang.String r1 = "transform"
            boolean r6 = r6.contains(r1)
            if (r6 == 0) goto L94
            boolean r6 = r7.isVarArgs()
            if (r6 == 0) goto L94
            r6 = 1
            javax.lang.model.element.Modifier[] r6 = new javax.lang.model.element.Modifier[r6]
            javax.lang.model.element.Modifier r1 = javax.lang.model.element.Modifier.FINAL
            r6[r2] = r1
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r6 = r0.addModifiers(r6)
            java.lang.Class<java.lang.SafeVarargs> r1 = java.lang.SafeVarargs.class
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r6 = r6.addAnnotation(r1)
            java.lang.Class<java.lang.SuppressWarnings> r1 = java.lang.SuppressWarnings.class
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.builder(r1)
            java.lang.String r2 = "varargs"
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "value"
            java.lang.String r4 = "$S"
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r1 = r1.addMember(r3, r4, r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec r1 = r1.build()
            r6.addAnnotation(r1)
        L94:
            java.util.List r6 = r7.getAnnotationMirrors()
            java.util.Iterator r6 = r6.iterator()
        L9c:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto Lb0
            java.lang.Object r7 = r6.next()
            javax.lang.model.element.AnnotationMirror r7 = (javax.lang.model.element.AnnotationMirror) r7
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec r7 = com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.get(r7)
            r0.addAnnotation(r7)
            goto L9c
        Lb0:
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r6 = r0.build()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestOptionsOverrideGenerator.generateRequestOptionOverride(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName, javax.lang.model.element.ExecutableElement):com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec");
    }
}
