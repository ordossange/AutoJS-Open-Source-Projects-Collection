package vUK9P3.cjAQs4.vzVwT6.h8Q1z0;

import android.os.Handler;
import com.google.zxing.MultiFormatReader;
import vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0;

/* JADX INFO: loaded from: classes2.dex */
public final class ilCo95 extends Handler {
    private static final String TAG;
    private final cYIow0 activity;
    private final MultiFormatReader multiFormatReader;
    private boolean running;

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
            r1 = 0
            java.lang.String r0 = "DDEn"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.cjAQs4.vzVwT6.h8Q1z0.ilCo95.TAG = r0
            goto Le
        La:
            r0 = 1
            if (r0 == 0) goto La
            goto Le
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.h8Q1z0.ilCo95.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    ilCo95(vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0 r2, java.util.Map<com.google.zxing.DecodeHintType, java.lang.Object> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 1
            r1.running = r0
            com.google.zxing.MultiFormatReader r0 = new com.google.zxing.MultiFormatReader
            r0.<init>()
            r1.multiFormatReader = r0
            r0.setHints(r3)
            r1.activity = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.h8Q1z0.ilCo95.<init>(vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0, java.util.Map):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void decode(byte[] r7, int r8, int r9) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r7.length
            byte[] r0 = new byte[r0]
            r1 = 0
            r2 = r1
        La:
            if (r2 >= r9) goto L22
            r3 = r1
        Ld:
            if (r3 >= r8) goto L1f
            int r4 = r3 * r9
            int r4 = r4 + r9
            int r4 = r4 - r2
            int r4 = r4 + (-1)
            int r5 = r2 * r8
            int r5 = r5 + r3
            r5 = r7[r5]
            r0[r4] = r5
            int r3 = r3 + 1
            goto Ld
        L1f:
            int r2 = r2 + 1
            goto La
        L22:
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0 r7 = r6.activity
            vUK9P3.cjAQs4.vzVwT6.xB64a0.vQ7bd2 r7 = r7.getCameraManager()
            com.google.zxing.PlanarYUVLuminanceSource r7 = r7.buildLuminanceSource(r0, r9, r8)
            if (r7 == 0) goto L50
            com.google.zxing.BinaryBitmap r8 = new com.google.zxing.BinaryBitmap
            com.google.zxing.common.HybridBinarizer r9 = new com.google.zxing.common.HybridBinarizer
            r9.<init>(r7)
            r8.<init>(r9)
            com.google.zxing.MultiFormatReader r7 = r6.multiFormatReader     // Catch: java.lang.Throwable -> L44 com.google.zxing.ReaderException -> L4b
            com.google.zxing.Result r7 = r7.decodeWithState(r8)     // Catch: java.lang.Throwable -> L44 com.google.zxing.ReaderException -> L4b
            com.google.zxing.MultiFormatReader r8 = r6.multiFormatReader
            r8.reset()
            goto L51
        L44:
            r7 = move-exception
            com.google.zxing.MultiFormatReader r8 = r6.multiFormatReader
            r8.reset()
            throw r7
        L4b:
            com.google.zxing.MultiFormatReader r7 = r6.multiFormatReader
            r7.reset()
        L50:
            r7 = 0
        L51:
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0 r8 = r6.activity
            android.os.Handler r8 = r8.getHandler()
            if (r7 == 0) goto L64
            if (r8 == 0) goto L6e
            r9 = 3
            android.os.Message r7 = android.os.Message.obtain(r8, r9, r7)
            r7.sendToTarget()
            goto L6e
        L64:
            if (r8 == 0) goto L6e
            r7 = 2
            android.os.Message r7 = android.os.Message.obtain(r8, r7)
            r7.sendToTarget()
        L6e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.h8Q1z0.ilCo95.decode(byte[], int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.os.Handler
    public void handleMessage(android.os.Message r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.running
            if (r0 != 0) goto La
            return
        La:
            int r0 = r3.what
            r1 = 1
            if (r0 == r1) goto L1e
            r3 = 5
            if (r0 == r3) goto L13
            goto L29
        L13:
            r3 = 0
            r2.running = r3
            android.os.Looper r3 = android.os.Looper.myLooper()
            r3.quit()
            goto L29
        L1e:
            java.lang.Object r0 = r3.obj
            byte[] r0 = (byte[]) r0
            int r1 = r3.arg1
            int r3 = r3.arg2
            r2.decode(r0, r1, r3)
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.h8Q1z0.ilCo95.handleMessage(android.os.Message):void");
    }
}
