package com.bumptech.glide.load.engine;

import androidx.core.util.Pools;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.resource.transcode.ResourceTranscoder;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DecodePath<DataType, ResourceType, Transcode> {
    private static final String TAG = "DecodePath";
    private final Class<DataType> dataClass;
    private final List<? extends ResourceDecoder<DataType, ResourceType>> decoders;
    private final String failureMessage;
    private final Pools.Pool<List<Throwable>> listPool;
    private final ResourceTranscoder<ResourceType, Transcode> transcoder;

    interface DecodeCallback<ResourceType> {
        Resource<ResourceType> onResourceDecoded(Resource<ResourceType> resource);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public DecodePath(java.lang.Class<DataType> r2, java.lang.Class<ResourceType> r3, java.lang.Class<Transcode> r4, java.util.List<? extends com.bumptech.glide.load.ResourceDecoder<DataType, ResourceType>> r5, com.bumptech.glide.load.resource.transcode.ResourceTranscoder<ResourceType, Transcode> r6, androidx.core.util.Pools.Pool<java.util.List<java.lang.Throwable>> r7) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.dataClass = r2
            r1.decoders = r5
            r1.transcoder = r6
            r1.listPool = r7
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Failed DecodePath{"
            r5.<init>(r6)
            java.lang.String r2 = r2.getSimpleName()
            java.lang.StringBuilder r2 = r5.append(r2)
            java.lang.String r5 = "->"
            java.lang.StringBuilder r2 = r2.append(r5)
            java.lang.String r3 = r3.getSimpleName()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r5)
            java.lang.String r3 = r4.getSimpleName()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = "}"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.failureMessage = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.DecodePath.<init>(java.lang.Class, java.lang.Class, java.lang.Class, java.util.List, com.bumptech.glide.load.resource.transcode.ResourceTranscoder, androidx.core.util.Pools$Pool):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.bumptech.glide.load.engine.Resource<Transcode> decode(com.bumptech.glide.load.data.DataRewinder<DataType> r2, int r3, int r4, com.bumptech.glide.load.Options r5, com.bumptech.glide.load.engine.DecodePath.DecodeCallback<ResourceType> r6) throws com.bumptech.glide.load.engine.GlideException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.engine.Resource r2 = r1.decodeResource(r2, r3, r4, r5)
            com.bumptech.glide.load.engine.Resource r2 = r6.onResourceDecoded(r2)
            com.bumptech.glide.load.resource.transcode.ResourceTranscoder<ResourceType, Transcode> r3 = r1.transcoder
            com.bumptech.glide.load.engine.Resource r2 = r3.transcode(r2, r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.DecodePath.decode(com.bumptech.glide.load.data.DataRewinder, int, int, com.bumptech.glide.load.Options, com.bumptech.glide.load.engine.DecodePath$DecodeCallback):com.bumptech.glide.load.engine.Resource");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.load.engine.Resource<ResourceType> decodeResource(com.bumptech.glide.load.data.DataRewinder<DataType> r8, int r9, int r10, com.bumptech.glide.load.Options r11) throws com.bumptech.glide.load.engine.GlideException {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.util.Pools$Pool<java.util.List<java.lang.Throwable>> r0 = r7.listPool
            java.lang.Object r0 = r0.acquire()
            java.lang.Object r0 = com.bumptech.glide.util.Preconditions.checkNotNull(r0)
            java.util.List r0 = (java.util.List) r0
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r0
            com.bumptech.glide.load.engine.Resource r8 = r1.decodeResourceWithList(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L21
            androidx.core.util.Pools$Pool<java.util.List<java.lang.Throwable>> r9 = r7.listPool
            r9.release(r0)
            return r8
        L21:
            r8 = move-exception
            androidx.core.util.Pools$Pool<java.util.List<java.lang.Throwable>> r9 = r7.listPool
            r9.release(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.DecodePath.decodeResource(com.bumptech.glide.load.data.DataRewinder, int, int, com.bumptech.glide.load.Options):com.bumptech.glide.load.engine.Resource");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.load.engine.Resource<ResourceType> decodeResourceWithList(com.bumptech.glide.load.data.DataRewinder<DataType> r9, int r10, int r11, com.bumptech.glide.load.Options r12, java.util.List<java.lang.Throwable> r13) throws com.bumptech.glide.load.engine.GlideException {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<? extends com.bumptech.glide.load.ResourceDecoder<DataType, ResourceType>> r0 = r8.decoders
            int r0 = r0.size()
            r1 = 0
            r2 = 0
        Ld:
            if (r2 >= r0) goto L53
            java.util.List<? extends com.bumptech.glide.load.ResourceDecoder<DataType, ResourceType>> r3 = r8.decoders
            java.lang.Object r3 = r3.get(r2)
            com.bumptech.glide.load.ResourceDecoder r3 = (com.bumptech.glide.load.ResourceDecoder) r3
            java.lang.Object r4 = r9.rewindAndGet()     // Catch: java.lang.OutOfMemoryError -> L2a java.lang.RuntimeException -> L2c java.io.IOException -> L2e
            boolean r4 = r3.handles(r4, r12)     // Catch: java.lang.OutOfMemoryError -> L2a java.lang.RuntimeException -> L2c java.io.IOException -> L2e
            if (r4 == 0) goto L4d
            java.lang.Object r4 = r9.rewindAndGet()     // Catch: java.lang.OutOfMemoryError -> L2a java.lang.RuntimeException -> L2c java.io.IOException -> L2e
            com.bumptech.glide.load.engine.Resource r1 = r3.decode(r4, r10, r11, r12)     // Catch: java.lang.OutOfMemoryError -> L2a java.lang.RuntimeException -> L2c java.io.IOException -> L2e
            goto L4d
        L2a:
            r4 = move-exception
            goto L2f
        L2c:
            r4 = move-exception
            goto L2f
        L2e:
            r4 = move-exception
        L2f:
            r5 = 2
            java.lang.String r6 = "DecodePath"
            boolean r5 = android.util.Log.isLoggable(r6, r5)
            if (r5 == 0) goto L4a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "Failed to decode data for "
            r5.<init>(r7)
            java.lang.StringBuilder r3 = r5.append(r3)
            java.lang.String r3 = r3.toString()
            android.util.Log.v(r6, r3, r4)
        L4a:
            r13.add(r4)
        L4d:
            if (r1 == 0) goto L50
            goto L53
        L50:
            int r2 = r2 + 1
            goto Ld
        L53:
            if (r1 == 0) goto L56
            return r1
        L56:
            com.bumptech.glide.load.engine.GlideException r9 = new com.bumptech.glide.load.engine.GlideException
            java.lang.String r10 = r8.failureMessage
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>(r13)
            r9.<init>(r10, r11)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.DecodePath.decodeResourceWithList(com.bumptech.glide.load.data.DataRewinder, int, int, com.bumptech.glide.load.Options, java.util.List):com.bumptech.glide.load.engine.Resource");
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
            java.lang.String r1 = "DecodePath{ dataClass="
            r0.<init>(r1)
            java.lang.Class<DataType> r1 = r2.dataClass
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", decoders="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.util.List<? extends com.bumptech.glide.load.ResourceDecoder<DataType, ResourceType>> r1 = r2.decoders
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", transcoder="
            java.lang.StringBuilder r0 = r0.append(r1)
            com.bumptech.glide.load.resource.transcode.ResourceTranscoder<ResourceType, Transcode> r1 = r2.transcoder
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 125(0x7d, float:1.75E-43)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.DecodePath.toString():java.lang.String");
    }
}
