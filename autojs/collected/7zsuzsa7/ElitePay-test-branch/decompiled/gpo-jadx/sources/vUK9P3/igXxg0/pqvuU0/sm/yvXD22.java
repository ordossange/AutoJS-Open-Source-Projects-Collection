package vUK9P3.igXxg0.pqvuU0.sm;

/* JADX INFO: loaded from: classes2.dex */
public class yvXD22 {
    private static final int BLOCK_LENGTH = 64;
    private static final int BUFFER_LENGTH = 64;
    private static final int BYTE_LENGTH = 32;
    private byte[] V;
    private int cntBlock;
    private byte[] xBuf;
    private int xBufOff;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public yvXD22() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 64
            byte[] r0 = new byte[r0]
            r1.xBuf = r0
            byte[] r0 = vUK9P3.igXxg0.pqvuU0.sm.uDhdC3.iv
            java.lang.Object r0 = r0.clone()
            byte[] r0 = (byte[]) r0
            r1.V = r0
            r0 = 0
            r1.cntBlock = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.yvXD22.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public yvXD22(vUK9P3.igXxg0.pqvuU0.sm.yvXD22 r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.<init>()
            r0 = 64
            byte[] r0 = new byte[r0]
            r4.xBuf = r0
            byte[] r0 = vUK9P3.igXxg0.pqvuU0.sm.uDhdC3.iv
            java.lang.Object r0 = r0.clone()
            byte[] r0 = (byte[]) r0
            r4.V = r0
            r0 = 0
            r4.cntBlock = r0
            byte[] r1 = r5.xBuf
            byte[] r2 = r4.xBuf
            int r3 = r1.length
            java.lang.System.arraycopy(r1, r0, r2, r0, r3)
            int r1 = r5.xBufOff
            r4.xBufOff = r1
            byte[] r5 = r5.V
            byte[] r1 = r4.V
            int r2 = r5.length
            java.lang.System.arraycopy(r5, r0, r1, r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.yvXD22.<init>(vUK9P3.igXxg0.pqvuU0.sm.yvXD22):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private byte[] doFinal() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 64
            byte[] r1 = new byte[r0]
            int r2 = r6.xBufOff
            byte[] r3 = new byte[r2]
            byte[] r4 = r6.xBuf
            r5 = 0
            java.lang.System.arraycopy(r4, r5, r3, r5, r2)
            int r2 = r6.cntBlock
            byte[] r2 = vUK9P3.igXxg0.pqvuU0.sm.uDhdC3.h8hDD0(r3, r2)
            r3 = r5
        L1a:
            int r4 = r2.length
            if (r3 < r4) goto L20
            byte[] r0 = r6.V
            return r0
        L20:
            java.lang.System.arraycopy(r2, r3, r1, r5, r0)
            r6.kTkq49(r1)
            int r3 = r3 + 64
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.yvXD22.doFinal():byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void jOyU63() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 64
            byte[] r1 = new byte[r0]
            byte[] r2 = r4.xBuf
            r3 = 0
            java.lang.System.arraycopy(r2, r3, r1, r3, r0)
            r4.kTkq49(r1)
            r4.xBufOff = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.yvXD22.jOyU63():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void kTkq49(byte[] r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r0 = r3.V
            byte[] r4 = vUK9P3.igXxg0.pqvuU0.sm.uDhdC3.CF(r0, r4)
            byte[] r0 = r3.V
            int r1 = r0.length
            r2 = 0
            java.lang.System.arraycopy(r4, r2, r0, r2, r1)
            int r4 = r3.cntBlock
            int r4 = r4 + 1
            r3.cntBlock = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.yvXD22.kTkq49(byte[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void main(java.lang.String[] r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4 = 32
            byte[] r4 = new byte[r4]
            java.lang.String r0 = "Dnan"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            byte[] r0 = r0.getBytes()
            vUK9P3.igXxg0.pqvuU0.sm.yvXD22 r1 = new vUK9P3.igXxg0.pqvuU0.sm.yvXD22
            r1.<init>()
            int r2 = r0.length
            r3 = 0
            r1.update(r0, r3, r2)
            r1.doFinal(r4, r3)
            java.lang.String r0 = new java.lang.String
            byte[] r4 = org.bouncycastle.util.encoders.Hex.encode(r4)
            r0.<init>(r4)
            java.io.PrintStream r4 = java.lang.System.out
            r4.println(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.yvXD22.main(java.lang.String[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int doFinal(byte[] r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r4 = r2.doFinal()
            r0 = 0
            int r1 = r4.length
            java.lang.System.arraycopy(r4, r0, r3, r0, r1)
            r3 = 32
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.yvXD22.doFinal(byte[], int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getDigestSize() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 32
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.yvXD22.getDigestSize():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void reset() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.xBufOff = r0
            r1.cntBlock = r0
            byte[] r0 = vUK9P3.igXxg0.pqvuU0.sm.uDhdC3.iv
            java.lang.Object r0 = r0.clone()
            byte[] r0 = (byte[]) r0
            r1.V = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.yvXD22.reset():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void update(byte r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            byte[] r1 = new byte[r0]
            r2 = 0
            r1[r2] = r4
            r3.update(r1, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.yvXD22.update(byte):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void update(byte[] r4, int r5, int r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.xBufOff
            int r1 = 64 - r0
            if (r1 >= r6) goto L28
            byte[] r2 = r3.xBuf
            java.lang.System.arraycopy(r4, r5, r2, r0, r1)
            int r6 = r6 - r1
            int r5 = r5 + r1
            r3.jOyU63()
        L15:
            r0 = 64
            if (r6 > r0) goto L1a
            goto L28
        L1a:
            byte[] r1 = r3.xBuf
            r2 = 0
            java.lang.System.arraycopy(r4, r5, r1, r2, r0)
            int r6 = r6 + (-64)
            int r5 = r5 + 64
            r3.jOyU63()
            goto L15
        L28:
            byte[] r0 = r3.xBuf
            int r1 = r3.xBufOff
            java.lang.System.arraycopy(r4, r5, r0, r1, r6)
            int r4 = r3.xBufOff
            int r4 = r4 + r6
            r3.xBufOff = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.yvXD22.update(byte[], int, int):void");
    }
}
