package com.bumptech.glide.repackaged.com.squareup.javapoet;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class TypeVariableName extends TypeName {
    public final List<TypeName> bounds;
    public final String name;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName
    public /* bridge */ /* synthetic */ com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName annotated(java.util.List r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName r2 = r1.annotated(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName.annotated(java.util.List):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private TypeVariableName(java.lang.String r2, java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.<init>(r2, r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName.<init>(java.lang.String, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private TypeVariableName(java.lang.String r3, java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName> r4, java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec> r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>(r5)
            r5 = 0
            java.lang.Object[] r0 = new java.lang.Object[r5]
            java.lang.String r1 = "name == null"
            java.lang.Object r3 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkNotNull(r3, r1, r0)
            java.lang.String r3 = (java.lang.String) r3
            r2.name = r3
            r2.bounds = r4
            java.util.Iterator r3 = r4.iterator()
        L1b:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L3e
            java.lang.Object r4 = r3.next()
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r4 = (com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName) r4
            boolean r0 = r4.isPrimitive()
            if (r0 != 0) goto L33
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName.VOID
            if (r4 == r0) goto L33
            r0 = 1
            goto L34
        L33:
            r0 = r5
        L34:
            java.lang.String r1 = "invalid bound: %s"
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkArgument(r0, r1, r4)
            goto L1b
        L3e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName.<init>(java.lang.String, java.util.List, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName
    public com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName annotated(java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName
            java.lang.String r1 = r3.name
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName> r2 = r3.bounds
            r0.<init>(r1, r2, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName.annotated(java.util.List):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName
    public com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName withoutAnnotations() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName
            java.lang.String r1 = r3.name
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName> r2 = r3.bounds
            r0.<init>(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName.withoutAnnotations():com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName of(java.lang.String r1, java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName> r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName.OBJECT
            r0.remove(r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName r2 = new com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            r2.<init>(r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName.of(java.lang.String, java.util.List):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName
    com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter emit(com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter r2) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r1.name
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter r2 = r2.emitAndIndent(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName.emit(com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter):com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName get(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r0 = java.util.Collections.emptyList()
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName r1 = of(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName.get(java.lang.String):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName get(javax.lang.model.type.TypeVariable r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            javax.lang.model.element.Element r1 = r1.asElement()
            javax.lang.model.element.TypeParameterElement r1 = (javax.lang.model.element.TypeParameterElement) r1
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName r1 = get(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName.get(javax.lang.model.type.TypeVariable):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName get(javax.lang.model.type.TypeVariable r4, java.util.Map<javax.lang.model.element.TypeParameterElement, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName> r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            javax.lang.model.element.Element r4 = r4.asElement()
            javax.lang.model.element.TypeParameterElement r4 = (javax.lang.model.element.TypeParameterElement) r4
            java.lang.Object r0 = r5.get(r4)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName r0 = (com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName) r0
            if (r0 != 0) goto L4e
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r1 = java.util.Collections.unmodifiableList(r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName r2 = new com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName
            javax.lang.model.element.Name r3 = r4.getSimpleName()
            java.lang.String r3 = r3.toString()
            r2.<init>(r3, r1)
            r5.put(r4, r2)
            java.util.List r4 = r4.getBounds()
            java.util.Iterator r4 = r4.iterator()
        L34:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L48
            java.lang.Object r1 = r4.next()
            javax.lang.model.type.TypeMirror r1 = (javax.lang.model.type.TypeMirror) r1
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.get(r1, r5)
            r0.add(r1)
            goto L34
        L48:
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r4 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName.OBJECT
            r0.remove(r4)
            r0 = r2
        L4e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName.get(javax.lang.model.type.TypeVariable, java.util.Map):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName get(javax.lang.model.element.TypeParameterElement r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            javax.lang.model.element.Name r0 = r3.getSimpleName()
            java.lang.String r0 = r0.toString()
            java.util.List r3 = r3.getBounds()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r3 = r3.iterator()
        L1a:
            boolean r2 = r3.hasNext()
            if (r2 == 0) goto L2e
            java.lang.Object r2 = r3.next()
            javax.lang.model.type.TypeMirror r2 = (javax.lang.model.type.TypeMirror) r2
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.get(r2)
            r1.add(r2)
            goto L1a
        L2e:
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName r3 = of(r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName.get(javax.lang.model.element.TypeParameterElement):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName get(java.lang.reflect.TypeVariable<?> r5, java.util.Map<java.lang.reflect.Type, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName> r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r6.get(r5)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName r0 = (com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName) r0
            if (r0 != 0) goto L3c
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r1 = java.util.Collections.unmodifiableList(r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName r2 = new com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName
            java.lang.String r3 = r5.getName()
            r2.<init>(r3, r1)
            r6.put(r5, r2)
            java.lang.reflect.Type[] r5 = r5.getBounds()
            int r1 = r5.length
            r3 = 0
        L28:
            if (r3 >= r1) goto L36
            r4 = r5[r3]
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r4 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.get(r4, r6)
            r0.add(r4)
            int r3 = r3 + 1
            goto L28
        L36:
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r5 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName.OBJECT
            r0.remove(r5)
            r0 = r2
        L3c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName.get(java.lang.reflect.TypeVariable, java.util.Map):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName");
    }
}
