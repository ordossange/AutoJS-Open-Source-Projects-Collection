package com.journeyapps.barcodescanner;

/* JADX INFO: loaded from: classes2.dex */
public class RawImageData {
    private byte[] data;
    private int height;
    private int width;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public RawImageData(byte[] r2, int r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.data = r2
            r1.width = r3
            r1.height = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.RawImageData.<init>(byte[], int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public byte[] getData() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r0 = r1.data
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.RawImageData.getData():byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getWidth() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.width
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.RawImageData.getWidth():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getHeight() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.height
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.RawImageData.getHeight():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.journeyapps.barcodescanner.RawImageData cropAndScale(android.graphics.Rect r11, int r12) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r11.width()
            int r0 = r0 / r12
            int r1 = r11.height()
            int r1 = r1 / r12
            int r2 = r11.top
            int r3 = r0 * r1
            byte[] r3 = new byte[r3]
            r4 = 0
            r5 = 1
            if (r12 != r5) goto L2e
            int r12 = r10.width
            int r2 = r2 * r12
            int r11 = r11.left
            int r2 = r2 + r11
        L1f:
            if (r4 >= r1) goto L4f
            int r11 = r4 * r0
            byte[] r12 = r10.data
            java.lang.System.arraycopy(r12, r2, r3, r11, r0)
            int r11 = r10.width
            int r2 = r2 + r11
            int r4 = r4 + 1
            goto L1f
        L2e:
            int r6 = r10.width
            int r2 = r2 * r6
            int r11 = r11.left
            int r2 = r2 + r11
            r11 = r4
        L35:
            if (r11 >= r1) goto L4f
            int r6 = r11 * r0
            r8 = r2
            r7 = r4
        L3b:
            if (r7 >= r0) goto L48
            byte[] r9 = r10.data
            r9 = r9[r8]
            r3[r6] = r9
            int r8 = r8 + r12
            int r6 = r6 + r5
            int r7 = r7 + 1
            goto L3b
        L48:
            int r6 = r10.width
            int r6 = r6 * r12
            int r2 = r2 + r6
            int r11 = r11 + 1
            goto L35
        L4f:
            com.journeyapps.barcodescanner.RawImageData r11 = new com.journeyapps.barcodescanner.RawImageData
            r11.<init>(r3, r0, r1)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.RawImageData.cropAndScale(android.graphics.Rect, int):com.journeyapps.barcodescanner.RawImageData");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.journeyapps.barcodescanner.RawImageData rotateCameraPreview(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 90
            if (r4 == r0) goto L3a
            r0 = 180(0xb4, float:2.52E-43)
            if (r4 == r0) goto L26
            r0 = 270(0x10e, float:3.78E-43)
            if (r4 == r0) goto L12
            return r3
        L12:
            com.journeyapps.barcodescanner.RawImageData r4 = new com.journeyapps.barcodescanner.RawImageData
            byte[] r0 = r3.data
            int r1 = r3.width
            int r2 = r3.height
            byte[] r0 = rotateCCW(r0, r1, r2)
            int r1 = r3.height
            int r2 = r3.width
            r4.<init>(r0, r1, r2)
            return r4
        L26:
            com.journeyapps.barcodescanner.RawImageData r4 = new com.journeyapps.barcodescanner.RawImageData
            byte[] r0 = r3.data
            int r1 = r3.width
            int r2 = r3.height
            byte[] r0 = rotate180(r0, r1, r2)
            int r1 = r3.width
            int r2 = r3.height
            r4.<init>(r0, r1, r2)
            return r4
        L3a:
            com.journeyapps.barcodescanner.RawImageData r4 = new com.journeyapps.barcodescanner.RawImageData
            byte[] r0 = r3.data
            int r1 = r3.width
            int r2 = r3.height
            byte[] r0 = rotateCW(r0, r1, r2)
            int r1 = r3.height
            int r2 = r3.width
            r4.<init>(r0, r1, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.RawImageData.rotateCameraPreview(int):com.journeyapps.barcodescanner.RawImageData");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static byte[] rotateCW(byte[] r5, int r6, int r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6 * r7
            byte[] r0 = new byte[r0]
            r1 = 0
            r2 = r1
        Lb:
            if (r1 >= r6) goto L20
            int r3 = r7 + (-1)
        Lf:
            if (r3 < 0) goto L1d
            int r4 = r3 * r6
            int r4 = r4 + r1
            r4 = r5[r4]
            r0[r2] = r4
            int r2 = r2 + 1
            int r3 = r3 + (-1)
            goto Lf
        L1d:
            int r1 = r1 + 1
            goto Lb
        L20:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.RawImageData.rotateCW(byte[], int, int):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static byte[] rotate180(byte[] r3, int r4, int r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r4 = r4 * r5
            byte[] r5 = new byte[r4]
            int r0 = r4 + (-1)
            r1 = 0
        Lb:
            if (r1 >= r4) goto L16
            r2 = r3[r1]
            r5[r0] = r2
            int r0 = r0 + (-1)
            int r1 = r1 + 1
            goto Lb
        L16:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.RawImageData.rotate180(byte[], int, int):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static byte[] rotateCCW(byte[] r5, int r6, int r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6 * r7
            byte[] r1 = new byte[r0]
            int r0 = r0 + (-1)
            r2 = 0
        Lc:
            if (r2 >= r6) goto L21
            int r3 = r7 + (-1)
        L10:
            if (r3 < 0) goto L1e
            int r4 = r3 * r6
            int r4 = r4 + r2
            r4 = r5[r4]
            r1[r0] = r4
            int r0 = r0 + (-1)
            int r3 = r3 + (-1)
            goto L10
        L1e:
            int r2 = r2 + 1
            goto Lc
        L21:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.RawImageData.rotateCCW(byte[], int, int):byte[]");
    }
}
