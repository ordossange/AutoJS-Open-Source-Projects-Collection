package vUK9P3.vj.teUXU7.zQOAa7;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public class sRf8J2 {
    private static final int BLACK = -16777216;
    private static final int WHITE = -1;
    private static Bitmap bitmap;
    private static Context mcontext;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public sRf8J2() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.zQOAa7.sRf8J2.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String bOia25(byte[] r7, int r8, int r9, java.lang.String r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.kQTar4 r0 = new vUK9P3.rjO3K1.kQTar4     // Catch: java.lang.Exception -> L65
            r0.<init>()     // Catch: java.lang.Exception -> L65
            vUK9P3.rjO3K1.qHTYW2.fV5820 r7 = r0.encode(r7, r8, r9)     // Catch: java.lang.Exception -> L65
            int r0 = r8 * r9
            int[] r1 = new int[r0]     // Catch: java.lang.Exception -> L65
            r0 = 0
            r2 = r0
        L14:
            if (r2 >= r9) goto L31
            r3 = r0
        L17:
            if (r3 >= r8) goto L2e
            boolean r4 = r7.get(r3, r2)     // Catch: java.lang.Exception -> L65
            if (r4 == 0) goto L25
            int r4 = r2 * r8
            int r4 = r4 + r3
            r1[r4] = r0     // Catch: java.lang.Exception -> L65
            goto L2b
        L25:
            int r4 = r2 * r8
            int r4 = r4 + r3
            r5 = -1
            r1[r4] = r5     // Catch: java.lang.Exception -> L65
        L2b:
            int r3 = r3 + 1
            goto L17
        L2e:
            int r2 = r2 + 1
            goto L14
        L31:
            android.graphics.Bitmap$Config r6 = android.graphics.Bitmap.Config.RGB_565     // Catch: java.lang.Exception -> L65
            r2 = 0
            r3 = r8
            r4 = r8
            r5 = r9
            android.graphics.Bitmap r7 = android.graphics.Bitmap.createBitmap(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> L65
            if (r7 == 0) goto L4d
            android.graphics.Bitmap$CompressFormat r8 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.lang.Exception -> L65
            java.io.FileOutputStream r9 = new java.io.FileOutputStream     // Catch: java.lang.Exception -> L65
            r9.<init>(r10)     // Catch: java.lang.Exception -> L65
            r10 = 100
            boolean r8 = r7.compress(r8, r10, r9)     // Catch: java.lang.Exception -> L65
            if (r8 == 0) goto L4d
            r0 = 1
        L4d:
            if (r7 == 0) goto L58
            boolean r8 = r7.isRecycled()     // Catch: java.lang.Exception -> L65
            if (r8 != 0) goto L58
            r7.recycle()     // Catch: java.lang.Exception -> L65
        L58:
            if (r0 == 0) goto L5d
            java.lang.String r7 = "true"
            goto L64
        L5d:
            if (r7 != 0) goto L62
            java.lang.String r7 = "bitmap创建失败"
            goto L64
        L62:
            java.lang.String r7 = "bitmap 写入文件出错"
        L64:
            return r7
        L65:
            r7 = move-exception
            r7.printStackTrace()
            java.lang.String r7 = "DD07P"
            java.lang.String r7 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.zQOAa7.sRf8J2.bOia25(byte[], int, int, java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static android.graphics.Bitmap cppeM2(java.lang.String r5, int r6, int r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.oned.Code128Writer r0 = new com.google.zxing.oned.Code128Writer
            r0.<init>()
            com.google.zxing.BarcodeFormat r1 = com.google.zxing.BarcodeFormat.CODE_128     // Catch: com.google.zxing.WriterException -> L36
            r2 = 350(0x15e, float:4.9E-43)
            com.google.zxing.common.BitMatrix r5 = r0.encode(r5, r1, r2, r2)     // Catch: com.google.zxing.WriterException -> L36
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: com.google.zxing.WriterException -> L36
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r6, r7, r0)     // Catch: com.google.zxing.WriterException -> L36
            vUK9P3.vj.teUXU7.zQOAa7.sRf8J2.bitmap = r0     // Catch: com.google.zxing.WriterException -> L36
            r0 = 0
            r1 = r0
        L1c:
            if (r1 >= r6) goto L3a
            r2 = r0
        L1f:
            if (r2 >= r7) goto L33
            android.graphics.Bitmap r3 = vUK9P3.vj.teUXU7.zQOAa7.sRf8J2.bitmap     // Catch: com.google.zxing.WriterException -> L36
            boolean r4 = r5.get(r1, r2)     // Catch: com.google.zxing.WriterException -> L36
            if (r4 == 0) goto L2c
            r4 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            goto L2d
        L2c:
            r4 = -1
        L2d:
            r3.setPixel(r1, r2, r4)     // Catch: com.google.zxing.WriterException -> L36
            int r2 = r2 + 1
            goto L1f
        L33:
            int r1 = r1 + 1
            goto L1c
        L36:
            r5 = move-exception
            r5.printStackTrace()
        L3a:
            android.graphics.Bitmap r5 = vUK9P3.vj.teUXU7.zQOAa7.sRf8J2.bitmap
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.zQOAa7.sRf8J2.cppeM2(java.lang.String, int, int):android.graphics.Bitmap");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static android.graphics.Bitmap ffgsG0(android.graphics.Bitmap r9, android.graphics.Bitmap r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r9 != 0) goto L9
            return r0
        L9:
            if (r10 != 0) goto Lc
            return r9
        Lc:
            int r1 = r9.getWidth()
            int r2 = r9.getHeight()
            int r3 = r10.getWidth()
            int r4 = r10.getHeight()
            if (r1 == 0) goto L60
            if (r2 != 0) goto L21
            goto L60
        L21:
            if (r3 == 0) goto L5f
            if (r4 != 0) goto L26
            goto L5f
        L26:
            float r5 = (float) r1
            r6 = 1065353216(0x3f800000, float:1.0)
            float r5 = r5 * r6
            r6 = 1084227584(0x40a00000, float:5.0)
            float r5 = r5 / r6
            float r6 = (float) r3
            float r5 = r5 / r6
            android.graphics.Bitmap$Config r6 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r6 = android.graphics.Bitmap.createBitmap(r1, r2, r6)
            android.graphics.Canvas r7 = new android.graphics.Canvas     // Catch: java.lang.Exception -> L5a
            r7.<init>(r6)     // Catch: java.lang.Exception -> L5a
            r8 = 0
            r7.drawBitmap(r9, r8, r8, r0)     // Catch: java.lang.Exception -> L5a
            int r9 = r1 / 2
            float r9 = (float) r9     // Catch: java.lang.Exception -> L5a
            int r8 = r2 / 2
            float r8 = (float) r8     // Catch: java.lang.Exception -> L5a
            r7.scale(r5, r5, r9, r8)     // Catch: java.lang.Exception -> L5a
            int r1 = r1 - r3
            int r1 = r1 / 2
            float r9 = (float) r1     // Catch: java.lang.Exception -> L5a
            int r2 = r2 - r4
            int r2 = r2 / 2
            float r1 = (float) r2     // Catch: java.lang.Exception -> L5a
            r7.drawBitmap(r10, r9, r1, r0)     // Catch: java.lang.Exception -> L5a
            r7.save()     // Catch: java.lang.Exception -> L5a
            r7.restore()     // Catch: java.lang.Exception -> L5a
            r0 = r6
            goto L5e
        L5a:
            r9 = move-exception
            r9.getStackTrace()
        L5e:
            return r0
        L5f:
            return r9
        L60:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.zQOAa7.sRf8J2.ffgsG0(android.graphics.Bitmap, android.graphics.Bitmap):android.graphics.Bitmap");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static android.graphics.Bitmap h1Ca30(java.lang.String r19, android.graphics.Bitmap r20, int r21) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.zQOAa7.sRf8J2.h1Ca30(java.lang.String, android.graphics.Bitmap, int):android.graphics.Bitmap");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean h1Ca30(java.lang.String r10, int r11, int r12, android.graphics.Bitmap r13, java.io.File r14) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r10 == 0) goto L86
            java.lang.String r1 = ""
            boolean r1 = r1.equals(r10)     // Catch: java.io.IOException -> L80 com.google.zxing.WriterException -> L82
            if (r1 == 0) goto L12
            goto L86
        L12:
            java.util.HashMap r7 = new java.util.HashMap     // Catch: java.io.IOException -> L80 com.google.zxing.WriterException -> L82
            r7.<init>()     // Catch: java.io.IOException -> L80 com.google.zxing.WriterException -> L82
            com.google.zxing.EncodeHintType r1 = com.google.zxing.EncodeHintType.CHARACTER_SET     // Catch: java.io.IOException -> L80 com.google.zxing.WriterException -> L82
            java.lang.String r2 = "utf-8"
            r7.put(r1, r2)     // Catch: java.io.IOException -> L80 com.google.zxing.WriterException -> L82
            com.google.zxing.EncodeHintType r1 = com.google.zxing.EncodeHintType.ERROR_CORRECTION     // Catch: java.io.IOException -> L80 com.google.zxing.WriterException -> L82
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r2 = com.google.zxing.qrcode.decoder.ErrorCorrectionLevel.H     // Catch: java.io.IOException -> L80 com.google.zxing.WriterException -> L82
            r7.put(r1, r2)     // Catch: java.io.IOException -> L80 com.google.zxing.WriterException -> L82
            com.google.zxing.qrcode.QRCodeWriter r2 = new com.google.zxing.qrcode.QRCodeWriter     // Catch: java.io.IOException -> L80 com.google.zxing.WriterException -> L82
            r2.<init>()     // Catch: java.io.IOException -> L80 com.google.zxing.WriterException -> L82
            com.google.zxing.BarcodeFormat r4 = com.google.zxing.BarcodeFormat.QR_CODE     // Catch: java.io.IOException -> L80 com.google.zxing.WriterException -> L82
            r3 = r10
            r5 = r11
            r6 = r12
            com.google.zxing.common.BitMatrix r10 = r2.encode(r3, r4, r5, r6, r7)     // Catch: java.io.IOException -> L80 com.google.zxing.WriterException -> L82
            int r1 = r11 * r12
            int[] r3 = new int[r1]     // Catch: java.io.IOException -> L80 com.google.zxing.WriterException -> L82
            r1 = r0
        L38:
            if (r1 >= r12) goto L57
            r2 = r0
        L3b:
            if (r2 >= r11) goto L54
            boolean r4 = r10.get(r2, r1)     // Catch: java.io.IOException -> L80 com.google.zxing.WriterException -> L82
            if (r4 == 0) goto L4b
            int r4 = r1 * r11
            int r4 = r4 + r2
            r5 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r3[r4] = r5     // Catch: java.io.IOException -> L80 com.google.zxing.WriterException -> L82
            goto L51
        L4b:
            int r4 = r1 * r11
            int r4 = r4 + r2
            r5 = -1
            r3[r4] = r5     // Catch: java.io.IOException -> L80 com.google.zxing.WriterException -> L82
        L51:
            int r2 = r2 + 1
            goto L3b
        L54:
            int r1 = r1 + 1
            goto L38
        L57:
            android.graphics.Bitmap$Config r10 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: java.io.IOException -> L80 com.google.zxing.WriterException -> L82
            android.graphics.Bitmap r10 = android.graphics.Bitmap.createBitmap(r11, r12, r10)     // Catch: java.io.IOException -> L80 com.google.zxing.WriterException -> L82
            r6 = 0
            r7 = 0
            r4 = 0
            r2 = r10
            r5 = r11
            r8 = r11
            r9 = r12
            r2.setPixels(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.io.IOException -> L80 com.google.zxing.WriterException -> L82
            if (r13 == 0) goto L6d
            android.graphics.Bitmap r10 = ffgsG0(r10, r13)     // Catch: java.io.IOException -> L80 com.google.zxing.WriterException -> L82
        L6d:
            if (r10 == 0) goto L7f
            android.graphics.Bitmap$CompressFormat r11 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.io.IOException -> L80 com.google.zxing.WriterException -> L82
            java.io.FileOutputStream r12 = new java.io.FileOutputStream     // Catch: java.io.IOException -> L80 com.google.zxing.WriterException -> L82
            r12.<init>(r14)     // Catch: java.io.IOException -> L80 com.google.zxing.WriterException -> L82
            r13 = 100
            boolean r10 = r10.compress(r11, r13, r12)     // Catch: java.io.IOException -> L80 com.google.zxing.WriterException -> L82
            if (r10 == 0) goto L7f
            r0 = 1
        L7f:
            return r0
        L80:
            r10 = move-exception
            goto L83
        L82:
            r10 = move-exception
        L83:
            r10.printStackTrace()
        L86:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.zQOAa7.sRf8J2.h1Ca30(java.lang.String, int, int, android.graphics.Bitmap, java.io.File):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static android.graphics.Bitmap m7bAl2(android.content.Context r10, java.lang.String r11, int r12, int r13, boolean r14) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = android.text.TextUtils.isEmpty(r11)
            r1 = 0
            if (r0 == 0) goto Ld
            return r1
        Ld:
            vUK9P3.vj.teUXU7.zQOAa7.sRf8J2.mcontext = r10
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            com.google.zxing.EncodeHintType r10 = com.google.zxing.EncodeHintType.CHARACTER_SET
            java.lang.String r0 = "DD073"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r7.put(r10, r0)
            com.google.zxing.EncodeHintType r10 = com.google.zxing.EncodeHintType.ERROR_CORRECTION
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r0 = com.google.zxing.qrcode.decoder.ErrorCorrectionLevel.H
            r7.put(r10, r0)
            com.google.zxing.MultiFormatWriter r2 = new com.google.zxing.MultiFormatWriter
            r2.<init>()
            com.google.zxing.BarcodeFormat r4 = com.google.zxing.BarcodeFormat.CODE_128     // Catch: com.google.zxing.WriterException -> L70
            r3 = r11
            r5 = r12
            r6 = r13
            com.google.zxing.common.BitMatrix r10 = r2.encode(r3, r4, r5, r6, r7)     // Catch: com.google.zxing.WriterException -> L70
            int r0 = r12 * r13
            int[] r3 = new int[r0]     // Catch: com.google.zxing.WriterException -> L70
            r0 = 0
            r2 = r0
        L3a:
            if (r2 >= r13) goto L59
            r4 = r0
        L3d:
            if (r4 >= r12) goto L56
            boolean r5 = r10.get(r4, r2)     // Catch: com.google.zxing.WriterException -> L70
            if (r5 == 0) goto L4d
            int r5 = r2 * r12
            int r5 = r5 + r4
            r6 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r3[r5] = r6     // Catch: com.google.zxing.WriterException -> L70
            goto L53
        L4d:
            int r5 = r2 * r12
            int r5 = r5 + r4
            r6 = -1
            r3[r5] = r6     // Catch: com.google.zxing.WriterException -> L70
        L53:
            int r4 = r4 + 1
            goto L3d
        L56:
            int r2 = r2 + 1
            goto L3a
        L59:
            android.graphics.Bitmap$Config r10 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: com.google.zxing.WriterException -> L70
            android.graphics.Bitmap r10 = android.graphics.Bitmap.createBitmap(r12, r13, r10)     // Catch: com.google.zxing.WriterException -> L70
            r6 = 0
            r7 = 0
            r4 = 0
            r2 = r10
            r5 = r12
            r8 = r12
            r9 = r13
            r2.setPixels(r3, r4, r5, r6, r7, r8, r9)     // Catch: com.google.zxing.WriterException -> L70
            if (r14 == 0) goto L6f
            android.graphics.Bitmap r10 = pDbyW9(r10, r11)     // Catch: com.google.zxing.WriterException -> L70
        L6f:
            return r10
        L70:
            r10 = move-exception
            r10.printStackTrace()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.zQOAa7.sRf8J2.m7bAl2(android.content.Context, java.lang.String, int, int, boolean):android.graphics.Bitmap");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static android.graphics.Bitmap pDbyW9(android.graphics.Bitmap r7, java.lang.String r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            r1 = 0
            if (r0 != 0) goto L9d
            if (r7 != 0) goto L10
            goto L9d
        L10:
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r0.<init>(r8)
            r8 = 4
        L16:
            int r2 = r0.length()
            if (r8 >= r2) goto L28
            java.lang.String r2 = "DD07B"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0.insert(r8, r2)
            int r8 = r8 + 5
            goto L16
        L28:
            java.lang.String r8 = r0.toString()
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r2 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r0.setColor(r2)
            r2 = 1
            r0.setAntiAlias(r2)
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.FILL
            r0.setStyle(r2)
            android.content.Context r2 = vUK9P3.vj.teUXU7.zQOAa7.sRf8J2.mcontext
            r3 = 1096810496(0x41600000, float:14.0)
            int r2 = vUK9P3.vj.teUXU7.zQOAa7.x8HPY0.thEMs2(r2, r3)
            float r2 = (float) r2
            r0.setTextSize(r2)
            float r2 = r0.measureText(r8)
            int r2 = (int) r2
            android.graphics.Paint$FontMetrics r3 = r0.getFontMetrics()
            float r4 = r3.bottom
            float r3 = r3.top
            float r4 = r4 - r3
            int r3 = (int) r4
            int r4 = r7.getWidth()
            int r4 = r4 / r2
            r4 = 1065353216(0x3f800000, float:1.0)
            r0.setTextScaleX(r4)
            int r4 = r7.getHeight()
            int r4 = r4 + r3
            int r5 = r7.getWidth()
            int r6 = r7.getHeight()
            int r3 = r3 * 2
            int r6 = r6 + r3
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.ARGB_4444
            android.graphics.Bitmap r3 = android.graphics.Bitmap.createBitmap(r5, r6, r3)
            android.graphics.Canvas r5 = new android.graphics.Canvas
            r5.<init>()
            r6 = -1
            r5.drawColor(r6)
            r5.setBitmap(r3)
            r6 = 0
            r5.drawBitmap(r7, r6, r6, r1)
            int r7 = r7.getWidth()
            int r7 = r7 - r2
            int r7 = r7 / 2
            float r7 = (float) r7
            float r1 = (float) r4
            r5.drawText(r8, r7, r1, r0)
            r5.save()
            r5.restore()
            return r3
        L9d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.zQOAa7.sRf8J2.pDbyW9(android.graphics.Bitmap, java.lang.String):android.graphics.Bitmap");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.zxing.common.BitMatrix qIqAM3(com.google.zxing.common.BitMatrix r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r10.getEnclosingRectangle()
            r1 = 2
            r1 = r0[r1]
            r2 = 1
            int r1 = r1 + r2
            r3 = 3
            r3 = r0[r3]
            int r3 = r3 + r2
            com.google.zxing.common.BitMatrix r4 = new com.google.zxing.common.BitMatrix
            r4.<init>(r1, r3)
            r4.clear()
            r5 = 0
            r6 = r5
        L1c:
            if (r6 >= r1) goto L36
            r7 = r5
        L1f:
            if (r7 >= r3) goto L33
            r8 = r0[r5]
            int r8 = r8 + r6
            r9 = r0[r2]
            int r9 = r9 + r7
            boolean r8 = r10.get(r8, r9)
            if (r8 == 0) goto L30
            r4.set(r6, r7)
        L30:
            int r7 = r7 + 1
            goto L1f
        L33:
            int r6 = r6 + 1
            goto L1c
        L36:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.zQOAa7.sRf8J2.qIqAM3(com.google.zxing.common.BitMatrix):com.google.zxing.common.BitMatrix");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String stjg57(java.lang.String r8, int r9, int r10, android.graphics.Bitmap r11, java.lang.String r12) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r8 == 0) goto Lb7
            java.lang.String r0 = ""
            boolean r0 = r0.equals(r8)     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            if (r0 == 0) goto L11
            goto Lb7
        L11:
            java.util.Hashtable r6 = new java.util.Hashtable     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            r6.<init>()     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            com.google.zxing.EncodeHintType r0 = com.google.zxing.EncodeHintType.CHARACTER_SET     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            java.lang.String r1 = "utf-8"
            r6.put(r0, r1)     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            com.google.zxing.EncodeHintType r0 = com.google.zxing.EncodeHintType.ERROR_CORRECTION     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r1 = com.google.zxing.qrcode.decoder.ErrorCorrectionLevel.M     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            r6.put(r0, r1)     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            com.google.zxing.EncodeHintType r0 = com.google.zxing.EncodeHintType.MARGIN     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            r1 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            r6.put(r0, r1)     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            com.google.zxing.qrcode.QRCodeWriter r1 = new com.google.zxing.qrcode.QRCodeWriter     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            r1.<init>()     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            com.google.zxing.BarcodeFormat r3 = com.google.zxing.BarcodeFormat.QR_CODE     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            r0 = r6
            java.util.Hashtable r0 = (java.util.Hashtable) r0     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            r2 = r8
            r4 = r9
            r5 = r10
            com.google.zxing.common.BitMatrix r8 = r1.encode(r2, r3, r4, r5, r6)     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            com.google.zxing.common.BitMatrix r8 = qIqAM3(r8)     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            int r6 = r8.getWidth()     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            int r7 = r8.getHeight()     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            int r9 = r6 * r7
            int[] r1 = new int[r9]     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            r9 = 0
            r10 = r9
        L51:
            if (r10 >= r7) goto L70
            r0 = r9
        L54:
            if (r0 >= r6) goto L6d
            boolean r2 = r8.get(r0, r10)     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            if (r2 == 0) goto L64
            int r2 = r10 * r6
            int r2 = r2 + r0
            r3 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r1[r2] = r3     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            goto L6a
        L64:
            int r2 = r10 * r6
            int r2 = r2 + r0
            r3 = -1
            r1[r2] = r3     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
        L6a:
            int r0 = r0 + 1
            goto L54
        L6d:
            int r10 = r10 + 1
            goto L51
        L70:
            android.graphics.Bitmap$Config r8 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            android.graphics.Bitmap r8 = android.graphics.Bitmap.createBitmap(r6, r7, r8)     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            r4 = 0
            r5 = 0
            r2 = 0
            r0 = r8
            r3 = r6
            r0.setPixels(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            if (r11 == 0) goto L8d
            android.graphics.Bitmap r10 = ffgsG0(r8, r11)     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            if (r10 == r8) goto L8c
            r8.recycle()     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            r11.recycle()     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
        L8c:
            r8 = r10
        L8d:
            if (r8 == 0) goto L9f
            android.graphics.Bitmap$CompressFormat r10 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            java.io.FileOutputStream r11 = new java.io.FileOutputStream     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            r11.<init>(r12)     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            r12 = 100
            boolean r10 = r8.compress(r10, r12, r11)     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            if (r10 == 0) goto L9f
            r9 = 1
        L9f:
            if (r8 == 0) goto Laa
            boolean r10 = r8.isRecycled()     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
            if (r10 != 0) goto Laa
            r8.recycle()     // Catch: java.io.IOException -> Lba com.google.zxing.WriterException -> Lbc
        Laa:
            if (r9 == 0) goto Laf
            java.lang.String r8 = "true"
            goto Lb6
        Laf:
            if (r8 != 0) goto Lb4
            java.lang.String r8 = "bitmap创建失败"
            goto Lb6
        Lb4:
            java.lang.String r8 = "bitmap 写入文件出错"
        Lb6:
            return r8
        Lb7:
            java.lang.String r8 = "false"
            return r8
        Lba:
            r8 = move-exception
            goto Lbd
        Lbc:
            r8 = move-exception
        Lbd:
            r8.printStackTrace()
            java.lang.String r8 = r8.getMessage()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.zQOAa7.sRf8J2.stjg57(java.lang.String, int, int, android.graphics.Bitmap, java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static android.graphics.Bitmap vMnN59(java.lang.String r7, int r8, int r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.qrcode.QRCodeWriter r0 = new com.google.zxing.qrcode.QRCodeWriter
            r0.<init>()
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            com.google.zxing.EncodeHintType r1 = com.google.zxing.EncodeHintType.CHARACTER_SET
            java.lang.String r2 = "DD07Q"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r5.put(r1, r2)
            com.google.zxing.BarcodeFormat r2 = com.google.zxing.BarcodeFormat.QR_CODE     // Catch: com.google.zxing.WriterException -> L51
            r1 = r7
            r3 = r8
            r4 = r9
            com.google.zxing.common.BitMatrix r7 = r0.encode(r1, r2, r3, r4, r5)     // Catch: com.google.zxing.WriterException -> L51
            int r0 = r8 * r9
            int[] r1 = new int[r0]     // Catch: com.google.zxing.WriterException -> L51
            r0 = 0
            r2 = r0
        L29:
            if (r2 >= r9) goto L46
            r3 = r0
        L2c:
            if (r3 >= r8) goto L43
            boolean r4 = r7.get(r3, r2)     // Catch: com.google.zxing.WriterException -> L51
            if (r4 == 0) goto L3a
            int r4 = r2 * r8
            int r4 = r4 + r3
            r1[r4] = r0     // Catch: com.google.zxing.WriterException -> L51
            goto L40
        L3a:
            int r4 = r2 * r8
            int r4 = r4 + r3
            r5 = -1
            r1[r4] = r5     // Catch: com.google.zxing.WriterException -> L51
        L40:
            int r3 = r3 + 1
            goto L2c
        L43:
            int r2 = r2 + 1
            goto L29
        L46:
            android.graphics.Bitmap$Config r6 = android.graphics.Bitmap.Config.RGB_565     // Catch: com.google.zxing.WriterException -> L51
            r2 = 0
            r3 = r8
            r4 = r8
            r5 = r9
            android.graphics.Bitmap r7 = android.graphics.Bitmap.createBitmap(r1, r2, r3, r4, r5, r6)     // Catch: com.google.zxing.WriterException -> L51
            return r7
        L51:
            r7 = move-exception
            r7.printStackTrace()
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.zQOAa7.sRf8J2.vMnN59(java.lang.String, int, int):android.graphics.Bitmap");
    }
}
