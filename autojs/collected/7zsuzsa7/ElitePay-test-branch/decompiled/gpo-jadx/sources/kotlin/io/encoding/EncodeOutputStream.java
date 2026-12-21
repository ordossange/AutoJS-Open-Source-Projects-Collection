package kotlin.io.encoding;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.OutputStream;
import kotlin.Metadata;

/* JADX INFO: compiled from: Base64IOStream.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ'\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\tJ'\u0010\u0013\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\tJ'\u0010\u0017\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010#\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u001fR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010$R\u0014\u0010%\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001d¨\u0006&"}, d2 = {"Lkotlin/io/encoding/EncodeOutputStream;", "Ljava/io/OutputStream;", "output", "Lkotlin/io/encoding/Base64;", "base64", "<init>", "(Ljava/io/OutputStream;Lkotlin/io/encoding/Base64;)V", "", "checkOpen", "()V", "close", "", FirebaseAnalytics.Param.SOURCE, "", "startIndex", "endIndex", "copyIntoByteBuffer", "([BII)I", "encodeByteBufferIntoOutput", "encodeIntoOutput", "flush", TypedValues.CycleType.S_WAVE_OFFSET, "length", "write", "([BII)V", "b", "(I)V", "Lkotlin/io/encoding/Base64;", "byteBuffer", "[B", "byteBufferLength", "I", "", "isClosed", "Z", "lineLength", "Ljava/io/OutputStream;", "symbolBuffer", "kotlin-stdlib"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class EncodeOutputStream extends OutputStream {
    private final Base64 base64;
    private final byte[] byteBuffer;
    private int byteBufferLength;
    private boolean isClosed;
    private int lineLength;
    private final OutputStream output;
    private final byte[] symbolBuffer;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public EncodeOutputStream(java.io.OutputStream r2, kotlin.io.encoding.Base64 r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "output"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "base64"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r1.<init>()
            r1.output = r2
            r1.base64 = r3
            boolean r2 = r3.isMimeScheme$kotlin_stdlib()
            if (r2 == 0) goto L1f
            r2 = 76
            goto L20
        L1f:
            r2 = -1
        L20:
            r1.lineLength = r2
            r2 = 1024(0x400, float:1.435E-42)
            byte[] r2 = new byte[r2]
            r1.symbolBuffer = r2
            r2 = 3
            byte[] r2 = new byte[r2]
            r1.byteBuffer = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.encoding.EncodeOutputStream.<init>(java.io.OutputStream, kotlin.io.encoding.Base64):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.io.OutputStream
    public void write(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.checkOpen()
            byte[] r0 = r3.byteBuffer
            int r1 = r3.byteBufferLength
            int r2 = r1 + 1
            r3.byteBufferLength = r2
            byte r4 = (byte) r4
            r0[r1] = r4
            r4 = 3
            if (r2 != r4) goto L19
            r3.encodeByteBufferIntoOutput()
        L19:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.encoding.EncodeOutputStream.write(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.io.OutputStream
    public void write(byte[] r5, int r6, int r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "source"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r4.checkOpen()
            if (r6 < 0) goto L72
            if (r7 < 0) goto L72
            int r0 = r6 + r7
            int r1 = r5.length
            if (r0 > r1) goto L72
            if (r7 != 0) goto L19
            return
        L19:
            int r7 = r4.byteBufferLength
            java.lang.String r1 = "Check failed."
            r2 = 3
            if (r7 >= r2) goto L68
            if (r7 == 0) goto L2c
            int r7 = r4.copyIntoByteBuffer(r5, r6, r0)
            int r6 = r6 + r7
            int r7 = r4.byteBufferLength
            if (r7 == 0) goto L2c
            return
        L2c:
            int r7 = r6 + 3
            if (r7 > r0) goto L5e
            kotlin.io.encoding.Base64 r7 = r4.base64
            boolean r7 = r7.isMimeScheme$kotlin_stdlib()
            if (r7 == 0) goto L3b
            int r7 = r4.lineLength
            goto L3e
        L3b:
            byte[] r7 = r4.symbolBuffer
            int r7 = r7.length
        L3e:
            int r7 = r7 / 4
            int r3 = r0 - r6
            int r3 = r3 / r2
            int r7 = java.lang.Math.min(r7, r3)
            int r3 = r7 * 3
            int r3 = r3 + r6
            int r6 = r4.encodeIntoOutput(r5, r6, r3)
            int r7 = r7 * 4
            if (r6 != r7) goto L54
            r6 = r3
            goto L2c
        L54:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = r1.toString()
            r5.<init>(r6)
            throw r5
        L5e:
            byte[] r7 = r4.byteBuffer
            r1 = 0
            kotlin.collections.ArraysKt.copyInto(r5, r7, r1, r6, r0)
            int r0 = r0 - r6
            r4.byteBufferLength = r0
            return
        L68:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = r1.toString()
            r5.<init>(r6)
            throw r5
        L72:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "offset: "
            r1.<init>(r2)
            java.lang.StringBuilder r6 = r1.append(r6)
            java.lang.String r1 = ", length: "
            java.lang.StringBuilder r6 = r6.append(r1)
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r7 = ", source size: "
            java.lang.StringBuilder r6 = r6.append(r7)
            int r5 = r5.length
            java.lang.StringBuilder r5 = r6.append(r5)
            java.lang.String r5 = r5.toString()
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.encoding.EncodeOutputStream.write(byte[], int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.checkOpen()
            java.io.OutputStream r0 = r1.output
            r0.flush()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.encoding.EncodeOutputStream.flush():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isClosed
            if (r0 != 0) goto L18
            r0 = 1
            r1.isClosed = r0
            int r0 = r1.byteBufferLength
            if (r0 == 0) goto L13
            r1.encodeByteBufferIntoOutput()
        L13:
            java.io.OutputStream r0 = r1.output
            r0.close()
        L18:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.encoding.EncodeOutputStream.close():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final int copyIntoByteBuffer(byte[] r5, int r6, int r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.byteBufferLength
            r1 = 3
            int r0 = 3 - r0
            int r7 = r7 - r6
            int r7 = java.lang.Math.min(r0, r7)
            byte[] r0 = r4.byteBuffer
            int r2 = r4.byteBufferLength
            int r3 = r6 + r7
            kotlin.collections.ArraysKt.copyInto(r5, r0, r2, r6, r3)
            int r5 = r4.byteBufferLength
            int r5 = r5 + r7
            r4.byteBufferLength = r5
            if (r5 != r1) goto L22
            r4.encodeByteBufferIntoOutput()
        L22:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.encoding.EncodeOutputStream.copyIntoByteBuffer(byte[], int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void encodeByteBufferIntoOutput() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r0 = r3.byteBuffer
            int r1 = r3.byteBufferLength
            r2 = 0
            int r0 = r3.encodeIntoOutput(r0, r2, r1)
            r1 = 4
            if (r0 != r1) goto L14
            r3.byteBufferLength = r2
            return
        L14:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Check failed."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.encoding.EncodeOutputStream.encodeByteBufferIntoOutput():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final int encodeIntoOutput(byte[] r7, int r8, int r9) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            kotlin.io.encoding.Base64 r0 = r6.base64
            byte[] r2 = r6.symbolBuffer
            r3 = 0
            r1 = r7
            r4 = r8
            r5 = r9
            int r7 = r0.encodeIntoByteArray(r1, r2, r3, r4, r5)
            int r8 = r6.lineLength
            if (r8 != 0) goto L33
            java.io.OutputStream r8 = r6.output
            kotlin.io.encoding.Base64$Default r9 = kotlin.io.encoding.Base64.INSTANCE
            byte[] r9 = r9.getMimeLineSeparatorSymbols$kotlin_stdlib()
            r8.write(r9)
            r8 = 76
            r6.lineLength = r8
            if (r7 > r8) goto L27
            goto L33
        L27:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Check failed."
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L33:
            java.io.OutputStream r8 = r6.output
            byte[] r9 = r6.symbolBuffer
            r0 = 0
            r8.write(r9, r0, r7)
            int r8 = r6.lineLength
            int r8 = r8 - r7
            r6.lineLength = r8
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.encoding.EncodeOutputStream.encodeIntoOutput(byte[], int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void checkOpen() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.isClosed
            if (r0 != 0) goto La
            return
        La:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "The output stream is closed."
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.encoding.EncodeOutputStream.checkOpen():void");
    }
}
