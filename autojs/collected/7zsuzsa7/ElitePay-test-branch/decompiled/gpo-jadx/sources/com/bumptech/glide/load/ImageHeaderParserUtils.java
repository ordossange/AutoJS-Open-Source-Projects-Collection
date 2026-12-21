package com.bumptech.glide.load;

/* JADX INFO: loaded from: classes.dex */
public final class ImageHeaderParserUtils {
    private static final int MARK_POSITION = 5242880;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private ImageHeaderParserUtils() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.ImageHeaderParserUtils.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.bumptech.glide.load.ImageHeaderParser.ImageType getType(java.util.List<com.bumptech.glide.load.ImageHeaderParser> r3, java.io.InputStream r4, com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool r5) throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 != 0) goto La
            com.bumptech.glide.load.ImageHeaderParser$ImageType r3 = com.bumptech.glide.load.ImageHeaderParser.ImageType.UNKNOWN
            return r3
        La:
            boolean r0 = r4.markSupported()
            if (r0 != 0) goto L16
            com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream r0 = new com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream
            r0.<init>(r4, r5)
            r4 = r0
        L16:
            r5 = 5242880(0x500000, float:7.34684E-39)
            r4.mark(r5)
            int r5 = r3.size()
            r0 = 0
        L20:
            if (r0 >= r5) goto L3f
            java.lang.Object r1 = r3.get(r0)
            com.bumptech.glide.load.ImageHeaderParser r1 = (com.bumptech.glide.load.ImageHeaderParser) r1
            com.bumptech.glide.load.ImageHeaderParser$ImageType r1 = r1.getType(r4)     // Catch: java.lang.Throwable -> L3a
            com.bumptech.glide.load.ImageHeaderParser$ImageType r2 = com.bumptech.glide.load.ImageHeaderParser.ImageType.UNKNOWN     // Catch: java.lang.Throwable -> L3a
            if (r1 == r2) goto L34
            r4.reset()
            return r1
        L34:
            r4.reset()
            int r0 = r0 + 1
            goto L20
        L3a:
            r3 = move-exception
            r4.reset()
            throw r3
        L3f:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r3 = com.bumptech.glide.load.ImageHeaderParser.ImageType.UNKNOWN
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.ImageHeaderParserUtils.getType(java.util.List, java.io.InputStream, com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool):com.bumptech.glide.load.ImageHeaderParser$ImageType");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.bumptech.glide.load.ImageHeaderParser.ImageType getType(java.util.List<com.bumptech.glide.load.ImageHeaderParser> r4, java.nio.ByteBuffer r5) throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r5 != 0) goto La
            com.bumptech.glide.load.ImageHeaderParser$ImageType r4 = com.bumptech.glide.load.ImageHeaderParser.ImageType.UNKNOWN
            return r4
        La:
            int r0 = r4.size()
            r1 = 0
        Lf:
            if (r1 >= r0) goto L23
            java.lang.Object r2 = r4.get(r1)
            com.bumptech.glide.load.ImageHeaderParser r2 = (com.bumptech.glide.load.ImageHeaderParser) r2
            com.bumptech.glide.load.ImageHeaderParser$ImageType r2 = r2.getType(r5)
            com.bumptech.glide.load.ImageHeaderParser$ImageType r3 = com.bumptech.glide.load.ImageHeaderParser.ImageType.UNKNOWN
            if (r2 == r3) goto L20
            return r2
        L20:
            int r1 = r1 + 1
            goto Lf
        L23:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r4 = com.bumptech.glide.load.ImageHeaderParser.ImageType.UNKNOWN
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.ImageHeaderParserUtils.getType(java.util.List, java.nio.ByteBuffer):com.bumptech.glide.load.ImageHeaderParser$ImageType");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int getOrientation(java.util.List<com.bumptech.glide.load.ImageHeaderParser> r4, java.io.InputStream r5, com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool r6) throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -1
            if (r5 != 0) goto L9
            return r0
        L9:
            boolean r1 = r5.markSupported()
            if (r1 != 0) goto L15
            com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream r1 = new com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream
            r1.<init>(r5, r6)
            r5 = r1
        L15:
            r1 = 5242880(0x500000, float:7.34684E-39)
            r5.mark(r1)
            int r1 = r4.size()
            r2 = 0
        L1f:
            if (r2 >= r1) goto L3c
            java.lang.Object r3 = r4.get(r2)
            com.bumptech.glide.load.ImageHeaderParser r3 = (com.bumptech.glide.load.ImageHeaderParser) r3
            int r3 = r3.getOrientation(r5, r6)     // Catch: java.lang.Throwable -> L37
            if (r3 == r0) goto L31
            r5.reset()
            return r3
        L31:
            r5.reset()
            int r2 = r2 + 1
            goto L1f
        L37:
            r4 = move-exception
            r5.reset()
            throw r4
        L3c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.ImageHeaderParserUtils.getOrientation(java.util.List, java.io.InputStream, com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool):int");
    }
}
