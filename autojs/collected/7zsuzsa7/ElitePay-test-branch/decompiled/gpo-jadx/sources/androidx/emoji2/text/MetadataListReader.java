package androidx.emoji2.text;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
class MetadataListReader {
    private static final int EMJI_TAG = 1164798569;
    private static final int EMJI_TAG_DEPRECATED = 1701669481;
    private static final int META_TABLE_NAME = 1835365473;

    private interface OpenTypeReader {
        public static final int UINT16_BYTE_COUNT = 2;
        public static final int UINT32_BYTE_COUNT = 4;

        long getPosition();

        int readTag() throws IOException;

        long readUnsignedInt() throws IOException;

        int readUnsignedShort() throws IOException;

        void skip(int i) throws IOException;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static long toUnsignedInt(int r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = (long) r4
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataListReader.toUnsignedInt(int):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int toUnsignedShort(short r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 65535(0xffff, float:9.1834E-41)
            r1 = r1 & r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataListReader.toUnsignedShort(short):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static androidx.emoji2.text.flatbuffer.MetadataList read(java.io.InputStream r6) throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.emoji2.text.MetadataListReader$InputStreamOpenTypeReader r0 = new androidx.emoji2.text.MetadataListReader$InputStreamOpenTypeReader
            r0.<init>(r6)
            androidx.emoji2.text.MetadataListReader$OffsetInfo r1 = findOffsetInfo(r0)
            long r2 = r1.getStartOffset()
            long r4 = r0.getPosition()
            long r2 = r2 - r4
            int r2 = (int) r2
            r0.skip(r2)
            long r2 = r1.getLength()
            int r0 = (int) r2
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)
            byte[] r2 = r0.array()
            int r6 = r6.read(r2)
            long r2 = (long) r6
            long r4 = r1.getLength()
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L3a
            androidx.emoji2.text.flatbuffer.MetadataList r6 = androidx.emoji2.text.flatbuffer.MetadataList.getRootAsMetadataList(r0)
            return r6
        L3a:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Needed "
            r2.<init>(r3)
            long r3 = r1.getLength()
            java.lang.StringBuilder r1 = r2.append(r3)
            java.lang.String r2 = " bytes, got "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r6 = r1.append(r6)
            java.lang.String r6 = r6.toString()
            r0.<init>(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataListReader.read(java.io.InputStream):androidx.emoji2.text.flatbuffer.MetadataList");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static androidx.emoji2.text.flatbuffer.MetadataList read(java.nio.ByteBuffer r2) throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.nio.ByteBuffer r2 = r2.duplicate()
            androidx.emoji2.text.MetadataListReader$ByteBufferReader r0 = new androidx.emoji2.text.MetadataListReader$ByteBufferReader
            r0.<init>(r2)
            androidx.emoji2.text.MetadataListReader$OffsetInfo r0 = findOffsetInfo(r0)
            long r0 = r0.getStartOffset()
            int r0 = (int) r0
            r2.position(r0)
            androidx.emoji2.text.flatbuffer.MetadataList r2 = androidx.emoji2.text.flatbuffer.MetadataList.getRootAsMetadataList(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataListReader.read(java.nio.ByteBuffer):androidx.emoji2.text.flatbuffer.MetadataList");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static androidx.emoji2.text.flatbuffer.MetadataList read(android.content.res.AssetManager r1, java.lang.String r2) throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.InputStream r1 = r1.open(r2)
            androidx.emoji2.text.flatbuffer.MetadataList r2 = read(r1)     // Catch: java.lang.Throwable -> L13
            if (r1 == 0) goto L12
            r1.close()
        L12:
            return r2
        L13:
            r2 = move-exception
            if (r1 == 0) goto L1e
            r1.close()     // Catch: java.lang.Throwable -> L1a
            goto L1e
        L1a:
            r1 = move-exception
            r2.addSuppressed(r1)
        L1e:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataListReader.read(android.content.res.AssetManager, java.lang.String):androidx.emoji2.text.flatbuffer.MetadataList");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static androidx.emoji2.text.MetadataListReader.OffsetInfo findOffsetInfo(androidx.emoji2.text.MetadataListReader.OpenTypeReader r12) throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 4
            r12.skip(r0)
            int r1 = r12.readUnsignedShort()
            r2 = 100
            java.lang.String r3 = "Cannot read metadata."
            if (r1 > r2) goto L78
            r2 = 6
            r12.skip(r2)
            r2 = 0
            r4 = r2
        L19:
            r5 = -1
            if (r4 >= r1) goto L34
            int r7 = r12.readTag()
            r12.skip(r0)
            long r8 = r12.readUnsignedInt()
            r12.skip(r0)
            r10 = 1835365473(0x6d657461, float:4.4382975E27)
            if (r10 != r7) goto L31
            goto L35
        L31:
            int r4 = r4 + 1
            goto L19
        L34:
            r8 = r5
        L35:
            int r0 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r0 == 0) goto L72
            long r0 = r12.getPosition()
            long r0 = r8 - r0
            int r0 = (int) r0
            r12.skip(r0)
            r0 = 12
            r12.skip(r0)
            long r0 = r12.readUnsignedInt()
        L4c:
            long r4 = (long) r2
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 >= 0) goto L72
            int r4 = r12.readTag()
            long r5 = r12.readUnsignedInt()
            long r10 = r12.readUnsignedInt()
            r7 = 1164798569(0x456d6a69, float:3798.6506)
            if (r7 == r4) goto L6b
            r7 = 1701669481(0x656d6a69, float:7.0072736E22)
            if (r7 != r4) goto L68
            goto L6b
        L68:
            int r2 = r2 + 1
            goto L4c
        L6b:
            androidx.emoji2.text.MetadataListReader$OffsetInfo r12 = new androidx.emoji2.text.MetadataListReader$OffsetInfo
            long r5 = r5 + r8
            r12.<init>(r5, r10)
            return r12
        L72:
            java.io.IOException r12 = new java.io.IOException
            r12.<init>(r3)
            throw r12
        L78:
            java.io.IOException r12 = new java.io.IOException
            r12.<init>(r3)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataListReader.findOffsetInfo(androidx.emoji2.text.MetadataListReader$OpenTypeReader):androidx.emoji2.text.MetadataListReader$OffsetInfo");
    }

    private static class OffsetInfo {
        private final long mLength;
        private final long mStartOffset;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        OffsetInfo(long r2, long r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.mStartOffset = r2
                r1.mLength = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataListReader.OffsetInfo.<init>(long, long):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        long getStartOffset() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                long r0 = r2.mStartOffset
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataListReader.OffsetInfo.getStartOffset():long");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        long getLength() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                long r0 = r2.mLength
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataListReader.OffsetInfo.getLength():long");
        }
    }

    private static class InputStreamOpenTypeReader implements OpenTypeReader {
        private final byte[] mByteArray;
        private final ByteBuffer mByteBuffer;
        private final InputStream mInputStream;
        private long mPosition;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        InputStreamOpenTypeReader(java.io.InputStream r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.<init>()
                r0 = 0
                r2.mPosition = r0
                r2.mInputStream = r3
                r3 = 4
                byte[] r3 = new byte[r3]
                r2.mByteArray = r3
                java.nio.ByteBuffer r3 = java.nio.ByteBuffer.wrap(r3)
                r2.mByteBuffer = r3
                java.nio.ByteOrder r0 = java.nio.ByteOrder.BIG_ENDIAN
                r3.order(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataListReader.InputStreamOpenTypeReader.<init>(java.io.InputStream):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public int readUnsignedShort() throws java.io.IOException {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.nio.ByteBuffer r0 = r2.mByteBuffer
                r1 = 0
                r0.position(r1)
                r0 = 2
                r2.read(r0)
                java.nio.ByteBuffer r0 = r2.mByteBuffer
                short r0 = r0.getShort()
                int r0 = androidx.emoji2.text.MetadataListReader.toUnsignedShort(r0)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataListReader.InputStreamOpenTypeReader.readUnsignedShort():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public long readUnsignedInt() throws java.io.IOException {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.nio.ByteBuffer r0 = r2.mByteBuffer
                r1 = 0
                r0.position(r1)
                r0 = 4
                r2.read(r0)
                java.nio.ByteBuffer r0 = r2.mByteBuffer
                int r0 = r0.getInt()
                long r0 = androidx.emoji2.text.MetadataListReader.toUnsignedInt(r0)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataListReader.InputStreamOpenTypeReader.readUnsignedInt():long");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public int readTag() throws java.io.IOException {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.nio.ByteBuffer r0 = r2.mByteBuffer
                r1 = 0
                r0.position(r1)
                r0 = 4
                r2.read(r0)
                java.nio.ByteBuffer r0 = r2.mByteBuffer
                int r0 = r0.getInt()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataListReader.InputStreamOpenTypeReader.readTag():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public void skip(int r6) throws java.io.IOException {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r6 <= 0) goto L22
                java.io.InputStream r0 = r5.mInputStream
                long r1 = (long) r6
                long r0 = r0.skip(r1)
                int r0 = (int) r0
                r1 = 1
                if (r0 < r1) goto L1a
                int r6 = r6 - r0
                long r1 = r5.mPosition
                long r3 = (long) r0
                long r1 = r1 + r3
                r5.mPosition = r1
                goto L5
            L1a:
                java.io.IOException r6 = new java.io.IOException
                java.lang.String r0 = "Skip didn't move at least 1 byte forward"
                r6.<init>(r0)
                throw r6
            L22:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataListReader.InputStreamOpenTypeReader.skip(int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public long getPosition() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                long r0 = r2.mPosition
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataListReader.InputStreamOpenTypeReader.getPosition():long");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void read(int r5) throws java.io.IOException {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.io.InputStream r0 = r4.mInputStream
                byte[] r1 = r4.mByteArray
                r2 = 0
                int r0 = r0.read(r1, r2, r5)
                if (r0 != r5) goto L17
                long r0 = r4.mPosition
                long r2 = (long) r5
                long r0 = r0 + r2
                r4.mPosition = r0
                return
            L17:
                java.io.IOException r5 = new java.io.IOException
                java.lang.String r0 = "read failed"
                r5.<init>(r0)
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataListReader.InputStreamOpenTypeReader.read(int):void");
        }
    }

    private static class ByteBufferReader implements OpenTypeReader {
        private final ByteBuffer mByteBuffer;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        ByteBufferReader(java.nio.ByteBuffer r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.mByteBuffer = r2
                java.nio.ByteOrder r0 = java.nio.ByteOrder.BIG_ENDIAN
                r2.order(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataListReader.ByteBufferReader.<init>(java.nio.ByteBuffer):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public int readUnsignedShort() throws java.io.IOException {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.nio.ByteBuffer r0 = r1.mByteBuffer
                short r0 = r0.getShort()
                int r0 = androidx.emoji2.text.MetadataListReader.toUnsignedShort(r0)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataListReader.ByteBufferReader.readUnsignedShort():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public long readUnsignedInt() throws java.io.IOException {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.nio.ByteBuffer r0 = r2.mByteBuffer
                int r0 = r0.getInt()
                long r0 = androidx.emoji2.text.MetadataListReader.toUnsignedInt(r0)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataListReader.ByteBufferReader.readUnsignedInt():long");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public int readTag() throws java.io.IOException {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.nio.ByteBuffer r0 = r1.mByteBuffer
                int r0 = r0.getInt()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataListReader.ByteBufferReader.readTag():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public void skip(int r3) throws java.io.IOException {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.nio.ByteBuffer r0 = r2.mByteBuffer
                int r1 = r0.position()
                int r1 = r1 + r3
                r0.position(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataListReader.ByteBufferReader.skip(int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public long getPosition() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.nio.ByteBuffer r0 = r2.mByteBuffer
                int r0 = r0.position()
                long r0 = (long) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataListReader.ByteBufferReader.getPosition():long");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private MetadataListReader() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataListReader.<init>():void");
    }
}
