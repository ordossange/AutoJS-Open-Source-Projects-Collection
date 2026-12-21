package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;

/* JADX INFO: loaded from: classes.dex */
public class Utf8Old extends Utf8 {
    private static final ThreadLocal<Cache> CACHE;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Utf8Old() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.Utf8Old.<init>():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class Cache {
        final CharsetDecoder decoder;
        final CharsetEncoder encoder;
        CharSequence lastInput;
        ByteBuffer lastOutput;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Cache() {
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
                r1.lastInput = r0
                r1.lastOutput = r0
                java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8
                java.nio.charset.CharsetEncoder r0 = r0.newEncoder()
                r1.encoder = r0
                java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8
                java.nio.charset.CharsetDecoder r0 = r0.newDecoder()
                r1.decoder = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.Utf8Old.Cache.<init>():void");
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
    static {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.emoji2.text.flatbuffer.Utf8Old$$ExternalSyntheticLambda0 r0 = new androidx.emoji2.text.flatbuffer.Utf8Old$$ExternalSyntheticLambda0
            r0.<init>()
            java.lang.ThreadLocal r0 = java.lang.ThreadLocal.withInitial(r0)
            androidx.emoji2.text.flatbuffer.Utf8Old.CACHE = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.Utf8Old.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ androidx.emoji2.text.flatbuffer.Utf8Old.Cache lambda$static$0() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.emoji2.text.flatbuffer.Utf8Old$Cache r0 = new androidx.emoji2.text.flatbuffer.Utf8Old$Cache
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.Utf8Old.lambda$static$0():androidx.emoji2.text.flatbuffer.Utf8Old$Cache");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.emoji2.text.flatbuffer.Utf8
    public int encodedLength(java.lang.CharSequence r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.ThreadLocal<androidx.emoji2.text.flatbuffer.Utf8Old$Cache> r0 = androidx.emoji2.text.flatbuffer.Utf8Old.CACHE
            java.lang.Object r0 = r0.get()
            androidx.emoji2.text.flatbuffer.Utf8Old$Cache r0 = (androidx.emoji2.text.flatbuffer.Utf8Old.Cache) r0
            int r1 = r5.length()
            float r1 = (float) r1
            java.nio.charset.CharsetEncoder r2 = r0.encoder
            float r2 = r2.maxBytesPerChar()
            float r1 = r1 * r2
            int r1 = (int) r1
            java.nio.ByteBuffer r2 = r0.lastOutput
            if (r2 == 0) goto L26
            java.nio.ByteBuffer r2 = r0.lastOutput
            int r2 = r2.capacity()
            if (r2 >= r1) goto L32
        L26:
            r2 = 128(0x80, float:1.8E-43)
            int r1 = java.lang.Math.max(r2, r1)
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r1)
            r0.lastOutput = r1
        L32:
            java.nio.ByteBuffer r1 = r0.lastOutput
            r1.clear()
            r0.lastInput = r5
            boolean r1 = r5 instanceof java.nio.CharBuffer
            if (r1 == 0) goto L40
            java.nio.CharBuffer r5 = (java.nio.CharBuffer) r5
            goto L44
        L40:
            java.nio.CharBuffer r5 = java.nio.CharBuffer.wrap(r5)
        L44:
            java.nio.charset.CharsetEncoder r1 = r0.encoder
            java.nio.ByteBuffer r2 = r0.lastOutput
            r3 = 1
            java.nio.charset.CoderResult r5 = r1.encode(r5, r2, r3)
            boolean r1 = r5.isError()
            if (r1 == 0) goto L60
            r5.throwException()     // Catch: java.nio.charset.CharacterCodingException -> L57
            goto L60
        L57:
            r5 = move-exception
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "bad character encoding"
            r0.<init>(r1, r5)
            throw r0
        L60:
            java.nio.ByteBuffer r5 = r0.lastOutput
            r5.flip()
            java.nio.ByteBuffer r5 = r0.lastOutput
            int r5 = r5.remaining()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.Utf8Old.encodedLength(java.lang.CharSequence):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.emoji2.text.flatbuffer.Utf8
    public void encodeUtf8(java.lang.CharSequence r3, java.nio.ByteBuffer r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.ThreadLocal<androidx.emoji2.text.flatbuffer.Utf8Old$Cache> r0 = androidx.emoji2.text.flatbuffer.Utf8Old.CACHE
            java.lang.Object r0 = r0.get()
            androidx.emoji2.text.flatbuffer.Utf8Old$Cache r0 = (androidx.emoji2.text.flatbuffer.Utf8Old.Cache) r0
            java.lang.CharSequence r1 = r0.lastInput
            if (r1 == r3) goto L14
            r2.encodedLength(r3)
        L14:
            java.nio.ByteBuffer r3 = r0.lastOutput
            r4.put(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.Utf8Old.encodeUtf8(java.lang.CharSequence, java.nio.ByteBuffer):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.emoji2.text.flatbuffer.Utf8
    public java.lang.String decodeUtf8(java.nio.ByteBuffer r2, int r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.ThreadLocal<androidx.emoji2.text.flatbuffer.Utf8Old$Cache> r0 = androidx.emoji2.text.flatbuffer.Utf8Old.CACHE
            java.lang.Object r0 = r0.get()
            androidx.emoji2.text.flatbuffer.Utf8Old$Cache r0 = (androidx.emoji2.text.flatbuffer.Utf8Old.Cache) r0
            java.nio.charset.CharsetDecoder r0 = r0.decoder
            r0.reset()
            java.nio.ByteBuffer r2 = r2.duplicate()
            r2.position(r3)
            int r3 = r3 + r4
            r2.limit(r3)
            java.nio.CharBuffer r2 = r0.decode(r2)     // Catch: java.nio.charset.CharacterCodingException -> L26
            java.lang.String r2 = r2.toString()     // Catch: java.nio.charset.CharacterCodingException -> L26
            return r2
        L26:
            r2 = move-exception
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Bad encoding"
            r3.<init>(r4, r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.flatbuffer.Utf8Old.decodeUtf8(java.nio.ByteBuffer, int, int):java.lang.String");
    }
}
