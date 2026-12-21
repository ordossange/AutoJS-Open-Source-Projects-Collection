package com.bumptech.glide.repackaged.com.squareup.javapoet;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class TypeName {
    public static final TypeName BOOLEAN;
    private static final ClassName BOXED_BOOLEAN;
    private static final ClassName BOXED_BYTE;
    private static final ClassName BOXED_CHAR;
    private static final ClassName BOXED_DOUBLE;
    private static final ClassName BOXED_FLOAT;
    private static final ClassName BOXED_INT;
    private static final ClassName BOXED_LONG;
    private static final ClassName BOXED_SHORT;
    private static final ClassName BOXED_VOID;
    public static final TypeName BYTE;
    public static final TypeName CHAR;
    public static final TypeName DOUBLE;
    public static final TypeName FLOAT;
    public static final TypeName INT;
    public static final TypeName LONG;
    public static final ClassName OBJECT;
    public static final TypeName SHORT;
    public static final TypeName VOID;
    public final List<AnnotationSpec> annotations;
    private String cachedString;
    private final String keyword;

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
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName
            java.lang.String r1 = "void"
            r0.<init>(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.VOID = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName
            java.lang.String r1 = "boolean"
            r0.<init>(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.BOOLEAN = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName
            java.lang.String r1 = "byte"
            r0.<init>(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.BYTE = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName
            java.lang.String r1 = "short"
            r0.<init>(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.SHORT = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName
            java.lang.String r1 = "int"
            r0.<init>(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.INT = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName
            java.lang.String r1 = "long"
            r0.<init>(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.LONG = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName
            java.lang.String r1 = "char"
            r0.<init>(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.CHAR = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName
            java.lang.String r1 = "float"
            r0.<init>(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.FLOAT = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName
            java.lang.String r1 = "double"
            r0.<init>(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.DOUBLE = r0
            r0 = 0
            java.lang.String[] r1 = new java.lang.String[r0]
            java.lang.String r2 = "java.lang"
            java.lang.String r3 = "Object"
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r2, r3, r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.OBJECT = r1
            java.lang.String r1 = "Void"
            java.lang.String[] r3 = new java.lang.String[r0]
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r2, r1, r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.BOXED_VOID = r1
            java.lang.String r1 = "Boolean"
            java.lang.String[] r3 = new java.lang.String[r0]
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r2, r1, r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.BOXED_BOOLEAN = r1
            java.lang.String r1 = "Byte"
            java.lang.String[] r3 = new java.lang.String[r0]
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r2, r1, r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.BOXED_BYTE = r1
            java.lang.String r1 = "Short"
            java.lang.String[] r3 = new java.lang.String[r0]
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r2, r1, r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.BOXED_SHORT = r1
            java.lang.String r1 = "Integer"
            java.lang.String[] r3 = new java.lang.String[r0]
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r2, r1, r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.BOXED_INT = r1
            java.lang.String r1 = "Long"
            java.lang.String[] r3 = new java.lang.String[r0]
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r2, r1, r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.BOXED_LONG = r1
            java.lang.String r1 = "Character"
            java.lang.String[] r3 = new java.lang.String[r0]
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r2, r1, r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.BOXED_CHAR = r1
            java.lang.String r1 = "Float"
            java.lang.String[] r3 = new java.lang.String[r0]
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r2, r1, r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.BOXED_FLOAT = r1
            java.lang.String r1 = "Double"
            java.lang.String[] r0 = new java.lang.String[r0]
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r2, r1, r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.BOXED_DOUBLE = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private TypeName(java.lang.String r2) {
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
            r1.<init>(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.<init>(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private TypeName(java.lang.String r2, java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.keyword = r2
            java.util.List r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.immutableList(r3)
            r1.annotations = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.<init>(java.lang.String, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    TypeName(java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.<init>(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.<init>(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName annotated(com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec... r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r2 = java.util.Arrays.asList(r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r2 = r1.annotated(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.annotated(com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec[]):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName annotated(java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec> r3) {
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
            java.lang.String r1 = "annotations == null"
            com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkNotNull(r3, r1, r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName
            java.lang.String r1 = r2.keyword
            java.util.List r3 = r2.concatAnnotations(r3)
            r0.<init>(r1, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.annotated(java.util.List):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName withoutAnnotations() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName
            java.lang.String r1 = r2.keyword
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.withoutAnnotations():com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec> concatAnnotations(java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec> r1 = r2.annotations
            r0.<init>(r1)
            r0.addAll(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.concatAnnotations(java.util.List):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isAnnotated() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec> r0 = r1.annotations
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.isAnnotated():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isPrimitive() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r1.keyword
            if (r0 == 0) goto Lf
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.VOID
            if (r1 == r0) goto Lf
            r0 = 1
            goto L10
        Lf:
            r0 = 0
        L10:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.isPrimitive():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isBoxedPrimitive() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.BOXED_BOOLEAN
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L48
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.BOXED_BYTE
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L48
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.BOXED_SHORT
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L48
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.BOXED_INT
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L48
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.BOXED_LONG
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L48
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.BOXED_CHAR
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L48
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.BOXED_FLOAT
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L48
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.BOXED_DOUBLE
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L46
            goto L48
        L46:
            r0 = 0
            goto L49
        L48:
            r0 = 1
        L49:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.isBoxedPrimitive():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 != r4) goto L9
            r4 = 1
            return r4
        L9:
            r0 = 0
            if (r4 != 0) goto Ld
            return r0
        Ld:
            java.lang.Class r1 = r3.getClass()
            java.lang.Class r2 = r4.getClass()
            if (r1 == r2) goto L18
            return r0
        L18:
            java.lang.String r0 = r3.toString()
            java.lang.String r4 = r4.toString()
            boolean r4 = r0.equals(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.equals(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final int hashCode() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r1.toString()
            int r0 = r0.hashCode()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.hashCode():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final java.lang.String toString() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r2.cachedString
            if (r0 != 0) goto L26
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L20
            r0.<init>()     // Catch: java.io.IOException -> L20
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter r1 = new com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter     // Catch: java.io.IOException -> L20
            r1.<init>(r0)     // Catch: java.io.IOException -> L20
            r2.emitAnnotations(r1)     // Catch: java.io.IOException -> L20
            r2.emit(r1)     // Catch: java.io.IOException -> L20
            java.lang.String r0 = r0.toString()     // Catch: java.io.IOException -> L20
            r2.cachedString = r0     // Catch: java.io.IOException -> L20
            goto L26
        L20:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>()
            throw r0
        L26:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.toString():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter emit(com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter r2) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r1.keyword
            if (r0 == 0) goto Le
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter r2 = r2.emitAndIndent(r0)
            return r2
        Le:
            java.lang.AssertionError r2 = new java.lang.AssertionError
            r2.<init>()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.emit(com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter):com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter emitAnnotations(com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter r4) throws java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec> r0 = r3.annotations
            java.util.Iterator r0 = r0.iterator()
        Lb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L21
            java.lang.Object r1 = r0.next()
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec r1 = (com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec) r1
            r2 = 1
            r1.emit(r4, r2)
            java.lang.String r1 = " "
            r4.emit(r1)
            goto Lb
        L21:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.emitAnnotations(com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter):com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName get(javax.lang.model.type.TypeMirror r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r1 = get(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.get(javax.lang.model.type.TypeMirror):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName get(javax.lang.model.type.TypeMirror r1, java.util.Map<javax.lang.model.element.TypeParameterElement, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName> r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName$1 r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName$1
            r0.<init>(r2)
            r2 = 0
            java.lang.Object r1 = r1.accept(r0, r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r1 = (com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.get(javax.lang.model.type.TypeMirror, java.util.Map):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName");
    }

    /* JADX INFO: renamed from: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$javax$lang$model$type$TypeKind;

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
                javax.lang.model.type.TypeKind[] r0 = javax.lang.model.type.TypeKind.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.AnonymousClass2.$SwitchMap$javax$lang$model$type$TypeKind = r0
                javax.lang.model.type.TypeKind r1 = javax.lang.model.type.TypeKind.BOOLEAN     // Catch: java.lang.NoSuchFieldError -> L17
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L17
            L17:
                int[] r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.AnonymousClass2.$SwitchMap$javax$lang$model$type$TypeKind     // Catch: java.lang.NoSuchFieldError -> L22
                javax.lang.model.type.TypeKind r1 = javax.lang.model.type.TypeKind.BYTE     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                int[] r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.AnonymousClass2.$SwitchMap$javax$lang$model$type$TypeKind     // Catch: java.lang.NoSuchFieldError -> L2d
                javax.lang.model.type.TypeKind r1 = javax.lang.model.type.TypeKind.SHORT     // Catch: java.lang.NoSuchFieldError -> L2d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2d
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2d
            L2d:
                int[] r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.AnonymousClass2.$SwitchMap$javax$lang$model$type$TypeKind     // Catch: java.lang.NoSuchFieldError -> L38
                javax.lang.model.type.TypeKind r1 = javax.lang.model.type.TypeKind.INT     // Catch: java.lang.NoSuchFieldError -> L38
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L38
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L38
            L38:
                int[] r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.AnonymousClass2.$SwitchMap$javax$lang$model$type$TypeKind     // Catch: java.lang.NoSuchFieldError -> L43
                javax.lang.model.type.TypeKind r1 = javax.lang.model.type.TypeKind.LONG     // Catch: java.lang.NoSuchFieldError -> L43
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L43
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L43
            L43:
                int[] r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.AnonymousClass2.$SwitchMap$javax$lang$model$type$TypeKind     // Catch: java.lang.NoSuchFieldError -> L4e
                javax.lang.model.type.TypeKind r1 = javax.lang.model.type.TypeKind.CHAR     // Catch: java.lang.NoSuchFieldError -> L4e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4e
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L4e
            L4e:
                int[] r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.AnonymousClass2.$SwitchMap$javax$lang$model$type$TypeKind     // Catch: java.lang.NoSuchFieldError -> L59
                javax.lang.model.type.TypeKind r1 = javax.lang.model.type.TypeKind.FLOAT     // Catch: java.lang.NoSuchFieldError -> L59
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L59
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L59
            L59:
                int[] r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.AnonymousClass2.$SwitchMap$javax$lang$model$type$TypeKind     // Catch: java.lang.NoSuchFieldError -> L65
                javax.lang.model.type.TypeKind r1 = javax.lang.model.type.TypeKind.DOUBLE     // Catch: java.lang.NoSuchFieldError -> L65
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L65
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L65
            L65:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.AnonymousClass2.<clinit>():void");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName get(java.lang.reflect.Type r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r1 = get(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.get(java.lang.reflect.Type):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName get(java.lang.reflect.Type r2, java.util.Map<java.lang.reflect.Type, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName> r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2 instanceof java.lang.Class
            if (r0 == 0) goto L63
            r0 = r2
            java.lang.Class r0 = (java.lang.Class) r0
            java.lang.Class r1 = java.lang.Void.TYPE
            if (r2 != r1) goto L13
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.VOID
            return r2
        L13:
            java.lang.Class r1 = java.lang.Boolean.TYPE
            if (r2 != r1) goto L1a
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.BOOLEAN
            return r2
        L1a:
            java.lang.Class r1 = java.lang.Byte.TYPE
            if (r2 != r1) goto L21
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.BYTE
            return r2
        L21:
            java.lang.Class r1 = java.lang.Short.TYPE
            if (r2 != r1) goto L28
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.SHORT
            return r2
        L28:
            java.lang.Class r1 = java.lang.Integer.TYPE
            if (r2 != r1) goto L2f
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.INT
            return r2
        L2f:
            java.lang.Class r1 = java.lang.Long.TYPE
            if (r2 != r1) goto L36
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.LONG
            return r2
        L36:
            java.lang.Class r1 = java.lang.Character.TYPE
            if (r2 != r1) goto L3d
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.CHAR
            return r2
        L3d:
            java.lang.Class r1 = java.lang.Float.TYPE
            if (r2 != r1) goto L44
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.FLOAT
            return r2
        L44:
            java.lang.Class r1 = java.lang.Double.TYPE
            if (r2 != r1) goto L4b
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.DOUBLE
            return r2
        L4b:
            boolean r2 = r0.isArray()
            if (r2 == 0) goto L5e
            java.lang.Class r2 = r0.getComponentType()
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r2 = get(r2, r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ArrayTypeName r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.ArrayTypeName.of(r2)
            return r2
        L5e:
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r0)
            return r2
        L63:
            boolean r0 = r2 instanceof java.lang.reflect.ParameterizedType
            if (r0 == 0) goto L6e
            java.lang.reflect.ParameterizedType r2 = (java.lang.reflect.ParameterizedType) r2
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterizedTypeName.get(r2, r3)
            return r2
        L6e:
            boolean r0 = r2 instanceof java.lang.reflect.WildcardType
            if (r0 == 0) goto L79
            java.lang.reflect.WildcardType r2 = (java.lang.reflect.WildcardType) r2
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.WildcardTypeName.get(r2, r3)
            return r2
        L79:
            boolean r0 = r2 instanceof java.lang.reflect.TypeVariable
            if (r0 == 0) goto L84
            java.lang.reflect.TypeVariable r2 = (java.lang.reflect.TypeVariable) r2
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName.get(r2, r3)
            return r2
        L84:
            boolean r0 = r2 instanceof java.lang.reflect.GenericArrayType
            if (r0 == 0) goto L8f
            java.lang.reflect.GenericArrayType r2 = (java.lang.reflect.GenericArrayType) r2
            com.bumptech.glide.repackaged.com.squareup.javapoet.ArrayTypeName r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.ArrayTypeName.get(r2, r3)
            return r2
        L8f:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "unexpected type: "
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.get(java.lang.reflect.Type, java.util.Map):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName> list(java.lang.reflect.Type[] r4, java.util.Map<java.lang.reflect.Type, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName> r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r4.length
            r0.<init>(r1)
            int r1 = r4.length
            r2 = 0
        Ld:
            if (r2 >= r1) goto L1b
            r3 = r4[r2]
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r3 = get(r3, r5)
            r0.add(r3)
            int r2 = r2 + 1
            goto Ld
        L1b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.list(java.lang.reflect.Type[], java.util.Map):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName arrayComponent(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1 instanceof com.bumptech.glide.repackaged.com.squareup.javapoet.ArrayTypeName
            if (r0 == 0) goto Le
            com.bumptech.glide.repackaged.com.squareup.javapoet.ArrayTypeName r1 = (com.bumptech.glide.repackaged.com.squareup.javapoet.ArrayTypeName) r1
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r1 = r1.componentType
            goto Lf
        Le:
            r1 = 0
        Lf:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.arrayComponent(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName");
    }
}
