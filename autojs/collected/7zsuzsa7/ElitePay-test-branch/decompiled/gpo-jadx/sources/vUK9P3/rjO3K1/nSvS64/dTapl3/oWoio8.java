package vUK9P3.rjO3K1.nSvS64.dTapl3;

import vUK9P3.rjO3K1.qHTYW2.fV5820;

/* JADX INFO: loaded from: classes2.dex */
final class oWoio8 {
    private final fV5820 bitMatrix;
    private boolean mirror;
    private k74Vk4 parsedFormatInfo;
    private tfUlL7 parsedVersion;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    oWoio8(vUK9P3.rjO3K1.qHTYW2.fV5820 r3) throws vUK9P3.rjO3K1.kyUdo5 {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            int r0 = r3.getHeight()
            r1 = 21
            if (r0 < r1) goto L18
            r0 = r0 & 3
            r1 = 1
            if (r0 != r1) goto L18
            r2.bitMatrix = r3
            return
        L18:
            vUK9P3.rjO3K1.kyUdo5 r3 = vUK9P3.rjO3K1.kyUdo5.getFormatInstance()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.oWoio8.<init>(vUK9P3.rjO3K1.qHTYW2.fV5820):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int copyBit(int r2, int r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mirror
            if (r0 == 0) goto L10
            vUK9P3.rjO3K1.qHTYW2.fV5820 r0 = r1.bitMatrix
            boolean r2 = r0.get(r3, r2)
            goto L16
        L10:
            vUK9P3.rjO3K1.qHTYW2.fV5820 r0 = r1.bitMatrix
            boolean r2 = r0.get(r2, r3)
        L16:
            if (r2 == 0) goto L1d
            int r2 = r4 << 1
            r2 = r2 | 1
            goto L1f
        L1d:
            int r2 = r4 << 1
        L1f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.oWoio8.copyBit(int, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void mirror() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            vUK9P3.rjO3K1.qHTYW2.fV5820 r1 = r5.bitMatrix
            int r1 = r1.getWidth()
            if (r0 < r1) goto Lf
            return
        Lf:
            int r1 = r0 + 1
            r2 = r1
        L12:
            vUK9P3.rjO3K1.qHTYW2.fV5820 r3 = r5.bitMatrix
            int r3 = r3.getHeight()
            if (r2 < r3) goto L1c
            r0 = r1
            goto L6
        L1c:
            vUK9P3.rjO3K1.qHTYW2.fV5820 r3 = r5.bitMatrix
            boolean r3 = r3.get(r0, r2)
            vUK9P3.rjO3K1.qHTYW2.fV5820 r4 = r5.bitMatrix
            boolean r4 = r4.get(r2, r0)
            if (r3 == r4) goto L34
            vUK9P3.rjO3K1.qHTYW2.fV5820 r3 = r5.bitMatrix
            r3.flip(r2, r0)
            vUK9P3.rjO3K1.qHTYW2.fV5820 r3 = r5.bitMatrix
            r3.flip(r0, r2)
        L34:
            int r2 = r2 + 1
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.oWoio8.mirror():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    byte[] readCodewords() throws vUK9P3.rjO3K1.kyUdo5 {
        /*
            r17 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r17
            vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4 r1 = r17.readFormatInformation()
            vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7 r2 = r17.readVersion()
            vUK9P3.rjO3K1.nSvS64.dTapl3.nNCfn7[] r3 = vUK9P3.rjO3K1.nSvS64.dTapl3.nNCfn7.values()
            byte r1 = r1.getDataMask()
            r1 = r3[r1]
            vUK9P3.rjO3K1.qHTYW2.fV5820 r3 = r0.bitMatrix
            int r3 = r3.getHeight()
            vUK9P3.rjO3K1.qHTYW2.fV5820 r4 = r0.bitMatrix
            r1.unmaskBitMatrix(r4, r3)
            vUK9P3.rjO3K1.qHTYW2.fV5820 r1 = r2.buildFunctionPattern()
            int r4 = r2.getTotalCodewords()
            byte[] r4 = new byte[r4]
            int r5 = r3 + (-1)
            r6 = 1
            r8 = r5
            r9 = 0
            r10 = 0
            r11 = 0
        L35:
            if (r8 > 0) goto L43
            int r1 = r2.getTotalCodewords()
            if (r9 != r1) goto L3e
            return r4
        L3e:
            vUK9P3.rjO3K1.kyUdo5 r1 = vUK9P3.rjO3K1.kyUdo5.getFormatInstance()
            throw r1
        L43:
            r12 = 6
            if (r8 != r12) goto L48
            int r8 = r8 + (-1)
        L48:
            r12 = 0
        L49:
            if (r12 < r3) goto L50
            r6 = r6 ^ 1
            int r8 = r8 + (-2)
            goto L35
        L50:
            if (r6 == 0) goto L55
            int r13 = r5 - r12
            goto L56
        L55:
            r13 = r12
        L56:
            r14 = 0
        L57:
            r15 = 2
            if (r14 < r15) goto L5d
            int r12 = r12 + 1
            goto L49
        L5d:
            int r15 = r8 - r14
            boolean r16 = r1.get(r15, r13)
            if (r16 != 0) goto L80
            int r10 = r10 + 1
            int r11 = r11 << 1
            vUK9P3.rjO3K1.qHTYW2.fV5820 r7 = r0.bitMatrix
            boolean r7 = r7.get(r15, r13)
            if (r7 == 0) goto L74
            r7 = r11 | 1
            r11 = r7
        L74:
            r7 = 8
            if (r10 != r7) goto L80
            int r7 = r9 + 1
            byte r10 = (byte) r11
            r4[r9] = r10
            r9 = r7
            r10 = 0
            r11 = 0
        L80:
            int r14 = r14 + 1
            goto L57
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.oWoio8.readCodewords():byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4 readFormatInformation() throws vUK9P3.rjO3K1.kyUdo5 {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4 r0 = r6.parsedFormatInfo
            if (r0 == 0) goto La
            return r0
        La:
            r0 = 0
            r1 = r0
            r2 = r1
        Ld:
            r3 = 6
            r4 = 8
            if (r1 < r3) goto L55
            r1 = 7
            int r2 = r6.copyBit(r1, r4, r2)
            int r2 = r6.copyBit(r4, r4, r2)
            int r1 = r6.copyBit(r4, r1, r2)
            r2 = 5
        L20:
            if (r2 >= 0) goto L4e
            vUK9P3.rjO3K1.qHTYW2.fV5820 r2 = r6.bitMatrix
            int r3 = r2.getHeight()
            int r5 = r3 + (-7)
            int r2 = r3 + (-1)
        L2c:
            if (r2 >= r5) goto L47
            int r2 = r3 + (-8)
        L30:
            if (r2 < r3) goto L40
            vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4 r0 = vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4.decodeFormatInformation(r1, r0)
            r6.parsedFormatInfo = r0
            if (r0 == 0) goto L3b
            return r0
        L3b:
            vUK9P3.rjO3K1.kyUdo5 r0 = vUK9P3.rjO3K1.kyUdo5.getFormatInstance()
            throw r0
        L40:
            int r0 = r6.copyBit(r2, r4, r0)
            int r2 = r2 + 1
            goto L30
        L47:
            int r0 = r6.copyBit(r4, r2, r0)
            int r2 = r2 + (-1)
            goto L2c
        L4e:
            int r1 = r6.copyBit(r4, r2, r1)
            int r2 = r2 + (-1)
            goto L20
        L55:
            int r2 = r6.copyBit(r1, r4, r2)
            int r1 = r1 + 1
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.oWoio8.readFormatInformation():vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7 readVersion() throws vUK9P3.rjO3K1.kyUdo5 {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7 r0 = r7.parsedVersion
            if (r0 == 0) goto La
            return r0
        La:
            vUK9P3.rjO3K1.qHTYW2.fV5820 r0 = r7.bitMatrix
            int r0 = r0.getHeight()
            int r1 = r0 + (-17)
            int r1 = r1 / 4
            r2 = 6
            if (r1 > r2) goto L1c
            vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7 r0 = vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7.getVersionForNumber(r1)
            return r0
        L1c:
            int r1 = r0 + (-11)
            r2 = 5
            r3 = 0
            r4 = r2
            r5 = r3
        L22:
            if (r4 >= 0) goto L58
            vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7 r4 = vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7.decodeVersionInformation(r5)
            if (r4 == 0) goto L33
            int r5 = r4.getDimensionForVersion()
            if (r5 != r0) goto L33
            r7.parsedVersion = r4
            return r4
        L33:
            r6 = r2
        L34:
            if (r6 >= 0) goto L4a
            vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7 r1 = vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7.decodeVersionInformation(r3)
            if (r1 == 0) goto L45
            int r2 = r1.getDimensionForVersion()
            if (r2 != r0) goto L45
            r7.parsedVersion = r1
            return r1
        L45:
            vUK9P3.rjO3K1.kyUdo5 r0 = vUK9P3.rjO3K1.kyUdo5.getFormatInstance()
            throw r0
        L4a:
            int r2 = r0 + (-9)
        L4c:
            if (r2 >= r1) goto L51
            int r6 = r6 + (-1)
            goto L34
        L51:
            int r3 = r7.copyBit(r6, r2, r3)
            int r2 = r2 + (-1)
            goto L4c
        L58:
            int r6 = r0 + (-9)
        L5a:
            if (r6 >= r1) goto L5f
            int r4 = r4 + (-1)
            goto L22
        L5f:
            int r5 = r7.copyBit(r6, r4, r5)
            int r6 = r6 + (-1)
            goto L5a
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.oWoio8.readVersion():vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void remask() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4 r0 = r3.parsedFormatInfo
            if (r0 != 0) goto La
            return
        La:
            vUK9P3.rjO3K1.nSvS64.dTapl3.nNCfn7[] r0 = vUK9P3.rjO3K1.nSvS64.dTapl3.nNCfn7.values()
            vUK9P3.rjO3K1.nSvS64.dTapl3.k74Vk4 r1 = r3.parsedFormatInfo
            byte r1 = r1.getDataMask()
            r0 = r0[r1]
            vUK9P3.rjO3K1.qHTYW2.fV5820 r1 = r3.bitMatrix
            int r1 = r1.getHeight()
            vUK9P3.rjO3K1.qHTYW2.fV5820 r2 = r3.bitMatrix
            r0.unmaskBitMatrix(r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.oWoio8.remask():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void setMirror(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.parsedVersion = r0
            r1.parsedFormatInfo = r0
            r1.mirror = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.oWoio8.setMirror(boolean):void");
    }
}
