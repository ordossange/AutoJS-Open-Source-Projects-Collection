package com.bumptech.glide.annotation.compiler;

import com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName;
import com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec;
import com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec;
import com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName;
import java.util.List;
import javax.lang.model.element.TypeElement;

/* JADX INFO: loaded from: classes.dex */
final class RequestOptionsGenerator {
    private ClassName glideOptionsName;
    private int nextFieldId;
    private final ProcessorUtil processorUtil;
    private final ClassName requestOptionsName;
    private final RequestOptionsOverrideGenerator requestOptionsOverrideGenerator;
    private final TypeElement requestOptionsType;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.bumptech.glide.annotation.compiler.RequestOptionsGenerator.MethodAndStaticVar access$000(com.bumptech.glide.annotation.compiler.RequestOptionsGenerator r1, javax.lang.model.element.ExecutableElement r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.annotation.compiler.RequestOptionsGenerator$MethodAndStaticVar r1 = r1.generateStaticMethodEquivalentForExtensionMethod(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestOptionsGenerator.access$000(com.bumptech.glide.annotation.compiler.RequestOptionsGenerator, javax.lang.model.element.ExecutableElement):com.bumptech.glide.annotation.compiler.RequestOptionsGenerator$MethodAndStaticVar");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ boolean access$100(javax.lang.model.element.ExecutableElement r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = skipStaticMethod(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestOptionsGenerator.access$100(javax.lang.model.element.ExecutableElement):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    RequestOptionsGenerator(javax.annotation.processing.ProcessingEnvironment r4, com.bumptech.glide.annotation.compiler.ProcessorUtil r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>()
            r3.processorUtil = r5
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]
            java.lang.String r1 = "com.bumptech.glide.request"
            java.lang.String r2 = "RequestOptions"
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r1, r2, r0)
            r3.requestOptionsName = r0
            javax.lang.model.util.Elements r0 = r4.getElementUtils()
            java.lang.String r1 = "com.bumptech.glide.request.RequestOptions"
            javax.lang.model.element.TypeElement r0 = r0.getTypeElement(r1)
            r3.requestOptionsType = r0
            com.bumptech.glide.annotation.compiler.RequestOptionsOverrideGenerator r0 = new com.bumptech.glide.annotation.compiler.RequestOptionsOverrideGenerator
            r0.<init>(r4, r5)
            r3.requestOptionsOverrideGenerator = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestOptionsGenerator.<init>(javax.annotation.processing.ProcessingEnvironment, com.bumptech.glide.annotation.compiler.ProcessorUtil):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec generate(java.lang.String r10, java.util.Set<java.lang.String> r11) {
        /*
            Method dump skipped, instruction units count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestOptionsGenerator.generate(java.lang.String, java.util.Set):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock generateClassJavadoc(java.util.Set<java.lang.String> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock.builder()
            java.lang.Class<com.bumptech.glide.annotation.GlideExtension> r1 = com.bumptech.glide.annotation.GlideExtension.class
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "Automatically generated from {@link $T} annotated classes.\n"
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r0 = r0.add(r2, r1)
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = "\n"
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r0 = r0.add(r2, r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = r3.requestOptionsName
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "@see $T\n"
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r0 = r0.add(r2, r1)
            java.util.Iterator r4 = r4.iterator()
        L2e:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L46
            java.lang.Object r1 = r4.next()
            java.lang.String r1 = (java.lang.String) r1
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.bestGuess(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r0.add(r2, r1)
            goto L2e
        L46:
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r4 = r0.build()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestOptionsGenerator.generateClassJavadoc(java.util.Set):com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<com.bumptech.glide.annotation.compiler.RequestOptionsGenerator.MethodAndStaticVar> generateStaticMethodOverridesForRequestOptions() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.annotation.compiler.ProcessorUtil r0 = r4.processorUtil
            javax.lang.model.element.TypeElement r1 = r4.requestOptionsType
            java.util.List r0 = r0.findStaticMethodsReturning(r1, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L16:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L33
            java.lang.Object r2 = r0.next()
            javax.lang.model.element.ExecutableElement r2 = (javax.lang.model.element.ExecutableElement) r2
            java.lang.Class<java.lang.Deprecated> r3 = java.lang.Deprecated.class
            java.lang.annotation.Annotation r3 = r2.getAnnotation(r3)
            if (r3 == 0) goto L2b
            goto L16
        L2b:
            com.bumptech.glide.annotation.compiler.RequestOptionsGenerator$MethodAndStaticVar r2 = r4.generateStaticMethodEquivalentForRequestOptionsStaticMethod(r2)
            r1.add(r2)
            goto L16
        L33:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestOptionsGenerator.generateStaticMethodOverridesForRequestOptions():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String getInstanceMethodNameFromStaticMethodName(java.lang.String r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "bitmapTransform"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L10
            java.lang.String r3 = "transform"
            goto L62
        L10:
            java.lang.String r0 = "decodeTypeOf"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L1b
            java.lang.String r3 = "decode"
            goto L62
        L1b:
            java.lang.String r0 = "Transform"
            boolean r0 = r3.endsWith(r0)
            r1 = 0
            if (r0 == 0) goto L2f
            int r0 = r3.length()
            int r0 = r0 + (-9)
            java.lang.String r3 = r3.substring(r1, r0)
            goto L62
        L2f:
            java.lang.String r0 = "Of"
            boolean r0 = r3.endsWith(r0)
            if (r0 == 0) goto L42
            int r0 = r3.length()
            int r0 = r0 + (-2)
            java.lang.String r3 = r3.substring(r1, r0)
            goto L62
        L42:
            java.lang.String r0 = "noTransformation"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L4d
            java.lang.String r3 = "dontTransform"
            goto L62
        L4d:
            java.lang.String r0 = "noAnimation"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L58
            java.lang.String r3 = "dontAnimate"
            goto L62
        L58:
            java.lang.String r0 = "option"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L63
            java.lang.String r3 = "set"
        L62:
            return r3
        L63:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unrecognized static method name: "
            r1.<init>(r2)
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestOptionsGenerator.getInstanceMethodNameFromStaticMethodName(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.annotation.compiler.RequestOptionsGenerator.MethodAndStaticVar generateStaticMethodEquivalentForRequestOptionsStaticMethod(javax.lang.model.element.ExecutableElement r10) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestOptionsGenerator.generateStaticMethodEquivalentForRequestOptionsStaticMethod(javax.lang.model.element.ExecutableElement):com.bumptech.glide.annotation.compiler.RequestOptionsGenerator$MethodAndStaticVar");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean memoizeStaticMethodFromArguments(javax.lang.model.element.ExecutableElement r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r0 = r3.getParameters()
            boolean r0 = r0.isEmpty()
            r1 = 1
            if (r0 != 0) goto L37
            java.util.List r0 = r3.getParameters()
            int r0 = r0.size()
            r2 = 0
            if (r0 != r1) goto L36
            java.util.List r3 = r3.getParameters()
            java.lang.Object r3 = r3.get(r2)
            javax.lang.model.element.VariableElement r3 = (javax.lang.model.element.VariableElement) r3
            javax.lang.model.element.Name r3 = r3.getSimpleName()
            java.lang.String r3 = r3.toString()
            java.lang.String r0 = "android.content.Context"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L36
            goto L37
        L36:
            r1 = r2
        L37:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestOptionsGenerator.memoizeStaticMethodFromArguments(javax.lang.model.element.ExecutableElement):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.StringBuilder createNewOptionAndCall(boolean r2, com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec.Builder r3, java.lang.String r4, java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec> r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r4)
            boolean r4 = r5.isEmpty()
            if (r4 != 0) goto L4c
            r3.addParameters(r5)
            java.util.Iterator r3 = r5.iterator()
        L17:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L3b
            java.lang.Object r4 = r3.next()
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec r4 = (com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec) r4
            java.lang.String r5 = r4.name
            r0.append(r5)
            if (r2 == 0) goto L35
            boolean r4 = r1.isAndroidContext(r4)
            if (r4 == 0) goto L35
            java.lang.String r4 = ".getApplicationContext()"
            r0.append(r4)
        L35:
            java.lang.String r4 = ", "
            r0.append(r4)
            goto L17
        L3b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            int r3 = r0.length()
            int r3 = r3 + (-2)
            r4 = 0
            java.lang.String r3 = r0.substring(r4, r3)
            r2.<init>(r3)
            r0 = r2
        L4c:
            java.lang.String r2 = ")"
            r0.append(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestOptionsGenerator.createNewOptionAndCall(boolean, com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder, java.lang.String, java.util.List):java.lang.StringBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isAndroidContext(com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r2 = r2.type
            java.lang.String r2 = r2.toString()
            java.lang.String r0 = "android.content.Context"
            boolean r2 = r2.equals(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestOptionsGenerator.isAndroidContext(com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.annotation.compiler.RequestOptionsGenerator.MethodAndStaticVar generateStaticMethodEquivalentForExtensionMethod(javax.lang.model.element.ExecutableElement r10) {
        /*
            Method dump skipped, instruction units count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestOptionsGenerator.generateStaticMethodEquivalentForExtensionMethod(javax.lang.model.element.ExecutableElement):com.bumptech.glide.annotation.compiler.RequestOptionsGenerator$MethodAndStaticVar");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String getStaticMethodName(javax.lang.model.element.ExecutableElement r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.bumptech.glide.annotation.GlideOption> r0 = com.bumptech.glide.annotation.GlideOption.class
            java.lang.annotation.Annotation r1 = r1.getAnnotation(r0)
            com.bumptech.glide.annotation.GlideOption r1 = (com.bumptech.glide.annotation.GlideOption) r1
            if (r1 == 0) goto L14
            java.lang.String r1 = r1.staticMethodName()
            goto L15
        L14:
            r1 = 0
        L15:
            java.lang.String r1 = com.bumptech.glide.repackaged.com.google.common.base.Strings.emptyToNull(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestOptionsGenerator.getStaticMethodName(javax.lang.model.element.ExecutableElement):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean memoizeStaticMethodFromAnnotation(javax.lang.model.element.ExecutableElement r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.bumptech.glide.annotation.GlideOption> r0 = com.bumptech.glide.annotation.GlideOption.class
            java.lang.annotation.Annotation r1 = r1.getAnnotation(r0)
            com.bumptech.glide.annotation.GlideOption r1 = (com.bumptech.glide.annotation.GlideOption) r1
            if (r1 == 0) goto L17
            boolean r1 = r1.memoizeStaticMethod()
            if (r1 == 0) goto L17
            r1 = 1
            goto L18
        L17:
            r1 = 0
        L18:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestOptionsGenerator.memoizeStaticMethodFromAnnotation(javax.lang.model.element.ExecutableElement):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean skipStaticMethod(javax.lang.model.element.ExecutableElement r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.bumptech.glide.annotation.GlideOption> r0 = com.bumptech.glide.annotation.GlideOption.class
            java.lang.annotation.Annotation r1 = r1.getAnnotation(r0)
            com.bumptech.glide.annotation.GlideOption r1 = (com.bumptech.glide.annotation.GlideOption) r1
            if (r1 == 0) goto L17
            boolean r1 = r1.skipStaticMethod()
            if (r1 == 0) goto L17
            r1 = 1
            goto L18
        L17:
            r1 = 0
        L18:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestOptionsGenerator.skipStaticMethod(javax.lang.model.element.ExecutableElement):boolean");
    }

    private static final class MethodAndStaticVar {
        final MethodSpec method;
        final FieldSpec staticField;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        MethodAndStaticVar(com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r1.<init>(r2, r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestOptionsGenerator.MethodAndStaticVar.<init>(com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        MethodAndStaticVar(com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r2, com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.method = r2
                r1.staticField = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestOptionsGenerator.MethodAndStaticVar.<init>(com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec, com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec):void");
        }
    }

    private static final class MethodSignature {
        private final boolean isStatic;
        private final String name;
        private final List<TypeName> parameterTypes;
        private final TypeName returnType;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        MethodSignature(com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.<init>()
                java.lang.String r0 = r3.name
                r2.name = r0
                java.util.Set<javax.lang.model.element.Modifier> r0 = r3.modifiers
                javax.lang.model.element.Modifier r1 = javax.lang.model.element.Modifier.STATIC
                boolean r0 = r0.contains(r1)
                r2.isStatic = r0
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r0 = r3.returnType
                r2.returnType = r0
                java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec> r3 = r3.parameters
                com.bumptech.glide.annotation.compiler.RequestOptionsGenerator$MethodSignature$1 r0 = new com.bumptech.glide.annotation.compiler.RequestOptionsGenerator$MethodSignature$1
                r0.<init>(r2)
                java.util.List r3 = com.bumptech.glide.repackaged.com.google.common.collect.Lists.transform(r3, r0)
                r2.parameterTypes = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestOptionsGenerator.MethodSignature.<init>(com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean equals(java.lang.Object r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r4 instanceof com.bumptech.glide.annotation.compiler.RequestOptionsGenerator.MethodSignature
                r1 = 0
                if (r0 == 0) goto L31
                com.bumptech.glide.annotation.compiler.RequestOptionsGenerator$MethodSignature r4 = (com.bumptech.glide.annotation.compiler.RequestOptionsGenerator.MethodSignature) r4
                java.lang.String r0 = r3.name
                java.lang.String r2 = r4.name
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L31
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r0 = r3.returnType
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r2 = r4.returnType
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L31
                java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName> r0 = r3.parameterTypes
                java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName> r2 = r4.parameterTypes
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L31
                boolean r0 = r3.isStatic
                boolean r4 = r4.isStatic
                if (r0 != r4) goto L31
                r1 = 1
            L31:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestOptionsGenerator.MethodSignature.equals(java.lang.Object):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int hashCode() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = r4.name
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r1 = r4.returnType
                java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName> r2 = r4.parameterTypes
                boolean r3 = r4.isStatic
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
                java.lang.Object[] r0 = new java.lang.Object[]{r0, r1, r2, r3}
                int r0 = com.bumptech.glide.repackaged.com.google.common.base.Objects.hashCode(r0)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestOptionsGenerator.MethodSignature.hashCode():int");
        }
    }
}
