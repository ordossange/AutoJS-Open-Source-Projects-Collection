package com.bumptech.glide.repackaged.com.squareup.javapoet;

import com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock;
import java.util.List;
import java.util.Set;
import javax.lang.model.element.Modifier;

/* JADX INFO: loaded from: classes.dex */
public final class FieldSpec {
    public final List<AnnotationSpec> annotations;
    public final CodeBlock initializer;
    public final CodeBlock javadoc;
    public final Set<Modifier> modifiers;
    public final String name;
    public final TypeName type;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* synthetic */ FieldSpec(com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.Builder r2, com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.AnonymousClass1 r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.<init>(com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec$Builder, com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec$1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private FieldSpec(com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.Builder r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.<init>()
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.Builder.access$000(r5)
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.String r3 = "type == null"
            java.lang.Object r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkNotNull(r0, r3, r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r0 = (com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName) r0
            r4.type = r0
            java.lang.String r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.Builder.access$100(r5)
            java.lang.String r2 = "name == null"
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.Object r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkNotNull(r0, r2, r1)
            java.lang.String r0 = (java.lang.String) r0
            r4.name = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.Builder.access$200(r5)
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r0 = r0.build()
            r4.javadoc = r0
            java.util.List r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.Builder.access$300(r5)
            java.util.List r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.immutableList(r0)
            r4.annotations = r0
            java.util.List r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.Builder.access$400(r5)
            java.util.Set r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.immutableSet(r0)
            r4.modifiers = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.Builder.access$500(r5)
            if (r0 != 0) goto L56
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r5 = com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock.builder()
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r5 = r5.build()
            goto L5a
        L56:
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r5 = com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.Builder.access$500(r5)
        L5a:
            r4.initializer = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.<init>(com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec$Builder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean hasModifier(javax.lang.model.element.Modifier r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set<javax.lang.model.element.Modifier> r0 = r1.modifiers
            boolean r2 = r0.contains(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.hasModifier(javax.lang.model.element.Modifier):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void emit(com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter r3, java.util.Set<javax.lang.model.element.Modifier> r4) throws java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r0 = r2.javadoc
            r3.emitJavadoc(r0)
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec> r0 = r2.annotations
            r1 = 0
            r3.emitAnnotations(r0, r1)
            java.util.Set<javax.lang.model.element.Modifier> r0 = r2.modifiers
            r3.emitModifiers(r0, r4)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r4 = r2.type
            java.lang.String r0 = r2.name
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r0}
            java.lang.String r0 = "$T $L"
            r3.emit(r0, r4)
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r4 = r2.initializer
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L34
            java.lang.String r4 = " = "
            r3.emit(r4)
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r4 = r2.initializer
            r3.emit(r4)
        L34:
            java.lang.String r4 = ";\n"
            r3.emit(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.emit(com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter, java.util.Set):void");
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
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.equals(java.lang.Object):boolean");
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
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.hashCode():int");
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
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.StringWriter r0 = new java.io.StringWriter
            r0.<init>()
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter r1 = new com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter     // Catch: java.io.IOException -> L1b
            r1.<init>(r0)     // Catch: java.io.IOException -> L1b
            java.util.Set r2 = java.util.Collections.emptySet()     // Catch: java.io.IOException -> L1b
            r3.emit(r1, r2)     // Catch: java.io.IOException -> L1b
            java.lang.String r0 = r0.toString()     // Catch: java.io.IOException -> L1b
            return r0
        L1b:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.toString():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.Builder builder(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r3, java.lang.String r4, javax.lang.model.element.Modifier... r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r1 = "type == null"
            com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkNotNull(r3, r1, r0)
            boolean r0 = javax.lang.model.SourceVersion.isName(r4)
            java.lang.String r1 = "not a valid name: %s"
            java.lang.Object[] r2 = new java.lang.Object[]{r4}
            com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkArgument(r0, r1, r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec$Builder r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec$Builder
            r1 = 0
            r0.<init>(r3, r4, r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec$Builder r3 = r0.addModifiers(r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.builder(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName, java.lang.String, javax.lang.model.element.Modifier[]):com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec$Builder");
    }

    public static final class Builder {
        private final List<AnnotationSpec> annotations;
        private CodeBlock initializer;
        private final CodeBlock.Builder javadoc;
        private final List<Modifier> modifiers;
        private final String name;
        private final TypeName type;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ Builder(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r2, java.lang.String r3, com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.AnonymousClass1 r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.Builder.<init>(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName, java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName access$000(com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.Builder r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r1 = r1.type
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.Builder.access$000(com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec$Builder):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.lang.String access$100(com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.Builder r1) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.Builder.access$100(com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec$Builder):java.lang.String");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock.Builder access$200(com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.Builder r1) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.Builder.access$200(com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec$Builder):com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.util.List access$300(com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.Builder r1) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.Builder.access$300(com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec$Builder):java.util.List");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.util.List access$400(com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.Builder r1) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.Builder.access$400(com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec$Builder):java.util.List");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock access$500(com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.Builder r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r1 = r1.initializer
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.Builder.access$500(com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec$Builder):com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Builder(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r2, java.lang.String r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock.builder()
                r1.javadoc = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.annotations = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.modifiers = r0
                r0 = 0
                r1.initializer = r0
                r1.type = r2
                r1.name = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.Builder.<init>(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName, java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.Builder addModifiers(javax.lang.model.element.Modifier... r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<javax.lang.model.element.Modifier> r0 = r1.modifiers
                java.util.Collections.addAll(r0, r2)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.Builder.addModifiers(javax.lang.model.element.Modifier[]):com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec build() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec
                r1 = 0
                r0.<init>(r2, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec.Builder.build():com.bumptech.glide.repackaged.com.squareup.javapoet.FieldSpec");
        }
    }
}
