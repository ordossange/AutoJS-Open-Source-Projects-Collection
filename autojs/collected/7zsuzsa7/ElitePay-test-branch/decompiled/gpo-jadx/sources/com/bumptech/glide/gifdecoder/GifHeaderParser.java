package com.bumptech.glide.gifdecoder;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class GifHeaderParser {
    static final int DEFAULT_FRAME_DELAY = 10;
    private static final int DESCRIPTOR_MASK_INTERLACE_FLAG = 64;
    private static final int DESCRIPTOR_MASK_LCT_FLAG = 128;
    private static final int DESCRIPTOR_MASK_LCT_SIZE = 7;
    private static final int EXTENSION_INTRODUCER = 33;
    private static final int GCE_DISPOSAL_METHOD_SHIFT = 2;
    private static final int GCE_MASK_DISPOSAL_METHOD = 28;
    private static final int GCE_MASK_TRANSPARENT_COLOR_FLAG = 1;
    private static final int IMAGE_SEPARATOR = 44;
    private static final int LABEL_APPLICATION_EXTENSION = 255;
    private static final int LABEL_COMMENT_EXTENSION = 254;
    private static final int LABEL_GRAPHIC_CONTROL_EXTENSION = 249;
    private static final int LABEL_PLAIN_TEXT_EXTENSION = 1;
    private static final int LSD_MASK_GCT_FLAG = 128;
    private static final int LSD_MASK_GCT_SIZE = 7;
    private static final int MASK_INT_LOWEST_BYTE = 255;
    private static final int MAX_BLOCK_SIZE = 256;
    static final int MIN_FRAME_DELAY = 2;
    private static final String TAG = "GifHeaderParser";
    private static final int TRAILER = 59;
    private final byte[] block;
    private int blockSize;
    private GifHeader header;
    private ByteBuffer rawData;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public GifHeaderParser() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 256(0x100, float:3.59E-43)
            byte[] r0 = new byte[r0]
            r1.block = r0
            r0 = 0
            r1.blockSize = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.gifdecoder.GifHeaderParser.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.bumptech.glide.gifdecoder.GifHeaderParser setData(java.nio.ByteBuffer r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.reset()
            java.nio.ByteBuffer r2 = r2.asReadOnlyBuffer()
            r1.rawData = r2
            r0 = 0
            r2.position(r0)
            java.nio.ByteBuffer r2 = r1.rawData
            java.nio.ByteOrder r0 = java.nio.ByteOrder.LITTLE_ENDIAN
            r2.order(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.gifdecoder.GifHeaderParser.setData(java.nio.ByteBuffer):com.bumptech.glide.gifdecoder.GifHeaderParser");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.bumptech.glide.gifdecoder.GifHeaderParser setData(byte[] r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto Lf
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.wrap(r2)
            r1.setData(r2)
            goto L17
        Lf:
            r2 = 0
            r1.rawData = r2
            com.bumptech.glide.gifdecoder.GifHeader r2 = r1.header
            r0 = 2
            r2.status = r0
        L17:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.gifdecoder.GifHeaderParser.setData(byte[]):com.bumptech.glide.gifdecoder.GifHeaderParser");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void clear() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.rawData = r0
            r1.header = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.gifdecoder.GifHeaderParser.clear():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void reset() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r2.rawData = r0
            byte[] r0 = r2.block
            r1 = 0
            java.util.Arrays.fill(r0, r1)
            com.bumptech.glide.gifdecoder.GifHeader r0 = new com.bumptech.glide.gifdecoder.GifHeader
            r0.<init>()
            r2.header = r0
            r2.blockSize = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.gifdecoder.GifHeaderParser.reset():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.bumptech.glide.gifdecoder.GifHeader parseHeader() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.nio.ByteBuffer r0 = r2.rawData
            if (r0 == 0) goto L2c
            boolean r0 = r2.err()
            if (r0 == 0) goto L12
            com.bumptech.glide.gifdecoder.GifHeader r0 = r2.header
            return r0
        L12:
            r2.readHeader()
            boolean r0 = r2.err()
            if (r0 != 0) goto L29
            r2.readContents()
            com.bumptech.glide.gifdecoder.GifHeader r0 = r2.header
            int r0 = r0.frameCount
            if (r0 >= 0) goto L29
            com.bumptech.glide.gifdecoder.GifHeader r0 = r2.header
            r1 = 1
            r0.status = r1
        L29:
            com.bumptech.glide.gifdecoder.GifHeader r0 = r2.header
            return r0
        L2c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "You must call setData() before parseHeader()"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.gifdecoder.GifHeaderParser.parseHeader():com.bumptech.glide.gifdecoder.GifHeader");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isAnimated() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.readHeader()
            boolean r0 = r2.err()
            if (r0 != 0) goto L12
            r0 = 2
            r2.readContents(r0)
        L12:
            com.bumptech.glide.gifdecoder.GifHeader r0 = r2.header
            int r0 = r0.frameCount
            r1 = 1
            if (r0 <= r1) goto L1a
            goto L1b
        L1a:
            r1 = 0
        L1b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.gifdecoder.GifHeaderParser.isAnimated():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void readContents() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2147483647(0x7fffffff, float:NaN)
            r1.readContents(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.gifdecoder.GifHeaderParser.readContents():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void readContents(int r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r0
        L7:
            if (r1 != 0) goto L99
            boolean r2 = r5.err()
            if (r2 != 0) goto L99
            com.bumptech.glide.gifdecoder.GifHeader r2 = r5.header
            int r2 = r2.frameCount
            if (r2 > r6) goto L99
            int r2 = r5.read()
            r3 = 33
            r4 = 1
            if (r2 == r3) goto L40
            r3 = 44
            if (r2 == r3) goto L2d
            r3 = 59
            if (r2 == r3) goto L2b
            com.bumptech.glide.gifdecoder.GifHeader r2 = r5.header
            r2.status = r4
            goto L7
        L2b:
            r1 = r4
            goto L7
        L2d:
            com.bumptech.glide.gifdecoder.GifHeader r2 = r5.header
            com.bumptech.glide.gifdecoder.GifFrame r2 = r2.currentFrame
            if (r2 != 0) goto L3c
            com.bumptech.glide.gifdecoder.GifHeader r2 = r5.header
            com.bumptech.glide.gifdecoder.GifFrame r3 = new com.bumptech.glide.gifdecoder.GifFrame
            r3.<init>()
            r2.currentFrame = r3
        L3c:
            r5.readBitmap()
            goto L7
        L40:
            int r2 = r5.read()
            if (r2 == r4) goto L94
            r3 = 249(0xf9, float:3.49E-43)
            if (r2 == r3) goto L86
            r3 = 254(0xfe, float:3.56E-43)
            if (r2 == r3) goto L82
            r3 = 255(0xff, float:3.57E-43)
            if (r2 == r3) goto L56
            r5.skip()
            goto L7
        L56:
            r5.readBlock()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r3 = r0
        L5f:
            r4 = 11
            if (r3 >= r4) goto L6e
            byte[] r4 = r5.block
            r4 = r4[r3]
            char r4 = (char) r4
            r2.append(r4)
            int r3 = r3 + 1
            goto L5f
        L6e:
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "NETSCAPE2.0"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L7e
            r5.readNetscapeExt()
            goto L7
        L7e:
            r5.skip()
            goto L7
        L82:
            r5.skip()
            goto L7
        L86:
            com.bumptech.glide.gifdecoder.GifHeader r2 = r5.header
            com.bumptech.glide.gifdecoder.GifFrame r3 = new com.bumptech.glide.gifdecoder.GifFrame
            r3.<init>()
            r2.currentFrame = r3
            r5.readGraphicControlExt()
            goto L7
        L94:
            r5.skip()
            goto L7
        L99:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.gifdecoder.GifHeaderParser.readContents(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void readGraphicControlExt() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.read()
            int r0 = r4.read()
            com.bumptech.glide.gifdecoder.GifHeader r1 = r4.header
            com.bumptech.glide.gifdecoder.GifFrame r1 = r1.currentFrame
            r2 = r0 & 28
            r3 = 2
            int r2 = r2 >> r3
            r1.dispose = r2
            com.bumptech.glide.gifdecoder.GifHeader r1 = r4.header
            com.bumptech.glide.gifdecoder.GifFrame r1 = r1.currentFrame
            int r1 = r1.dispose
            r2 = 1
            if (r1 != 0) goto L25
            com.bumptech.glide.gifdecoder.GifHeader r1 = r4.header
            com.bumptech.glide.gifdecoder.GifFrame r1 = r1.currentFrame
            r1.dispose = r2
        L25:
            com.bumptech.glide.gifdecoder.GifHeader r1 = r4.header
            com.bumptech.glide.gifdecoder.GifFrame r1 = r1.currentFrame
            r0 = r0 & r2
            if (r0 == 0) goto L2d
            goto L2e
        L2d:
            r2 = 0
        L2e:
            r1.transparency = r2
            int r0 = r4.readShort()
            r1 = 10
            if (r0 >= r3) goto L39
            r0 = r1
        L39:
            com.bumptech.glide.gifdecoder.GifHeader r2 = r4.header
            com.bumptech.glide.gifdecoder.GifFrame r2 = r2.currentFrame
            int r0 = r0 * r1
            r2.delay = r0
            com.bumptech.glide.gifdecoder.GifHeader r0 = r4.header
            com.bumptech.glide.gifdecoder.GifFrame r0 = r0.currentFrame
            int r1 = r4.read()
            r0.transIndex = r1
            r4.read()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.gifdecoder.GifHeaderParser.readGraphicControlExt():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void readBitmap() {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.gifdecoder.GifHeader r0 = r8.header
            com.bumptech.glide.gifdecoder.GifFrame r0 = r0.currentFrame
            int r1 = r8.readShort()
            r0.ix = r1
            com.bumptech.glide.gifdecoder.GifHeader r0 = r8.header
            com.bumptech.glide.gifdecoder.GifFrame r0 = r0.currentFrame
            int r1 = r8.readShort()
            r0.iy = r1
            com.bumptech.glide.gifdecoder.GifHeader r0 = r8.header
            com.bumptech.glide.gifdecoder.GifFrame r0 = r0.currentFrame
            int r1 = r8.readShort()
            r0.iw = r1
            com.bumptech.glide.gifdecoder.GifHeader r0 = r8.header
            com.bumptech.glide.gifdecoder.GifFrame r0 = r0.currentFrame
            int r1 = r8.readShort()
            r0.ih = r1
            int r0 = r8.read()
            r1 = r0 & 128(0x80, float:1.8E-43)
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L39
            r1 = r3
            goto L3a
        L39:
            r1 = r2
        L3a:
            r4 = r0 & 7
            int r4 = r4 + r3
            double r4 = (double) r4
            r6 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r4 = java.lang.Math.pow(r6, r4)
            int r4 = (int) r4
            com.bumptech.glide.gifdecoder.GifHeader r5 = r8.header
            com.bumptech.glide.gifdecoder.GifFrame r5 = r5.currentFrame
            r0 = r0 & 64
            if (r0 == 0) goto L4e
            r2 = r3
        L4e:
            r5.interlace = r2
            if (r1 == 0) goto L5d
            com.bumptech.glide.gifdecoder.GifHeader r0 = r8.header
            com.bumptech.glide.gifdecoder.GifFrame r0 = r0.currentFrame
            int[] r1 = r8.readColorTable(r4)
            r0.lct = r1
            goto L64
        L5d:
            com.bumptech.glide.gifdecoder.GifHeader r0 = r8.header
            com.bumptech.glide.gifdecoder.GifFrame r0 = r0.currentFrame
            r1 = 0
            r0.lct = r1
        L64:
            com.bumptech.glide.gifdecoder.GifHeader r0 = r8.header
            com.bumptech.glide.gifdecoder.GifFrame r0 = r0.currentFrame
            java.nio.ByteBuffer r1 = r8.rawData
            int r1 = r1.position()
            r0.bufferFrameStart = r1
            r8.skipImageData()
            boolean r0 = r8.err()
            if (r0 == 0) goto L7a
            return
        L7a:
            com.bumptech.glide.gifdecoder.GifHeader r0 = r8.header
            int r1 = r0.frameCount
            int r1 = r1 + r3
            r0.frameCount = r1
            com.bumptech.glide.gifdecoder.GifHeader r0 = r8.header
            java.util.List<com.bumptech.glide.gifdecoder.GifFrame> r0 = r0.frames
            com.bumptech.glide.gifdecoder.GifHeader r1 = r8.header
            com.bumptech.glide.gifdecoder.GifFrame r1 = r1.currentFrame
            r0.add(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.gifdecoder.GifHeaderParser.readBitmap():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void readNetscapeExt() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.readBlock()
            byte[] r0 = r3.block
            r1 = 0
            r1 = r0[r1]
            r2 = 1
            if (r1 != r2) goto L20
            r1 = r0[r2]
            r1 = r1 & 255(0xff, float:3.57E-43)
            r2 = 2
            r0 = r0[r2]
            r0 = r0 & 255(0xff, float:3.57E-43)
            com.bumptech.glide.gifdecoder.GifHeader r2 = r3.header
            int r0 = r0 << 8
            r0 = r0 | r1
            r2.loopCount = r0
        L20:
            int r0 = r3.blockSize
            if (r0 <= 0) goto L2a
            boolean r0 = r3.err()
            if (r0 == 0) goto L5
        L2a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.gifdecoder.GifHeaderParser.readNetscapeExt():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void readHeader() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
        Lb:
            r2 = 6
            if (r1 >= r2) goto L19
            int r2 = r3.read()
            char r2 = (char) r2
            r0.append(r2)
            int r1 = r1 + 1
            goto Lb
        L19:
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "GIF"
            boolean r0 = r0.startsWith(r1)
            if (r0 != 0) goto L2b
            com.bumptech.glide.gifdecoder.GifHeader r0 = r3.header
            r1 = 1
            r0.status = r1
            return
        L2b:
            r3.readLSD()
            com.bumptech.glide.gifdecoder.GifHeader r0 = r3.header
            boolean r0 = r0.gctFlag
            if (r0 == 0) goto L50
            boolean r0 = r3.err()
            if (r0 != 0) goto L50
            com.bumptech.glide.gifdecoder.GifHeader r0 = r3.header
            int r1 = r0.gctSize
            int[] r1 = r3.readColorTable(r1)
            r0.gct = r1
            com.bumptech.glide.gifdecoder.GifHeader r0 = r3.header
            int[] r1 = r0.gct
            com.bumptech.glide.gifdecoder.GifHeader r2 = r3.header
            int r2 = r2.bgIndex
            r1 = r1[r2]
            r0.bgColor = r1
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.gifdecoder.GifHeaderParser.readHeader():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void readLSD() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.gifdecoder.GifHeader r0 = r6.header
            int r1 = r6.readShort()
            r0.width = r1
            com.bumptech.glide.gifdecoder.GifHeader r0 = r6.header
            int r1 = r6.readShort()
            r0.height = r1
            int r0 = r6.read()
            com.bumptech.glide.gifdecoder.GifHeader r1 = r6.header
            r2 = r0 & 128(0x80, float:1.8E-43)
            r3 = 1
            if (r2 == 0) goto L22
            r2 = r3
            goto L23
        L22:
            r2 = 0
        L23:
            r1.gctFlag = r2
            com.bumptech.glide.gifdecoder.GifHeader r1 = r6.header
            r0 = r0 & 7
            int r0 = r0 + r3
            double r2 = (double) r0
            r4 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r2 = java.lang.Math.pow(r4, r2)
            int r0 = (int) r2
            r1.gctSize = r0
            com.bumptech.glide.gifdecoder.GifHeader r0 = r6.header
            int r1 = r6.read()
            r0.bgIndex = r1
            com.bumptech.glide.gifdecoder.GifHeader r0 = r6.header
            int r1 = r6.read()
            r0.pixelAspect = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.gifdecoder.GifHeaderParser.readLSD():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int[] readColorTable(int r10) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r10 * 3
            byte[] r0 = new byte[r0]
            r1 = 0
            java.nio.ByteBuffer r2 = r9.rawData     // Catch: java.nio.BufferUnderflowException -> L38
            r2.get(r0)     // Catch: java.nio.BufferUnderflowException -> L38
            r2 = 256(0x100, float:3.59E-43)
            int[] r1 = new int[r2]     // Catch: java.nio.BufferUnderflowException -> L38
            r2 = 0
            r3 = r2
        L15:
            if (r2 >= r10) goto L4c
            int r4 = r3 + 1
            r5 = r0[r3]     // Catch: java.nio.BufferUnderflowException -> L38
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r6 = r3 + 2
            r4 = r0[r4]     // Catch: java.nio.BufferUnderflowException -> L38
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r3 = r3 + 3
            r6 = r0[r6]     // Catch: java.nio.BufferUnderflowException -> L38
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r7 = r2 + 1
            int r5 = r5 << 16
            r8 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r5 = r5 | r8
            int r4 = r4 << 8
            r4 = r4 | r5
            r4 = r4 | r6
            r1[r2] = r4     // Catch: java.nio.BufferUnderflowException -> L38
            r2 = r7
            goto L15
        L38:
            r10 = move-exception
            java.lang.String r0 = "GifHeaderParser"
            r2 = 3
            boolean r2 = android.util.Log.isLoggable(r0, r2)
            if (r2 == 0) goto L47
            java.lang.String r2 = "Format Error Reading Color Table"
            android.util.Log.d(r0, r2, r10)
        L47:
            com.bumptech.glide.gifdecoder.GifHeader r10 = r9.header
            r0 = 1
            r10.status = r0
        L4c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.gifdecoder.GifHeaderParser.readColorTable(int):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void skipImageData() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.read()
            r1.skip()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.gifdecoder.GifHeaderParser.skipImageData():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void skip() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.read()
            java.nio.ByteBuffer r1 = r3.rawData
            int r1 = r1.position()
            int r1 = r1 + r0
            java.nio.ByteBuffer r2 = r3.rawData
            int r2 = r2.limit()
            int r1 = java.lang.Math.min(r1, r2)
            java.nio.ByteBuffer r2 = r3.rawData
            r2.position(r1)
            if (r0 > 0) goto L5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.gifdecoder.GifHeaderParser.skip():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void readBlock() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.read()
            r6.blockSize = r0
            if (r0 <= 0) goto L54
            r0 = 0
            r1 = r0
        Lf:
            int r1 = r6.blockSize     // Catch: java.lang.Exception -> L1d
            if (r0 >= r1) goto L54
            int r1 = r1 - r0
            java.nio.ByteBuffer r2 = r6.rawData     // Catch: java.lang.Exception -> L1d
            byte[] r3 = r6.block     // Catch: java.lang.Exception -> L1d
            r2.get(r3, r0, r1)     // Catch: java.lang.Exception -> L1d
            int r0 = r0 + r1
            goto Lf
        L1d:
            r2 = move-exception
            r3 = 3
            java.lang.String r4 = "GifHeaderParser"
            boolean r3 = android.util.Log.isLoggable(r4, r3)
            if (r3 == 0) goto L4f
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "Error Reading Block n: "
            r3.<init>(r5)
            java.lang.StringBuilder r0 = r3.append(r0)
            java.lang.String r3 = " count: "
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = " blockSize: "
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r6.blockSize
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r4, r0, r2)
        L4f:
            com.bumptech.glide.gifdecoder.GifHeader r0 = r6.header
            r1 = 1
            r0.status = r1
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.gifdecoder.GifHeaderParser.readBlock():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int read() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.nio.ByteBuffer r0 = r2.rawData     // Catch: java.lang.Exception -> Le
            byte r0 = r0.get()     // Catch: java.lang.Exception -> Le
            r0 = r0 & 255(0xff, float:3.57E-43)
            goto L14
        Le:
            com.bumptech.glide.gifdecoder.GifHeader r0 = r2.header
            r1 = 1
            r0.status = r1
            r0 = 0
        L14:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.gifdecoder.GifHeaderParser.read():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int readShort() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.nio.ByteBuffer r0 = r1.rawData
            short r0 = r0.getShort()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.gifdecoder.GifHeaderParser.readShort():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean err() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.gifdecoder.GifHeader r0 = r1.header
            int r0 = r0.status
            if (r0 == 0) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.gifdecoder.GifHeaderParser.err():boolean");
    }
}
