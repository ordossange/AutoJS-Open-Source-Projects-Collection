package com.bumptech.glide.annotation.compiler;

import com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName;
import javax.lang.model.element.TypeElement;

/* JADX INFO: loaded from: classes.dex */
final class RequestManagerFactoryGenerator {
    private static final ClassName CONTEXT_CLASS_NAME;
    private final TypeElement glideType;
    private final TypeElement lifecycleType;
    private final ClassName requestManagerClassName;
    private final TypeElement requestManagerFactoryInterface;
    private final TypeElement requestManagerTreeNodeType;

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
            com.bumptech.glide.annotation.compiler.RequestManagerFactoryGenerator.CONTEXT_CLASS_NAME = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestManagerFactoryGenerator.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    RequestManagerFactoryGenerator(javax.annotation.processing.ProcessingEnvironment r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            javax.lang.model.util.Elements r2 = r2.getElementUtils()
            java.lang.String r0 = "com.bumptech.glide.Glide"
            javax.lang.model.element.TypeElement r0 = r2.getTypeElement(r0)
            r1.glideType = r0
            java.lang.String r0 = "com.bumptech.glide.manager.Lifecycle"
            javax.lang.model.element.TypeElement r0 = r2.getTypeElement(r0)
            r1.lifecycleType = r0
            java.lang.String r0 = "com.bumptech.glide.manager.RequestManagerTreeNode"
            javax.lang.model.element.TypeElement r0 = r2.getTypeElement(r0)
            r1.requestManagerTreeNodeType = r0
            java.lang.String r0 = "com.bumptech.glide.manager.RequestManagerRetriever.RequestManagerFactory"
            javax.lang.model.element.TypeElement r0 = r2.getTypeElement(r0)
            r1.requestManagerFactoryInterface = r0
            java.lang.String r0 = "com.bumptech.glide.RequestManager"
            javax.lang.model.element.TypeElement r2 = r2.getTypeElement(r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r2)
            r1.requestManagerClassName = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestManagerFactoryGenerator.<init>(javax.annotation.processing.ProcessingEnvironment):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec generate(java.lang.String r7, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r8) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.annotation.compiler.RequestManagerFactoryGenerator.generate(java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec");
    }
}
