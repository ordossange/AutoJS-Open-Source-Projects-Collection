package com.bumptech.glide.repackaged.com.squareup.javapoet;

import java.util.List;
import java.util.Set;
import javax.lang.model.element.Modifier;

/* JADX INFO: loaded from: classes.dex */
public final class ParameterSpec {
    public final List<AnnotationSpec> annotations;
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
    /* synthetic */ ParameterSpec(com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.Builder r2, com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.AnonymousClass1 r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.<init>(com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder, com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private ParameterSpec(com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.Builder r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.<init>()
            java.lang.String r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.Builder.access$000(r5)
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.String r3 = "name == null"
            java.lang.Object r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkNotNull(r0, r3, r2)
            java.lang.String r0 = (java.lang.String) r0
            r4.name = r0
            java.util.List r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.Builder.access$100(r5)
            java.util.List r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.immutableList(r0)
            r4.annotations = r0
            java.util.List r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.Builder.access$200(r5)
            java.util.Set r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.immutableSet(r0)
            r4.modifiers = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r5 = com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.Builder.access$300(r5)
            java.lang.String r0 = "type == null"
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.Object r5 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkNotNull(r5, r0, r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r5 = (com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName) r5
            r4.type = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.<init>(com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void emit(com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter r3, boolean r4) throws java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec> r0 = r2.annotations
            r1 = 1
            r3.emitAnnotations(r0, r1)
            java.util.Set<javax.lang.model.element.Modifier> r0 = r2.modifiers
            r3.emitModifiers(r0)
            if (r4 == 0) goto L24
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r4 = r2.type
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r4 = com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName.arrayComponent(r4)
            java.lang.String r0 = r2.name
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r0}
            java.lang.String r0 = "$T... $L"
            r3.emit(r0, r4)
            goto L31
        L24:
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r4 = r2.type
            java.lang.String r0 = r2.name
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r0}
            java.lang.String r0 = "$T $L"
            r3.emit(r0, r4)
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.emit(com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter, boolean):void");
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
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.equals(java.lang.Object):boolean");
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
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.hashCode():int");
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
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter r1 = new com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter     // Catch: java.io.IOException -> L18
            r1.<init>(r0)     // Catch: java.io.IOException -> L18
            r2 = 0
            r3.emit(r1, r2)     // Catch: java.io.IOException -> L18
            java.lang.String r0 = r0.toString()     // Catch: java.io.IOException -> L18
            return r0
        L18:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.toString():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.Builder builder(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r3, java.lang.String r4, javax.lang.model.element.Modifier... r5) {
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
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder
            r1 = 0
            r0.<init>(r3, r4, r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder r3 = r0.addModifiers(r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.builder(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName, java.lang.String, javax.lang.model.element.Modifier[]):com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder");
    }

    public static final class Builder {
        private final List<AnnotationSpec> annotations;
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
        /* synthetic */ Builder(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r2, java.lang.String r3, com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.AnonymousClass1 r4) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.Builder.<init>(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName, java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.lang.String access$000(com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.Builder r1) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.Builder.access$000(com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder):java.lang.String");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.util.List access$100(com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.Builder r1) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.Builder.access$100(com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder):java.util.List");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.util.List access$200(com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.Builder r1) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.Builder.access$200(com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder):java.util.List");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName access$300(com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.Builder r1) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.Builder.access$300(com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName");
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
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.annotations = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.modifiers = r0
                r1.type = r2
                r1.name = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.Builder.<init>(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName, java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.Builder addAnnotations(java.lang.Iterable<com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec> r4) {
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
                java.lang.String r2 = "annotationSpecs == null"
                java.lang.Object[] r0 = new java.lang.Object[r0]
                com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkArgument(r1, r2, r0)
                java.util.Iterator r4 = r4.iterator()
            L16:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L28
                java.lang.Object r0 = r4.next()
                com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec r0 = (com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec) r0
                java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec> r1 = r3.annotations
                r1.add(r0)
                goto L16
            L28:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.Builder.addAnnotations(java.lang.Iterable):com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.Builder addAnnotation(com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec> r0 = r1.annotations
                com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec$Builder r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec.builder(r2)
                com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec r2 = r2.build()
                r0.add(r2)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.Builder.addAnnotation(com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName):com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.Builder addModifiers(javax.lang.model.element.Modifier... r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.Builder.addModifiers(javax.lang.model.element.Modifier[]):com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.Builder addModifiers(java.lang.Iterable<javax.lang.model.element.Modifier> r3) {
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
                java.lang.String r1 = "modifiers == null"
                com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkNotNull(r3, r1, r0)
                java.util.Iterator r3 = r3.iterator()
            L11:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L23
                java.lang.Object r0 = r3.next()
                javax.lang.model.element.Modifier r0 = (javax.lang.model.element.Modifier) r0
                java.util.List<javax.lang.model.element.Modifier> r1 = r2.modifiers
                r1.add(r0)
                goto L11
            L23:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.Builder.addModifiers(java.lang.Iterable):com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec build() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec
                r1 = 0
                r0.<init>(r2, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec.Builder.build():com.bumptech.glide.repackaged.com.squareup.javapoet.ParameterSpec");
        }
    }
}
