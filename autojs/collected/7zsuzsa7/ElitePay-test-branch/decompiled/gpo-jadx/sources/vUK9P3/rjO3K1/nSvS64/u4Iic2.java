package vUK9P3.rjO3K1.nSvS64;

import vUK9P3.rjO3K1.ctxcQ4;
import vUK9P3.rjO3K1.czfy12;
import vUK9P3.rjO3K1.nSvS64.dTapl3.sX8Px0;

/* JADX INFO: loaded from: classes2.dex */
public class u4Iic2 implements ctxcQ4 {
    private static final czfy12[] NO_POINTS;
    private final sX8Px0 decoder;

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
            r0 = 0
            vUK9P3.rjO3K1.czfy12[] r0 = new vUK9P3.rjO3K1.czfy12[r0]
            vUK9P3.rjO3K1.nSvS64.u4Iic2.NO_POINTS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.u4Iic2.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public u4Iic2() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            vUK9P3.rjO3K1.nSvS64.dTapl3.sX8Px0 r0 = new vUK9P3.rjO3K1.nSvS64.dTapl3.sX8Px0
            r0.<init>()
            r1.decoder = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.u4Iic2.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static vUK9P3.rjO3K1.qHTYW2.fV5820 extractPureBits(vUK9P3.rjO3K1.qHTYW2.fV5820 r11) throws vUK9P3.rjO3K1.a1Rqz6 {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r11.getTopLeftOnBit()
            int[] r1 = r11.getBottomRightOnBit()
            if (r0 == 0) goto Laa
            if (r1 == 0) goto Laa
            float r2 = moduleSize(r0, r11)
            r3 = 1
            r4 = r0[r3]
            r5 = r1[r3]
            r6 = 0
            r0 = r0[r6]
            r1 = r1[r6]
            if (r0 >= r1) goto La5
            if (r4 >= r5) goto La5
            int r7 = r5 - r4
            int r8 = r1 - r0
            if (r7 == r8) goto L37
            int r1 = r0 + r7
            int r8 = r11.getWidth()
            if (r1 >= r8) goto L32
            goto L37
        L32:
            vUK9P3.rjO3K1.a1Rqz6 r11 = vUK9P3.rjO3K1.a1Rqz6.getNotFoundInstance()
            throw r11
        L37:
            int r8 = r1 - r0
            int r8 = r8 + r3
            float r8 = (float) r8
            float r8 = r8 / r2
            int r8 = java.lang.Math.round(r8)
            int r7 = r7 + r3
            float r3 = (float) r7
            float r3 = r3 / r2
            int r3 = java.lang.Math.round(r3)
            if (r8 <= 0) goto La0
            if (r3 <= 0) goto La0
            if (r3 != r8) goto L9b
            r7 = 1073741824(0x40000000, float:2.0)
            float r7 = r2 / r7
            int r7 = (int) r7
            int r4 = r4 + r7
            int r0 = r0 + r7
            int r9 = r8 + (-1)
            float r9 = (float) r9
            float r9 = r9 * r2
            int r9 = (int) r9
            int r9 = r9 + r0
            int r9 = r9 - r1
            if (r9 <= 0) goto L66
            if (r9 > r7) goto L61
            int r0 = r0 - r9
            goto L66
        L61:
            vUK9P3.rjO3K1.a1Rqz6 r11 = vUK9P3.rjO3K1.a1Rqz6.getNotFoundInstance()
            throw r11
        L66:
            int r1 = r3 + (-1)
            float r1 = (float) r1
            float r1 = r1 * r2
            int r1 = (int) r1
            int r1 = r1 + r4
            int r1 = r1 - r5
            if (r1 <= 0) goto L78
            if (r1 > r7) goto L73
            int r4 = r4 - r1
            goto L78
        L73:
            vUK9P3.rjO3K1.a1Rqz6 r11 = vUK9P3.rjO3K1.a1Rqz6.getNotFoundInstance()
            throw r11
        L78:
            vUK9P3.rjO3K1.qHTYW2.fV5820 r1 = new vUK9P3.rjO3K1.qHTYW2.fV5820
            r1.<init>(r8, r3)
            r5 = r6
        L7e:
            if (r5 < r3) goto L81
            return r1
        L81:
            float r7 = (float) r5
            float r7 = r7 * r2
            int r7 = (int) r7
            int r7 = r7 + r4
            r9 = r6
        L86:
            if (r9 < r8) goto L8b
            int r5 = r5 + 1
            goto L7e
        L8b:
            float r10 = (float) r9
            float r10 = r10 * r2
            int r10 = (int) r10
            int r10 = r10 + r0
            boolean r10 = r11.get(r10, r7)
            if (r10 == 0) goto L98
            r1.set(r9, r5)
        L98:
            int r9 = r9 + 1
            goto L86
        L9b:
            vUK9P3.rjO3K1.a1Rqz6 r11 = vUK9P3.rjO3K1.a1Rqz6.getNotFoundInstance()
            throw r11
        La0:
            vUK9P3.rjO3K1.a1Rqz6 r11 = vUK9P3.rjO3K1.a1Rqz6.getNotFoundInstance()
            throw r11
        La5:
            vUK9P3.rjO3K1.a1Rqz6 r11 = vUK9P3.rjO3K1.a1Rqz6.getNotFoundInstance()
            throw r11
        Laa:
            vUK9P3.rjO3K1.a1Rqz6 r11 = vUK9P3.rjO3K1.a1Rqz6.getNotFoundInstance()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.u4Iic2.extractPureBits(vUK9P3.rjO3K1.qHTYW2.fV5820):vUK9P3.rjO3K1.qHTYW2.fV5820");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static float moduleSize(int[] r8, vUK9P3.rjO3K1.qHTYW2.fV5820 r9) throws vUK9P3.rjO3K1.a1Rqz6 {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r9.getHeight()
            int r1 = r9.getWidth()
            r2 = 0
            r3 = r8[r2]
            r4 = 1
            r5 = r8[r4]
            r6 = r2
        L14:
            if (r3 >= r1) goto L2c
            if (r5 < r0) goto L19
            goto L2c
        L19:
            boolean r7 = r9.get(r3, r5)
            if (r4 == r7) goto L27
            int r6 = r6 + 1
            r7 = 5
            if (r6 != r7) goto L25
            goto L2c
        L25:
            r4 = r4 ^ 1
        L27:
            int r3 = r3 + 1
            int r5 = r5 + 1
            goto L14
        L2c:
            if (r3 == r1) goto L38
            if (r5 == r0) goto L38
            r8 = r8[r2]
            int r3 = r3 - r8
            float r8 = (float) r3
            r9 = 1088421888(0x40e00000, float:7.0)
            float r8 = r8 / r9
            return r8
        L38:
            vUK9P3.rjO3K1.a1Rqz6 r8 = vUK9P3.rjO3K1.a1Rqz6.getNotFoundInstance()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.u4Iic2.moduleSize(int[], vUK9P3.rjO3K1.qHTYW2.fV5820):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.rjO3K1.ctxcQ4
    public vUK9P3.rjO3K1.xzUwl8 decode(vUK9P3.rjO3K1.hq2qC5 r2) throws vUK9P3.rjO3K1.a1Rqz6, java.lang.Exception {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            vUK9P3.rjO3K1.xzUwl8 r2 = r1.decode(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.u4Iic2.decode(vUK9P3.rjO3K1.hq2qC5):vUK9P3.rjO3K1.xzUwl8");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.rjO3K1.ctxcQ4
    public final vUK9P3.rjO3K1.xzUwl8 decode(vUK9P3.rjO3K1.hq2qC5 r6, java.util.Map<vUK9P3.rjO3K1.hkbHZ8, ?> r7) throws vUK9P3.rjO3K1.a1Rqz6, java.lang.Exception {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r7 == 0) goto L20
            vUK9P3.rjO3K1.hkbHZ8 r0 = vUK9P3.rjO3K1.hkbHZ8.PURE_BARCODE
            boolean r0 = r7.containsKey(r0)
            if (r0 == 0) goto L20
            vUK9P3.rjO3K1.qHTYW2.fV5820 r6 = r6.getBlackMatrix()
            vUK9P3.rjO3K1.qHTYW2.fV5820 r6 = extractPureBits(r6)
            vUK9P3.rjO3K1.nSvS64.dTapl3.sX8Px0 r0 = r5.decoder
            vUK9P3.rjO3K1.qHTYW2.oHvWp5 r6 = r0.decode(r6, r7)
            vUK9P3.rjO3K1.czfy12[] r7 = vUK9P3.rjO3K1.nSvS64.u4Iic2.NO_POINTS
            goto L3e
        L20:
            vUK9P3.rjO3K1.nSvS64.zxTxR2.ve5Pa1 r0 = new vUK9P3.rjO3K1.nSvS64.zxTxR2.ve5Pa1
            vUK9P3.rjO3K1.qHTYW2.fV5820 r6 = r6.getBlackMatrix()
            r0.<init>(r6)
            vUK9P3.rjO3K1.qHTYW2.ebYcm4 r6 = r0.detect(r7)
            vUK9P3.rjO3K1.nSvS64.dTapl3.sX8Px0 r0 = r5.decoder
            vUK9P3.rjO3K1.qHTYW2.fV5820 r1 = r6.getBits()
            vUK9P3.rjO3K1.qHTYW2.oHvWp5 r7 = r0.decode(r1, r7)
            vUK9P3.rjO3K1.czfy12[] r6 = r6.getPoints()
            r4 = r7
            r7 = r6
            r6 = r4
        L3e:
            java.lang.Object r0 = r6.getOther()
            boolean r0 = r0 instanceof vUK9P3.rjO3K1.nSvS64.dTapl3.aAJdv6
            if (r0 == 0) goto L4f
            java.lang.Object r0 = r6.getOther()
            vUK9P3.rjO3K1.nSvS64.dTapl3.aAJdv6 r0 = (vUK9P3.rjO3K1.nSvS64.dTapl3.aAJdv6) r0
            r0.applyMirroredCorrection(r7)
        L4f:
            vUK9P3.rjO3K1.xzUwl8 r0 = new vUK9P3.rjO3K1.xzUwl8
            java.lang.String r1 = r6.getText()
            byte[] r2 = r6.getRawBytes()
            vUK9P3.rjO3K1.cytUt9 r3 = vUK9P3.rjO3K1.cytUt9.QR_CODE
            r0.<init>(r1, r2, r7, r3)
            java.util.List r7 = r6.getByteSegments()
            if (r7 == 0) goto L69
            vUK9P3.rjO3K1.wBOF22 r1 = vUK9P3.rjO3K1.wBOF22.BYTE_SEGMENTS
            r0.putMetadata(r1, r7)
        L69:
            java.lang.String r7 = r6.getECLevel()
            if (r7 == 0) goto L74
            vUK9P3.rjO3K1.wBOF22 r1 = vUK9P3.rjO3K1.wBOF22.ERROR_CORRECTION_LEVEL
            r0.putMetadata(r1, r7)
        L74:
            boolean r7 = r6.hasStructuredAppend()
            if (r7 == 0) goto L94
            vUK9P3.rjO3K1.wBOF22 r7 = vUK9P3.rjO3K1.wBOF22.STRUCTURED_APPEND_SEQUENCE
            int r1 = r6.getStructuredAppendSequenceNumber()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.putMetadata(r7, r1)
            vUK9P3.rjO3K1.wBOF22 r7 = vUK9P3.rjO3K1.wBOF22.STRUCTURED_APPEND_PARITY
            int r6 = r6.getStructuredAppendParity()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r0.putMetadata(r7, r6)
        L94:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.u4Iic2.decode(vUK9P3.rjO3K1.hq2qC5, java.util.Map):vUK9P3.rjO3K1.xzUwl8");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final vUK9P3.rjO3K1.nSvS64.dTapl3.sX8Px0 getDecoder() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.nSvS64.dTapl3.sX8Px0 r0 = r1.decoder
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.u4Iic2.getDecoder():vUK9P3.rjO3K1.nSvS64.dTapl3.sX8Px0");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.rjO3K1.ctxcQ4
    public void reset() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.u4Iic2.reset():void");
    }
}
