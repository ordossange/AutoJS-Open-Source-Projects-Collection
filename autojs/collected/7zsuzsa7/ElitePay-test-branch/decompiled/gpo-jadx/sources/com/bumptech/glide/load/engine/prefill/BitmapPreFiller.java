package com.bumptech.glide.load.engine.prefill;

import android.os.Handler;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.engine.cache.MemoryCache;

/* JADX INFO: loaded from: classes.dex */
public final class BitmapPreFiller {
    private final BitmapPool bitmapPool;
    private BitmapPreFillRunner current;
    private final DecodeFormat defaultFormat;
    private final Handler handler;
    private final MemoryCache memoryCache;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public BitmapPreFiller(com.bumptech.glide.load.engine.cache.MemoryCache r3, com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool r4, com.bumptech.glide.load.DecodeFormat r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            r2.handler = r0
            r2.memoryCache = r3
            r2.bitmapPool = r4
            r2.defaultFormat = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.prefill.BitmapPreFiller.<init>(com.bumptech.glide.load.engine.cache.MemoryCache, com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool, com.bumptech.glide.load.DecodeFormat):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void preFill(com.bumptech.glide.load.engine.prefill.PreFillType.Builder... r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.engine.prefill.BitmapPreFillRunner r0 = r5.current
            if (r0 == 0) goto Lc
            r0.cancel()
        Lc:
            int r0 = r6.length
            com.bumptech.glide.load.engine.prefill.PreFillType[] r0 = new com.bumptech.glide.load.engine.prefill.PreFillType[r0]
            r1 = 0
        L10:
            int r2 = r6.length
            if (r1 >= r2) goto L32
            r2 = r6[r1]
            android.graphics.Bitmap$Config r3 = r2.getConfig()
            if (r3 != 0) goto L29
            com.bumptech.glide.load.DecodeFormat r3 = r5.defaultFormat
            com.bumptech.glide.load.DecodeFormat r4 = com.bumptech.glide.load.DecodeFormat.PREFER_ARGB_8888
            if (r3 != r4) goto L24
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.ARGB_8888
            goto L26
        L24:
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.RGB_565
        L26:
            r2.setConfig(r3)
        L29:
            com.bumptech.glide.load.engine.prefill.PreFillType r2 = r2.build()
            r0[r1] = r2
            int r1 = r1 + 1
            goto L10
        L32:
            com.bumptech.glide.load.engine.prefill.PreFillQueue r6 = r5.generateAllocationOrder(r0)
            com.bumptech.glide.load.engine.prefill.BitmapPreFillRunner r0 = new com.bumptech.glide.load.engine.prefill.BitmapPreFillRunner
            com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool r1 = r5.bitmapPool
            com.bumptech.glide.load.engine.cache.MemoryCache r2 = r5.memoryCache
            r0.<init>(r1, r2, r6)
            r5.current = r0
            android.os.Handler r6 = r5.handler
            r6.post(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.prefill.BitmapPreFiller.preFill(com.bumptech.glide.load.engine.prefill.PreFillType$Builder[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.bumptech.glide.load.engine.prefill.PreFillQueue generateAllocationOrder(com.bumptech.glide.load.engine.prefill.PreFillType... r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.engine.cache.MemoryCache r0 = r7.memoryCache
            long r0 = r0.getMaxSize()
            com.bumptech.glide.load.engine.cache.MemoryCache r2 = r7.memoryCache
            long r2 = r2.getCurrentSize()
            long r0 = r0 - r2
            com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool r2 = r7.bitmapPool
            long r2 = r2.getMaxSize()
            long r0 = r0 + r2
            int r2 = r8.length
            r3 = 0
            r4 = r3
            r5 = r4
        L1d:
            if (r4 >= r2) goto L29
            r6 = r8[r4]
            int r6 = r6.getWeight()
            int r5 = r5 + r6
            int r4 = r4 + 1
            goto L1d
        L29:
            float r0 = (float) r0
            float r1 = (float) r5
            float r0 = r0 / r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            int r2 = r8.length
        L32:
            if (r3 >= r2) goto L4f
            r4 = r8[r3]
            int r5 = r4.getWeight()
            float r5 = (float) r5
            float r5 = r5 * r0
            int r5 = java.lang.Math.round(r5)
            int r6 = getSizeInBytes(r4)
            int r5 = r5 / r6
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r1.put(r4, r5)
            int r3 = r3 + 1
            goto L32
        L4f:
            com.bumptech.glide.load.engine.prefill.PreFillQueue r8 = new com.bumptech.glide.load.engine.prefill.PreFillQueue
            r8.<init>(r1)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.prefill.BitmapPreFiller.generateAllocationOrder(com.bumptech.glide.load.engine.prefill.PreFillType[]):com.bumptech.glide.load.engine.prefill.PreFillQueue");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int getSizeInBytes(com.bumptech.glide.load.engine.prefill.PreFillType r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.getWidth()
            int r1 = r2.getHeight()
            android.graphics.Bitmap$Config r2 = r2.getConfig()
            int r2 = com.bumptech.glide.util.Util.getBitmapByteSize(r0, r1, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.prefill.BitmapPreFiller.getSizeInBytes(com.bumptech.glide.load.engine.prefill.PreFillType):int");
    }
}
