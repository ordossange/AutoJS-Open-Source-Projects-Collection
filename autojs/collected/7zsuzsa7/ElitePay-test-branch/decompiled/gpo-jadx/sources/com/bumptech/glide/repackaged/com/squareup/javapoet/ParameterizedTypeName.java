package com.bumptech.glide.repackaged.com.squareup.javapoet;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ParameterizedTypeName extends TypeName {
    private final ParameterizedTypeName enclosingType;
    public final ClassName rawType;
    public final List<TypeName> typeArguments;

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
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName r2 = r1.annotated(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName.annotated(java.util.List):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    ParameterizedTypeName(com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName r2, com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r3, java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName> r4) {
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
            r1.<init>(r2, r3, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName.<init>(com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName, com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private ParameterizedTypeName(com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName r3, com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r4, java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName> r5, java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec> r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>(r6)
            r6 = 0
            java.lang.Object[] r0 = new java.lang.Object[r6]
            java.lang.String r1 = "rawType == null"
            java.lang.Object r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkNotNull(r4, r1, r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = (com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName) r0
            r2.rawType = r0
            r2.enclosingType = r3
            java.util.List r5 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.immutableList(r5)
            r2.typeArguments = r5
            boolean r0 = r5.isEmpty()
            r1 = 1
            if (r0 == 0) goto L29
            if (r3 == 0) goto L27
            goto L29
        L27:
            r3 = r6
            goto L2a
        L29:
            r3 = r1
        L2a:
            java.lang.String r0 = "no type arguments: %s"
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkArgument(r3, r0, r4)
            java.util.Iterator r3 = r5.iterator()
        L37:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L5a
            java.lang.Object r4 = r3.next()
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r4 = (com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName) r4
            boolean r5 = r4.isPrimitive()
            if (r5 != 0) goto L4f
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r5 = com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName.VOID
            if (r4 == r5) goto L4f
            r5 = r1
            goto L50
        L4f:
            r5 = r6
        L50:
            java.lang.String r0 = "invalid type parameter: %s"
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkArgument(r5, r0, r4)
            goto L37
        L5a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName.<init>(com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName, com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName, java.util.List, java.util.List):void");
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
    public com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName annotated(java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec> r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName r1 = r4.enclosingType
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r2 = r4.rawType
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName> r3 = r4.typeArguments
            java.util.List r5 = r4.concatAnnotations(r5)
            r0.<init>(r1, r2, r3, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName.annotated(java.util.List):com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName");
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
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName r1 = r5.enclosingType
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r2 = r5.rawType
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName> r3 = r5.typeArguments
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r0.<init>(r1, r2, r3, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName.withoutAnnotations():com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName");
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
    com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter emit(com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter r4) throws java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName r0 = r3.enclosingType
            if (r0 == 0) goto L2a
            r0.emitAnnotations(r4)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName r0 = r3.enclosingType
            r0.emit(r4)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "."
            r0.<init>(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = r3.rawType
            java.lang.String r1 = r1.simpleName()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r4.emit(r0)
            goto L34
        L2a:
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = r3.rawType
            r0.emitAnnotations(r4)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = r3.rawType
            r0.emit(r4)
        L34:
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName> r0 = r3.typeArguments
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L68
            java.lang.String r0 = "<"
            r4.emitAndIndent(r0)
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName> r0 = r3.typeArguments
            java.util.Iterator r0 = r0.iterator()
            r1 = 1
        L48:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L63
            java.lang.Object r2 = r0.next()
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r2 = (com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName) r2
            if (r1 != 0) goto L5b
            java.lang.String r1 = ", "
            r4.emitAndIndent(r1)
        L5b:
            r2.emitAnnotations(r4)
            r2.emit(r4)
            r1 = 0
            goto L48
        L63:
            java.lang.String r0 = ">"
            r4.emitAndIndent(r0)
        L68:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName.emit(com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter):com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName nestedClass(java.lang.String r3, java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName> r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r1 = "name == null"
            com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkNotNull(r3, r1, r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = r2.rawType
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r3 = r1.nestedClass(r3)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.<init>(r2, r3, r4, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName.nestedClass(java.lang.String, java.util.List):com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName get(com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r2, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName... r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName
            r1 = 0
            java.util.List r3 = java.util.Arrays.asList(r3)
            r0.<init>(r1, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName.get(com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName[]):com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName get(java.lang.reflect.ParameterizedType r3, java.util.Map<java.lang.reflect.Type, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName> r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.reflect.Type r0 = r3.getRawType()
            java.lang.Class r0 = (java.lang.Class) r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r0)
            java.lang.reflect.Type r1 = r3.getOwnerType()
            boolean r1 = r1 instanceof java.lang.reflect.ParameterizedType
            r2 = 0
            if (r1 == 0) goto L2f
            java.lang.reflect.Type r1 = r3.getRawType()
            java.lang.Class r1 = (java.lang.Class) r1
            int r1 = r1.getModifiers()
            boolean r1 = java.lang.reflect.Modifier.isStatic(r1)
            if (r1 != 0) goto L2f
            java.lang.reflect.Type r1 = r3.getOwnerType()
            java.lang.reflect.ParameterizedType r1 = (java.lang.reflect.ParameterizedType) r1
            goto L30
        L2f:
            r1 = r2
        L30:
            java.lang.reflect.Type[] r3 = r3.getActualTypeArguments()
            java.util.List r3 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.list(r3, r4)
            if (r1 == 0) goto L47
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName r4 = get(r1, r4)
            java.lang.String r0 = r0.simpleName()
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName r3 = r4.nestedClass(r0, r3)
            goto L4d
        L47:
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName r4 = new com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName
            r4.<init>(r2, r0, r3)
            r3 = r4
        L4d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName.get(java.lang.reflect.ParameterizedType, java.util.Map):com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName");
    }
}
