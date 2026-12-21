package com.bumptech.glide.repackaged.com.squareup.javapoet;

import com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.lang.model.element.Element;
import javax.lang.model.element.Modifier;

/* JADX INFO: loaded from: classes.dex */
public final class TypeSpec {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public final List<AnnotationSpec> annotations;
    public final CodeBlock anonymousTypeArguments;
    public final Map<String, TypeSpec> enumConstants;
    public final List<FieldSpec> fieldSpecs;
    public final CodeBlock initializerBlock;
    public final CodeBlock javadoc;
    public final Kind kind;
    public final List<MethodSpec> methodSpecs;
    public final Set<Modifier> modifiers;
    public final String name;
    public final List<Element> originatingElements;
    public final CodeBlock staticBlock;
    public final TypeName superclass;
    public final List<TypeName> superinterfaces;
    public final List<TypeSpec> typeSpecs;
    public final List<TypeVariableName> typeVariables;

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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* synthetic */ TypeSpec(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder r2, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.AnonymousClass1 r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.<init>(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private TypeSpec(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$000(r3)
            r2.kind = r0
            java.lang.String r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$100(r3)
            r2.name = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$200(r3)
            r2.anonymousTypeArguments = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$300(r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r0 = r0.build()
            r2.javadoc = r0
            java.util.List r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$400(r3)
            java.util.List r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.immutableList(r0)
            r2.annotations = r0
            java.util.List r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$500(r3)
            java.util.Set r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.immutableSet(r0)
            r2.modifiers = r0
            java.util.List r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$600(r3)
            java.util.List r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.immutableList(r0)
            r2.typeVariables = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$700(r3)
            r2.superclass = r0
            java.util.List r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$800(r3)
            java.util.List r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.immutableList(r0)
            r2.superinterfaces = r0
            java.util.Map r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$900(r3)
            java.util.Map r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.immutableMap(r0)
            r2.enumConstants = r0
            java.util.List r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$1000(r3)
            java.util.List r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.immutableList(r0)
            r2.fieldSpecs = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$1100(r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r0 = r0.build()
            r2.staticBlock = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$1200(r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r0 = r0.build()
            r2.initializerBlock = r0
            java.util.List r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$1300(r3)
            java.util.List r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.immutableList(r0)
            r2.methodSpecs = r0
            java.util.List r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$1400(r3)
            java.util.List r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.immutableList(r0)
            r2.typeSpecs = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$1500(r3)
            r0.addAll(r1)
            java.util.List r3 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$1400(r3)
            java.util.Iterator r3 = r3.iterator()
        La2:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto Lb4
            java.lang.Object r1 = r3.next()
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r1 = (com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec) r1
            java.util.List<javax.lang.model.element.Element> r1 = r1.originatingElements
            r0.addAll(r1)
            goto La2
        Lb4:
            java.util.List r3 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.immutableList(r0)
            r2.originatingElements = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.<init>(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private TypeSpec(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind r0 = r3.kind
            r2.kind = r0
            java.lang.String r0 = r3.name
            r2.name = r0
            r0 = 0
            r2.anonymousTypeArguments = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r1 = r3.javadoc
            r2.javadoc = r1
            java.util.List r1 = java.util.Collections.emptyList()
            r2.annotations = r1
            java.util.Set r1 = java.util.Collections.emptySet()
            r2.modifiers = r1
            java.util.List r1 = java.util.Collections.emptyList()
            r2.typeVariables = r1
            r2.superclass = r0
            java.util.List r0 = java.util.Collections.emptyList()
            r2.superinterfaces = r0
            java.util.Map r0 = java.util.Collections.emptyMap()
            r2.enumConstants = r0
            java.util.List r0 = java.util.Collections.emptyList()
            r2.fieldSpecs = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r0 = r3.staticBlock
            r2.staticBlock = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r3 = r3.initializerBlock
            r2.initializerBlock = r3
            java.util.List r3 = java.util.Collections.emptyList()
            r2.methodSpecs = r3
            java.util.List r3 = java.util.Collections.emptyList()
            r2.typeSpecs = r3
            java.util.List r3 = java.util.Collections.emptyList()
            r2.originatingElements = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.<init>(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder classBuilder(java.lang.String r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Kind.CLASS
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r3 = "name == null"
            java.lang.Object r4 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkNotNull(r4, r3, r2)
            java.lang.String r4 = (java.lang.String) r4
            r2 = 0
            r0.<init>(r1, r4, r2, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.classBuilder(java.lang.String):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void emit(com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter r10, java.lang.String r11, java.util.Set<javax.lang.model.element.Modifier> r12) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 719
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.emit(com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter, java.lang.String, java.util.Set):void");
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
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.equals(java.lang.Object):boolean");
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
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.hashCode():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String toString() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.StringWriter r0 = new java.io.StringWriter
            r0.<init>()
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter r1 = new com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter     // Catch: java.io.IOException -> L1c
            r1.<init>(r0)     // Catch: java.io.IOException -> L1c
            java.util.Set r2 = java.util.Collections.emptySet()     // Catch: java.io.IOException -> L1c
            r3 = 0
            r4.emit(r1, r3, r2)     // Catch: java.io.IOException -> L1c
            java.lang.String r0 = r0.toString()     // Catch: java.io.IOException -> L1c
            return r0
        L1c:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.toString():java.lang.String");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class Kind {
        private static final /* synthetic */ Kind[] $VALUES;
        public static final Kind ANNOTATION;
        public static final Kind CLASS;
        public static final Kind ENUM;
        public static final Kind INTERFACE;
        private final Set<Modifier> asMemberModifiers;
        private final Set<Modifier> implicitFieldModifiers;
        private final Set<Modifier> implicitMethodModifiers;
        private final Set<Modifier> implicitTypeModifiers;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.util.Set access$1700(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Kind r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Set<javax.lang.model.element.Modifier> r1 = r1.asMemberModifiers
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Kind.access$1700(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind):java.util.Set");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.util.Set access$1800(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Kind r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Set<javax.lang.model.element.Modifier> r1 = r1.implicitFieldModifiers
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Kind.access$1800(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind):java.util.Set");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.util.Set access$1900(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Kind r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Set<javax.lang.model.element.Modifier> r1 = r1.implicitMethodModifiers
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Kind.access$1900(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind):java.util.Set");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.util.Set access$2000(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Kind r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Set<javax.lang.model.element.Modifier> r1 = r1.implicitTypeModifiers
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Kind.access$2000(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind):java.util.Set");
        }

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
                Method dump skipped, instruction units count: 239
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Kind.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Kind(java.lang.String r2, int r3, java.util.Set r4, java.util.Set r5, java.util.Set r6, java.util.Set r7) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                r1.implicitFieldModifiers = r4
                r1.implicitMethodModifiers = r5
                r1.implicitTypeModifiers = r6
                r1.asMemberModifiers = r7
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Kind.<init>(java.lang.String, int, java.util.Set, java.util.Set, java.util.Set, java.util.Set):void");
        }
    }

    public static final class Builder {
        private final List<AnnotationSpec> annotations;
        private final CodeBlock anonymousTypeArguments;
        private final Map<String, TypeSpec> enumConstants;
        private final List<FieldSpec> fieldSpecs;
        private final CodeBlock.Builder initializerBlock;
        private final CodeBlock.Builder javadoc;
        private final Kind kind;
        private final List<MethodSpec> methodSpecs;
        private final List<Modifier> modifiers;
        private final String name;
        private final List<Element> originatingElements;
        private final CodeBlock.Builder staticBlock;
        private TypeName superclass;
        private final List<TypeName> superinterfaces;
        private final List<TypeSpec> typeSpecs;
        private final List<TypeVariableName> typeVariables;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ Builder(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Kind r2, java.lang.String r3, com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r4, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.AnonymousClass1 r5) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.<init>(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind, java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Kind access$000(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind r1 = r1.kind
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$000(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.lang.String access$100(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r1 = r1.name
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$100(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder):java.lang.String");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.util.List access$1000(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec> r1 = r1.fieldSpecs
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$1000(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder):java.util.List");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock.Builder access$1100(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r1 = r1.staticBlock
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$1100(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder):com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock.Builder access$1200(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r1 = r1.initializerBlock
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$1200(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder):com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.util.List access$1300(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec> r1 = r1.methodSpecs
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$1300(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder):java.util.List");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.util.List access$1400(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec> r1 = r1.typeSpecs
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$1400(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder):java.util.List");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.util.List access$1500(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<javax.lang.model.element.Element> r1 = r1.originatingElements
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$1500(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder):java.util.List");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock access$200(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r1 = r1.anonymousTypeArguments
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$200(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder):com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock.Builder access$300(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r1 = r1.javadoc
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$300(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder):com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.util.List access$400(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec> r1 = r1.annotations
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$400(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder):java.util.List");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.util.List access$500(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<javax.lang.model.element.Modifier> r1 = r1.modifiers
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$500(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder):java.util.List");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.util.List access$600(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName> r1 = r1.typeVariables
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$600(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder):java.util.List");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName access$700(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r1 = r1.superclass
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$700(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.util.List access$800(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName> r1 = r1.superinterfaces
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$800(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder):java.util.List");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.util.Map access$900(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Map<java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec> r1 = r1.enumConstants
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.access$900(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder):java.util.Map");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Builder(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Kind r4, java.lang.String r5, com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r6) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r3.<init>()
                com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock.builder()
                r3.javadoc = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r3.annotations = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r3.modifiers = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r3.typeVariables = r0
                com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.OBJECT
                r3.superclass = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r3.superinterfaces = r0
                java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
                r0.<init>()
                r3.enumConstants = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r3.fieldSpecs = r0
                com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock.builder()
                r3.staticBlock = r0
                com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock.builder()
                r3.initializerBlock = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r3.methodSpecs = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r3.typeSpecs = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r3.originatingElements = r0
                if (r5 == 0) goto L68
                boolean r0 = javax.lang.model.SourceVersion.isName(r5)
                if (r0 == 0) goto L66
                goto L68
            L66:
                r0 = 0
                goto L69
            L68:
                r0 = 1
            L69:
                java.lang.String r1 = "not a valid name: %s"
                java.lang.Object[] r2 = new java.lang.Object[]{r5}
                com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkArgument(r0, r1, r2)
                r3.kind = r4
                r3.name = r5
                r3.anonymousTypeArguments = r6
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.<init>(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind, java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder addJavadoc(java.lang.String r2, java.lang.Object... r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r0 = r1.javadoc
                r0.add(r2, r3)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.addJavadoc(java.lang.String, java.lang.Object[]):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder addJavadoc(com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r0 = r1.javadoc
                r0.add(r2)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.addJavadoc(com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder addAnnotation(com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec> r0 = r1.annotations
                r0.add(r2)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.addAnnotation(com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder addModifiers(javax.lang.model.element.Modifier... r9) {
            /*
                r8 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r0 = r8.anonymousTypeArguments
                r1 = 1
                r2 = 0
                if (r0 != 0) goto Ld
                r0 = r1
                goto Le
            Ld:
                r0 = r2
            Le:
                java.lang.String r3 = "forbidden on anonymous types."
                java.lang.Object[] r4 = new java.lang.Object[r2]
                com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkState(r0, r3, r4)
                int r0 = r9.length
                r3 = r2
            L17:
                if (r3 >= r0) goto L2f
                r4 = r9[r3]
                if (r4 == 0) goto L1f
                r5 = r1
                goto L20
            L1f:
                r5 = r2
            L20:
                java.lang.String r6 = "modifiers contain null"
                java.lang.Object[] r7 = new java.lang.Object[r2]
                com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkArgument(r5, r6, r7)
                java.util.List<javax.lang.model.element.Modifier> r5 = r8.modifiers
                r5.add(r4)
                int r3 = r3 + 1
                goto L17
            L2f:
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.addModifiers(javax.lang.model.element.Modifier[]):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder addTypeVariable(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r0 = r3.anonymousTypeArguments
                r1 = 0
                if (r0 != 0) goto Lc
                r0 = 1
                goto Ld
            Lc:
                r0 = r1
            Ld:
                java.lang.String r2 = "forbidden on anonymous types."
                java.lang.Object[] r1 = new java.lang.Object[r1]
                com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkState(r0, r2, r1)
                java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName> r0 = r3.typeVariables
                r0.add(r4)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.addTypeVariable(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder superclass(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r6) {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind r0 = r5.kind
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Kind.CLASS
                r2 = 1
                r3 = 0
                if (r0 != r1) goto Lf
                r0 = r2
                goto L10
            Lf:
                r0 = r3
            L10:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r4 = "only classes have super classes, not "
                r1.<init>(r4)
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind r4 = r5.kind
                java.lang.StringBuilder r1 = r1.append(r4)
                java.lang.String r1 = r1.toString()
                java.lang.Object[] r4 = new java.lang.Object[r3]
                com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkState(r0, r1, r4)
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r0 = r5.superclass
                com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.OBJECT
                if (r0 != r1) goto L2e
                r0 = r2
                goto L2f
            L2e:
                r0 = r3
            L2f:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r4 = "superclass already set to "
                r1.<init>(r4)
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r4 = r5.superclass
                java.lang.StringBuilder r1 = r1.append(r4)
                java.lang.String r1 = r1.toString()
                java.lang.Object[] r4 = new java.lang.Object[r3]
                com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkState(r0, r1, r4)
                boolean r0 = r6.isPrimitive()
                r0 = r0 ^ r2
                java.lang.String r1 = "superclass may not be a primitive"
                java.lang.Object[] r2 = new java.lang.Object[r3]
                com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkArgument(r0, r1, r2)
                r5.superclass = r6
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.superclass(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder addSuperinterface(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                if (r4 == 0) goto La
                r1 = 1
                goto Lb
            La:
                r1 = r0
            Lb:
                java.lang.String r2 = "superinterface == null"
                java.lang.Object[] r0 = new java.lang.Object[r0]
                com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkArgument(r1, r2, r0)
                java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName> r0 = r3.superinterfaces
                r0.add(r4)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.addSuperinterface(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder addSuperinterface(java.lang.reflect.Type r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.get(r2)
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder r2 = r1.addSuperinterface(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.addSuperinterface(java.lang.reflect.Type):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder addField(com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec r6) {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind r0 = r5.kind
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Kind.INTERFACE
                if (r0 == r1) goto L11
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind r0 = r5.kind
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Kind.ANNOTATION
                if (r0 != r1) goto L40
            L11:
                java.util.Set<javax.lang.model.element.Modifier> r0 = r6.modifiers
                r1 = 2
                javax.lang.model.element.Modifier[] r1 = new javax.lang.model.element.Modifier[r1]
                r2 = 0
                javax.lang.model.element.Modifier r3 = javax.lang.model.element.Modifier.PUBLIC
                r1[r2] = r3
                r2 = 1
                javax.lang.model.element.Modifier r3 = javax.lang.model.element.Modifier.PRIVATE
                r1[r2] = r3
                com.bumptech.glide.repackaged.com.squareup.javapoet.Util.requireExactlyOneOf(r0, r1)
                javax.lang.model.element.Modifier r0 = javax.lang.model.element.Modifier.STATIC
                javax.lang.model.element.Modifier r1 = javax.lang.model.element.Modifier.FINAL
                java.util.EnumSet r0 = java.util.EnumSet.of(r0, r1)
                java.util.Set<javax.lang.model.element.Modifier> r1 = r6.modifiers
                boolean r1 = r1.containsAll(r0)
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind r2 = r5.kind
                java.lang.String r3 = r5.name
                java.lang.String r4 = r6.name
                java.lang.Object[] r0 = new java.lang.Object[]{r2, r3, r4, r0}
                java.lang.String r2 = "%s %s.%s requires modifiers %s"
                com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkState(r1, r2, r0)
            L40:
                java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec> r0 = r5.fieldSpecs
                r0.add(r6)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.addField(com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder addField(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r2, java.lang.String r3, javax.lang.model.element.Modifier... r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec$Builder r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.builder(r2, r3, r4)
                com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec r2 = r2.build()
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder r2 = r1.addField(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.addField(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName, java.lang.String, javax.lang.model.element.Modifier[]):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder addMethods(java.lang.Iterable<com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec> r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                if (r4 == 0) goto La
                r1 = 1
                goto Lb
            La:
                r1 = r0
            Lb:
                java.lang.String r2 = "methodSpecs == null"
                java.lang.Object[] r0 = new java.lang.Object[r0]
                com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkArgument(r1, r2, r0)
                java.util.Iterator r4 = r4.iterator()
            L16:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L26
                java.lang.Object r0 = r4.next()
                com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r0 = (com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec) r0
                r3.addMethod(r0)
                goto L16
            L26:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.addMethods(java.lang.Iterable):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder addMethod(com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r8) {
            /*
                r7 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind r0 = r7.kind
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Kind.INTERFACE
                r2 = 0
                r3 = 1
                if (r0 != r1) goto L32
                java.util.Set<javax.lang.model.element.Modifier> r0 = r8.modifiers
                r1 = 3
                javax.lang.model.element.Modifier[] r1 = new javax.lang.model.element.Modifier[r1]
                javax.lang.model.element.Modifier r4 = javax.lang.model.element.Modifier.ABSTRACT
                r1[r2] = r4
                javax.lang.model.element.Modifier r4 = javax.lang.model.element.Modifier.STATIC
                r1[r3] = r4
                javax.lang.model.element.Modifier r4 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.DEFAULT
                r5 = 2
                r1[r5] = r4
                com.bumptech.glide.repackaged.com.squareup.javapoet.Util.requireExactlyOneOf(r0, r1)
                java.util.Set<javax.lang.model.element.Modifier> r0 = r8.modifiers
                javax.lang.model.element.Modifier[] r1 = new javax.lang.model.element.Modifier[r5]
                javax.lang.model.element.Modifier r4 = javax.lang.model.element.Modifier.PUBLIC
                r1[r2] = r4
                javax.lang.model.element.Modifier r4 = javax.lang.model.element.Modifier.PRIVATE
                r1[r3] = r4
                com.bumptech.glide.repackaged.com.squareup.javapoet.Util.requireExactlyOneOf(r0, r1)
                goto L59
            L32:
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind r0 = r7.kind
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Kind.ANNOTATION
                if (r0 != r1) goto L59
                java.util.Set<javax.lang.model.element.Modifier> r0 = r8.modifiers
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind r1 = r7.kind
                java.util.Set r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Kind.access$1900(r1)
                boolean r0 = r0.equals(r1)
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind r1 = r7.kind
                java.lang.String r4 = r7.name
                java.lang.String r5 = r8.name
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind r6 = r7.kind
                java.util.Set r6 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Kind.access$1900(r6)
                java.lang.Object[] r1 = new java.lang.Object[]{r1, r4, r5, r6}
                java.lang.String r4 = "%s %s.%s requires modifiers %s"
                com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkState(r0, r4, r1)
            L59:
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind r0 = r7.kind
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Kind.ANNOTATION
                if (r0 == r1) goto L73
                com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r0 = r8.defaultValue
                if (r0 != 0) goto L64
                r2 = r3
            L64:
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind r0 = r7.kind
                java.lang.String r1 = r7.name
                java.lang.String r4 = r8.name
                java.lang.Object[] r0 = new java.lang.Object[]{r0, r1, r4}
                java.lang.String r1 = "%s %s.%s cannot have a default value"
                com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkState(r2, r1, r0)
            L73:
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind r0 = r7.kind
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Kind.INTERFACE
                if (r0 == r1) goto L8f
                java.util.Set<javax.lang.model.element.Modifier> r0 = r8.modifiers
                boolean r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.hasDefaultModifier(r0)
                r0 = r0 ^ r3
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind r1 = r7.kind
                java.lang.String r2 = r7.name
                java.lang.String r3 = r8.name
                java.lang.Object[] r1 = new java.lang.Object[]{r1, r2, r3}
                java.lang.String r2 = "%s %s.%s cannot be default"
                com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkState(r0, r2, r1)
            L8f:
                java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec> r0 = r7.methodSpecs
                r0.add(r8)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.addMethod(com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec build() {
            /*
                r7 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind r0 = r7.kind
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Kind.ENUM
                r2 = 0
                r3 = 1
                if (r0 != r1) goto L18
                java.util.Map<java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec> r0 = r7.enumConstants
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L16
                goto L18
            L16:
                r0 = r2
                goto L19
            L18:
                r0 = r3
            L19:
                java.lang.String r1 = r7.name
                java.lang.Object[] r1 = new java.lang.Object[]{r1}
                java.lang.String r4 = "at least one enum constant is required for %s"
                com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkArgument(r0, r4, r1)
                java.util.List<javax.lang.model.element.Modifier> r0 = r7.modifiers
                javax.lang.model.element.Modifier r1 = javax.lang.model.element.Modifier.ABSTRACT
                boolean r0 = r0.contains(r1)
                if (r0 != 0) goto L37
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind r0 = r7.kind
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec$Kind r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Kind.CLASS
                if (r0 == r1) goto L35
                goto L37
            L35:
                r0 = r2
                goto L38
            L37:
                r0 = r3
            L38:
                java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec> r1 = r7.methodSpecs
                java.util.Iterator r1 = r1.iterator()
            L3e:
                boolean r4 = r1.hasNext()
                if (r4 == 0) goto L66
                java.lang.Object r4 = r1.next()
                com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec r4 = (com.bumptech.glide.repackaged.com.squareup.javapoet.MethodSpec) r4
                if (r0 != 0) goto L57
                javax.lang.model.element.Modifier r5 = javax.lang.model.element.Modifier.ABSTRACT
                boolean r5 = r4.hasModifier(r5)
                if (r5 != 0) goto L55
                goto L57
            L55:
                r5 = r2
                goto L58
            L57:
                r5 = r3
            L58:
                java.lang.String r6 = r7.name
                java.lang.String r4 = r4.name
                java.lang.Object[] r4 = new java.lang.Object[]{r6, r4}
                java.lang.String r6 = "non-abstract type %s cannot declare abstract method %s"
                com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkArgument(r5, r6, r4)
                goto L3e
            L66:
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r0 = r7.superclass
                com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.OBJECT
                boolean r0 = r0.equals(r1)
                r0 = r0 ^ r3
                java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName> r1 = r7.superinterfaces
                int r1 = r1.size()
                int r0 = r0 + r1
                com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r1 = r7.anonymousTypeArguments
                if (r1 == 0) goto L7e
                if (r0 > r3) goto L7d
                goto L7e
            L7d:
                r3 = r2
            L7e:
                java.lang.String r0 = "anonymous type has too many supertypes"
                java.lang.Object[] r1 = new java.lang.Object[r2]
                com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkArgument(r3, r0, r1)
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec
                r1 = 0
                r0.<init>(r7, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec.Builder.build():com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec");
        }
    }
}
