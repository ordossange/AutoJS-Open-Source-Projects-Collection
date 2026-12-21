package com.bumptech.glide.annotation.compiler;

/* JADX INFO: loaded from: classes.dex */
final class IndexerGenerator {
    private final ProcessorUtil processorUtil;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    IndexerGenerator(com.bumptech.glide.annotation.compiler.ProcessorUtil r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.IndexerGenerator.<init>(com.bumptech.glide.annotation.compiler.ProcessorUtil):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec generate(java.util.List<javax.lang.model.element.TypeElement> r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r2 = r6.iterator()
        L13:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L4c
            java.lang.Object r3 = r2.next()
            javax.lang.model.element.TypeElement r3 = (javax.lang.model.element.TypeElement) r3
            com.bumptech.glide.annotation.compiler.ProcessorUtil r4 = r5.processorUtil
            boolean r4 = r4.isExtension(r3)
            if (r4 == 0) goto L2b
            r1.add(r3)
            goto L13
        L2b:
            com.bumptech.glide.annotation.compiler.ProcessorUtil r4 = r5.processorUtil
            boolean r4 = r4.isLibraryGlideModule(r3)
            if (r4 == 0) goto L37
            r0.add(r3)
            goto L13
        L37:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unrecognized type: "
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r0 = r0.toString()
            r6.<init>(r0)
            throw r6
        L4c:
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L78
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L59
            goto L78
        L59:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Given both modules and extensions, expected one or the other. Modules: "
            r2.<init>(r3)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r2 = " Extensions: "
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r6.<init>(r0)
            throw r6
        L78:
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L85
            java.lang.Class<com.bumptech.glide.annotation.GlideModule> r0 = com.bumptech.glide.annotation.GlideModule.class
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r6 = generate(r6, r0)
            return r6
        L85:
            java.lang.Class<com.bumptech.glide.annotation.GlideExtension> r0 = com.bumptech.glide.annotation.GlideExtension.class
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r6 = generate(r6, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.IndexerGenerator.generate(java.util.List):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec generate(java.util.List<javax.lang.model.element.TypeElement> r5, java.lang.Class<? extends java.lang.annotation.Annotation> r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.bumptech.glide.annotation.compiler.Index> r0 = com.bumptech.glide.annotation.compiler.Index.class
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.builder(r0)
            java.lang.String r1 = getAnnotationValue(r6)
            java.util.Iterator r2 = r5.iterator()
        L13:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L31
            java.lang.Object r3 = r2.next()
            javax.lang.model.element.TypeElement r3 = (javax.lang.model.element.TypeElement) r3
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r3 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r3)
            java.lang.String r3 = r3.toString()
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "$S"
            r0.addMember(r1, r4, r3)
            goto L13
        L31:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "GlideIndexer_"
            r2.<init>(r3)
            java.lang.String r6 = r6.getSimpleName()
            java.lang.StringBuilder r6 = r2.append(r6)
            java.lang.String r2 = "_"
            java.lang.StringBuilder r6 = r6.append(r2)
            java.lang.String r6 = r6.toString()
            r1.<init>(r6)
            java.util.Iterator r5 = r5.iterator()
        L53:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L74
            java.lang.Object r6 = r5.next()
            javax.lang.model.element.TypeElement r6 = (javax.lang.model.element.TypeElement) r6
            javax.lang.model.element.Name r6 = r6.getQualifiedName()
            java.lang.String r6 = r6.toString()
            java.lang.String r3 = "."
            java.lang.String r6 = r6.replace(r3, r2)
            r1.append(r6)
            r1.append(r2)
            goto L53
        L74:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            int r6 = r1.length()
            r2 = 1
            int r6 = r6 - r2
            r3 = 0
            java.lang.String r6 = r1.substring(r3, r6)
            r5.<init>(r6)
            java.lang.String r5 = r5.toString()
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder r5 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.classBuilder(r5)
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec r6 = r0.build()
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder r5 = r5.addAnnotation(r6)
            javax.lang.model.element.Modifier[] r6 = new javax.lang.model.element.Modifier[r2]
            javax.lang.model.element.Modifier r0 = javax.lang.model.element.Modifier.PUBLIC
            r6[r3] = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder r5 = r5.addModifiers(r6)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r5 = r5.build()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.IndexerGenerator.generate(java.util.List, java.lang.Class):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String getAnnotationValue(java.lang.Class<? extends java.lang.annotation.Annotation> r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.bumptech.glide.annotation.GlideModule> r0 = com.bumptech.glide.annotation.GlideModule.class
            if (r3 != r0) goto Lc
            java.lang.String r3 = "modules"
            return r3
        Lc:
            java.lang.Class<com.bumptech.glide.annotation.GlideExtension> r0 = com.bumptech.glide.annotation.GlideExtension.class
            if (r3 != r0) goto L13
            java.lang.String r3 = "extensions"
            return r3
        L13:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unrecognized annotation: "
            r1.<init>(r2)
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.IndexerGenerator.getAnnotationValue(java.lang.Class):java.lang.String");
    }
}
