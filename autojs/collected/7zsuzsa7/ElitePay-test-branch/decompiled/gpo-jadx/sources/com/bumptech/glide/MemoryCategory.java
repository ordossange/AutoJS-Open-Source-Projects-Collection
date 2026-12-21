package com.bumptech.glide;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class MemoryCategory {
    private static final /* synthetic */ MemoryCategory[] $VALUES;
    public static final MemoryCategory HIGH;
    public static final MemoryCategory LOW;
    public static final MemoryCategory NORMAL;
    private final float multiplier;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.bumptech.glide.MemoryCategory valueOf(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.bumptech.glide.MemoryCategory> r0 = com.bumptech.glide.MemoryCategory.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.bumptech.glide.MemoryCategory r1 = (com.bumptech.glide.MemoryCategory) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.MemoryCategory.valueOf(java.lang.String):com.bumptech.glide.MemoryCategory");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.bumptech.glide.MemoryCategory[] values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.MemoryCategory[] r0 = com.bumptech.glide.MemoryCategory.$VALUES
            java.lang.Object r0 = r0.clone()
            com.bumptech.glide.MemoryCategory[] r0 = (com.bumptech.glide.MemoryCategory[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.MemoryCategory.values():com.bumptech.glide.MemoryCategory[]");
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
            com.bumptech.glide.MemoryCategory r0 = new com.bumptech.glide.MemoryCategory
            r1 = 0
            r2 = 1056964608(0x3f000000, float:0.5)
            java.lang.String r3 = "LOW"
            r0.<init>(r3, r1, r2)
            com.bumptech.glide.MemoryCategory.LOW = r0
            com.bumptech.glide.MemoryCategory r1 = new com.bumptech.glide.MemoryCategory
            r2 = 1
            r3 = 1065353216(0x3f800000, float:1.0)
            java.lang.String r4 = "NORMAL"
            r1.<init>(r4, r2, r3)
            com.bumptech.glide.MemoryCategory.NORMAL = r1
            com.bumptech.glide.MemoryCategory r2 = new com.bumptech.glide.MemoryCategory
            r3 = 2
            r4 = 1069547520(0x3fc00000, float:1.5)
            java.lang.String r5 = "HIGH"
            r2.<init>(r5, r3, r4)
            com.bumptech.glide.MemoryCategory.HIGH = r2
            com.bumptech.glide.MemoryCategory[] r0 = new com.bumptech.glide.MemoryCategory[]{r0, r1, r2}
            com.bumptech.glide.MemoryCategory.$VALUES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.MemoryCategory.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private MemoryCategory(java.lang.String r2, int r3, float r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            r1.multiplier = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.MemoryCategory.<init>(java.lang.String, int, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getMultiplier() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.multiplier
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.MemoryCategory.getMultiplier():float");
    }
}
