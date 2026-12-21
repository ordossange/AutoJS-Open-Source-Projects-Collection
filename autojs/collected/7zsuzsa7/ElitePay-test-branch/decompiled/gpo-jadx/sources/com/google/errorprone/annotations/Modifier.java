package com.google.errorprone.annotations;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class Modifier {
    private static final /* synthetic */ Modifier[] $VALUES;
    public static final Modifier ABSTRACT;
    public static final Modifier DEFAULT;
    public static final Modifier FINAL;
    public static final Modifier NATIVE;
    public static final Modifier PRIVATE;
    public static final Modifier PROTECTED;
    public static final Modifier PUBLIC;
    public static final Modifier STATIC;
    public static final Modifier STRICTFP;
    public static final Modifier SYNCHRONIZED;
    public static final Modifier TRANSIENT;
    public static final Modifier VOLATILE;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private Modifier(java.lang.String r2, int r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.errorprone.annotations.Modifier.<init>(java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.errorprone.annotations.Modifier valueOf(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.google.errorprone.annotations.Modifier> r0 = com.google.errorprone.annotations.Modifier.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.google.errorprone.annotations.Modifier r1 = (com.google.errorprone.annotations.Modifier) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.errorprone.annotations.Modifier.valueOf(java.lang.String):com.google.errorprone.annotations.Modifier");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.errorprone.annotations.Modifier[] values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.errorprone.annotations.Modifier[] r0 = com.google.errorprone.annotations.Modifier.$VALUES
            java.lang.Object r0 = r0.clone()
            com.google.errorprone.annotations.Modifier[] r0 = (com.google.errorprone.annotations.Modifier[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.errorprone.annotations.Modifier.values():com.google.errorprone.annotations.Modifier[]");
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
            com.google.errorprone.annotations.Modifier r0 = new com.google.errorprone.annotations.Modifier
            java.lang.String r1 = "PUBLIC"
            r2 = 0
            r0.<init>(r1, r2)
            com.google.errorprone.annotations.Modifier.PUBLIC = r0
            com.google.errorprone.annotations.Modifier r1 = new com.google.errorprone.annotations.Modifier
            java.lang.String r2 = "PROTECTED"
            r3 = 1
            r1.<init>(r2, r3)
            com.google.errorprone.annotations.Modifier.PROTECTED = r1
            com.google.errorprone.annotations.Modifier r2 = new com.google.errorprone.annotations.Modifier
            java.lang.String r3 = "PRIVATE"
            r4 = 2
            r2.<init>(r3, r4)
            com.google.errorprone.annotations.Modifier.PRIVATE = r2
            com.google.errorprone.annotations.Modifier r3 = new com.google.errorprone.annotations.Modifier
            java.lang.String r4 = "ABSTRACT"
            r5 = 3
            r3.<init>(r4, r5)
            com.google.errorprone.annotations.Modifier.ABSTRACT = r3
            com.google.errorprone.annotations.Modifier r4 = new com.google.errorprone.annotations.Modifier
            java.lang.String r5 = "DEFAULT"
            r6 = 4
            r4.<init>(r5, r6)
            com.google.errorprone.annotations.Modifier.DEFAULT = r4
            com.google.errorprone.annotations.Modifier r5 = new com.google.errorprone.annotations.Modifier
            java.lang.String r6 = "STATIC"
            r7 = 5
            r5.<init>(r6, r7)
            com.google.errorprone.annotations.Modifier.STATIC = r5
            com.google.errorprone.annotations.Modifier r6 = new com.google.errorprone.annotations.Modifier
            java.lang.String r7 = "FINAL"
            r8 = 6
            r6.<init>(r7, r8)
            com.google.errorprone.annotations.Modifier.FINAL = r6
            com.google.errorprone.annotations.Modifier r7 = new com.google.errorprone.annotations.Modifier
            java.lang.String r8 = "TRANSIENT"
            r9 = 7
            r7.<init>(r8, r9)
            com.google.errorprone.annotations.Modifier.TRANSIENT = r7
            com.google.errorprone.annotations.Modifier r8 = new com.google.errorprone.annotations.Modifier
            java.lang.String r9 = "VOLATILE"
            r10 = 8
            r8.<init>(r9, r10)
            com.google.errorprone.annotations.Modifier.VOLATILE = r8
            com.google.errorprone.annotations.Modifier r9 = new com.google.errorprone.annotations.Modifier
            java.lang.String r10 = "SYNCHRONIZED"
            r11 = 9
            r9.<init>(r10, r11)
            com.google.errorprone.annotations.Modifier.SYNCHRONIZED = r9
            com.google.errorprone.annotations.Modifier r10 = new com.google.errorprone.annotations.Modifier
            java.lang.String r11 = "NATIVE"
            r12 = 10
            r10.<init>(r11, r12)
            com.google.errorprone.annotations.Modifier.NATIVE = r10
            com.google.errorprone.annotations.Modifier r11 = new com.google.errorprone.annotations.Modifier
            java.lang.String r12 = "STRICTFP"
            r13 = 11
            r11.<init>(r12, r13)
            com.google.errorprone.annotations.Modifier.STRICTFP = r11
            com.google.errorprone.annotations.Modifier[] r0 = new com.google.errorprone.annotations.Modifier[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11}
            com.google.errorprone.annotations.Modifier.$VALUES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.errorprone.annotations.Modifier.<clinit>():void");
    }
}
