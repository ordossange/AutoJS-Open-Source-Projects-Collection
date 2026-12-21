package com.bumptech.glide.load.model;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface Headers {
    public static final Headers DEFAULT;

    @Deprecated
    public static final Headers NONE;

    Map<String, String> getHeaders();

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
            com.bumptech.glide.load.model.Headers$1 r0 = new com.bumptech.glide.load.model.Headers$1
            r0.<init>()
            com.bumptech.glide.load.model.Headers.NONE = r0
            com.bumptech.glide.load.model.LazyHeaders$Builder r0 = new com.bumptech.glide.load.model.LazyHeaders$Builder
            r0.<init>()
            com.bumptech.glide.load.model.LazyHeaders r0 = r0.build()
            com.bumptech.glide.load.model.Headers.DEFAULT = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.Headers.<clinit>():void");
    }
}
