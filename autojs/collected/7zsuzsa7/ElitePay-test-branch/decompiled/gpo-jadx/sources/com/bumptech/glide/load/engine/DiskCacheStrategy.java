package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;

/* JADX INFO: loaded from: classes.dex */
public abstract class DiskCacheStrategy {
    public static final DiskCacheStrategy ALL;
    public static final DiskCacheStrategy AUTOMATIC;
    public static final DiskCacheStrategy DATA;
    public static final DiskCacheStrategy NONE;
    public static final DiskCacheStrategy RESOURCE;

    public abstract boolean decodeCachedData();

    public abstract boolean decodeCachedResource();

    public abstract boolean isDataCacheable(DataSource dataSource);

    public abstract boolean isResourceCacheable(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy);

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public DiskCacheStrategy() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.DiskCacheStrategy.<init>():void");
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
            com.bumptech.glide.load.engine.DiskCacheStrategy$1 r0 = new com.bumptech.glide.load.engine.DiskCacheStrategy$1
            r0.<init>()
            com.bumptech.glide.load.engine.DiskCacheStrategy.ALL = r0
            com.bumptech.glide.load.engine.DiskCacheStrategy$2 r0 = new com.bumptech.glide.load.engine.DiskCacheStrategy$2
            r0.<init>()
            com.bumptech.glide.load.engine.DiskCacheStrategy.NONE = r0
            com.bumptech.glide.load.engine.DiskCacheStrategy$3 r0 = new com.bumptech.glide.load.engine.DiskCacheStrategy$3
            r0.<init>()
            com.bumptech.glide.load.engine.DiskCacheStrategy.DATA = r0
            com.bumptech.glide.load.engine.DiskCacheStrategy$4 r0 = new com.bumptech.glide.load.engine.DiskCacheStrategy$4
            r0.<init>()
            com.bumptech.glide.load.engine.DiskCacheStrategy.RESOURCE = r0
            com.bumptech.glide.load.engine.DiskCacheStrategy$5 r0 = new com.bumptech.glide.load.engine.DiskCacheStrategy$5
            r0.<init>()
            com.bumptech.glide.load.engine.DiskCacheStrategy.AUTOMATIC = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.DiskCacheStrategy.<clinit>():void");
    }
}
