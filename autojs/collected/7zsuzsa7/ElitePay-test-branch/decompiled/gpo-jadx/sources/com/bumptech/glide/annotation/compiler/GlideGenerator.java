package com.bumptech.glide.annotation.compiler;

import javax.annotation.processing.ProcessingEnvironment;
import javax.lang.model.element.TypeElement;

/* JADX INFO: loaded from: classes.dex */
final class GlideGenerator {
    private final TypeElement glideType;
    private final ProcessingEnvironment processingEnv;
    private final ProcessorUtil processorUtil;
    private final TypeElement requestManagerType;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ boolean access$000(com.bumptech.glide.annotation.compiler.GlideGenerator r1, javax.lang.model.element.ExecutableElement r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = r1.isGlideWithMethod(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideGenerator.access$000(com.bumptech.glide.annotation.compiler.GlideGenerator, javax.lang.model.element.ExecutableElement):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec access$100(com.bumptech.glide.annotation.compiler.GlideGenerator r1, java.lang.String r2, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r3, javax.lang.model.element.ExecutableElement r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r1 = r1.overrideGlideWithMethod(r2, r3, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideGenerator.access$100(com.bumptech.glide.annotation.compiler.GlideGenerator, java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec, javax.lang.model.element.ExecutableElement):com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec access$200(com.bumptech.glide.annotation.compiler.GlideGenerator r1, javax.lang.model.element.ExecutableElement r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r1 = r1.overrideGlideStaticMethod(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideGenerator.access$200(com.bumptech.glide.annotation.compiler.GlideGenerator, javax.lang.model.element.ExecutableElement):com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    GlideGenerator(javax.annotation.processing.ProcessingEnvironment r2, com.bumptech.glide.annotation.compiler.ProcessorUtil r3) {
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
            java.lang.String r3 = "com.bumptech.glide.Glide"
            javax.lang.model.element.TypeElement r2 = r2.getTypeElement(r3)
            r1.glideType = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideGenerator.<init>(javax.annotation.processing.ProcessingEnvironment, com.bumptech.glide.annotation.compiler.ProcessorUtil):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec generate(java.lang.String r5, java.lang.String r6, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder r6 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.classBuilder(r6)
            java.lang.Class<com.bumptech.glide.annotation.GlideExtension> r0 = com.bumptech.glide.annotation.GlideExtension.class
            javax.lang.model.element.TypeElement r1 = r4.glideType
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1}
            java.lang.String r1 = "The entry point for interacting with Glide for Applications\n\n<p>Includes all generated APIs from all\n{@link $T}s in source and dependent libraries.\n\n<p>This class is generated and should not be modified\n@see $T\n"
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder r6 = r6.addJavadoc(r1, r0)
            r0 = 2
            javax.lang.model.element.Modifier[] r0 = new javax.lang.model.element.Modifier[r0]
            javax.lang.model.element.Modifier r1 = javax.lang.model.element.Modifier.PUBLIC
            r2 = 0
            r0[r2] = r1
            javax.lang.model.element.Modifier r1 = javax.lang.model.element.Modifier.FINAL
            r3 = 1
            r0[r3] = r1
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder r6 = r6.addModifiers(r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec.constructorBuilder()
            javax.lang.model.element.Modifier[] r1 = new javax.lang.model.element.Modifier[r3]
            javax.lang.model.element.Modifier r3 = javax.lang.model.element.Modifier.PRIVATE
            r1[r2] = r3
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = r0.addModifiers(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r0 = r0.build()
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder r6 = r6.addMethod(r0)
            java.util.List r5 = r4.generateOverridesForGlideMethods(r5, r7)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder r5 = r6.addMethods(r5)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r5 = r5.build()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideGenerator.generate(java.lang.String, java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec> generateOverridesForGlideMethods(java.lang.String r3, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r0 = r2.discoverGlideMethodsToOverride()
            com.bumptech.glide.annotation.compiler.GlideGenerator$1 r1 = new com.bumptech.glide.annotation.compiler.GlideGenerator$1
            r1.<init>(r2, r3, r4)
            java.util.List r3 = com.bumptech.glide.repackaged.com.google.common.collect.Lists.transform(r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideGenerator.generateOverridesForGlideMethods(java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec overrideGlideStaticMethod(javax.lang.model.element.ExecutableElement r9) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r0 = com.bumptech.glide.annotation.compiler.ProcessorUtil.getParameters(r9)
            javax.annotation.processing.ProcessingEnvironment r1 = r8.processingEnv
            javax.lang.model.util.Types r1 = r1.getTypeUtils()
            javax.lang.model.type.TypeMirror r2 = r9.getReturnType()
            javax.lang.model.element.Element r1 = r1.asElement(r2)
            javax.lang.model.element.TypeElement r1 = (javax.lang.model.element.TypeElement) r1
            javax.lang.model.element.Name r2 = r9.getSimpleName()
            java.lang.String r2 = r2.toString()
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec.methodBuilder(r2)
            r3 = 2
            javax.lang.model.element.Modifier[] r4 = new javax.lang.model.element.Modifier[r3]
            javax.lang.model.element.Modifier r5 = javax.lang.model.element.Modifier.PUBLIC
            r6 = 0
            r4[r6] = r5
            javax.lang.model.element.Modifier r5 = javax.lang.model.element.Modifier.STATIC
            r7 = 1
            r4[r7] = r5
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r2 = r2.addModifiers(r4)
            com.bumptech.glide.annotation.compiler.ProcessorUtil r4 = r8.processorUtil
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r4 = r4.generateSeeMethodJavadoc(r9)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r2 = r2.addJavadoc(r4)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r2 = r2.addParameters(r0)
            r8.addReturnAnnotations(r2, r9)
            if (r1 == 0) goto L4a
            goto L4b
        L4a:
            r7 = r6
        L4b:
            if (r7 == 0) goto L54
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r1)
            r2.returns(r1)
        L54:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            if (r7 == 0) goto L5b
            java.lang.String r4 = "return "
            goto L5d
        L5b:
            java.lang.String r4 = ""
        L5d:
            r1.<init>(r4)
            java.lang.String r4 = "$T.$N("
            r1.append(r4)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            javax.lang.model.element.TypeElement r5 = r8.glideType
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r5 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r5)
            r4.add(r5)
            javax.lang.model.element.Name r9 = r9.getSimpleName()
            r4.add(r9)
            boolean r9 = r0.isEmpty()
            if (r9 != 0) goto Laa
            java.util.Iterator r9 = r0.iterator()
        L84:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L9b
            java.lang.Object r0 = r9.next()
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec r0 = (com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec) r0
            java.lang.String r5 = "$L, "
            r1.append(r5)
            java.lang.String r0 = r0.name
            r4.add(r0)
            goto L84
        L9b:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            int r0 = r1.length()
            int r0 = r0 - r3
            java.lang.String r0 = r1.substring(r6, r0)
            r9.<init>(r0)
            r1 = r9
        Laa:
            java.lang.String r9 = ")"
            r1.append(r9)
            java.lang.String r9 = r1.toString()
            java.lang.Object[] r0 = new java.lang.Object[r6]
            java.lang.Object[] r0 = r4.toArray(r0)
            r2.addStatement(r9, r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r9 = r2.build()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideGenerator.overrideGlideStaticMethod(javax.lang.model.element.ExecutableElement):com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec.Builder addReturnAnnotations(com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec.Builder r6, javax.lang.model.element.ExecutableElement r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            javax.annotation.processing.ProcessingEnvironment r0 = r5.processingEnv
            javax.lang.model.util.Elements r0 = r0.getElementUtils()
            java.lang.String r1 = "androidx.annotation.VisibleForTesting"
            javax.lang.model.element.TypeElement r2 = r0.getTypeElement(r1)
            if (r2 != 0) goto L17
            javax.lang.model.element.TypeElement r2 = r0.getTypeElement(r1)
        L17:
            java.lang.String r0 = r2.toString()
            java.util.List r7 = r7.getAnnotationMirrors()
            java.util.Iterator r7 = r7.iterator()
        L23:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L69
            java.lang.Object r1 = r7.next()
            javax.lang.model.element.AnnotationMirror r1 = (javax.lang.model.element.AnnotationMirror) r1
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.get(r1)
            r6.addAnnotation(r2)
            javax.lang.model.type.DeclaredType r1 = r1.getAnnotationType()
            java.lang.String r1 = r1.toString()
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L23
            r1 = 0
            java.lang.String[] r1 = new java.lang.String[r1]
            java.lang.String r2 = "android.annotation"
            java.lang.String r3 = "SuppressLint"
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r2, r3, r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.builder(r1)
            java.lang.String r2 = "VisibleForTests"
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "value"
            java.lang.String r4 = "$S"
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r1 = r1.addMember(r3, r4, r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec r1 = r1.build()
            r6.addAnnotation(r1)
            goto L23
        L69:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideGenerator.addReturnAnnotations(com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder, javax.lang.model.element.ExecutableElement):com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<javax.lang.model.element.ExecutableElement> discoverGlideMethodsToOverride() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.annotation.compiler.ProcessorUtil r0 = r2.processorUtil
            javax.lang.model.element.TypeElement r1 = r2.glideType
            java.util.List r0 = r0.findStaticMethods(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideGenerator.discoverGlideMethodsToOverride():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isGlideWithMethod(javax.lang.model.element.ExecutableElement r3) {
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
            boolean r3 = r0.isReturnValueTypeMatching(r3, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideGenerator.isGlideWithMethod(javax.lang.model.element.ExecutableElement):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec overrideGlideWithMethod(java.lang.String r7, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r8, javax.lang.model.element.ExecutableElement r9) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r8 = r8.name
            r0 = 0
            java.lang.String[] r1 = new java.lang.String[r0]
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r7 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r7, r8, r1)
            java.util.List r8 = com.bumptech.glide.annotation.compiler.ProcessorUtil.getParameters(r9)
            int r1 = r8.size()
            r2 = 1
            if (r1 != r2) goto L1b
            r1 = r2
            goto L1c
        L1b:
            r1 = r0
        L1c:
            java.lang.String r3 = "Expected size of 1, but got %s"
            java.lang.Object[] r4 = new java.lang.Object[]{r9}
            com.bumptech.glide.repackaged.com.google.common.base.Preconditions.checkArgument(r1, r3, r4)
            java.util.Iterator r1 = r8.iterator()
            java.lang.Object r1 = r1.next()
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec r1 = (com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec) r1
            javax.lang.model.element.Name r3 = r9.getSimpleName()
            java.lang.String r3 = r3.toString()
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r3 = com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec.methodBuilder(r3)
            r4 = 2
            javax.lang.model.element.Modifier[] r4 = new javax.lang.model.element.Modifier[r4]
            javax.lang.model.element.Modifier r5 = javax.lang.model.element.Modifier.PUBLIC
            r4[r0] = r5
            javax.lang.model.element.Modifier r0 = javax.lang.model.element.Modifier.STATIC
            r4[r2] = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = r3.addModifiers(r4)
            com.bumptech.glide.annotation.compiler.ProcessorUtil r2 = r6.processorUtil
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r2 = r2.generateSeeMethodJavadoc(r9)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = r0.addJavadoc(r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r8 = r0.addParameters(r8)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r8 = r8.returns(r7)
            javax.lang.model.element.TypeElement r0 = r6.glideType
            javax.lang.model.element.Name r2 = r9.getSimpleName()
            java.lang.String r2 = r2.toString()
            java.lang.String r1 = r1.name
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r0, r2, r1}
            java.lang.String r0 = "return ($T) $T.$N($L)"
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r7 = r8.addStatement(r0, r7)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r7 = r6.addReturnAnnotations(r7, r9)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r7 = r7.build()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideGenerator.overrideGlideWithMethod(java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec, javax.lang.model.element.ExecutableElement):com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec");
    }
}
