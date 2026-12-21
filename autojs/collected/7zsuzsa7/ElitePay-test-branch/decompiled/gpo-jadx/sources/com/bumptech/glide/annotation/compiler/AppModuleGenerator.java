package com.bumptech.glide.annotation.compiler;

/* JADX INFO: loaded from: classes.dex */
final class AppModuleGenerator {
    private final ProcessorUtil processorUtil;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    AppModuleGenerator(com.bumptech.glide.annotation.compiler.ProcessorUtil r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.processorUtil = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.AppModuleGenerator.<init>(com.bumptech.glide.annotation.compiler.ProcessorUtil):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec generate(javax.lang.model.element.TypeElement r13, java.util.Set<java.lang.String> r14) {
        /*
            Method dump skipped, instruction units count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.AppModuleGenerator.generate(javax.lang.model.element.TypeElement, java.util.Set):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec generateGetExcludedModuleClasses(java.util.Collection<java.lang.String> r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            com.bumptech.glide.repackaged.com.squareup.javapoet.WildcardTypeName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.WildcardTypeName.subtypeOf(r0)
            java.lang.Class<java.lang.Class> r1 = java.lang.Class.class
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r1)
            r2 = 1
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName[] r3 = new com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName[r2]
            r4 = 0
            r3[r4] = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName.get(r1, r3)
            java.lang.Class<java.util.Set> r1 = java.util.Set.class
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName[] r3 = new com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName[r2]
            r3[r4] = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName.get(r1, r3)
            java.lang.Class<java.util.HashSet> r3 = java.util.HashSet.class
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r3 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName[] r5 = new com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName[r2]
            r5[r4] = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName.get(r3, r5)
            java.lang.String r3 = "getExcludedModuleClasses"
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r3 = com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec.methodBuilder(r3)
            javax.lang.model.element.Modifier[] r2 = new javax.lang.model.element.Modifier[r2]
            javax.lang.model.element.Modifier r5 = javax.lang.model.element.Modifier.PUBLIC
            r2[r4] = r5
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r2 = r3.addModifiers(r2)
            java.lang.Class<java.lang.Override> r3 = java.lang.Override.class
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r2 = r2.addAnnotation(r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r3 = com.bumptech.glide.annotation.compiler.ProcessorUtil.nonNull()
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r2 = r2.addAnnotation(r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r2 = r2.returns(r1)
            boolean r3 = r7.isEmpty()
            if (r3 == 0) goto L6b
            java.lang.Class<java.util.Collections> r7 = java.util.Collections.class
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r0 = "return $T.emptySet()"
            r2.addStatement(r0, r7)
            goto L95
        L6b:
            java.lang.String r3 = "$T excludedClasses = new $T()"
            java.lang.Object[] r0 = new java.lang.Object[]{r1, r0}
            r2.addStatement(r3, r0)
            java.util.Iterator r7 = r7.iterator()
        L78:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L8e
            java.lang.Object r0 = r7.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = "excludedClasses.add($L.class)"
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r2.addStatement(r1, r0)
            goto L78
        L8e:
            java.lang.String r7 = "return excludedClasses"
            java.lang.Object[] r0 = new java.lang.Object[r4]
            r2.addStatement(r7, r0)
        L95:
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r7 = r2.build()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.AppModuleGenerator.generateGetExcludedModuleClasses(java.util.Collection):com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec generateRegisterComponents(java.util.Collection<java.lang.String> r7, java.util.Collection<java.lang.String> r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "registerComponents"
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec.methodBuilder(r0)
            r1 = 1
            javax.lang.model.element.Modifier[] r1 = new javax.lang.model.element.Modifier[r1]
            javax.lang.model.element.Modifier r2 = javax.lang.model.element.Modifier.PUBLIC
            r3 = 0
            r1[r3] = r2
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = r0.addModifiers(r1)
            java.lang.Class<java.lang.Override> r1 = java.lang.Override.class
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = r0.addAnnotation(r1)
            java.lang.String r1 = "Context"
            java.lang.String[] r2 = new java.lang.String[r3]
            java.lang.String r4 = "android.content"
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r4, r1, r2)
            java.lang.String r2 = "context"
            javax.lang.model.element.Modifier[] r4 = new javax.lang.model.element.Modifier[r3]
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.builder(r1, r2, r4)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r2 = com.bumptech.glide.annotation.compiler.ProcessorUtil.nonNull()
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder r1 = r1.addAnnotation(r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec r1 = r1.build()
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = r0.addParameter(r1)
            java.lang.String r1 = "Glide"
            java.lang.String[] r2 = new java.lang.String[r3]
            java.lang.String r4 = "com.bumptech.glide"
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r4, r1, r2)
            java.lang.String r2 = "glide"
            javax.lang.model.element.Modifier[] r5 = new javax.lang.model.element.Modifier[r3]
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.builder(r1, r2, r5)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r2 = com.bumptech.glide.annotation.compiler.ProcessorUtil.nonNull()
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder r1 = r1.addAnnotation(r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec r1 = r1.build()
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = r0.addParameter(r1)
            java.lang.String r1 = "Registry"
            java.lang.String[] r2 = new java.lang.String[r3]
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r4, r1, r2)
            java.lang.String r2 = "registry"
            javax.lang.model.element.Modifier[] r4 = new javax.lang.model.element.Modifier[r3]
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.builder(r1, r2, r4)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r2 = com.bumptech.glide.annotation.compiler.ProcessorUtil.nonNull()
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder r1 = r1.addAnnotation(r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec r1 = r1.build()
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = r0.addParameter(r1)
            java.util.Iterator r7 = r7.iterator()
        L85:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto La6
            java.lang.Object r1 = r7.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r2 = r8.contains(r1)
            if (r2 == 0) goto L98
            goto L85
        L98:
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.bestGuess(r1)
            java.lang.String r2 = "new $T().registerComponents(context, glide, registry)"
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r0.addStatement(r2, r1)
            goto L85
        La6:
            java.lang.String r7 = "appGlideModule.registerComponents(context, glide, registry)"
            java.lang.Object[] r8 = new java.lang.Object[r3]
            r0.addStatement(r7, r8)
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r7 = r0.build()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.AppModuleGenerator.generateRegisterComponents(java.util.Collection, java.util.Collection):com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec generateConstructor(com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r7, java.util.Collection<java.lang.String> r8, java.util.Collection<java.lang.String> r9) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec$Builder r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec.constructorBuilder()
            java.lang.String r1 = "appGlideModule = new $T()"
            java.lang.Object[] r2 = new java.lang.Object[]{r7}
            r0.addStatement(r1, r2)
            r1 = 0
            java.lang.String[] r1 = new java.lang.String[r1]
            java.lang.String r2 = "android.util"
            java.lang.String r3 = "Log"
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r2, r3, r1)
            java.lang.String r2 = "Glide"
            java.lang.Object[] r3 = new java.lang.Object[]{r1, r2, r1}
            java.lang.String r4 = "if ($T.isLoggable($S, $T.DEBUG))"
            r0.beginControlFlow(r4, r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Discovered AppGlideModule from annotation: "
            r3.<init>(r4)
            java.lang.StringBuilder r7 = r3.append(r7)
            java.lang.String r7 = r7.toString()
            java.lang.Object[] r7 = new java.lang.Object[]{r1, r2, r7}
            java.lang.String r3 = "$T.d($S, $S)"
            r0.addStatement(r3, r7)
            java.util.Iterator r7 = r8.iterator()
        L44:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L84
            java.lang.Object r8 = r7.next()
            java.lang.String r8 = (java.lang.String) r8
            boolean r4 = r9.contains(r8)
            if (r4 == 0) goto L6d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "AppGlideModule excludes LibraryGlideModule from annotation: "
            r4.<init>(r5)
            java.lang.StringBuilder r8 = r4.append(r8)
            java.lang.String r8 = r8.toString()
            java.lang.Object[] r8 = new java.lang.Object[]{r1, r2, r8}
            r0.addStatement(r3, r8)
            goto L44
        L6d:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Discovered LibraryGlideModule from annotation: "
            r4.<init>(r5)
            java.lang.StringBuilder r8 = r4.append(r8)
            java.lang.String r8 = r8.toString()
            java.lang.Object[] r8 = new java.lang.Object[]{r1, r2, r8}
            r0.addStatement(r3, r8)
            goto L44
        L84:
            r0.endControlFlow()
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r7 = r0.build()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.AppModuleGenerator.generateConstructor(com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName, java.util.Collection, java.util.Collection):com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<java.lang.String> getExcludedGlideModuleClassNames(javax.lang.model.element.TypeElement r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.annotation.compiler.ProcessorUtil r0 = r2.processorUtil
            java.lang.Class<com.bumptech.glide.annotation.Excludes> r1 = com.bumptech.glide.annotation.Excludes.class
            java.util.Set r3 = r0.findClassValuesFromAnnotationOnClassAsNames(r3, r1)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r3)
            java.util.Collections.sort(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.AppModuleGenerator.getExcludedGlideModuleClassNames(javax.lang.model.element.TypeElement):java.util.List");
    }
}
