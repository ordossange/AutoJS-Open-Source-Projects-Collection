package com.google.firebase.database.core;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ValidationPath {
    public static final int MAX_PATH_DEPTH = 32;
    public static final int MAX_PATH_LENGTH_BYTES = 768;
    private int byteLength;
    private final List<String> parts;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private ValidationPath(com.google.firebase.database.core.Path r4) throws com.google.firebase.database.DatabaseException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.parts = r0
            r0 = 0
            r3.byteLength = r0
            java.util.Iterator r4 = r4.iterator()
        L16:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L2c
            java.lang.Object r1 = r4.next()
            com.google.firebase.database.snapshot.ChildKey r1 = (com.google.firebase.database.snapshot.ChildKey) r1
            java.util.List<java.lang.String> r2 = r3.parts
            java.lang.String r1 = r1.asString()
            r2.add(r1)
            goto L16
        L2c:
            java.util.List<java.lang.String> r4 = r3.parts
            int r4 = r4.size()
            r1 = 1
            int r4 = java.lang.Math.max(r1, r4)
            r3.byteLength = r4
        L39:
            java.util.List<java.lang.String> r4 = r3.parts
            int r4 = r4.size()
            if (r0 >= r4) goto L55
            int r4 = r3.byteLength
            java.util.List<java.lang.String> r1 = r3.parts
            java.lang.Object r1 = r1.get(r0)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = utf8Bytes(r1)
            int r4 = r4 + r1
            r3.byteLength = r4
            int r0 = r0 + 1
            goto L39
        L55:
            r3.checkValid()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ValidationPath.<init>(com.google.firebase.database.core.Path):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void validateWithObject(com.google.firebase.database.core.Path r1, java.lang.Object r2) throws com.google.firebase.database.DatabaseException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.ValidationPath r0 = new com.google.firebase.database.core.ValidationPath
            r0.<init>(r1)
            r0.withObject(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ValidationPath.validateWithObject(com.google.firebase.database.core.Path, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void withObject(java.lang.Object r4) throws com.google.firebase.database.DatabaseException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4 instanceof java.util.Map
            if (r0 == 0) goto L37
            java.util.Map r4 = (java.util.Map) r4
            java.util.Set r0 = r4.keySet()
            java.util.Iterator r0 = r0.iterator()
        L13:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L36
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "."
            boolean r2 = r1.startsWith(r2)
            if (r2 == 0) goto L28
            goto L13
        L28:
            r3.push(r1)
            java.lang.Object r1 = r4.get(r1)
            r3.withObject(r1)
            r3.pop()
            goto L13
        L36:
            return
        L37:
            boolean r0 = r4 instanceof java.util.List
            if (r0 == 0) goto L58
            java.util.List r4 = (java.util.List) r4
            r0 = 0
        L3e:
            int r1 = r4.size()
            if (r0 >= r1) goto L58
            java.lang.String r1 = java.lang.Integer.toString(r0)
            r3.push(r1)
            java.lang.Object r1 = r4.get(r0)
            r3.withObject(r1)
            r3.pop()
            int r0 = r0 + 1
            goto L3e
        L58:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ValidationPath.withObject(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void push(java.lang.String r2) throws com.google.firebase.database.DatabaseException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<java.lang.String> r0 = r1.parts
            int r0 = r0.size()
            if (r0 <= 0) goto L13
            int r0 = r1.byteLength
            int r0 = r0 + 1
            r1.byteLength = r0
        L13:
            java.util.List<java.lang.String> r0 = r1.parts
            r0.add(r2)
            int r0 = r1.byteLength
            int r2 = utf8Bytes(r2)
            int r0 = r0 + r2
            r1.byteLength = r0
            r1.checkValid()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ValidationPath.push(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.String pop() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<java.lang.String> r0 = r3.parts
            int r1 = r0.size()
            int r1 = r1 + (-1)
            java.lang.Object r0 = r0.remove(r1)
            java.lang.String r0 = (java.lang.String) r0
            int r1 = r3.byteLength
            int r2 = utf8Bytes(r0)
            int r1 = r1 - r2
            r3.byteLength = r1
            java.util.List<java.lang.String> r1 = r3.parts
            int r1 = r1.size()
            if (r1 <= 0) goto L2a
            int r1 = r3.byteLength
            int r1 = r1 + (-1)
            r3.byteLength = r1
        L2a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ValidationPath.pop():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void checkValid() throws com.google.firebase.database.DatabaseException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.byteLength
            r1 = 768(0x300, float:1.076E-42)
            if (r0 > r1) goto L2f
            java.util.List<java.lang.String> r0 = r3.parts
            int r0 = r0.size()
            r1 = 32
            if (r0 > r1) goto L16
            return
        L16:
            com.google.firebase.database.DatabaseException r0 = new com.google.firebase.database.DatabaseException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Path specified exceeds the maximum depth that can be written (32) or object contains a cycle "
            r1.<init>(r2)
            java.lang.String r2 = r3.toErrorString()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L2f:
            com.google.firebase.database.DatabaseException r0 = new com.google.firebase.database.DatabaseException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Data has a key path longer than 768 bytes ("
            r1.<init>(r2)
            int r2 = r3.byteLength
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ")."
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ValidationPath.checkValid():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.String toErrorString() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<java.lang.String> r0 = r3.parts
            int r0 = r0.size()
            if (r0 != 0) goto L10
            java.lang.String r0 = ""
            return r0
        L10:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "in path '"
            r0.<init>(r1)
            java.lang.String r1 = "/"
            java.util.List<java.lang.String> r2 = r3.parts
            java.lang.String r1 = joinStringList(r1, r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "'"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ValidationPath.toErrorString():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String joinStringList(java.lang.String r3, java.util.List<java.lang.String> r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
        Lb:
            int r2 = r4.size()
            if (r1 >= r2) goto L22
            if (r1 <= 0) goto L16
            r0.append(r3)
        L16:
            java.lang.Object r2 = r4.get(r1)
            java.lang.String r2 = (java.lang.String) r2
            r0.append(r2)
            int r1 = r1 + 1
            goto Lb
        L22:
            java.lang.String r3 = r0.toString()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ValidationPath.joinStringList(java.lang.String, java.util.List):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int utf8Bytes(java.lang.CharSequence r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.length()
            r1 = 0
            r2 = r1
        Lb:
            if (r1 >= r0) goto L2f
            char r3 = r5.charAt(r1)
            r4 = 127(0x7f, float:1.78E-43)
            if (r3 > r4) goto L18
            int r2 = r2 + 1
            goto L2c
        L18:
            r4 = 2047(0x7ff, float:2.868E-42)
            if (r3 > r4) goto L1f
            int r2 = r2 + 2
            goto L2c
        L1f:
            boolean r3 = java.lang.Character.isHighSurrogate(r3)
            if (r3 == 0) goto L2a
            int r2 = r2 + 4
            int r1 = r1 + 1
            goto L2c
        L2a:
            int r2 = r2 + 3
        L2c:
            int r1 = r1 + 1
            goto Lb
        L2f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ValidationPath.utf8Bytes(java.lang.CharSequence):int");
    }
}
