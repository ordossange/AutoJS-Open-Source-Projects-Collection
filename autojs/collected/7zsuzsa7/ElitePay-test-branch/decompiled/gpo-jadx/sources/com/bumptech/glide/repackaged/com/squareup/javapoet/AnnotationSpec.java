package com.bumptech.glide.repackaged.com.squareup.javapoet;

import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import javax.lang.model.util.SimpleAnnotationValueVisitor7;

/* JADX INFO: loaded from: classes.dex */
public final class AnnotationSpec {
    public final Map<String, List<CodeBlock>> members;
    public final TypeName type;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* synthetic */ AnnotationSpec(com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Builder r2, com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.AnonymousClass1 r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.<init>(com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder, com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private AnnotationSpec(com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Builder r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Builder.access$000(r2)
            r1.type = r0
            java.util.Map r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Builder.access$100(r2)
            java.util.Map r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.immutableMultimap(r2)
            r1.members = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.<init>(com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void emit(com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter r8, boolean r9) throws java.io.IOException {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r9 == 0) goto La
            java.lang.String r0 = ""
            goto Lc
        La:
            java.lang.String r0 = "\n"
        Lc:
            if (r9 == 0) goto L11
            java.lang.String r9 = ", "
            goto L13
        L11:
            java.lang.String r9 = ",\n"
        L13:
            java.util.Map<java.lang.String, java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock>> r1 = r7.members
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L28
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r9 = r7.type
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            java.lang.String r0 = "@$T"
            r8.emit(r0, r9)
            goto La8
        L28:
            java.util.Map<java.lang.String, java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock>> r1 = r7.members
            int r1 = r1.size()
            r2 = 1
            java.lang.String r3 = ")"
            java.lang.String r4 = "@$T("
            if (r1 != r2) goto L57
            java.util.Map<java.lang.String, java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock>> r1 = r7.members
            java.lang.String r2 = "value"
            boolean r1 = r1.containsKey(r2)
            if (r1 == 0) goto L57
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r1 = r7.type
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r8.emit(r4, r1)
            java.util.Map<java.lang.String, java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock>> r1 = r7.members
            java.lang.Object r1 = r1.get(r2)
            java.util.List r1 = (java.util.List) r1
            r7.emitAnnotationValues(r8, r0, r9, r1)
            r8.emit(r3)
            goto La8
        L57:
            java.lang.String r1 = r4.concat(r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r2 = r7.type
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r8.emit(r1, r2)
            r1 = 2
            r8.indent(r1)
            java.util.Map<java.lang.String, java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock>> r2 = r7.members
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L72:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L9e
            java.lang.Object r4 = r2.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r6 = "$L = "
            r8.emit(r6, r5)
            java.lang.Object r4 = r4.getValue()
            java.util.List r4 = (java.util.List) r4
            r7.emitAnnotationValues(r8, r0, r9, r4)
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L72
            r8.emit(r9)
            goto L72
        L9e:
            r8.unindent(r1)
            java.lang.String r9 = r0.concat(r3)
            r8.emit(r9)
        La8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.emit(com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void emitAnnotationValues(com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter r6, java.lang.String r7, java.lang.String r8, java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock> r9) throws java.io.IOException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r9.size()
            r1 = 0
            r2 = 2
            r3 = 1
            if (r0 != r3) goto L1e
            r6.indent(r2)
            java.lang.Object r7 = r9.get(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r7 = (com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock) r7
            r6.emit(r7)
            r6.unindent(r2)
            return
        L1e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "{"
            r0.<init>(r4)
            java.lang.StringBuilder r0 = r0.append(r7)
            java.lang.String r0 = r0.toString()
            r6.emit(r0)
            r6.indent(r2)
            java.util.Iterator r9 = r9.iterator()
        L37:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L4d
            java.lang.Object r0 = r9.next()
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r0 = (com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock) r0
            if (r3 != 0) goto L48
            r6.emit(r8)
        L48:
            r6.emit(r0)
            r3 = r1
            goto L37
        L4d:
            r6.unindent(r2)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.StringBuilder r7 = r8.append(r7)
            java.lang.String r8 = "}"
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.String r7 = r7.toString()
            r6.emit(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.emitAnnotationValues(com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter, java.lang.String, java.lang.String, java.util.List):void");
    }

    /* JADX INFO: renamed from: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$1, reason: invalid class name */
    final class AnonymousClass1 implements Comparator<Method> {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(java.lang.reflect.Method r2, java.lang.reflect.Method r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2
                java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3
                int r2 = r1.compare2(r2, r3)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.AnonymousClass1.compare(java.lang.Object, java.lang.Object):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
        public int compare2(java.lang.reflect.Method r2, java.lang.reflect.Method r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r2 = r2.getName()
                java.lang.String r3 = r3.getName()
                int r2 = r2.compareTo(r3)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.AnonymousClass1.compare2(java.lang.reflect.Method, java.lang.reflect.Method):int");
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
    public static com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec get(javax.lang.model.element.AnnotationMirror r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            javax.lang.model.type.DeclaredType r0 = r6.getAnnotationType()
            javax.lang.model.element.Element r0 = r0.asElement()
            javax.lang.model.element.TypeElement r0 = (javax.lang.model.element.TypeElement) r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r0 = builder(r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Visitor r1 = new com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Visitor
            r1.<init>(r0)
            java.util.Map r2 = r6.getElementValues()
            java.util.Set r2 = r2.keySet()
            java.util.Iterator r2 = r2.iterator()
        L28:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L4a
            java.lang.Object r3 = r2.next()
            javax.lang.model.element.ExecutableElement r3 = (javax.lang.model.element.ExecutableElement) r3
            javax.lang.model.element.Name r4 = r3.getSimpleName()
            java.lang.String r4 = r4.toString()
            java.util.Map r5 = r6.getElementValues()
            java.lang.Object r3 = r5.get(r3)
            javax.lang.model.element.AnnotationValue r3 = (javax.lang.model.element.AnnotationValue) r3
            r3.accept(r1, r4)
            goto L28
        L4a:
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec r6 = r0.build()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.get(javax.lang.model.element.AnnotationMirror):com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Builder builder(com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r2) {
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
            com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkNotNull(r2, r1, r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder
            r1 = 0
            r0.<init>(r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.builder(com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName):com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Builder builder(java.lang.Class<?> r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r1 = builder(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.builder(java.lang.Class):com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder");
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
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.equals(java.lang.Object):boolean");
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
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.hashCode():int");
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
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter r1 = new com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter     // Catch: java.io.IOException -> L1d
            r1.<init>(r0)     // Catch: java.io.IOException -> L1d
            java.lang.String r2 = "$L"
            java.lang.Object[] r3 = new java.lang.Object[]{r4}     // Catch: java.io.IOException -> L1d
            r1.emit(r2, r3)     // Catch: java.io.IOException -> L1d
            java.lang.String r0 = r0.toString()     // Catch: java.io.IOException -> L1d
            return r0
        L1d:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.toString():java.lang.String");
    }

    public static final class Builder {
        private final Map<String, List<CodeBlock>> members;
        private final TypeName type;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ Builder(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r2, com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.AnonymousClass1 r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Builder.<init>(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName, com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName access$000(com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Builder r1) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Builder.access$000(com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.util.Map access$100(com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Builder r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Map<java.lang.String, java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock>> r1 = r1.members
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Builder.access$100(com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder):java.util.Map");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Builder(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
                r0.<init>()
                r1.members = r0
                r1.type = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Builder.<init>(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Builder addMember(java.lang.String r2, java.lang.String r3, java.lang.Object... r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r3 = com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock.of(r3, r4)
                com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r2 = r1.addMember(r2, r3)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Builder.addMember(java.lang.String, java.lang.String, java.lang.Object[]):com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Builder addMember(java.lang.String r3, com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r4) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Map<java.lang.String, java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock>> r0 = r2.members
                java.lang.Object r0 = r0.get(r3)
                java.util.List r0 = (java.util.List) r0
                if (r0 != 0) goto L19
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.Map<java.lang.String, java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock>> r1 = r2.members
                r1.put(r3, r0)
            L19:
                r0.add(r4)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Builder.addMember(java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock):com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Builder addMemberForValue(java.lang.String r3, java.lang.Object r4) {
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
                java.lang.String r1 = "memberName == null"
                com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkNotNull(r3, r1, r0)
                java.lang.String r0 = "value == null, constant non-null value expected for %s"
                java.lang.Object[] r1 = new java.lang.Object[]{r3}
                com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkNotNull(r4, r0, r1)
                boolean r0 = r4 instanceof java.lang.Class
                if (r0 == 0) goto L25
                java.lang.String r0 = "$T.class"
                java.lang.Object[] r4 = new java.lang.Object[]{r4}
                com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r3 = r2.addMember(r3, r0, r4)
                return r3
            L25:
                boolean r0 = r4 instanceof java.lang.Enum
                if (r0 == 0) goto L3e
                java.lang.Class r0 = r4.getClass()
                java.lang.Enum r4 = (java.lang.Enum) r4
                java.lang.String r4 = r4.name()
                java.lang.Object[] r4 = new java.lang.Object[]{r0, r4}
                java.lang.String r0 = "$T.$L"
                com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r3 = r2.addMember(r3, r0, r4)
                return r3
            L3e:
                boolean r0 = r4 instanceof java.lang.String
                if (r0 == 0) goto L4d
                java.lang.String r0 = "$S"
                java.lang.Object[] r4 = new java.lang.Object[]{r4}
                com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r3 = r2.addMember(r3, r0, r4)
                return r3
            L4d:
                boolean r0 = r4 instanceof java.lang.Float
                if (r0 == 0) goto L5c
                java.lang.String r0 = "$Lf"
                java.lang.Object[] r4 = new java.lang.Object[]{r4}
                com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r3 = r2.addMember(r3, r0, r4)
                return r3
            L5c:
                boolean r0 = r4 instanceof java.lang.Character
                if (r0 == 0) goto L75
                java.lang.Character r4 = (java.lang.Character) r4
                char r4 = r4.charValue()
                java.lang.String r4 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.characterLiteralWithoutSingleQuotes(r4)
                java.lang.Object[] r4 = new java.lang.Object[]{r4}
                java.lang.String r0 = "'$L'"
                com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r3 = r2.addMember(r3, r0, r4)
                return r3
            L75:
                java.lang.String r0 = "$L"
                java.lang.Object[] r4 = new java.lang.Object[]{r4}
                com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r3 = r2.addMember(r3, r0, r4)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Builder.addMemberForValue(java.lang.String, java.lang.Object):com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec build() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec
                r1 = 0
                r0.<init>(r2, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Builder.build():com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec");
        }
    }

    private static class Visitor extends SimpleAnnotationValueVisitor7<Builder, String> {
        final Builder builder;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        protected /* bridge */ /* synthetic */ java.lang.Object defaultAction(java.lang.Object r2, java.lang.Object r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r3 = (java.lang.String) r3
                com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r2 = r1.defaultAction(r2, r3)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Visitor.defaultAction(java.lang.Object, java.lang.Object):java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public /* bridge */ /* synthetic */ java.lang.Object visitAnnotation(javax.lang.model.element.AnnotationMirror r2, java.lang.Object r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r3 = (java.lang.String) r3
                com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r2 = r1.visitAnnotation(r2, r3)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Visitor.visitAnnotation(javax.lang.model.element.AnnotationMirror, java.lang.Object):java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public /* bridge */ /* synthetic */ java.lang.Object visitArray(java.util.List r2, java.lang.Object r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r3 = (java.lang.String) r3
                com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r2 = r1.visitArray(r2, r3)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Visitor.visitArray(java.util.List, java.lang.Object):java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public /* bridge */ /* synthetic */ java.lang.Object visitEnumConstant(javax.lang.model.element.VariableElement r2, java.lang.Object r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r3 = (java.lang.String) r3
                com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r2 = r1.visitEnumConstant(r2, r3)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Visitor.visitEnumConstant(javax.lang.model.element.VariableElement, java.lang.Object):java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public /* bridge */ /* synthetic */ java.lang.Object visitType(javax.lang.model.type.TypeMirror r2, java.lang.Object r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r3 = (java.lang.String) r3
                com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r2 = r1.visitType(r2, r3)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Visitor.visitType(javax.lang.model.type.TypeMirror, java.lang.Object):java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Visitor(com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Builder r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                r1.builder = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Visitor.<init>(com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        protected com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Builder defaultAction(java.lang.Object r2, java.lang.String r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r0 = r1.builder
                com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r2 = r0.addMemberForValue(r3, r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Visitor.defaultAction(java.lang.Object, java.lang.String):com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Builder visitAnnotation(javax.lang.model.element.AnnotationMirror r3, java.lang.String r4) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r0 = r2.builder
                com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec r3 = com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.get(r3)
                java.lang.Object[] r3 = new java.lang.Object[]{r3}
                java.lang.String r1 = "$L"
                com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r3 = r0.addMember(r4, r1, r3)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Visitor.visitAnnotation(javax.lang.model.element.AnnotationMirror, java.lang.String):com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Builder visitEnumConstant(javax.lang.model.element.VariableElement r3, java.lang.String r4) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r0 = r2.builder
                javax.lang.model.type.TypeMirror r1 = r3.asType()
                javax.lang.model.element.Name r3 = r3.getSimpleName()
                java.lang.Object[] r3 = new java.lang.Object[]{r1, r3}
                java.lang.String r1 = "$T.$L"
                com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r3 = r0.addMember(r4, r1, r3)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Visitor.visitEnumConstant(javax.lang.model.element.VariableElement, java.lang.String):com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Builder visitType(javax.lang.model.type.TypeMirror r3, java.lang.String r4) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r0 = r2.builder
                java.lang.String r1 = "$T.class"
                java.lang.Object[] r3 = new java.lang.Object[]{r3}
                com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r3 = r0.addMember(r4, r1, r3)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Visitor.visitType(javax.lang.model.type.TypeMirror, java.lang.String):com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Builder visitArray(java.util.List<? extends javax.lang.model.element.AnnotationValue> r2, java.lang.String r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Iterator r2 = r2.iterator()
            L9:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L19
                java.lang.Object r0 = r2.next()
                javax.lang.model.element.AnnotationValue r0 = (javax.lang.model.element.AnnotationValue) r0
                r0.accept(r1, r3)
                goto L9
            L19:
                com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r2 = r1.builder
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.Visitor.visitArray(java.util.List, java.lang.String):com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder");
        }
    }
}
