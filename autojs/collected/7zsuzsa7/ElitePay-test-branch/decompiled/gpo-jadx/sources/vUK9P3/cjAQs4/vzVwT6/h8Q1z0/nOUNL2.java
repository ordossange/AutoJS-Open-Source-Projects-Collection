package vUK9P3.cjAQs4.vzVwT6.h8Q1z0;

import android.os.Handler;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import java.util.Hashtable;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0;

/* JADX INFO: loaded from: classes2.dex */
public final class nOUNL2 extends Thread {
    private final cYIow0 activity;
    private final Vector<BarcodeFormat> decodeFormats;
    private Handler handler;
    private final CountDownLatch handlerInitLatch;
    private final Hashtable<DecodeHintType, Object> hints;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public nOUNL2(vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0 r3, com.google.zxing.ResultPointCallback r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            r2.activity = r3
            java.util.concurrent.CountDownLatch r3 = new java.util.concurrent.CountDownLatch
            r0 = 1
            r3.<init>(r0)
            r2.handlerInitLatch = r3
            java.util.Hashtable r3 = new java.util.Hashtable
            r3.<init>()
            r2.hints = r3
            java.util.Vector r0 = new java.util.Vector
            r0.<init>()
            r2.decodeFormats = r0
            java.util.Set<com.google.zxing.BarcodeFormat> r1 = vUK9P3.cjAQs4.vzVwT6.h8Q1z0.stvGY4.ONE_D_FORMATS
            r0.addAll(r1)
            java.util.Set<com.google.zxing.BarcodeFormat> r1 = vUK9P3.cjAQs4.vzVwT6.h8Q1z0.stvGY4.QR_CODE_FORMATS
            r0.addAll(r1)
            java.util.Set<com.google.zxing.BarcodeFormat> r1 = vUK9P3.cjAQs4.vzVwT6.h8Q1z0.stvGY4.DATA_MATRIX_FORMATS
            r0.addAll(r1)
            com.google.zxing.DecodeHintType r1 = com.google.zxing.DecodeHintType.POSSIBLE_FORMATS
            r3.put(r1, r0)
            com.google.zxing.DecodeHintType r0 = com.google.zxing.DecodeHintType.CHARACTER_SET
            java.lang.String r1 = "DDEW"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r3.put(r0, r1)
            com.google.zxing.DecodeHintType r0 = com.google.zxing.DecodeHintType.NEED_RESULT_POINT_CALLBACK
            r3.put(r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.h8Q1z0.nOUNL2.<init>(vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0, com.google.zxing.ResultPointCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.os.Handler getHandler() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.CountDownLatch r0 = r1.handlerInitLatch     // Catch: java.lang.InterruptedException -> La
            r0.await()     // Catch: java.lang.InterruptedException -> La
        La:
            android.os.Handler r0 = r1.handler
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.h8Q1z0.nOUNL2.getHandler():android.os.Handler");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Looper.prepare()
            vUK9P3.cjAQs4.vzVwT6.h8Q1z0.ilCo95 r0 = new vUK9P3.cjAQs4.vzVwT6.h8Q1z0.ilCo95
            vUK9P3.cjAQs4.vzVwT6.wIPNN9.cYIow0 r1 = r3.activity
            java.util.Hashtable<com.google.zxing.DecodeHintType, java.lang.Object> r2 = r3.hints
            r0.<init>(r1, r2)
            r3.handler = r0
            java.util.concurrent.CountDownLatch r0 = r3.handlerInitLatch
            r0.countDown()
            android.os.Looper.loop()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.h8Q1z0.nOUNL2.run():void");
    }
}
