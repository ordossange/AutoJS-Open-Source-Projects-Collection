package vUK9P3.rjO3K1.nSvS64.dTapl3;

import vUK9P3.rjO3K1.qHTYW2.nTjNS9.dxeSy7;

/* JADX INFO: loaded from: classes2.dex */
public final class sX8Px0 {
    private final dxeSy7 rsDecoder;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public sX8Px0() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.dxeSy7 r0 = new vUK9P3.rjO3K1.qHTYW2.nTjNS9.dxeSy7
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4 r1 = vUK9P3.rjO3K1.qHTYW2.nTjNS9.y8soF4.QR_CODE_FIELD_256
            r0.<init>(r1)
            r2.rsDecoder = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.sX8Px0.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void correctErrors(byte[] r6, int r7) throws vUK9P3.rjO3K1.tqs8Q3 {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.length
            int[] r1 = new int[r0]
            r2 = 0
            r3 = r2
        La:
            if (r3 < r0) goto L23
            vUK9P3.rjO3K1.qHTYW2.nTjNS9.dxeSy7 r0 = r5.rsDecoder     // Catch: vUK9P3.rjO3K1.qHTYW2.nTjNS9.dwn4n3 -> L1e
            int r3 = r6.length     // Catch: vUK9P3.rjO3K1.qHTYW2.nTjNS9.dwn4n3 -> L1e
            int r3 = r3 - r7
            r0.decode(r1, r3)     // Catch: vUK9P3.rjO3K1.qHTYW2.nTjNS9.dwn4n3 -> L1e
        L13:
            if (r2 < r7) goto L16
            return
        L16:
            r0 = r1[r2]
            byte r0 = (byte) r0
            r6[r2] = r0
            int r2 = r2 + 1
            goto L13
        L1e:
            vUK9P3.rjO3K1.tqs8Q3 r6 = vUK9P3.rjO3K1.tqs8Q3.getChecksumInstance()
            throw r6
        L23:
            r4 = r6[r3]
            r4 = r4 & 255(0xff, float:3.57E-43)
            r1[r3] = r4
            int r3 = r3 + 1
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.sX8Px0.correctErrors(byte[], int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private vUK9P3.rjO3K1.qHTYW2.oHvWp5 decode(vUK9P3.rjO3K1.nSvS64.dTapl3.oWoio8 r13, java.util.Map<vUK9P3.rjO3K1.hkbHZ8, ?> r14) throws vUK9P3.rjO3K1.kyUdo5, vUK9P3.rjO3K1.tqs8Q3 {
        /*
            r12 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7 r0 = r13.readVersion()
            vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4 r1 = r13.readFormatInformation()
            vUK9P3.rjO3K1.nSvS64.dTapl3.aIQFl4 r1 = r1.getErrorCorrectionLevel()
            byte[] r13 = r13.readCodewords()
            vUK9P3.rjO3K1.nSvS64.dTapl3.a7wqo3[] r13 = vUK9P3.rjO3K1.nSvS64.dTapl3.a7wqo3.getDataBlocks(r13, r0, r1)
            int r2 = r13.length
            r3 = 0
            r4 = r3
            r5 = r4
        L1d:
            if (r4 < r2) goto L48
            byte[] r6 = new byte[r5]
            int r7 = r13.length
            r2 = r3
            r8 = r2
        L24:
            if (r8 < r7) goto L2b
            vUK9P3.rjO3K1.qHTYW2.oHvWp5 r13 = vUK9P3.rjO3K1.nSvS64.dTapl3.nUCel5.decode(r6, r0, r1, r14)
            return r13
        L2b:
            r4 = r13[r8]
            byte[] r9 = r4.getCodewords()
            int r10 = r4.getNumDataCodewords()
            r12.correctErrors(r9, r10)
            r4 = r3
        L39:
            if (r4 < r10) goto L3e
            int r8 = r8 + 1
            goto L24
        L3e:
            int r5 = r2 + 1
            r11 = r9[r4]
            r6[r2] = r11
            int r4 = r4 + 1
            r2 = r5
            goto L39
        L48:
            r6 = r13[r4]
            int r6 = r6.getNumDataCodewords()
            int r5 = r5 + r6
            int r4 = r4 + 1
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.sX8Px0.decode(vUK9P3.rjO3K1.nSvS64.dTapl3.oWoio8, java.util.Map):vUK9P3.rjO3K1.qHTYW2.oHvWp5");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.rjO3K1.qHTYW2.oHvWp5 decode(vUK9P3.rjO3K1.qHTYW2.fV5820 r2) throws java.lang.Exception {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            vUK9P3.rjO3K1.qHTYW2.oHvWp5 r2 = r1.decode(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.sX8Px0.decode(vUK9P3.rjO3K1.qHTYW2.fV5820):vUK9P3.rjO3K1.qHTYW2.oHvWp5");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.rjO3K1.qHTYW2.oHvWp5 decode(vUK9P3.rjO3K1.qHTYW2.fV5820 r2, java.util.Map<vUK9P3.rjO3K1.hkbHZ8, ?> r3) throws java.lang.Exception {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.nSvS64.dTapl3.oWoio8 r0 = new vUK9P3.rjO3K1.nSvS64.dTapl3.oWoio8
            r0.<init>(r2)
            vUK9P3.rjO3K1.qHTYW2.oHvWp5 r2 = r1.decode(r0, r3)     // Catch: java.lang.Throwable -> Lf
            return r2
        Lf:
            r0.remask()
            r2 = 1
            r0.setMirror(r2)
            r0.readVersion()
            r0.readFormatInformation()
            r0.mirror()
            vUK9P3.rjO3K1.qHTYW2.oHvWp5 r3 = r1.decode(r0, r3)
            vUK9P3.rjO3K1.nSvS64.dTapl3.aAJdv6 r0 = new vUK9P3.rjO3K1.nSvS64.dTapl3.aAJdv6
            r0.<init>(r2)
            r3.setOther(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.sX8Px0.decode(vUK9P3.rjO3K1.qHTYW2.fV5820, java.util.Map):vUK9P3.rjO3K1.qHTYW2.oHvWp5");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.rjO3K1.qHTYW2.oHvWp5 decode(boolean[][] r2) throws java.lang.Exception {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            vUK9P3.rjO3K1.qHTYW2.oHvWp5 r2 = r1.decode(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.sX8Px0.decode(boolean[][]):vUK9P3.rjO3K1.qHTYW2.oHvWp5");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.rjO3K1.qHTYW2.oHvWp5 decode(boolean[][] r2, java.util.Map<vUK9P3.rjO3K1.hkbHZ8, ?> r3) throws java.lang.Exception {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.qHTYW2.fV5820 r2 = vUK9P3.rjO3K1.qHTYW2.fV5820.parse(r2)
            vUK9P3.rjO3K1.qHTYW2.oHvWp5 r2 = r1.decode(r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.sX8Px0.decode(boolean[][], java.util.Map):vUK9P3.rjO3K1.qHTYW2.oHvWp5");
    }
}
