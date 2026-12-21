package vUK9P3.cjAQs4.vzVwT6.h8Q1z0;

import com.google.zxing.LuminanceSource;

/* JADX INFO: loaded from: classes2.dex */
public class hfbTq5 extends LuminanceSource {
    private byte[] bitmapPixels;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public hfbTq5(android.graphics.Bitmap r11) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r11.getWidth()
            int r1 = r11.getHeight()
            r10.<init>(r0, r1)
            int r0 = r11.getWidth()
            int r1 = r11.getHeight()
            int r0 = r0 * r1
            int[] r9 = new int[r0]
            int r1 = r11.getWidth()
            int r2 = r11.getHeight()
            int r1 = r1 * r2
            byte[] r1 = new byte[r1]
            r10.bitmapPixels = r1
            int r4 = r10.getWidth()
            int r7 = r10.getWidth()
            int r8 = r10.getHeight()
            r3 = 0
            r5 = 0
            r6 = 0
            r1 = r11
            r2 = r9
            r1.getPixels(r2, r3, r4, r5, r6, r7, r8)
            r11 = 0
        L3d:
            if (r11 >= r0) goto L49
            byte[] r1 = r10.bitmapPixels
            r2 = r9[r11]
            byte r2 = (byte) r2
            r1[r11] = r2
            int r11 = r11 + 1
            goto L3d
        L49:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.h8Q1z0.hfbTq5.<init>(android.graphics.Bitmap):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.LuminanceSource
    public byte[] getMatrix() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r0 = r1.bitmapPixels
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.h8Q1z0.hfbTq5.getMatrix():byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.zxing.LuminanceSource
    public byte[] getRow(int r4, byte[] r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r0 = r3.bitmapPixels
            int r1 = r3.getWidth()
            int r4 = r4 * r1
            r1 = 0
            int r2 = r3.getWidth()
            java.lang.System.arraycopy(r0, r4, r5, r1, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cjAQs4.vzVwT6.h8Q1z0.hfbTq5.getRow(int, byte[]):byte[]");
    }
}
