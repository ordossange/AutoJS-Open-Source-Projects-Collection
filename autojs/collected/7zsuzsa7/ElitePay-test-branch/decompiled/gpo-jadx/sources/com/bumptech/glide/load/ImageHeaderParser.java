package com.bumptech.glide.load;

import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public interface ImageHeaderParser {
    public static final int UNKNOWN_ORIENTATION = -1;

    int getOrientation(InputStream inputStream, ArrayPool arrayPool) throws IOException;

    int getOrientation(ByteBuffer byteBuffer, ArrayPool arrayPool) throws IOException;

    ImageType getType(InputStream inputStream) throws IOException;

    ImageType getType(ByteBuffer byteBuffer) throws IOException;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class ImageType {
        private static final /* synthetic */ ImageType[] $VALUES;
        public static final ImageType GIF;
        public static final ImageType JPEG;
        public static final ImageType PNG;
        public static final ImageType PNG_A;
        public static final ImageType RAW;
        public static final ImageType UNKNOWN;
        public static final ImageType WEBP;
        public static final ImageType WEBP_A;
        private final boolean hasAlpha;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.bumptech.glide.load.ImageHeaderParser.ImageType valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<com.bumptech.glide.load.ImageHeaderParser$ImageType> r0 = com.bumptech.glide.load.ImageHeaderParser.ImageType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.bumptech.glide.load.ImageHeaderParser$ImageType r1 = (com.bumptech.glide.load.ImageHeaderParser.ImageType) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.ImageHeaderParser.ImageType.valueOf(java.lang.String):com.bumptech.glide.load.ImageHeaderParser$ImageType");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.bumptech.glide.load.ImageHeaderParser.ImageType[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.load.ImageHeaderParser$ImageType[] r0 = com.bumptech.glide.load.ImageHeaderParser.ImageType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.bumptech.glide.load.ImageHeaderParser$ImageType[] r0 = (com.bumptech.glide.load.ImageHeaderParser.ImageType[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.ImageHeaderParser.ImageType.values():com.bumptech.glide.load.ImageHeaderParser$ImageType[]");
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
                com.bumptech.glide.load.ImageHeaderParser$ImageType r0 = new com.bumptech.glide.load.ImageHeaderParser$ImageType
                java.lang.String r1 = "GIF"
                r2 = 0
                r3 = 1
                r0.<init>(r1, r2, r3)
                com.bumptech.glide.load.ImageHeaderParser.ImageType.GIF = r0
                com.bumptech.glide.load.ImageHeaderParser$ImageType r1 = new com.bumptech.glide.load.ImageHeaderParser$ImageType
                java.lang.String r4 = "JPEG"
                r1.<init>(r4, r3, r2)
                com.bumptech.glide.load.ImageHeaderParser.ImageType.JPEG = r1
                com.bumptech.glide.load.ImageHeaderParser$ImageType r4 = new com.bumptech.glide.load.ImageHeaderParser$ImageType
                java.lang.String r5 = "RAW"
                r6 = 2
                r4.<init>(r5, r6, r2)
                com.bumptech.glide.load.ImageHeaderParser.ImageType.RAW = r4
                com.bumptech.glide.load.ImageHeaderParser$ImageType r5 = new com.bumptech.glide.load.ImageHeaderParser$ImageType
                java.lang.String r6 = "PNG_A"
                r7 = 3
                r5.<init>(r6, r7, r3)
                com.bumptech.glide.load.ImageHeaderParser.ImageType.PNG_A = r5
                com.bumptech.glide.load.ImageHeaderParser$ImageType r6 = new com.bumptech.glide.load.ImageHeaderParser$ImageType
                java.lang.String r7 = "PNG"
                r8 = 4
                r6.<init>(r7, r8, r2)
                com.bumptech.glide.load.ImageHeaderParser.ImageType.PNG = r6
                com.bumptech.glide.load.ImageHeaderParser$ImageType r7 = new com.bumptech.glide.load.ImageHeaderParser$ImageType
                java.lang.String r8 = "WEBP_A"
                r9 = 5
                r7.<init>(r8, r9, r3)
                com.bumptech.glide.load.ImageHeaderParser.ImageType.WEBP_A = r7
                com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = new com.bumptech.glide.load.ImageHeaderParser$ImageType
                java.lang.String r3 = "WEBP"
                r9 = 6
                r8.<init>(r3, r9, r2)
                com.bumptech.glide.load.ImageHeaderParser.ImageType.WEBP = r8
                com.bumptech.glide.load.ImageHeaderParser$ImageType r9 = new com.bumptech.glide.load.ImageHeaderParser$ImageType
                java.lang.String r3 = "UNKNOWN"
                r10 = 7
                r9.<init>(r3, r10, r2)
                com.bumptech.glide.load.ImageHeaderParser.ImageType.UNKNOWN = r9
                r2 = r4
                r3 = r5
                r4 = r6
                r5 = r7
                r6 = r8
                r7 = r9
                com.bumptech.glide.load.ImageHeaderParser$ImageType[] r0 = new com.bumptech.glide.load.ImageHeaderParser.ImageType[]{r0, r1, r2, r3, r4, r5, r6, r7}
                com.bumptech.glide.load.ImageHeaderParser.ImageType.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.ImageHeaderParser.ImageType.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private ImageType(java.lang.String r2, int r3, boolean r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                r1.hasAlpha = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.ImageHeaderParser.ImageType.<init>(java.lang.String, int, boolean):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean hasAlpha() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.hasAlpha
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.ImageHeaderParser.ImageType.hasAlpha():boolean");
        }
    }
}
