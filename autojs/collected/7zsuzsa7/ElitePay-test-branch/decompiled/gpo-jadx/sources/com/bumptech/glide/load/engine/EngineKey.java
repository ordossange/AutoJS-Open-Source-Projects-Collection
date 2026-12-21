package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class EngineKey implements Key {
    private int hashCode;
    private final int height;
    private final Object model;
    private final Options options;
    private final Class<?> resourceClass;
    private final Key signature;
    private final Class<?> transcodeClass;
    private final Map<Class<?>, Transformation<?>> transformations;
    private final int width;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    EngineKey(java.lang.Object r2, com.bumptech.glide.load.Key r3, int r4, int r5, java.util.Map<java.lang.Class<?>, com.bumptech.glide.load.Transformation<?>> r6, java.lang.Class<?> r7, java.lang.Class<?> r8, com.bumptech.glide.load.Options r9) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.lang.Object r2 = com.bumptech.glide.util.Preconditions.checkNotNull(r2)
            r1.model = r2
            java.lang.String r2 = "Signature must not be null"
            java.lang.Object r2 = com.bumptech.glide.util.Preconditions.checkNotNull(r3, r2)
            com.bumptech.glide.load.Key r2 = (com.bumptech.glide.load.Key) r2
            r1.signature = r2
            r1.width = r4
            r1.height = r5
            java.lang.Object r2 = com.bumptech.glide.util.Preconditions.checkNotNull(r6)
            java.util.Map r2 = (java.util.Map) r2
            r1.transformations = r2
            java.lang.String r2 = "Resource class must not be null"
            java.lang.Object r2 = com.bumptech.glide.util.Preconditions.checkNotNull(r7, r2)
            java.lang.Class r2 = (java.lang.Class) r2
            r1.resourceClass = r2
            java.lang.String r2 = "Transcode class must not be null"
            java.lang.Object r2 = com.bumptech.glide.util.Preconditions.checkNotNull(r8, r2)
            java.lang.Class r2 = (java.lang.Class) r2
            r1.transcodeClass = r2
            java.lang.Object r2 = com.bumptech.glide.util.Preconditions.checkNotNull(r9)
            com.bumptech.glide.load.Options r2 = (com.bumptech.glide.load.Options) r2
            r1.options = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineKey.<init>(java.lang.Object, com.bumptech.glide.load.Key, int, int, java.util.Map, java.lang.Class, java.lang.Class, com.bumptech.glide.load.Options):void");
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
            boolean r0 = r4 instanceof com.bumptech.glide.load.engine.EngineKey
            r1 = 0
            if (r0 == 0) goto L55
            com.bumptech.glide.load.engine.EngineKey r4 = (com.bumptech.glide.load.engine.EngineKey) r4
            java.lang.Object r0 = r3.model
            java.lang.Object r2 = r4.model
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L55
            com.bumptech.glide.load.Key r0 = r3.signature
            com.bumptech.glide.load.Key r2 = r4.signature
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L55
            int r0 = r3.height
            int r2 = r4.height
            if (r0 != r2) goto L55
            int r0 = r3.width
            int r2 = r4.width
            if (r0 != r2) goto L55
            java.util.Map<java.lang.Class<?>, com.bumptech.glide.load.Transformation<?>> r0 = r3.transformations
            java.util.Map<java.lang.Class<?>, com.bumptech.glide.load.Transformation<?>> r2 = r4.transformations
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L55
            java.lang.Class<?> r0 = r3.resourceClass
            java.lang.Class<?> r2 = r4.resourceClass
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L55
            java.lang.Class<?> r0 = r3.transcodeClass
            java.lang.Class<?> r2 = r4.transcodeClass
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L55
            com.bumptech.glide.load.Options r0 = r3.options
            com.bumptech.glide.load.Options r4 = r4.options
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto L55
            r1 = 1
        L55:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineKey.equals(java.lang.Object):boolean");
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
            int r0 = r2.hashCode
            if (r0 != 0) goto L52
            java.lang.Object r0 = r2.model
            int r0 = r0.hashCode()
            r2.hashCode = r0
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
            r2.hashCode = r0
            int r0 = r0 * 31
            java.util.Map<java.lang.Class<?>, com.bumptech.glide.load.Transformation<?>> r1 = r2.transformations
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            r2.hashCode = r0
            int r0 = r0 * 31
            java.lang.Class<?> r1 = r2.resourceClass
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            r2.hashCode = r0
            int r0 = r0 * 31
            java.lang.Class<?> r1 = r2.transcodeClass
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            r2.hashCode = r0
            int r0 = r0 * 31
            com.bumptech.glide.load.Options r1 = r2.options
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            r2.hashCode = r0
        L52:
            int r0 = r2.hashCode
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineKey.hashCode():int");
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
            java.lang.String r1 = "EngineKey{model="
            r0.<init>(r1)
            java.lang.Object r1 = r2.model
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", width="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.width
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", height="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.height
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", resourceClass="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.Class<?> r1 = r2.resourceClass
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", transcodeClass="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.Class<?> r1 = r2.transcodeClass
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", signature="
            java.lang.StringBuilder r0 = r0.append(r1)
            com.bumptech.glide.load.Key r1 = r2.signature
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", hashCode="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.hashCode
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", transformations="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.util.Map<java.lang.Class<?>, com.bumptech.glide.load.Transformation<?>> r1 = r2.transformations
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", options="
            java.lang.StringBuilder r0 = r0.append(r1)
            com.bumptech.glide.load.Options r1 = r2.options
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 125(0x7d, float:1.75E-43)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineKey.toString():java.lang.String");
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
    public void updateDiskCacheKey(java.security.MessageDigest r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            r2.<init>()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.EngineKey.updateDiskCacheKey(java.security.MessageDigest):void");
    }
}
