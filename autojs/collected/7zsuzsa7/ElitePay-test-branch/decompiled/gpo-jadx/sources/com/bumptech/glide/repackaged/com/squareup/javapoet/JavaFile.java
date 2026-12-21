package com.bumptech.glide.repackaged.com.squareup.javapoet;

import com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class JavaFile {
    private static final Appendable NULL_APPENDABLE;
    public final CodeBlock fileComment;
    private final String indent;
    public final String packageName;
    public final boolean skipJavaLangImports;
    private final Set<String> staticImports;
    public final TypeSpec typeSpec;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* synthetic */ JavaFile(com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.Builder r2, com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.AnonymousClass1 r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.<init>(com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile$Builder, com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile$1):void");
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
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile$1 r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile$1
            r0.<init>()
            com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.NULL_APPENDABLE = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private JavaFile(com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.Builder r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.Builder.access$000(r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r0 = r0.build()
            r1.fileComment = r0
            java.lang.String r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.Builder.access$100(r2)
            r1.packageName = r0
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.Builder.access$200(r2)
            r1.typeSpec = r0
            boolean r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.Builder.access$300(r2)
            r1.skipJavaLangImports = r0
            java.util.Set r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.Builder.access$400(r2)
            java.util.Set r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.immutableSet(r0)
            r1.staticImports = r0
            java.lang.String r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.Builder.access$500(r2)
            r1.indent = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.<init>(com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile$Builder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void writeTo(java.lang.Appendable r5) throws java.io.IOException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter
            java.lang.Appendable r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.NULL_APPENDABLE
            java.lang.String r2 = r4.indent
            java.util.Set<java.lang.String> r3 = r4.staticImports
            r0.<init>(r1, r2, r3)
            r4.emit(r0)
            java.util.Map r0 = r0.suggestedImports()
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter r1 = new com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter
            java.lang.String r2 = r4.indent
            java.util.Set<java.lang.String> r3 = r4.staticImports
            r1.<init>(r5, r2, r0, r3)
            r4.emit(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.writeTo(java.lang.Appendable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void writeTo(javax.annotation.processing.Filer r4) throws java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r3.packageName
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L12
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r0 = r3.typeSpec
            java.lang.String r0 = r0.name
            goto L2f
        L12:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r3.packageName
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "."
            java.lang.StringBuilder r0 = r0.append(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r1 = r3.typeSpec
            java.lang.String r1 = r1.name
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
        L2f:
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r1 = r3.typeSpec
            java.util.List<javax.lang.model.element.Element> r1 = r1.originatingElements
            int r2 = r1.size()
            javax.lang.model.element.Element[] r2 = new javax.lang.model.element.Element[r2]
            java.lang.Object[] r1 = r1.toArray(r2)
            javax.lang.model.element.Element[] r1 = (javax.lang.model.element.Element[]) r1
            javax.tools.JavaFileObject r4 = r4.createSourceFile(r0, r1)
            java.io.Writer r0 = r4.openWriter()     // Catch: java.lang.Exception -> L5e
            r3.writeTo(r0)     // Catch: java.lang.Throwable -> L50
            if (r0 == 0) goto L4f
            r0.close()     // Catch: java.lang.Exception -> L5e
        L4f:
            return
        L50:
            r1 = move-exception
            throw r1     // Catch: java.lang.Throwable -> L52
        L52:
            r2 = move-exception
            if (r0 == 0) goto L5d
            r0.close()     // Catch: java.lang.Throwable -> L59
            goto L5d
        L59:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch: java.lang.Exception -> L5e
        L5d:
            throw r2     // Catch: java.lang.Exception -> L5e
        L5e:
            r0 = move-exception
            r4.delete()     // Catch: java.lang.Exception -> L62
        L62:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.writeTo(javax.annotation.processing.Filer):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void emit(com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter r7) throws java.io.IOException {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r6.packageName
            r7.pushPackage(r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r0 = r6.fileComment
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L17
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r0 = r6.fileComment
            r7.emitComment(r0)
        L17:
            java.lang.String r0 = r6.packageName
            boolean r0 = r0.isEmpty()
            java.lang.String r1 = "\n"
            if (r0 != 0) goto L2f
            java.lang.String r0 = r6.packageName
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r2 = "package $L;\n"
            r7.emit(r2, r0)
            r7.emit(r1)
        L2f:
            java.util.Set<java.lang.String> r0 = r6.staticImports
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L56
            java.util.Set<java.lang.String> r0 = r6.staticImports
            java.util.Iterator r0 = r0.iterator()
        L3d:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L53
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = "import static $L;\n"
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r7.emit(r3, r2)
            goto L3d
        L53:
            r7.emit(r1)
        L56:
            java.util.TreeSet r0 = new java.util.TreeSet
            java.util.Map r2 = r7.importedTypes()
            java.util.Collection r2 = r2.values()
            r0.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
            r2 = 0
        L68:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L91
            java.lang.Object r3 = r0.next()
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r3 = (com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName) r3
            boolean r4 = r6.skipJavaLangImports
            if (r4 == 0) goto L85
            java.lang.String r4 = r3.packageName()
            java.lang.String r5 = "java.lang"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L85
            goto L68
        L85:
            java.lang.String r4 = "import $L;\n"
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            r7.emit(r4, r3)
            int r2 = r2 + 1
            goto L68
        L91:
            if (r2 <= 0) goto L96
            r7.emit(r1)
        L96:
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r0 = r6.typeSpec
            r1 = 0
            java.util.Set r2 = java.util.Collections.emptySet()
            r0.emit(r7, r1, r2)
            r7.popPackage()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.emit(com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter):void");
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
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.equals(java.lang.Object):boolean");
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
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.hashCode():int");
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
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L12
            r0.<init>()     // Catch: java.io.IOException -> L12
            r1.writeTo(r0)     // Catch: java.io.IOException -> L12
            java.lang.String r0 = r0.toString()     // Catch: java.io.IOException -> L12
            return r0
        L12:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.toString():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.Builder builder(java.lang.String r3, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r2 = "packageName == null"
            com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkNotNull(r3, r2, r1)
            java.lang.String r1 = "typeSpec == null"
            java.lang.Object[] r0 = new java.lang.Object[r0]
            com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkNotNull(r4, r1, r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile$Builder r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile$Builder
            r1 = 0
            r0.<init>(r3, r4, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.builder(java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec):com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile$Builder");
    }

    public static final class Builder {
        private final CodeBlock.Builder fileComment;
        private String indent;
        private final String packageName;
        private boolean skipJavaLangImports;
        private final Set<String> staticImports;
        private final TypeSpec typeSpec;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ Builder(java.lang.String r2, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r3, com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.AnonymousClass1 r4) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.Builder.<init>(java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec, com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock.Builder access$000(com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.Builder r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder r1 = r1.fileComment
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.Builder.access$000(com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile$Builder):com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.lang.String access$100(com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.Builder r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r1 = r1.packageName
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.Builder.access$100(com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile$Builder):java.lang.String");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec access$200(com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.Builder r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r1 = r1.typeSpec
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.Builder.access$200(com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile$Builder):com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ boolean access$300(com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.Builder r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r1 = r1.skipJavaLangImports
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.Builder.access$300(com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile$Builder):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.util.Set access$400(com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.Builder r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Set<java.lang.String> r1 = r1.staticImports
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.Builder.access$400(com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile$Builder):java.util.Set");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.lang.String access$500(com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.Builder r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r1 = r1.indent
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.Builder.access$500(com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile$Builder):java.lang.String");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Builder(java.lang.String r2, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r3) {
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
                r1.fileComment = r0
                java.util.TreeSet r0 = new java.util.TreeSet
                r0.<init>()
                r1.staticImports = r0
                java.lang.String r0 = "  "
                r1.indent = r0
                r1.packageName = r2
                r1.typeSpec = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.Builder.<init>(java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile build() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile r0 = new com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile
                r1 = 0
                r0.<init>(r2, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile.Builder.build():com.bumptech.glide.repackaged.com.squareup.javapoet.JavaFile");
        }
    }
}
