package com.bumptech.glide.load;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class DataSource {
    private static final /* synthetic */ DataSource[] $VALUES;
    public static final DataSource DATA_DISK_CACHE;
    public static final DataSource LOCAL;
    public static final DataSource MEMORY_CACHE;
    public static final DataSource REMOTE;
    public static final DataSource RESOURCE_DISK_CACHE;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private DataSource(java.lang.String r2, int r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.DataSource.<init>(java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.bumptech.glide.load.DataSource valueOf(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.bumptech.glide.load.DataSource> r0 = com.bumptech.glide.load.DataSource.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.bumptech.glide.load.DataSource r1 = (com.bumptech.glide.load.DataSource) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.DataSource.valueOf(java.lang.String):com.bumptech.glide.load.DataSource");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.bumptech.glide.load.DataSource[] values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.DataSource[] r0 = com.bumptech.glide.load.DataSource.$VALUES
            java.lang.Object r0 = r0.clone()
            com.bumptech.glide.load.DataSource[] r0 = (com.bumptech.glide.load.DataSource[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.DataSource.values():com.bumptech.glide.load.DataSource[]");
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
            com.bumptech.glide.load.DataSource r0 = new com.bumptech.glide.load.DataSource
            java.lang.String r1 = "LOCAL"
            r2 = 0
            r0.<init>(r1, r2)
            com.bumptech.glide.load.DataSource.LOCAL = r0
            com.bumptech.glide.load.DataSource r1 = new com.bumptech.glide.load.DataSource
            java.lang.String r2 = "REMOTE"
            r3 = 1
            r1.<init>(r2, r3)
            com.bumptech.glide.load.DataSource.REMOTE = r1
            com.bumptech.glide.load.DataSource r2 = new com.bumptech.glide.load.DataSource
            java.lang.String r3 = "DATA_DISK_CACHE"
            r4 = 2
            r2.<init>(r3, r4)
            com.bumptech.glide.load.DataSource.DATA_DISK_CACHE = r2
            com.bumptech.glide.load.DataSource r3 = new com.bumptech.glide.load.DataSource
            java.lang.String r4 = "RESOURCE_DISK_CACHE"
            r5 = 3
            r3.<init>(r4, r5)
            com.bumptech.glide.load.DataSource.RESOURCE_DISK_CACHE = r3
            com.bumptech.glide.load.DataSource r4 = new com.bumptech.glide.load.DataSource
            java.lang.String r5 = "MEMORY_CACHE"
            r6 = 4
            r4.<init>(r5, r6)
            com.bumptech.glide.load.DataSource.MEMORY_CACHE = r4
            com.bumptech.glide.load.DataSource[] r0 = new com.bumptech.glide.load.DataSource[]{r0, r1, r2, r3, r4}
            com.bumptech.glide.load.DataSource.$VALUES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.DataSource.<clinit>():void");
    }
}
