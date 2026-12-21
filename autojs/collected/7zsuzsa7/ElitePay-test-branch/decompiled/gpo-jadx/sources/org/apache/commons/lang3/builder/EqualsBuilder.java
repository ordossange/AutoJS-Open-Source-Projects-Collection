package org.apache.commons.lang3.builder;

import java.util.List;
import java.util.Set;
import org.apache.commons.lang3.tuple.Pair;

/* JADX INFO: loaded from: classes2.dex */
public class EqualsBuilder implements Builder<Boolean> {
    private static final ThreadLocal<Set<Pair<IDKey, IDKey>>> REGISTRY;
    private List<Class<?>> bypassReflectionClasses;
    private String[] excludeFields;
    private boolean isEquals;
    private Class<?> reflectUpToClass;
    private boolean testRecursive;
    private boolean testTransients;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.apache.commons.lang3.builder.Builder
    public /* bridge */ /* synthetic */ java.lang.Boolean build() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Boolean r0 = r1.build()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.build():java.lang.Object");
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
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            org.apache.commons.lang3.builder.EqualsBuilder.REGISTRY = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.util.Set<org.apache.commons.lang3.tuple.Pair<org.apache.commons.lang3.builder.IDKey, org.apache.commons.lang3.builder.IDKey>> getRegistry() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.ThreadLocal<java.util.Set<org.apache.commons.lang3.tuple.Pair<org.apache.commons.lang3.builder.IDKey, org.apache.commons.lang3.builder.IDKey>>> r0 = org.apache.commons.lang3.builder.EqualsBuilder.REGISTRY
            java.lang.Object r0 = r0.get()
            java.util.Set r0 = (java.util.Set) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.getRegistry():java.util.Set");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static org.apache.commons.lang3.tuple.Pair<org.apache.commons.lang3.builder.IDKey, org.apache.commons.lang3.builder.IDKey> getRegisterPair(java.lang.Object r1, java.lang.Object r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.apache.commons.lang3.builder.IDKey r0 = new org.apache.commons.lang3.builder.IDKey
            r0.<init>(r1)
            org.apache.commons.lang3.builder.IDKey r1 = new org.apache.commons.lang3.builder.IDKey
            r1.<init>(r2)
            org.apache.commons.lang3.tuple.Pair r1 = org.apache.commons.lang3.tuple.Pair.of(r0, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.getRegisterPair(java.lang.Object, java.lang.Object):org.apache.commons.lang3.tuple.Pair");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean isRegistered(java.lang.Object r2, java.lang.Object r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set r0 = getRegistry()
            org.apache.commons.lang3.tuple.Pair r2 = getRegisterPair(r2, r3)
            java.lang.Object r3 = r2.getRight()
            java.lang.Object r1 = r2.getLeft()
            org.apache.commons.lang3.tuple.Pair r3 = org.apache.commons.lang3.tuple.Pair.of(r3, r1)
            if (r0 == 0) goto L29
            boolean r2 = r0.contains(r2)
            if (r2 != 0) goto L27
            boolean r2 = r0.contains(r3)
            if (r2 == 0) goto L29
        L27:
            r2 = 1
            goto L2a
        L29:
            r2 = 0
        L2a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.isRegistered(java.lang.Object, java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void register(java.lang.Object r2, java.lang.Object r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set r0 = getRegistry()
            if (r0 != 0) goto L15
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.lang.ThreadLocal<java.util.Set<org.apache.commons.lang3.tuple.Pair<org.apache.commons.lang3.builder.IDKey, org.apache.commons.lang3.builder.IDKey>>> r1 = org.apache.commons.lang3.builder.EqualsBuilder.REGISTRY
            r1.set(r0)
        L15:
            org.apache.commons.lang3.tuple.Pair r2 = getRegisterPair(r2, r3)
            r0.add(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.register(java.lang.Object, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void unregister(java.lang.Object r1, java.lang.Object r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set r0 = getRegistry()
            if (r0 == 0) goto L1d
            org.apache.commons.lang3.tuple.Pair r1 = getRegisterPair(r1, r2)
            r0.remove(r1)
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L1d
            java.lang.ThreadLocal<java.util.Set<org.apache.commons.lang3.tuple.Pair<org.apache.commons.lang3.builder.IDKey, org.apache.commons.lang3.builder.IDKey>>> r1 = org.apache.commons.lang3.builder.EqualsBuilder.REGISTRY
            r1.remove()
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.unregister(java.lang.Object, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public EqualsBuilder() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            r0 = 1
            r2.isEquals = r0
            r0 = 0
            r2.testTransients = r0
            r2.testRecursive = r0
            r0 = 0
            r2.reflectUpToClass = r0
            r2.excludeFields = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.bypassReflectionClasses = r0
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            r0.add(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.EqualsBuilder setTestTransients(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.testTransients = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.setTestTransients(boolean):org.apache.commons.lang3.builder.EqualsBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.EqualsBuilder setTestRecursive(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.testRecursive = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.setTestRecursive(boolean):org.apache.commons.lang3.builder.EqualsBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.EqualsBuilder setBypassReflectionClasses(java.util.List<java.lang.Class<?>> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.bypassReflectionClasses = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.setBypassReflectionClasses(java.util.List):org.apache.commons.lang3.builder.EqualsBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.EqualsBuilder setReflectUpToClass(java.lang.Class<?> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.reflectUpToClass = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.setReflectUpToClass(java.lang.Class):org.apache.commons.lang3.builder.EqualsBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.EqualsBuilder setExcludeFields(java.lang.String... r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.excludeFields = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.setExcludeFields(java.lang.String[]):org.apache.commons.lang3.builder.EqualsBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean reflectionEquals(java.lang.Object r1, java.lang.Object r2, java.util.Collection<java.lang.String> r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String[] r3 = org.apache.commons.lang3.builder.ReflectionToStringBuilder.toNoNullStringArray(r3)
            boolean r1 = reflectionEquals(r1, r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.reflectionEquals(java.lang.Object, java.lang.Object, java.util.Collection):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean reflectionEquals(java.lang.Object r2, java.lang.Object r3, java.lang.String... r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = 0
            boolean r2 = reflectionEquals(r2, r3, r0, r1, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.reflectionEquals(java.lang.Object, java.lang.Object, java.lang.String[]):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean reflectionEquals(java.lang.Object r2, java.lang.Object r3, boolean r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]
            r1 = 0
            boolean r2 = reflectionEquals(r2, r3, r4, r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.reflectionEquals(java.lang.Object, java.lang.Object, boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean reflectionEquals(java.lang.Object r6, java.lang.Object r7, boolean r8, java.lang.Class<?> r9, java.lang.String... r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r5 = r10
            boolean r6 = reflectionEquals(r0, r1, r2, r3, r4, r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.reflectionEquals(java.lang.Object, java.lang.Object, boolean, java.lang.Class, java.lang.String[]):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean reflectionEquals(java.lang.Object r1, java.lang.Object r2, boolean r3, java.lang.Class<?> r4, boolean r5, java.lang.String... r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r1 != r2) goto L9
            r1 = 1
            return r1
        L9:
            if (r1 == 0) goto L2c
            if (r2 != 0) goto Le
            goto L2c
        Le:
            org.apache.commons.lang3.builder.EqualsBuilder r0 = new org.apache.commons.lang3.builder.EqualsBuilder
            r0.<init>()
            org.apache.commons.lang3.builder.EqualsBuilder r6 = r0.setExcludeFields(r6)
            org.apache.commons.lang3.builder.EqualsBuilder r4 = r6.setReflectUpToClass(r4)
            org.apache.commons.lang3.builder.EqualsBuilder r3 = r4.setTestTransients(r3)
            org.apache.commons.lang3.builder.EqualsBuilder r3 = r3.setTestRecursive(r5)
            org.apache.commons.lang3.builder.EqualsBuilder r1 = r3.reflectionAppend(r1, r2)
            boolean r1 = r1.isEquals()
            return r1
        L2c:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.reflectionEquals(java.lang.Object, java.lang.Object, boolean, java.lang.Class, boolean, java.lang.String[]):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.EqualsBuilder reflectionAppend(java.lang.Object r6, java.lang.Object r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5.isEquals
            if (r0 != 0) goto La
            return r5
        La:
            if (r6 != r7) goto Ld
            return r5
        Ld:
            r0 = 0
            if (r6 == 0) goto L76
            if (r7 != 0) goto L13
            goto L76
        L13:
            java.lang.Class r1 = r6.getClass()
            java.lang.Class r2 = r7.getClass()
            boolean r3 = r1.isInstance(r7)
            if (r3 == 0) goto L28
            boolean r3 = r2.isInstance(r6)
            if (r3 != 0) goto L34
            goto L36
        L28:
            boolean r3 = r2.isInstance(r6)
            if (r3 == 0) goto L73
            boolean r3 = r1.isInstance(r7)
            if (r3 != 0) goto L36
        L34:
            r3 = r1
            goto L37
        L36:
            r3 = r2
        L37:
            boolean r4 = r3.isArray()     // Catch: java.lang.IllegalArgumentException -> L70
            if (r4 == 0) goto L41
            r5.append(r6, r7)     // Catch: java.lang.IllegalArgumentException -> L70
            goto L6f
        L41:
            java.util.List<java.lang.Class<?>> r4 = r5.bypassReflectionClasses     // Catch: java.lang.IllegalArgumentException -> L70
            if (r4 == 0) goto L5a
            boolean r1 = r4.contains(r1)     // Catch: java.lang.IllegalArgumentException -> L70
            if (r1 != 0) goto L53
            java.util.List<java.lang.Class<?>> r1 = r5.bypassReflectionClasses     // Catch: java.lang.IllegalArgumentException -> L70
            boolean r1 = r1.contains(r2)     // Catch: java.lang.IllegalArgumentException -> L70
            if (r1 == 0) goto L5a
        L53:
            boolean r6 = r6.equals(r7)     // Catch: java.lang.IllegalArgumentException -> L70
            r5.isEquals = r6     // Catch: java.lang.IllegalArgumentException -> L70
            goto L6f
        L5a:
            r5.reflectionAppend(r6, r7, r3)     // Catch: java.lang.IllegalArgumentException -> L70
        L5d:
            java.lang.Class r1 = r3.getSuperclass()     // Catch: java.lang.IllegalArgumentException -> L70
            if (r1 == 0) goto L6f
            java.lang.Class<?> r1 = r5.reflectUpToClass     // Catch: java.lang.IllegalArgumentException -> L70
            if (r3 == r1) goto L6f
            java.lang.Class r3 = r3.getSuperclass()     // Catch: java.lang.IllegalArgumentException -> L70
            r5.reflectionAppend(r6, r7, r3)     // Catch: java.lang.IllegalArgumentException -> L70
            goto L5d
        L6f:
            return r5
        L70:
            r5.isEquals = r0
            return r5
        L73:
            r5.isEquals = r0
            return r5
        L76:
            r5.isEquals = r0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.reflectionAppend(java.lang.Object, java.lang.Object):org.apache.commons.lang3.builder.EqualsBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void reflectionAppend(java.lang.Object r5, java.lang.Object r6, java.lang.Class<?> r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = isRegistered(r5, r6)
            if (r0 == 0) goto Lc
            return
        Lc:
            register(r5, r6)     // Catch: java.lang.Throwable -> L74
            java.lang.reflect.Field[] r7 = r7.getDeclaredFields()     // Catch: java.lang.Throwable -> L74
            r0 = 1
            java.lang.reflect.AccessibleObject.setAccessible(r7, r0)     // Catch: java.lang.Throwable -> L74
            r0 = 0
        L18:
            int r1 = r7.length     // Catch: java.lang.Throwable -> L74
            if (r0 >= r1) goto L70
            boolean r1 = r4.isEquals     // Catch: java.lang.Throwable -> L74
            if (r1 == 0) goto L70
            r1 = r7[r0]     // Catch: java.lang.Throwable -> L74
            java.lang.String[] r2 = r4.excludeFields     // Catch: java.lang.Throwable -> L74
            java.lang.String r3 = r1.getName()     // Catch: java.lang.Throwable -> L74
            boolean r2 = org.apache.commons.lang3.ArrayUtils.contains(r2, r3)     // Catch: java.lang.Throwable -> L74
            if (r2 != 0) goto L6d
            java.lang.String r2 = r1.getName()     // Catch: java.lang.Throwable -> L74
            java.lang.String r3 = "$"
            boolean r2 = r2.contains(r3)     // Catch: java.lang.Throwable -> L74
            if (r2 != 0) goto L6d
            boolean r2 = r4.testTransients     // Catch: java.lang.Throwable -> L74
            if (r2 != 0) goto L47
            int r2 = r1.getModifiers()     // Catch: java.lang.Throwable -> L74
            boolean r2 = java.lang.reflect.Modifier.isTransient(r2)     // Catch: java.lang.Throwable -> L74
            if (r2 != 0) goto L6d
        L47:
            int r2 = r1.getModifiers()     // Catch: java.lang.Throwable -> L74
            boolean r2 = java.lang.reflect.Modifier.isStatic(r2)     // Catch: java.lang.Throwable -> L74
            if (r2 != 0) goto L6d
            java.lang.Class<org.apache.commons.lang3.builder.EqualsExclude> r2 = org.apache.commons.lang3.builder.EqualsExclude.class
            boolean r2 = r1.isAnnotationPresent(r2)     // Catch: java.lang.Throwable -> L74
            if (r2 != 0) goto L6d
            java.lang.Object r2 = r1.get(r5)     // Catch: java.lang.IllegalAccessException -> L65 java.lang.Throwable -> L74
            java.lang.Object r1 = r1.get(r6)     // Catch: java.lang.IllegalAccessException -> L65 java.lang.Throwable -> L74
            r4.append(r2, r1)     // Catch: java.lang.IllegalAccessException -> L65 java.lang.Throwable -> L74
            goto L6d
        L65:
            java.lang.InternalError r7 = new java.lang.InternalError     // Catch: java.lang.Throwable -> L74
            java.lang.String r0 = "Unexpected IllegalAccessException"
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L74
            throw r7     // Catch: java.lang.Throwable -> L74
        L6d:
            int r0 = r0 + 1
            goto L18
        L70:
            unregister(r5, r6)
            return
        L74:
            r7 = move-exception
            unregister(r5, r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.reflectionAppend(java.lang.Object, java.lang.Object, java.lang.Class):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.EqualsBuilder appendSuper(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isEquals
            if (r0 != 0) goto La
            return r1
        La:
            r1.isEquals = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.appendSuper(boolean):org.apache.commons.lang3.builder.EqualsBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.EqualsBuilder append(java.lang.Object r3, java.lang.Object r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.isEquals
            if (r0 != 0) goto La
            return r2
        La:
            if (r3 != r4) goto Ld
            return r2
        Ld:
            if (r3 == 0) goto L35
            if (r4 != 0) goto L12
            goto L35
        L12:
            java.lang.Class r0 = r3.getClass()
            boolean r1 = r0.isArray()
            if (r1 == 0) goto L20
            r2.appendArray(r3, r4)
            goto L34
        L20:
            boolean r1 = r2.testRecursive
            if (r1 == 0) goto L2e
            boolean r0 = org.apache.commons.lang3.ClassUtils.isPrimitiveOrWrapper(r0)
            if (r0 != 0) goto L2e
            r2.reflectionAppend(r3, r4)
            goto L34
        L2e:
            boolean r3 = r3.equals(r4)
            r2.isEquals = r3
        L34:
            return r2
        L35:
            r3 = 0
            r2.setEquals(r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.append(java.lang.Object, java.lang.Object):org.apache.commons.lang3.builder.EqualsBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void appendArray(java.lang.Object r3, java.lang.Object r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class r0 = r3.getClass()
            java.lang.Class r1 = r4.getClass()
            if (r0 == r1) goto L15
            r3 = 0
            r2.setEquals(r3)
            goto La2
        L15:
            boolean r0 = r3 instanceof long[]
            if (r0 == 0) goto L26
            long[] r3 = (long[]) r3
            long[] r3 = (long[]) r3
            long[] r4 = (long[]) r4
            long[] r4 = (long[]) r4
            r2.append(r3, r4)
            goto La2
        L26:
            boolean r0 = r3 instanceof int[]
            if (r0 == 0) goto L37
            int[] r3 = (int[]) r3
            int[] r3 = (int[]) r3
            int[] r4 = (int[]) r4
            int[] r4 = (int[]) r4
            r2.append(r3, r4)
            goto La2
        L37:
            boolean r0 = r3 instanceof short[]
            if (r0 == 0) goto L47
            short[] r3 = (short[]) r3
            short[] r3 = (short[]) r3
            short[] r4 = (short[]) r4
            short[] r4 = (short[]) r4
            r2.append(r3, r4)
            goto La2
        L47:
            boolean r0 = r3 instanceof char[]
            if (r0 == 0) goto L57
            char[] r3 = (char[]) r3
            char[] r3 = (char[]) r3
            char[] r4 = (char[]) r4
            char[] r4 = (char[]) r4
            r2.append(r3, r4)
            goto La2
        L57:
            boolean r0 = r3 instanceof byte[]
            if (r0 == 0) goto L67
            byte[] r3 = (byte[]) r3
            byte[] r3 = (byte[]) r3
            byte[] r4 = (byte[]) r4
            byte[] r4 = (byte[]) r4
            r2.append(r3, r4)
            goto La2
        L67:
            boolean r0 = r3 instanceof double[]
            if (r0 == 0) goto L77
            double[] r3 = (double[]) r3
            double[] r3 = (double[]) r3
            double[] r4 = (double[]) r4
            double[] r4 = (double[]) r4
            r2.append(r3, r4)
            goto La2
        L77:
            boolean r0 = r3 instanceof float[]
            if (r0 == 0) goto L87
            float[] r3 = (float[]) r3
            float[] r3 = (float[]) r3
            float[] r4 = (float[]) r4
            float[] r4 = (float[]) r4
            r2.append(r3, r4)
            goto La2
        L87:
            boolean r0 = r3 instanceof boolean[]
            if (r0 == 0) goto L97
            boolean[] r3 = (boolean[]) r3
            boolean[] r3 = (boolean[]) r3
            boolean[] r4 = (boolean[]) r4
            boolean[] r4 = (boolean[]) r4
            r2.append(r3, r4)
            goto La2
        L97:
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            r2.append(r3, r4)
        La2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.appendArray(java.lang.Object, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.EqualsBuilder append(long r2, long r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isEquals
            if (r0 != 0) goto La
            return r1
        La:
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L10
            r2 = 1
            goto L11
        L10:
            r2 = 0
        L11:
            r1.isEquals = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.append(long, long):org.apache.commons.lang3.builder.EqualsBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.EqualsBuilder append(int r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isEquals
            if (r0 != 0) goto La
            return r1
        La:
            if (r2 != r3) goto Le
            r2 = 1
            goto Lf
        Le:
            r2 = 0
        Lf:
            r1.isEquals = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.append(int, int):org.apache.commons.lang3.builder.EqualsBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.EqualsBuilder append(short r2, short r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isEquals
            if (r0 != 0) goto La
            return r1
        La:
            if (r2 != r3) goto Le
            r2 = 1
            goto Lf
        Le:
            r2 = 0
        Lf:
            r1.isEquals = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.append(short, short):org.apache.commons.lang3.builder.EqualsBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.EqualsBuilder append(char r2, char r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isEquals
            if (r0 != 0) goto La
            return r1
        La:
            if (r2 != r3) goto Le
            r2 = 1
            goto Lf
        Le:
            r2 = 0
        Lf:
            r1.isEquals = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.append(char, char):org.apache.commons.lang3.builder.EqualsBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.EqualsBuilder append(byte r2, byte r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isEquals
            if (r0 != 0) goto La
            return r1
        La:
            if (r2 != r3) goto Le
            r2 = 1
            goto Lf
        Le:
            r2 = 0
        Lf:
            r1.isEquals = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.append(byte, byte):org.apache.commons.lang3.builder.EqualsBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.EqualsBuilder append(double r2, double r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isEquals
            if (r0 != 0) goto La
            return r1
        La:
            long r2 = java.lang.Double.doubleToLongBits(r2)
            long r4 = java.lang.Double.doubleToLongBits(r4)
            org.apache.commons.lang3.builder.EqualsBuilder r2 = r1.append(r2, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.append(double, double):org.apache.commons.lang3.builder.EqualsBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.EqualsBuilder append(float r2, float r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isEquals
            if (r0 != 0) goto La
            return r1
        La:
            int r2 = java.lang.Float.floatToIntBits(r2)
            int r3 = java.lang.Float.floatToIntBits(r3)
            org.apache.commons.lang3.builder.EqualsBuilder r2 = r1.append(r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.append(float, float):org.apache.commons.lang3.builder.EqualsBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.EqualsBuilder append(boolean r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isEquals
            if (r0 != 0) goto La
            return r1
        La:
            if (r2 != r3) goto Le
            r2 = 1
            goto Lf
        Le:
            r2 = 0
        Lf:
            r1.isEquals = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.append(boolean, boolean):org.apache.commons.lang3.builder.EqualsBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.EqualsBuilder append(java.lang.Object[] r4, java.lang.Object[] r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.isEquals
            if (r0 != 0) goto La
            return r3
        La:
            if (r4 != r5) goto Ld
            return r3
        Ld:
            r0 = 0
            if (r4 == 0) goto L2d
            if (r5 != 0) goto L13
            goto L2d
        L13:
            int r1 = r4.length
            int r2 = r5.length
            if (r1 == r2) goto L1b
            r3.setEquals(r0)
            return r3
        L1b:
            int r1 = r4.length
            if (r0 >= r1) goto L2c
            boolean r1 = r3.isEquals
            if (r1 == 0) goto L2c
            r1 = r4[r0]
            r2 = r5[r0]
            r3.append(r1, r2)
            int r0 = r0 + 1
            goto L1b
        L2c:
            return r3
        L2d:
            r3.setEquals(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.append(java.lang.Object[], java.lang.Object[]):org.apache.commons.lang3.builder.EqualsBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.EqualsBuilder append(long[] r6, long[] r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5.isEquals
            if (r0 != 0) goto La
            return r5
        La:
            if (r6 != r7) goto Ld
            return r5
        Ld:
            r0 = 0
            if (r6 == 0) goto L2d
            if (r7 != 0) goto L13
            goto L2d
        L13:
            int r1 = r6.length
            int r2 = r7.length
            if (r1 == r2) goto L1b
            r5.setEquals(r0)
            return r5
        L1b:
            int r1 = r6.length
            if (r0 >= r1) goto L2c
            boolean r1 = r5.isEquals
            if (r1 == 0) goto L2c
            r1 = r6[r0]
            r3 = r7[r0]
            r5.append(r1, r3)
            int r0 = r0 + 1
            goto L1b
        L2c:
            return r5
        L2d:
            r5.setEquals(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.append(long[], long[]):org.apache.commons.lang3.builder.EqualsBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.EqualsBuilder append(int[] r4, int[] r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.isEquals
            if (r0 != 0) goto La
            return r3
        La:
            if (r4 != r5) goto Ld
            return r3
        Ld:
            r0 = 0
            if (r4 == 0) goto L2d
            if (r5 != 0) goto L13
            goto L2d
        L13:
            int r1 = r4.length
            int r2 = r5.length
            if (r1 == r2) goto L1b
            r3.setEquals(r0)
            return r3
        L1b:
            int r1 = r4.length
            if (r0 >= r1) goto L2c
            boolean r1 = r3.isEquals
            if (r1 == 0) goto L2c
            r1 = r4[r0]
            r2 = r5[r0]
            r3.append(r1, r2)
            int r0 = r0 + 1
            goto L1b
        L2c:
            return r3
        L2d:
            r3.setEquals(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.append(int[], int[]):org.apache.commons.lang3.builder.EqualsBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.EqualsBuilder append(short[] r4, short[] r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.isEquals
            if (r0 != 0) goto La
            return r3
        La:
            if (r4 != r5) goto Ld
            return r3
        Ld:
            r0 = 0
            if (r4 == 0) goto L2d
            if (r5 != 0) goto L13
            goto L2d
        L13:
            int r1 = r4.length
            int r2 = r5.length
            if (r1 == r2) goto L1b
            r3.setEquals(r0)
            return r3
        L1b:
            int r1 = r4.length
            if (r0 >= r1) goto L2c
            boolean r1 = r3.isEquals
            if (r1 == 0) goto L2c
            short r1 = r4[r0]
            short r2 = r5[r0]
            r3.append(r1, r2)
            int r0 = r0 + 1
            goto L1b
        L2c:
            return r3
        L2d:
            r3.setEquals(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.append(short[], short[]):org.apache.commons.lang3.builder.EqualsBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.EqualsBuilder append(char[] r4, char[] r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.isEquals
            if (r0 != 0) goto La
            return r3
        La:
            if (r4 != r5) goto Ld
            return r3
        Ld:
            r0 = 0
            if (r4 == 0) goto L2d
            if (r5 != 0) goto L13
            goto L2d
        L13:
            int r1 = r4.length
            int r2 = r5.length
            if (r1 == r2) goto L1b
            r3.setEquals(r0)
            return r3
        L1b:
            int r1 = r4.length
            if (r0 >= r1) goto L2c
            boolean r1 = r3.isEquals
            if (r1 == 0) goto L2c
            char r1 = r4[r0]
            char r2 = r5[r0]
            r3.append(r1, r2)
            int r0 = r0 + 1
            goto L1b
        L2c:
            return r3
        L2d:
            r3.setEquals(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.append(char[], char[]):org.apache.commons.lang3.builder.EqualsBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.EqualsBuilder append(byte[] r4, byte[] r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.isEquals
            if (r0 != 0) goto La
            return r3
        La:
            if (r4 != r5) goto Ld
            return r3
        Ld:
            r0 = 0
            if (r4 == 0) goto L2d
            if (r5 != 0) goto L13
            goto L2d
        L13:
            int r1 = r4.length
            int r2 = r5.length
            if (r1 == r2) goto L1b
            r3.setEquals(r0)
            return r3
        L1b:
            int r1 = r4.length
            if (r0 >= r1) goto L2c
            boolean r1 = r3.isEquals
            if (r1 == 0) goto L2c
            r1 = r4[r0]
            r2 = r5[r0]
            r3.append(r1, r2)
            int r0 = r0 + 1
            goto L1b
        L2c:
            return r3
        L2d:
            r3.setEquals(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.append(byte[], byte[]):org.apache.commons.lang3.builder.EqualsBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.EqualsBuilder append(double[] r6, double[] r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5.isEquals
            if (r0 != 0) goto La
            return r5
        La:
            if (r6 != r7) goto Ld
            return r5
        Ld:
            r0 = 0
            if (r6 == 0) goto L2d
            if (r7 != 0) goto L13
            goto L2d
        L13:
            int r1 = r6.length
            int r2 = r7.length
            if (r1 == r2) goto L1b
            r5.setEquals(r0)
            return r5
        L1b:
            int r1 = r6.length
            if (r0 >= r1) goto L2c
            boolean r1 = r5.isEquals
            if (r1 == 0) goto L2c
            r1 = r6[r0]
            r3 = r7[r0]
            r5.append(r1, r3)
            int r0 = r0 + 1
            goto L1b
        L2c:
            return r5
        L2d:
            r5.setEquals(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.append(double[], double[]):org.apache.commons.lang3.builder.EqualsBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.EqualsBuilder append(float[] r4, float[] r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.isEquals
            if (r0 != 0) goto La
            return r3
        La:
            if (r4 != r5) goto Ld
            return r3
        Ld:
            r0 = 0
            if (r4 == 0) goto L2d
            if (r5 != 0) goto L13
            goto L2d
        L13:
            int r1 = r4.length
            int r2 = r5.length
            if (r1 == r2) goto L1b
            r3.setEquals(r0)
            return r3
        L1b:
            int r1 = r4.length
            if (r0 >= r1) goto L2c
            boolean r1 = r3.isEquals
            if (r1 == 0) goto L2c
            r1 = r4[r0]
            r2 = r5[r0]
            r3.append(r1, r2)
            int r0 = r0 + 1
            goto L1b
        L2c:
            return r3
        L2d:
            r3.setEquals(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.append(float[], float[]):org.apache.commons.lang3.builder.EqualsBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.builder.EqualsBuilder append(boolean[] r4, boolean[] r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.isEquals
            if (r0 != 0) goto La
            return r3
        La:
            if (r4 != r5) goto Ld
            return r3
        Ld:
            r0 = 0
            if (r4 == 0) goto L2d
            if (r5 != 0) goto L13
            goto L2d
        L13:
            int r1 = r4.length
            int r2 = r5.length
            if (r1 == r2) goto L1b
            r3.setEquals(r0)
            return r3
        L1b:
            int r1 = r4.length
            if (r0 >= r1) goto L2c
            boolean r1 = r3.isEquals
            if (r1 == 0) goto L2c
            boolean r1 = r4[r0]
            boolean r2 = r5[r0]
            r3.append(r1, r2)
            int r0 = r0 + 1
            goto L1b
        L2c:
            return r3
        L2d:
            r3.setEquals(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.append(boolean[], boolean[]):org.apache.commons.lang3.builder.EqualsBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isEquals() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isEquals
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.isEquals():boolean");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.apache.commons.lang3.builder.Builder
    public java.lang.Boolean build() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isEquals()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.build():java.lang.Boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void setEquals(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.isEquals = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.setEquals(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void reset() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1.isEquals = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.builder.EqualsBuilder.reset():void");
    }
}
