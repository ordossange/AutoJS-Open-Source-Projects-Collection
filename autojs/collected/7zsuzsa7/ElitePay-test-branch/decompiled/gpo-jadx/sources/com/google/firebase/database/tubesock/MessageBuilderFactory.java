package com.google.firebase.database.tubesock;

import java.nio.ByteBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class MessageBuilderFactory {

    interface Builder {
        boolean appendBytes(byte[] bArr);

        WebSocketMessage toMessage();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    MessageBuilderFactory() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.MessageBuilderFactory.<init>():void");
    }

    static class BinaryBuilder implements Builder {
        private int pendingByteCount;
        private List<byte[]> pendingBytes;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        BinaryBuilder() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r0 = 0
                r1.pendingByteCount = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.pendingBytes = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.MessageBuilderFactory.BinaryBuilder.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.firebase.database.tubesock.MessageBuilderFactory.Builder
        public boolean appendBytes(byte[] r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<byte[]> r0 = r1.pendingBytes
                r0.add(r2)
                int r0 = r1.pendingByteCount
                int r2 = r2.length
                int r0 = r0 + r2
                r1.pendingByteCount = r0
                r2 = 1
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.MessageBuilderFactory.BinaryBuilder.appendBytes(byte[]):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.firebase.database.tubesock.MessageBuilderFactory.Builder
        public com.google.firebase.database.tubesock.WebSocketMessage toMessage() {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r6.pendingByteCount
                byte[] r0 = new byte[r0]
                r1 = 0
                r2 = r1
                r3 = r2
            Lc:
                java.util.List<byte[]> r4 = r6.pendingBytes
                int r4 = r4.size()
                if (r2 >= r4) goto L25
                java.util.List<byte[]> r4 = r6.pendingBytes
                java.lang.Object r4 = r4.get(r2)
                byte[] r4 = (byte[]) r4
                int r5 = r4.length
                java.lang.System.arraycopy(r4, r1, r0, r3, r5)
                int r4 = r4.length
                int r3 = r3 + r4
                int r2 = r2 + 1
                goto Lc
            L25:
                com.google.firebase.database.tubesock.WebSocketMessage r1 = new com.google.firebase.database.tubesock.WebSocketMessage
                r1.<init>(r0)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.MessageBuilderFactory.BinaryBuilder.toMessage():com.google.firebase.database.tubesock.WebSocketMessage");
        }
    }

    static class TextBuilder implements Builder {
        private static ThreadLocal<CharsetDecoder> localDecoder;
        private static ThreadLocal<CharsetEncoder> localEncoder;
        private StringBuilder builder;
        private ByteBuffer carryOver;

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
                com.google.firebase.database.tubesock.MessageBuilderFactory$TextBuilder$1 r0 = new com.google.firebase.database.tubesock.MessageBuilderFactory$TextBuilder$1
                r0.<init>()
                com.google.firebase.database.tubesock.MessageBuilderFactory.TextBuilder.localDecoder = r0
                com.google.firebase.database.tubesock.MessageBuilderFactory$TextBuilder$2 r0 = new com.google.firebase.database.tubesock.MessageBuilderFactory$TextBuilder$2
                r0.<init>()
                com.google.firebase.database.tubesock.MessageBuilderFactory.TextBuilder.localEncoder = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.MessageBuilderFactory.TextBuilder.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        TextBuilder() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                r1.builder = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.MessageBuilderFactory.TextBuilder.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.firebase.database.tubesock.MessageBuilderFactory.Builder
        public boolean appendBytes(byte[] r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r2 = r1.decodeString(r2)
                if (r2 == 0) goto L12
                java.lang.StringBuilder r0 = r1.builder
                r0.append(r2)
                r2 = 1
                return r2
            L12:
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.MessageBuilderFactory.TextBuilder.appendBytes(byte[]):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.firebase.database.tubesock.MessageBuilderFactory.Builder
        public com.google.firebase.database.tubesock.WebSocketMessage toMessage() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.nio.ByteBuffer r0 = r2.carryOver
                if (r0 == 0) goto Lb
                r0 = 0
                return r0
            Lb:
                com.google.firebase.database.tubesock.WebSocketMessage r0 = new com.google.firebase.database.tubesock.WebSocketMessage
                java.lang.StringBuilder r1 = r2.builder
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.MessageBuilderFactory.TextBuilder.toMessage():com.google.firebase.database.tubesock.WebSocketMessage");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private java.lang.String decodeString(byte[] r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.nio.ByteBuffer r2 = java.nio.ByteBuffer.wrap(r2)     // Catch: java.nio.charset.CharacterCodingException -> L1a
                java.lang.ThreadLocal<java.nio.charset.CharsetDecoder> r0 = com.google.firebase.database.tubesock.MessageBuilderFactory.TextBuilder.localDecoder     // Catch: java.nio.charset.CharacterCodingException -> L1a
                java.lang.Object r0 = r0.get()     // Catch: java.nio.charset.CharacterCodingException -> L1a
                java.nio.charset.CharsetDecoder r0 = (java.nio.charset.CharsetDecoder) r0     // Catch: java.nio.charset.CharacterCodingException -> L1a
                java.nio.CharBuffer r2 = r0.decode(r2)     // Catch: java.nio.charset.CharacterCodingException -> L1a
                java.lang.String r2 = r2.toString()     // Catch: java.nio.charset.CharacterCodingException -> L1a
                return r2
            L1a:
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.MessageBuilderFactory.TextBuilder.decodeString(byte[]):java.lang.String");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private java.lang.String decodeStringStreaming(byte[] r6) {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                java.nio.ByteBuffer r6 = r5.getBuffer(r6)     // Catch: java.nio.charset.CharacterCodingException -> L70
                int r1 = r6.remaining()     // Catch: java.nio.charset.CharacterCodingException -> L70
                float r1 = (float) r1     // Catch: java.nio.charset.CharacterCodingException -> L70
                java.lang.ThreadLocal<java.nio.charset.CharsetDecoder> r2 = com.google.firebase.database.tubesock.MessageBuilderFactory.TextBuilder.localDecoder     // Catch: java.nio.charset.CharacterCodingException -> L70
                java.lang.Object r2 = r2.get()     // Catch: java.nio.charset.CharacterCodingException -> L70
                java.nio.charset.CharsetDecoder r2 = (java.nio.charset.CharsetDecoder) r2     // Catch: java.nio.charset.CharacterCodingException -> L70
                float r2 = r2.averageCharsPerByte()     // Catch: java.nio.charset.CharacterCodingException -> L70
                float r1 = r1 * r2
                int r1 = (int) r1     // Catch: java.nio.charset.CharacterCodingException -> L70
                java.nio.CharBuffer r2 = java.nio.CharBuffer.allocate(r1)     // Catch: java.nio.charset.CharacterCodingException -> L70
            L21:
                java.lang.ThreadLocal<java.nio.charset.CharsetDecoder> r3 = com.google.firebase.database.tubesock.MessageBuilderFactory.TextBuilder.localDecoder     // Catch: java.nio.charset.CharacterCodingException -> L70
                java.lang.Object r3 = r3.get()     // Catch: java.nio.charset.CharacterCodingException -> L70
                java.nio.charset.CharsetDecoder r3 = (java.nio.charset.CharsetDecoder) r3     // Catch: java.nio.charset.CharacterCodingException -> L70
                r4 = 0
                java.nio.charset.CoderResult r3 = r3.decode(r6, r2, r4)     // Catch: java.nio.charset.CharacterCodingException -> L70
                boolean r4 = r3.isError()     // Catch: java.nio.charset.CharacterCodingException -> L70
                if (r4 == 0) goto L35
                return r0
            L35:
                boolean r4 = r3.isUnderflow()     // Catch: java.nio.charset.CharacterCodingException -> L70
                if (r4 == 0) goto L5a
                int r1 = r6.remaining()     // Catch: java.nio.charset.CharacterCodingException -> L70
                if (r1 <= 0) goto L43
                r5.carryOver = r6     // Catch: java.nio.charset.CharacterCodingException -> L70
            L43:
                java.nio.CharBuffer r6 = java.nio.CharBuffer.wrap(r2)     // Catch: java.nio.charset.CharacterCodingException -> L70
                java.lang.ThreadLocal<java.nio.charset.CharsetEncoder> r1 = com.google.firebase.database.tubesock.MessageBuilderFactory.TextBuilder.localEncoder     // Catch: java.nio.charset.CharacterCodingException -> L70
                java.lang.Object r1 = r1.get()     // Catch: java.nio.charset.CharacterCodingException -> L70
                java.nio.charset.CharsetEncoder r1 = (java.nio.charset.CharsetEncoder) r1     // Catch: java.nio.charset.CharacterCodingException -> L70
                r1.encode(r6)     // Catch: java.nio.charset.CharacterCodingException -> L70
                r2.flip()     // Catch: java.nio.charset.CharacterCodingException -> L70
                java.lang.String r6 = r2.toString()     // Catch: java.nio.charset.CharacterCodingException -> L70
                return r6
            L5a:
                boolean r3 = r3.isOverflow()     // Catch: java.nio.charset.CharacterCodingException -> L70
                if (r3 == 0) goto L21
                int r1 = r1 * 2
                int r1 = r1 + 1
                java.nio.CharBuffer r3 = java.nio.CharBuffer.allocate(r1)     // Catch: java.nio.charset.CharacterCodingException -> L70
                r2.flip()     // Catch: java.nio.charset.CharacterCodingException -> L70
                r3.put(r2)     // Catch: java.nio.charset.CharacterCodingException -> L70
                r2 = r3
                goto L21
            L70:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.MessageBuilderFactory.TextBuilder.decodeStringStreaming(byte[]):java.lang.String");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private java.nio.ByteBuffer getBuffer(byte[] r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.nio.ByteBuffer r0 = r2.carryOver
                if (r0 == 0) goto L22
                int r1 = r3.length
                int r0 = r0.remaining()
                int r1 = r1 + r0
                java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r1)
                java.nio.ByteBuffer r1 = r2.carryOver
                r0.put(r1)
                r1 = 0
                r2.carryOver = r1
                r0.put(r3)
                r0.flip()
                return r0
            L22:
                java.nio.ByteBuffer r3 = java.nio.ByteBuffer.wrap(r3)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.MessageBuilderFactory.TextBuilder.getBuffer(byte[]):java.nio.ByteBuffer");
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
    static com.google.firebase.database.tubesock.MessageBuilderFactory.Builder builder(byte r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2
            if (r1 != r0) goto Le
            com.google.firebase.database.tubesock.MessageBuilderFactory$BinaryBuilder r1 = new com.google.firebase.database.tubesock.MessageBuilderFactory$BinaryBuilder
            r1.<init>()
            return r1
        Le:
            com.google.firebase.database.tubesock.MessageBuilderFactory$TextBuilder r1 = new com.google.firebase.database.tubesock.MessageBuilderFactory$TextBuilder
            r1.<init>()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.tubesock.MessageBuilderFactory.builder(byte):com.google.firebase.database.tubesock.MessageBuilderFactory$Builder");
    }
}
