package com.bumptech.glide.repackaged.com.squareup.javapoet;

import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class CodeWriter {
    private static final String NO_PACKAGE;
    private boolean comment;
    private final Map<String, ClassName> importableTypes;
    private final Map<String, ClassName> importedTypes;
    private final String indent;
    private int indentLevel;
    private boolean javadoc;
    private final LineWrapper out;
    private String packageName;
    private final Set<String> referencedNames;
    int statementLine;
    private final Set<String> staticImportClassNames;
    private final Set<String> staticImports;
    private boolean trailingNewline;
    private final List<TypeSpec> typeSpecStack;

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
            java.lang.String r0 = new java.lang.String
            r0.<init>()
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.NO_PACKAGE = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    CodeWriter(java.lang.Appendable r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "  "
            java.util.Set r1 = java.util.Collections.emptySet()
            r2.<init>(r3, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.<init>(java.lang.Appendable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    CodeWriter(java.lang.Appendable r2, java.lang.String r3, java.util.Set<java.lang.String> r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map r0 = java.util.Collections.emptyMap()
            r1.<init>(r2, r3, r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.<init>(java.lang.Appendable, java.lang.String, java.util.Set):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    CodeWriter(java.lang.Appendable r4, java.lang.String r5, java.util.Map<java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName> r6, java.util.Set<java.lang.String> r7) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>()
            r0 = 0
            r3.javadoc = r0
            r3.comment = r0
            java.lang.String r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.NO_PACKAGE
            r3.packageName = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r3.typeSpecStack = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r3.importableTypes = r1
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            r3.referencedNames = r1
            r1 = -1
            r3.statementLine = r1
            com.bumptech.glide.repackaged.com.squareup.javapoet.LineWrapper r1 = new com.bumptech.glide.repackaged.com.squareup.javapoet.LineWrapper
            r2 = 100
            r1.<init>(r4, r5, r2)
            r3.out = r1
            java.lang.String r4 = "indent == null"
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.Object r4 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkNotNull(r5, r4, r1)
            java.lang.String r4 = (java.lang.String) r4
            r3.indent = r4
            java.lang.String r4 = "importedTypes == null"
            java.lang.Object[] r5 = new java.lang.Object[r0]
            java.lang.Object r4 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkNotNull(r6, r4, r5)
            java.util.Map r4 = (java.util.Map) r4
            r3.importedTypes = r4
            java.lang.String r4 = "staticImports == null"
            java.lang.Object[] r5 = new java.lang.Object[r0]
            java.lang.Object r4 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkNotNull(r7, r4, r5)
            java.util.Set r4 = (java.util.Set) r4
            r3.staticImports = r4
            java.util.LinkedHashSet r4 = new java.util.LinkedHashSet
            r4.<init>()
            r3.staticImportClassNames = r4
            java.util.Iterator r4 = r7.iterator()
        L61:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L7d
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            java.util.Set<java.lang.String> r6 = r3.staticImportClassNames
            r7 = 46
            int r7 = r5.lastIndexOf(r7)
            java.lang.String r5 = r5.substring(r0, r7)
            r6.add(r5)
            goto L61
        L7d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.<init>(java.lang.Appendable, java.lang.String, java.util.Map, java.util.Set):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.Map<java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName> importedTypes() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName> r0 = r1.importedTypes
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.importedTypes():java.util.Map");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter indent() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter r0 = r1.indent(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.indent():com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter indent(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.indentLevel
            int r0 = r0 + r2
            r1.indentLevel = r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.indent(int):com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter unindent() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter r0 = r1.unindent(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.unindent():com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter unindent(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.indentLevel
            int r0 = r0 - r4
            if (r0 < 0) goto Lc
            r0 = 1
            goto Ld
        Lc:
            r0 = 0
        Ld:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            int r2 = r3.indentLevel
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            java.lang.String r2 = "cannot unindent %s from %s"
            com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkArgument(r0, r2, r1)
            int r0 = r3.indentLevel
            int r0 = r0 - r4
            r3.indentLevel = r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.unindent(int):com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter pushPackage(java.lang.String r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r4.packageName
            java.lang.String r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.NO_PACKAGE
            r2 = 0
            if (r0 != r1) goto Le
            r1 = 1
            goto Lf
        Le:
            r1 = r2
        Lf:
            java.lang.String r3 = "package already set: %s"
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkState(r1, r3, r0)
            java.lang.String r0 = "packageName == null"
            java.lang.Object[] r1 = new java.lang.Object[r2]
            java.lang.Object r5 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkNotNull(r5, r0, r1)
            java.lang.String r5 = (java.lang.String) r5
            r4.packageName = r5
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.pushPackage(java.lang.String):com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter popPackage() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r4.packageName
            java.lang.String r1 = com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.NO_PACKAGE
            if (r0 == r1) goto Ld
            r2 = 1
            goto Le
        Ld:
            r2 = 0
        Le:
            java.lang.String r3 = "package already set: %s"
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkState(r2, r3, r0)
            r4.packageName = r1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.popPackage():com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter pushType(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec> r0 = r1.typeSpecStack
            r0.add(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.pushType(com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec):com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter popType() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec> r0 = r2.typeSpecStack
            int r1 = r0.size()
            int r1 = r1 + (-1)
            r0.remove(r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.popType():com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void emitComment(com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r2) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1.trailingNewline = r0
            r1.comment = r0
            r0 = 0
            r1.emit(r2)     // Catch: java.lang.Throwable -> L16
            java.lang.String r2 = "\n"
            r1.emit(r2)     // Catch: java.lang.Throwable -> L16
            r1.comment = r0
            return
        L16:
            r2 = move-exception
            r1.comment = r0
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.emitComment(com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void emitJavadoc(com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r2) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto Lc
            return
        Lc:
            java.lang.String r0 = "/**\n"
            r1.emit(r0)
            r0 = 1
            r1.javadoc = r0
            r0 = 0
            r1.emit(r2)     // Catch: java.lang.Throwable -> L20
            r1.javadoc = r0
        */
        //  java.lang.String r2 = " */\n"
        /*
            r1.emit(r2)
            return
        L20:
            r2 = move-exception
            r1.javadoc = r0
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.emitJavadoc(com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void emitAnnotations(java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec> r2, boolean r3) throws java.io.IOException {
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
            if (r0 == 0) goto L23
            java.lang.Object r0 = r2.next()
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec r0 = (com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec) r0
            r0.emit(r1, r3)
            if (r3 == 0) goto L1d
            java.lang.String r0 = " "
            goto L1f
        L1d:
            java.lang.String r0 = "\n"
        L1f:
            r1.emit(r0)
            goto L9
        L23:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.emitAnnotations(java.util.List, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void emitModifiers(java.util.Set<javax.lang.model.element.Modifier> r3, java.util.Set<javax.lang.model.element.Modifier> r4) throws java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto Lc
            return
        Lc:
            java.util.EnumSet r3 = java.util.EnumSet.copyOf(r3)
            java.util.Iterator r3 = r3.iterator()
        L14:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L3a
            java.lang.Object r0 = r3.next()
            javax.lang.model.element.Modifier r0 = (javax.lang.model.element.Modifier) r0
            boolean r1 = r4.contains(r0)
            if (r1 == 0) goto L27
            goto L14
        L27:
            java.lang.String r0 = r0.name()
            java.util.Locale r1 = java.util.Locale.US
            java.lang.String r0 = r0.toLowerCase(r1)
            r2.emitAndIndent(r0)
            java.lang.String r0 = " "
            r2.emitAndIndent(r0)
            goto L14
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.emitModifiers(java.util.Set, java.util.Set):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void emitModifiers(java.util.Set<javax.lang.model.element.Modifier> r2) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set r0 = java.util.Collections.emptySet()
            r1.emitModifiers(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.emitModifiers(java.util.Set):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void emitTypeVariables(java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName> r6) throws java.io.IOException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto Lc
            return
        Lc:
            java.lang.String r0 = "<"
            r5.emit(r0)
            java.util.Iterator r6 = r6.iterator()
            r0 = 1
            r1 = r0
        L17:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L5b
            java.lang.Object r2 = r6.next()
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName r2 = (com.bumptech.glide.repackaged.com.squareup.javapoet.TypeVariableName) r2
            if (r1 != 0) goto L2a
            java.lang.String r1 = ", "
            r5.emit(r1)
        L2a:
            java.lang.String r1 = r2.name
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r3 = "$L"
            r5.emit(r3, r1)
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName> r1 = r2.bounds
            java.util.Iterator r1 = r1.iterator()
            r2 = r0
        L3c:
            boolean r3 = r1.hasNext()
            r4 = 0
            if (r3 == 0) goto L59
            java.lang.Object r3 = r1.next()
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName r3 = (com.bumptech.glide.repackaged.com.squareup.javapoet.TypeName) r3
            if (r2 == 0) goto L4e
            java.lang.String r2 = " extends $T"
            goto L50
        L4e:
            java.lang.String r2 = " & $T"
        L50:
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            r5.emit(r2, r3)
            r2 = r4
            goto L3c
        L59:
            r1 = r4
            goto L17
        L5b:
            java.lang.String r6 = ">"
            r5.emit(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.emitTypeVariables(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter emit(java.lang.String r2) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter r2 = r1.emitAndIndent(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.emit(java.lang.String):com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter emit(java.lang.String r2, java.lang.Object... r3) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r2 = com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock.of(r2, r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter r2 = r1.emit(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.emit(java.lang.String, java.lang.Object[]):com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter emit(com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r12) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.emit(com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock):com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter emitWrappingSpace() throws java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.squareup.javapoet.LineWrapper r0 = r2.out
            int r1 = r2.indentLevel
            int r1 = r1 + 2
            r0.wrappingSpace(r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.emitWrappingSpace():com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String extractMemberName(java.lang.String r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            char r1 = r4.charAt(r0)
            boolean r1 = java.lang.Character.isJavaIdentifierStart(r1)
            java.lang.String r2 = "not an identifier: %s"
            java.lang.Object[] r3 = new java.lang.Object[]{r4}
            com.bumptech.glide.repackaged.com.squareup.javapoet.Util.checkArgument(r1, r2, r3)
            r1 = 1
            r2 = r1
        L19:
            int r3 = r4.length()
            if (r2 > r3) goto L32
            java.lang.String r3 = r4.substring(r0, r2)
            boolean r3 = javax.lang.model.SourceVersion.isIdentifier(r3)
            if (r3 != 0) goto L2f
            int r2 = r2 - r1
            java.lang.String r4 = r4.substring(r0, r2)
            return r4
        L2f:
            int r2 = r2 + 1
            goto L19
        L32:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.extractMemberName(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean emitStaticImportMember(java.lang.String r5, java.lang.String r6) throws java.io.IOException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            java.lang.String r6 = r6.substring(r0)
            boolean r1 = r6.isEmpty()
            r2 = 0
            if (r1 == 0) goto L12
            return r2
        L12:
            char r1 = r6.charAt(r2)
            boolean r1 = java.lang.Character.isJavaIdentifierStart(r1)
            if (r1 != 0) goto L1d
            return r2
        L1d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r3 = "."
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r3 = extractMemberName(r6)
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.StringBuilder r5 = r3.append(r5)
            java.lang.String r3 = ".*"
            java.lang.StringBuilder r5 = r5.append(r3)
            java.lang.String r5 = r5.toString()
            java.util.Set<java.lang.String> r3 = r4.staticImports
            boolean r1 = r3.contains(r1)
            if (r1 != 0) goto L5d
            java.util.Set<java.lang.String> r1 = r4.staticImports
            boolean r5 = r1.contains(r5)
            if (r5 == 0) goto L5c
            goto L5d
        L5c:
            return r2
        L5d:
            r4.emitAndIndent(r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.emitStaticImportMember(java.lang.String, java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void emitLiteral(java.lang.Object r3) throws java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3 instanceof com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec
            if (r0 == 0) goto L14
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r3 = (com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec) r3
            r0 = 0
            java.util.Set r1 = java.util.Collections.emptySet()
            r3.emit(r2, r0, r1)
            goto L30
        L14:
            boolean r0 = r3 instanceof com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec
            if (r0 == 0) goto L1f
            com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec r3 = (com.bumptech.glide.repackaged.com.squareup.javapoet.AnnotationSpec) r3
            r0 = 1
            r3.emit(r2, r0)
            goto L30
        L1f:
            boolean r0 = r3 instanceof com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock
            if (r0 == 0) goto L29
            com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock r3 = (com.bumptech.glide.repackaged.com.squareup.javapoet.CodeBlock) r3
            r2.emit(r3)
            goto L30
        L29:
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r2.emitAndIndent(r3)
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.emitLiteral(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.lang.String lookupName(com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r7
            r2 = r0
        L8:
            java.lang.String r3 = "."
            if (r1 == 0) goto L44
            java.lang.String r2 = r1.simpleName()
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r2 = r6.resolve(r2)
            r4 = 1
            if (r2 == 0) goto L19
            r5 = r4
            goto L1a
        L19:
            r5 = r0
        L1a:
            boolean r2 = java.util.Objects.equals(r2, r1)
            if (r2 == 0) goto L3e
            java.util.List r0 = r1.simpleNames()
            int r0 = r0.size()
            int r0 = r0 - r4
            java.util.List r1 = r7.simpleNames()
            java.util.List r7 = r7.simpleNames()
            int r7 = r7.size()
            java.util.List r7 = r1.subList(r0, r7)
            java.lang.String r7 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.join(r3, r7)
            return r7
        L3e:
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = r1.enclosingClassName()
            r2 = r5
            goto L8
        L44:
            if (r2 == 0) goto L49
            java.lang.String r7 = r7.canonicalName
            return r7
        L49:
            java.lang.String r0 = r6.packageName
            java.lang.String r1 = r7.packageName()
            boolean r0 = java.util.Objects.equals(r0, r1)
            if (r0 == 0) goto L6b
            java.util.Set<java.lang.String> r0 = r6.referencedNames
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r1 = r7.topLevelClassName()
            java.lang.String r1 = r1.simpleName()
            r0.add(r1)
            java.util.List r7 = r7.simpleNames()
            java.lang.String r7 = com.bumptech.glide.repackaged.com.squareup.javapoet.Util.join(r3, r7)
            return r7
        L6b:
            boolean r0 = r6.javadoc
            if (r0 != 0) goto L72
            r6.importableType(r7)
        L72:
            java.lang.String r7 = r7.canonicalName
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.lookupName(com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void importableType(com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r3.packageName()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L10
            return
        L10:
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r3 = r3.topLevelClassName()
            java.lang.String r0 = r3.simpleName()
            java.util.Map<java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName> r1 = r2.importableTypes
            java.lang.Object r3 = r1.put(r0, r3)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r3 = (com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName) r3
            if (r3 == 0) goto L27
            java.util.Map<java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName> r1 = r2.importableTypes
            r1.put(r0, r3)
        L27:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.importableType(com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName resolve(java.lang.String r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec> r0 = r3.typeSpecStack
            int r0 = r0.size()
            int r0 = r0 + (-1)
        Ld:
            if (r0 < 0) goto L39
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec> r1 = r3.typeSpecStack
            java.lang.Object r1 = r1.get(r0)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r1 = (com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec) r1
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec> r1 = r1.typeSpecs
            java.util.Iterator r1 = r1.iterator()
        L1d:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L36
            java.lang.Object r2 = r1.next()
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r2 = (com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec) r2
            java.lang.String r2 = r2.name
            boolean r2 = java.util.Objects.equals(r2, r4)
            if (r2 == 0) goto L1d
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r4 = r3.stackClassName(r0, r4)
            return r4
        L36:
            int r0 = r0 + (-1)
            goto Ld
        L39:
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec> r0 = r3.typeSpecStack
            int r0 = r0.size()
            if (r0 <= 0) goto L5b
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec> r0 = r3.typeSpecStack
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r0 = (com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec) r0
            java.lang.String r0 = r0.name
            boolean r0 = java.util.Objects.equals(r0, r4)
            if (r0 == 0) goto L5b
            java.lang.String r0 = r3.packageName
            java.lang.String[] r1 = new java.lang.String[r1]
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r4 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r0, r4, r1)
            return r4
        L5b:
            java.util.Map<java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName> r0 = r3.importedTypes
            java.lang.Object r4 = r0.get(r4)
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r4 = (com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName) r4
            if (r4 == 0) goto L66
            return r4
        L66:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.resolve(java.lang.String):com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName stackClassName(int r4, java.lang.String r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r3.packageName
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec> r1 = r3.typeSpecStack
            r2 = 0
            java.lang.Object r1 = r1.get(r2)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r1 = (com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec) r1
            java.lang.String r1 = r1.name
            java.lang.String[] r2 = new java.lang.String[r2]
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName.get(r0, r1, r2)
            r1 = 1
        L19:
            if (r1 > r4) goto L2c
            java.util.List<com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec> r2 = r3.typeSpecStack
            java.lang.Object r2 = r2.get(r1)
            com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec r2 = (com.bumptech.glide.repackaged.com.squareup.javapoet.TypeSpec) r2
            java.lang.String r2 = r2.name
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r0 = r0.nestedClass(r2)
            int r1 = r1 + 1
            goto L19
        L2c:
            com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName r4 = r0.nestedClass(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.stackClassName(int, java.lang.String):com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter emitAndIndent(java.lang.String r10) throws java.io.IOException {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "\n"
            r1 = -1
            java.lang.String[] r10 = r10.split(r0, r1)
            int r2 = r10.length
            r3 = 1
            r4 = 0
            r6 = r3
            r5 = r4
        L11:
            if (r5 >= r2) goto L7a
            r7 = r10[r5]
            if (r6 != 0) goto L4a
            boolean r6 = r9.javadoc
            if (r6 != 0) goto L1f
            boolean r6 = r9.comment
            if (r6 == 0) goto L34
        L1f:
            boolean r6 = r9.trailingNewline
            if (r6 == 0) goto L34
            r9.emitIndentation()
            com.bumptech.glide.repackaged.com.squareup.javapoet.LineWrapper r6 = r9.out
            boolean r8 = r9.javadoc
            if (r8 == 0) goto L2f
            java.lang.String r8 = " *"
            goto L31
        L2f:
            java.lang.String r8 = "//"
        L31:
            r6.append(r8)
        L34:
            com.bumptech.glide.repackaged.com.squareup.javapoet.LineWrapper r6 = r9.out
            r6.append(r0)
            r9.trailingNewline = r3
            int r6 = r9.statementLine
            if (r6 == r1) goto L4a
            if (r6 != 0) goto L45
            r6 = 2
            r9.indent(r6)
        L45:
            int r6 = r9.statementLine
            int r6 = r6 + r3
            r9.statementLine = r6
        L4a:
            boolean r6 = r7.isEmpty()
            if (r6 == 0) goto L51
            goto L76
        L51:
            boolean r6 = r9.trailingNewline
            if (r6 == 0) goto L6f
            r9.emitIndentation()
            boolean r6 = r9.javadoc
            if (r6 == 0) goto L64
            com.bumptech.glide.repackaged.com.squareup.javapoet.LineWrapper r6 = r9.out
            java.lang.String r8 = " * "
            r6.append(r8)
            goto L6f
        L64:
            boolean r6 = r9.comment
            if (r6 == 0) goto L6f
            com.bumptech.glide.repackaged.com.squareup.javapoet.LineWrapper r6 = r9.out
            java.lang.String r8 = "// "
            r6.append(r8)
        L6f:
            com.bumptech.glide.repackaged.com.squareup.javapoet.LineWrapper r6 = r9.out
            r6.append(r7)
            r9.trailingNewline = r4
        L76:
            int r5 = r5 + 1
            r6 = r4
            goto L11
        L7a:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.emitAndIndent(java.lang.String):com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void emitIndentation() throws java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            int r1 = r3.indentLevel
            if (r0 >= r1) goto L14
            com.bumptech.glide.repackaged.com.squareup.javapoet.LineWrapper r1 = r3.out
            java.lang.String r2 = r3.indent
            r1.append(r2)
            int r0 = r0 + 1
            goto L6
        L14:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.emitIndentation():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.util.Map<java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName> suggestedImports() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            java.util.Map<java.lang.String, com.bumptech.glide.repackaged.com.squareup.javapoet.ClassName> r1 = r3.importableTypes
            r0.<init>(r1)
            java.util.Set r1 = r0.keySet()
            java.util.Set<java.lang.String> r2 = r3.referencedNames
            r1.removeAll(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.squareup.javapoet.CodeWriter.suggestedImports():java.util.Map");
    }
}
