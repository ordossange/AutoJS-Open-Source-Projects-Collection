package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.util.LruCache;

/* JADX INFO: loaded from: classes.dex */
final class ResourceCacheKey implements Key {
    private static final LruCache<Class<?>, byte[]> RESOURCE_CLASS_BYTES;
    private final ArrayPool arrayPool;
    private final Class<?> decodedResourceClass;
    private final int height;
    private final Options options;
    private final Key signature;
    private final Key sourceKey;
    private final Transformation<?> transformation;
    private final int width;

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
            com.bumptech.glide.util.LruCache r0 = new com.bumptech.glide.util.LruCache
            r1 = 50
            r0.<init>(r1)
            com.bumptech.glide.load.engine.ResourceCacheKey.RESOURCE_CLASS_BYTES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.ResourceCacheKey.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    ResourceCacheKey(com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool r2, com.bumptech.glide.load.Key r3, com.bumptech.glide.load.Key r4, int r5, int r6, com.bumptech.glide.load.Transformation<?> r7, java.lang.Class<?> r8, com.bumptech.glide.load.Options r9) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.arrayPool = r2
            r1.sourceKey = r3
            r1.signature = r4
            r1.width = r5
            r1.height = r6
            r1.transformation = r7
            r1.decodedResourceClass = r8
            r1.options = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.ResourceCacheKey.<init>(com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool, com.bumptech.glide.load.Key, com.bumptech.glide.load.Key, int, int, com.bumptech.glide.load.Transformation, java.lang.Class, com.bumptech.glide.load.Options):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.load.Key
    public boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4 instanceof com.bumptech.glide.load.engine.ResourceCacheKey
            r1 = 0
            if (r0 == 0) goto L4b
            com.bumptech.glide.load.engine.ResourceCacheKey r4 = (com.bumptech.glide.load.engine.ResourceCacheKey) r4
            int r0 = r3.height
            int r2 = r4.height
            if (r0 != r2) goto L4b
            int r0 = r3.width
            int r2 = r4.width
            if (r0 != r2) goto L4b
            com.bumptech.glide.load.Transformation<?> r0 = r3.transformation
            com.bumptech.glide.load.Transformation<?> r2 = r4.transformation
            boolean r0 = com.bumptech.glide.util.Util.bothNullOrEqual(r0, r2)
            if (r0 == 0) goto L4b
            java.lang.Class<?> r0 = r3.decodedResourceClass
            java.lang.Class<?> r2 = r4.decodedResourceClass
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L4b
            com.bumptech.glide.load.Key r0 = r3.sourceKey
            com.bumptech.glide.load.Key r2 = r4.sourceKey
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L4b
            com.bumptech.glide.load.Key r0 = r3.signature
            com.bumptech.glide.load.Key r2 = r4.signature
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L4b
            com.bumptech.glide.load.Options r0 = r3.options
            com.bumptech.glide.load.Options r4 = r4.options
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto L4b
            r1 = 1
        L4b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.ResourceCacheKey.equals(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.Key r0 = r2.sourceKey
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            com.bumptech.glide.load.Key r1 = r2.signature
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.width
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.height
            int r0 = r0 + r1
            com.bumptech.glide.load.Transformation<?> r1 = r2.transformation
            if (r1 == 0) goto L29
            int r0 = r0 * 31
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L29:
            int r0 = r0 * 31
            java.lang.Class<?> r1 = r2.decodedResourceClass
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.bumptech.glide.load.Options r1 = r2.options
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.ResourceCacheKey.hashCode():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(java.security.MessageDigest r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool r0 = r3.arrayPool
            r1 = 8
            java.lang.Class<byte[]> r2 = byte[].class
            java.lang.Object r0 = r0.getExact(r1, r2)
            byte[] r0 = (byte[]) r0
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.wrap(r0)
            int r2 = r3.width
            java.nio.ByteBuffer r1 = r1.putInt(r2)
            int r2 = r3.height
            java.nio.ByteBuffer r1 = r1.putInt(r2)
            r1.array()
            com.bumptech.glide.load.Key r1 = r3.signature
            r1.updateDiskCacheKey(r4)
            com.bumptech.glide.load.Key r1 = r3.sourceKey
            r1.updateDiskCacheKey(r4)
            r4.update(r0)
            com.bumptech.glide.load.Transformation<?> r1 = r3.transformation
            if (r1 == 0) goto L38
            r1.updateDiskCacheKey(r4)
        L38:
            com.bumptech.glide.load.Options r1 = r3.options
            r1.updateDiskCacheKey(r4)
            byte[] r1 = r3.getResourceClassBytes()
            r4.update(r1)
            com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool r4 = r3.arrayPool
            r4.put(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.ResourceCacheKey.updateDiskCacheKey(java.security.MessageDigest):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private byte[] getResourceClassBytes() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.util.LruCache<java.lang.Class<?>, byte[]> r0 = com.bumptech.glide.load.engine.ResourceCacheKey.RESOURCE_CLASS_BYTES
            java.lang.Class<?> r1 = r3.decodedResourceClass
            java.lang.Object r1 = r0.get(r1)
            byte[] r1 = (byte[]) r1
            if (r1 != 0) goto L22
            java.lang.Class<?> r1 = r3.decodedResourceClass
            java.lang.String r1 = r1.getName()
            java.nio.charset.Charset r2 = com.bumptech.glide.load.engine.ResourceCacheKey.CHARSET
            byte[] r1 = r1.getBytes(r2)
            java.lang.Class<?> r2 = r3.decodedResourceClass
            r0.put(r2, r1)
        L22:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.ResourceCacheKey.getResourceClassBytes():byte[]");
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
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ResourceCacheKey{sourceKey="
            r0.<init>(r1)
            com.bumptech.glide.load.Key r1 = r2.sourceKey
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", signature="
            java.lang.StringBuilder r0 = r0.append(r1)
            com.bumptech.glide.load.Key r1 = r2.signature
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", width="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.width
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", height="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.height
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", decodedResourceClass="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.Class<?> r1 = r2.decodedResourceClass
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", transformation='"
            java.lang.StringBuilder r0 = r0.append(r1)
            com.bumptech.glide.load.Transformation<?> r1 = r2.transformation
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "', options="
            java.lang.StringBuilder r0 = r0.append(r1)
            com.bumptech.glide.load.Options r1 = r2.options
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 125(0x7d, float:1.75E-43)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.ResourceCacheKey.toString():java.lang.String");
    }
}
