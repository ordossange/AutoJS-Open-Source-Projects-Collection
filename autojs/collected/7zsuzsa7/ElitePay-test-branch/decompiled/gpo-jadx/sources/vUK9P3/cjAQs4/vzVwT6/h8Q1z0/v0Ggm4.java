package vUK9P3.cjAQs4.vzVwT6.h8Q1z0;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public class v0Ggm4 extends Thread {
    private ntZa21 callback;
    private String imgPath;
    private Bitmap scanBitmap;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public v0Ggm4(java.lang.String r2, vUK9P3.cjAQs4.vzVwT6.h8Q1z0.ntZa21 r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.imgPath = r2
            r1.callback = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.h8Q1z0.v0Ggm4.<init>(java.lang.String, vUK9P3.cjAQs4.vzVwT6.h8Q1z0.ntZa21):void");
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
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.run()
            java.lang.String r0 = r5.imgPath
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto La3
            vUK9P3.cjAQs4.vzVwT6.h8Q1z0.ntZa21 r0 = r5.callback
            if (r0 != 0) goto L16
            goto La3
        L16:
            android.graphics.BitmapFactory$Options r0 = new android.graphics.BitmapFactory$Options
            r0.<init>()
            r1 = 1
            r0.inJustDecodeBounds = r1
            java.lang.String r2 = r5.imgPath
            android.graphics.Bitmap r2 = android.graphics.BitmapFactory.decodeFile(r2, r0)
            r5.scanBitmap = r2
            r2 = 0
            r0.inJustDecodeBounds = r2
            int r2 = r0.outHeight
            float r2 = (float) r2
            r3 = 1137180672(0x43c80000, float:400.0)
            float r2 = r2 / r3
            int r2 = (int) r2
            if (r2 > 0) goto L33
            goto L34
        L33:
            r1 = r2
        L34:
            r0.inSampleSize = r1
            java.lang.String r1 = r5.imgPath
            android.graphics.Bitmap r0 = android.graphics.BitmapFactory.decodeFile(r1, r0)
            r5.scanBitmap = r0
            com.google.zxing.MultiFormatReader r0 = new com.google.zxing.MultiFormatReader
            r0.<init>()
            java.util.Hashtable r1 = new java.util.Hashtable
            r2 = 2
            r1.<init>(r2)
            java.util.Vector r2 = new java.util.Vector
            r2.<init>()
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L68
            java.util.Vector r2 = new java.util.Vector
            r2.<init>()
            java.util.Set<com.google.zxing.BarcodeFormat> r3 = vUK9P3.cjAQs4.vzVwT6.h8Q1z0.stvGY4.ONE_D_FORMATS
            r2.addAll(r3)
            java.util.Set<com.google.zxing.BarcodeFormat> r3 = vUK9P3.cjAQs4.vzVwT6.h8Q1z0.stvGY4.QR_CODE_FORMATS
            r2.addAll(r3)
            java.util.Set<com.google.zxing.BarcodeFormat> r3 = vUK9P3.cjAQs4.vzVwT6.h8Q1z0.stvGY4.DATA_MATRIX_FORMATS
            r2.addAll(r3)
        L68:
            com.google.zxing.DecodeHintType r3 = com.google.zxing.DecodeHintType.POSSIBLE_FORMATS
            r1.put(r3, r2)
            com.google.zxing.DecodeHintType r2 = com.google.zxing.DecodeHintType.CHARACTER_SET
            java.lang.String r3 = "DDET"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r1.put(r2, r3)
            r0.setHints(r1)
            com.google.zxing.BinaryBitmap r1 = new com.google.zxing.BinaryBitmap     // Catch: java.lang.Exception -> L91
            com.google.zxing.common.HybridBinarizer r2 = new com.google.zxing.common.HybridBinarizer     // Catch: java.lang.Exception -> L91
            vUK9P3.cjAQs4.vzVwT6.h8Q1z0.hfbTq5 r3 = new vUK9P3.cjAQs4.vzVwT6.h8Q1z0.hfbTq5     // Catch: java.lang.Exception -> L91
            android.graphics.Bitmap r4 = r5.scanBitmap     // Catch: java.lang.Exception -> L91
            r3.<init>(r4)     // Catch: java.lang.Exception -> L91
            r2.<init>(r3)     // Catch: java.lang.Exception -> L91
            r1.<init>(r2)     // Catch: java.lang.Exception -> L91
            com.google.zxing.Result r0 = r0.decodeWithState(r1)     // Catch: java.lang.Exception -> L91
            goto L96
        L91:
            r0 = move-exception
            r0.printStackTrace()
            r0 = 0
        L96:
            if (r0 == 0) goto L9e
            vUK9P3.cjAQs4.vzVwT6.h8Q1z0.ntZa21 r1 = r5.callback
            r1.onImageDecodeSuccess(r0)
            goto La3
        L9e:
            vUK9P3.cjAQs4.vzVwT6.h8Q1z0.ntZa21 r0 = r5.callback
            r0.onImageDecodeFailed()
        La3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.h8Q1z0.v0Ggm4.run():void");
    }
}
