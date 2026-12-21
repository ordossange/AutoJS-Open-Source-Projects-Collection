package com.bumptech.glide.annotation.compiler;

import com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName;

/* JADX INFO: loaded from: classes.dex */
final class RequestOptionsExtensionGenerator {
    private TypeName containingClassName;
    private ProcessorUtil processorUtil;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    RequestOptionsExtensionGenerator(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r2, com.bumptech.glide.annotation.compiler.ProcessorUtil r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.containingClassName = r2
            r1.processorUtil = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestOptionsExtensionGenerator.<init>(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName, com.bumptech.glide.annotation.compiler.ProcessorUtil):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.util.List<javax.lang.model.element.ExecutableElement> getRequestOptionExtensionMethods(java.util.Set<java.lang.String> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.annotation.compiler.ProcessorUtil r0 = r2.processorUtil
            java.lang.Class<com.bumptech.glide.annotation.GlideOption> r1 = com.bumptech.glide.annotation.GlideOption.class
            java.util.List r3 = r0.findAnnotatedElementsInClasses(r3, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestOptionsExtensionGenerator.getRequestOptionExtensionMethods(java.util.Set):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec> generateInstanceMethodsForExtensions(java.util.Set<java.lang.String> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r3 = r2.getRequestOptionExtensionMethods(r3)
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r3.size()
            r0.<init>(r1)
            java.util.Iterator r3 = r3.iterator()
        L16:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L2a
            java.lang.Object r1 = r3.next()
            javax.lang.model.element.ExecutableElement r1 = (javax.lang.model.element.ExecutableElement) r1
            com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r1 = r2.generateMethodsForRequestOptionsExtension(r1)
            r0.add(r1)
            goto L16
        L2a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestOptionsExtensionGenerator.generateInstanceMethodsForExtensions(java.util.Set):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec generateMethodsForRequestOptionsExtension(javax.lang.model.element.ExecutableElement r11) {
        /*
            Method dump skipped, instruction units count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestOptionsExtensionGenerator.generateMethodsForRequestOptionsExtension(javax.lang.model.element.ExecutableElement):com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec");
    }
}
