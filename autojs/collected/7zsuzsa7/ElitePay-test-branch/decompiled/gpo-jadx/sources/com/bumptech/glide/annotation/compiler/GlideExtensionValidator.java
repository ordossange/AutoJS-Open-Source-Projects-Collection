package com.bumptech.glide.annotation.compiler;

import javax.annotation.processing.ProcessingEnvironment;

/* JADX INFO: loaded from: classes.dex */
final class GlideExtensionValidator {
    private final ProcessingEnvironment processingEnvironment;
    private final ProcessorUtil processorUtil;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    GlideExtensionValidator(javax.annotation.processing.ProcessingEnvironment r2, com.bumptech.glide.annotation.compiler.ProcessorUtil r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.processingEnvironment = r2
            r1.processorUtil = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideExtensionValidator.<init>(javax.annotation.processing.ProcessingEnvironment, com.bumptech.glide.annotation.compiler.ProcessorUtil):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void validateExtension(javax.lang.model.element.TypeElement r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set r0 = r4.getModifiers()
            javax.lang.model.element.Modifier r1 = javax.lang.model.element.Modifier.PUBLIC
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L54
            java.util.List r4 = r4.getEnclosedElements()
            java.util.Iterator r4 = r4.iterator()
        L19:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L53
            java.lang.Object r0 = r4.next()
            javax.lang.model.element.Element r0 = (javax.lang.model.element.Element) r0
            javax.lang.model.element.ElementKind r1 = r0.getKind()
            javax.lang.model.element.ElementKind r2 = javax.lang.model.element.ElementKind.CONSTRUCTOR
            if (r1 != r2) goto L31
            validateExtensionConstructor(r0)
            goto L19
        L31:
            javax.lang.model.element.ElementKind r1 = r0.getKind()
            javax.lang.model.element.ElementKind r2 = javax.lang.model.element.ElementKind.METHOD
            if (r1 != r2) goto L19
            javax.lang.model.element.ExecutableElement r0 = (javax.lang.model.element.ExecutableElement) r0
            java.lang.Class<com.bumptech.glide.annotation.GlideOption> r1 = com.bumptech.glide.annotation.GlideOption.class
            java.lang.annotation.Annotation r1 = r0.getAnnotation(r1)
            if (r1 == 0) goto L47
            r3.validateGlideOption(r0)
            goto L19
        L47:
            java.lang.Class<com.bumptech.glide.annotation.GlideType> r1 = com.bumptech.glide.annotation.GlideType.class
            java.lang.annotation.Annotation r1 = r0.getAnnotation(r1)
            if (r1 == 0) goto L19
            r3.validateGlideType(r0)
            goto L19
        L53:
            return
        L54:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "RequestOptionsExtensions must be public, including: "
            r1.<init>(r2)
            java.lang.String r4 = getName(r4)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideExtensionValidator.validateExtension(javax.lang.model.element.TypeElement):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String getQualifiedMethodName(javax.lang.model.element.ExecutableElement r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = getEnclosingClassName(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "#"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r2 = getName(r2)
            java.lang.StringBuilder r2 = r0.append(r2)
            java.lang.String r2 = r2.toString()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideExtensionValidator.getQualifiedMethodName(javax.lang.model.element.ExecutableElement):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String getEnclosingClassName(javax.lang.model.element.Element r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            javax.lang.model.element.Element r1 = r1.getEnclosingElement()
            java.lang.String r1 = r1.toString()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideExtensionValidator.getEnclosingClassName(javax.lang.model.element.Element):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String getName(javax.lang.model.element.Element r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r1 = r1.toString()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideExtensionValidator.getName(javax.lang.model.element.Element):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void validateExtensionConstructor(javax.lang.model.element.Element r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set r0 = r3.getModifiers()
            javax.lang.model.element.Modifier r1 = javax.lang.model.element.Modifier.PRIVATE
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L38
            r0 = r3
            javax.lang.model.element.ExecutableElement r0 = (javax.lang.model.element.ExecutableElement) r0
            java.util.List r0 = r0.getParameters()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1f
            return
        L1f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "RequestOptionsExtensions must be public, with private constructors and only static methods. Found parameters in the constructor of: "
            r1.<init>(r2)
            java.lang.String r3 = getEnclosingClassName(r3)
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
        L38:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "RequestOptionsExtensions must be public, with private constructors and only static methods. Found a non-private constructor in: "
            r1.<init>(r2)
            java.lang.String r3 = getEnclosingClassName(r3)
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideExtensionValidator.validateExtensionConstructor(javax.lang.model.element.Element):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void validateGlideOption(javax.lang.model.element.ExecutableElement r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.validateGlideOptionAnnotations(r5)
            validateGlideOptionParameters(r5)
            javax.lang.model.type.TypeMirror r0 = r5.getReturnType()
            boolean r1 = isBaseRequestOptions(r0)
            if (r1 == 0) goto L19
            r4.validateGlideOptionOverride(r5)
            return
        L19:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "@GlideOption methods should return a BaseRequestOptions<?> object, but "
            r2.<init>(r3)
            java.lang.String r5 = getQualifiedMethodName(r5)
            java.lang.StringBuilder r5 = r2.append(r5)
            java.lang.String r2 = " returns "
            java.lang.StringBuilder r5 = r5.append(r2)
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r0 = ". If you're using old style @GlideOption methods, your method may have a void return type, but doing so is deprecated and support will be removed in a future version"
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r5 = r5.toString()
            r1.<init>(r5)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideExtensionValidator.validateGlideOption(javax.lang.model.element.ExecutableElement):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void validateGlideOptionAnnotations(javax.lang.model.element.ExecutableElement r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.validateAnnotatedNonNull(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideExtensionValidator.validateGlideOptionAnnotations(javax.lang.model.element.ExecutableElement):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void validateGlideOptionParameters(javax.lang.model.element.ExecutableElement r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r0 = r4.getParameters()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L48
            java.util.List r0 = r4.getParameters()
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            javax.lang.model.element.VariableElement r0 = (javax.lang.model.element.VariableElement) r0
            javax.lang.model.type.TypeMirror r0 = r0.asType()
            boolean r1 = isBaseRequestOptions(r0)
            if (r1 == 0) goto L25
            return
        L25:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "@GlideOption methods must take a BaseRequestOptions<?> object as their first parameter, but the first parameter in "
            r2.<init>(r3)
            java.lang.String r4 = getQualifiedMethodName(r4)
            java.lang.StringBuilder r4 = r2.append(r4)
            java.lang.String r2 = " is "
            java.lang.StringBuilder r4 = r4.append(r2)
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r4 = r4.toString()
            r1.<init>(r4)
            throw r1
        L48:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "@GlideOption methods must take a BaseRequestOptions<?> object as their first parameter, but "
            r1.<init>(r2)
            java.lang.String r4 = getQualifiedMethodName(r4)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = " has none"
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideExtensionValidator.validateGlideOptionParameters(javax.lang.model.element.ExecutableElement):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isBaseRequestOptions(javax.lang.model.type.TypeMirror r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "com.bumptech.glide.request.BaseRequestOptions<?>"
            boolean r1 = r1.equals(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideExtensionValidator.isBaseRequestOptions(javax.lang.model.type.TypeMirror):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void validateGlideOptionOverride(javax.lang.model.element.ExecutableElement r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.annotation.compiler.ProcessorUtil r0 = r3.processorUtil
            int r0 = r0.getOverrideType(r4)
            boolean r1 = r3.isMethodInBaseRequestOptions(r4)
            if (r1 == 0) goto L2d
            if (r0 == 0) goto L14
            goto L2d
        L14:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Accidentally attempting to override a method in BaseRequestOptions. Add an 'override' value in the @GlideOption annotation if this is intentional. Offending method: "
            r1.<init>(r2)
            java.lang.String r4 = getQualifiedMethodName(r4)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        L2d:
            if (r1 != 0) goto L4b
            if (r0 != 0) goto L32
            goto L4b
        L32:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Requested to override an existing method in BaseRequestOptions, but no such method was found. Offending method: "
            r1.<init>(r2)
            java.lang.String r4 = getQualifiedMethodName(r4)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideExtensionValidator.validateGlideOptionOverride(javax.lang.model.element.ExecutableElement):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isMethodInBaseRequestOptions(javax.lang.model.element.ExecutableElement r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            javax.annotation.processing.ProcessingEnvironment r0 = r7.processingEnvironment
            javax.lang.model.util.Elements r0 = r0.getElementUtils()
            java.lang.String r1 = "com.bumptech.glide.request.BaseRequestOptions"
            javax.lang.model.element.TypeElement r0 = r0.getTypeElement(r1)
            r1 = 1
            java.util.List r2 = getComparableParameterNames(r8, r1)
            javax.lang.model.element.Name r8 = r8.getSimpleName()
            java.lang.String r8 = r8.toString()
            java.util.List r0 = r0.getEnclosedElements()
            java.util.Iterator r0 = r0.iterator()
        L26:
            boolean r3 = r0.hasNext()
            r4 = 0
            if (r3 == 0) goto L57
            java.lang.Object r3 = r0.next()
            javax.lang.model.element.Element r3 = (javax.lang.model.element.Element) r3
            javax.lang.model.element.ElementKind r5 = r3.getKind()
            javax.lang.model.element.ElementKind r6 = javax.lang.model.element.ElementKind.METHOD
            if (r5 == r6) goto L3c
            goto L26
        L3c:
            javax.lang.model.element.ExecutableElement r3 = (javax.lang.model.element.ExecutableElement) r3
            javax.lang.model.element.Name r5 = r3.getSimpleName()
            java.lang.String r5 = r5.toString()
            boolean r5 = r8.equals(r5)
            if (r5 == 0) goto L26
            java.util.List r3 = getComparableParameterNames(r3, r4)
            boolean r3 = r3.equals(r2)
            if (r3 == 0) goto L26
            return r1
        L57:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideExtensionValidator.isMethodInBaseRequestOptions(javax.lang.model.element.ExecutableElement):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.util.List<java.lang.String> getComparableParameterNames(javax.lang.model.element.ExecutableElement r1, boolean r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r1 = r1.getParameters()
            if (r2 == 0) goto L14
            r2 = 1
            int r0 = r1.size()
            java.util.List r1 = r1.subList(r2, r0)
        L14:
            java.util.ArrayList r2 = new java.util.ArrayList
            int r0 = r1.size()
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L21:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L39
            java.lang.Object r0 = r1.next()
            javax.lang.model.element.VariableElement r0 = (javax.lang.model.element.VariableElement) r0
            javax.lang.model.type.TypeMirror r0 = r0.asType()
            java.lang.String r0 = r0.toString()
            r2.add(r0)
            goto L21
        L39:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideExtensionValidator.getComparableParameterNames(javax.lang.model.element.ExecutableElement, boolean):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void validateGlideType(javax.lang.model.element.ExecutableElement r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            javax.lang.model.type.TypeMirror r0 = r6.getReturnType()
            r5.validateGlideTypeAnnotations(r6)
            boolean r1 = r5.isRequestBuilder(r0)
            if (r1 == 0) goto L1c
            boolean r1 = r5.typeMatchesExpected(r0, r6)
            if (r1 == 0) goto L1c
            validateGlideTypeParameters(r6)
            return
        L1c:
            java.lang.String r1 = r5.getGlideTypeValue(r6)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "@GlideType methods should return a RequestBuilder<"
            r3.<init>(r4)
            java.lang.StringBuilder r1 = r3.append(r1)
            java.lang.String r3 = "> object, but "
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r6 = getQualifiedMethodName(r6)
            java.lang.StringBuilder r6 = r1.append(r6)
            java.lang.String r1 = " returns: "
            java.lang.StringBuilder r6 = r6.append(r1)
            java.lang.StringBuilder r6 = r6.append(r0)
            java.lang.String r0 = ". If you're using old style @GlideType methods, your method may have a void return type, but doing so is deprecated and support will be removed in a future version"
            java.lang.StringBuilder r6 = r6.append(r0)
            java.lang.String r6 = r6.toString()
            r2.<init>(r6)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideExtensionValidator.validateGlideType(javax.lang.model.element.ExecutableElement):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.String getGlideTypeValue(javax.lang.model.element.ExecutableElement r3) {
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
            java.util.Set r3 = r0.findClassValuesFromAnnotationOnClassAsNames(r3, r1)
            java.util.Iterator r3 = r3.iterator()
            java.lang.Object r3 = r3.next()
            java.lang.String r3 = (java.lang.String) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideExtensionValidator.getGlideTypeValue(javax.lang.model.element.ExecutableElement):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean typeMatchesExpected(javax.lang.model.type.TypeMirror r4, javax.lang.model.element.ExecutableElement r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4 instanceof javax.lang.model.type.DeclaredType
            r1 = 0
            if (r0 != 0) goto Lb
            return r1
        Lb:
            javax.lang.model.type.DeclaredType r4 = (javax.lang.model.type.DeclaredType) r4
            java.util.List r4 = r4.getTypeArguments()
            int r0 = r4.size()
            r2 = 1
            if (r0 == r2) goto L19
            return r1
        L19:
            java.lang.Object r4 = r4.get(r1)
            javax.lang.model.type.TypeMirror r4 = (javax.lang.model.type.TypeMirror) r4
            java.lang.String r5 = r3.getGlideTypeValue(r5)
            java.lang.String r4 = r4.toString()
            boolean r4 = r4.equals(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideExtensionValidator.typeMatchesExpected(javax.lang.model.type.TypeMirror, javax.lang.model.element.ExecutableElement):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isRequestBuilder(javax.lang.model.type.TypeMirror r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            javax.annotation.processing.ProcessingEnvironment r0 = r1.processingEnvironment
            javax.lang.model.util.Types r0 = r0.getTypeUtils()
            javax.lang.model.type.TypeMirror r2 = r0.erasure(r2)
            java.lang.String r2 = r2.toString()
            java.lang.String r0 = "com.bumptech.glide.RequestBuilder"
            boolean r2 = r2.equals(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideExtensionValidator.isRequestBuilder(javax.lang.model.type.TypeMirror):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void validateGlideTypeParameters(javax.lang.model.element.ExecutableElement r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r0 = r4.getParameters()
            int r0 = r0.size()
            r1 = 1
            if (r0 != r1) goto L4f
            java.util.List r0 = r4.getParameters()
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            javax.lang.model.element.VariableElement r0 = (javax.lang.model.element.VariableElement) r0
            javax.lang.model.type.TypeMirror r0 = r0.asType()
            java.lang.String r1 = r0.toString()
            java.lang.String r2 = "com.bumptech.glide.RequestBuilder"
            boolean r1 = r1.startsWith(r2)
            if (r1 == 0) goto L2c
            return
        L2c:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "@GlideType methods must take a RequestBuilder object as their first and only parameter, but given: "
            r2.<init>(r3)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r2 = " for: "
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r4 = getQualifiedMethodName(r4)
            java.lang.StringBuilder r4 = r0.append(r4)
            java.lang.String r4 = r4.toString()
            r1.<init>(r4)
            throw r1
        L4f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "@GlideType methods must take a RequestBuilder object as their first and only parameter, but given multiple for: "
            r1.<init>(r2)
            java.lang.String r4 = getQualifiedMethodName(r4)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideExtensionValidator.validateGlideTypeParameters(javax.lang.model.element.ExecutableElement):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void validateGlideTypeAnnotations(javax.lang.model.element.ExecutableElement r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.validateAnnotatedNonNull(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideExtensionValidator.validateGlideTypeAnnotations(javax.lang.model.element.ExecutableElement):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void validateAnnotatedNonNull(javax.lang.model.element.ExecutableElement r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r0 = r4.getAnnotationMirrors()
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r0 = com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable.from(r0)
            com.bumptech.glide.annotation.compiler.GlideExtensionValidator$1 r1 = new com.bumptech.glide.annotation.compiler.GlideExtensionValidator$1
            r1.<init>(r3)
            com.bumptech.glide.repackaged.com.google.common.collect.FluentIterable r0 = r0.transform(r1)
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSet r0 = r0.toSet()
            java.util.List r1 = com.bumptech.glide.annotation.compiler.ProcessorUtil.nonNulls()
            java.util.Iterator r1 = r1.iterator()
        L22:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L39
            java.lang.Object r2 = r1.next()
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r2 = (com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName) r2
            java.lang.String r2 = r2.reflectionName()
            boolean r2 = r0.contains(r2)
            if (r2 == 0) goto L22
            goto L6d
        L39:
            javax.annotation.processing.ProcessingEnvironment r0 = r3.processingEnvironment
            javax.annotation.processing.Messager r0 = r0.getMessager()
            javax.tools.Diagnostic$Kind r1 = javax.tools.Diagnostic.Kind.WARNING
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = getQualifiedMethodName(r4)
            java.lang.StringBuilder r4 = r2.append(r4)
            java.lang.String r2 = " is missing the "
            java.lang.StringBuilder r4 = r4.append(r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r2 = com.bumptech.glide.annotation.compiler.ProcessorUtil.nonNull()
            java.lang.String r2 = r2.reflectionName()
            java.lang.StringBuilder r4 = r4.append(r2)
            java.lang.String r2 = " annotation, please add it to ensure that your extension methods are always returning non-null values"
            java.lang.StringBuilder r4 = r4.append(r2)
            java.lang.String r4 = r4.toString()
            r0.printMessage(r1, r4)
        L6d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.GlideExtensionValidator.validateAnnotatedNonNull(javax.lang.model.element.ExecutableElement):void");
    }
}
