package org.bouncycastle.math.ec;

/* JADX INFO: loaded from: classes2.dex */
public class WNafL2RMultiplier extends AbstractECMultiplier {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public WNafL2RMultiplier() {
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
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.WNafL2RMultiplier.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.bouncycastle.math.ec.AbstractECMultiplier
    protected org.bouncycastle.math.ec.ECPoint multiplyPositive(org.bouncycastle.math.ec.ECPoint r11, java.math.BigInteger r12) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r12.bitLength()
            int r0 = r10.getWindowSize(r0)
            r1 = 16
            int r0 = java.lang.Math.min(r1, r0)
            r1 = 2
            int r0 = java.lang.Math.max(r1, r0)
            r1 = 1
            org.bouncycastle.math.ec.WNafPreCompInfo r2 = org.bouncycastle.math.ec.WNafUtil.precompute(r11, r0, r1)
            org.bouncycastle.math.ec.ECPoint[] r3 = r2.getPreComp()
            org.bouncycastle.math.ec.ECPoint[] r2 = r2.getPreCompNeg()
            int[] r12 = org.bouncycastle.math.ec.WNafUtil.generateCompactWindowNaf(r0, r12)
            org.bouncycastle.math.ec.ECCurve r11 = r11.getCurve()
            org.bouncycastle.math.ec.ECPoint r11 = r11.getInfinity()
            int r4 = r12.length
            r5 = 65535(0xffff, float:9.1834E-41)
            if (r4 <= r1) goto L72
            int r4 = r4 + (-1)
            r11 = r12[r4]
            int r6 = r11 >> 16
            r11 = r11 & r5
            int r7 = java.lang.Math.abs(r6)
            if (r6 >= 0) goto L46
            r6 = r2
            goto L47
        L46:
            r6 = r3
        L47:
            int r8 = r7 << 3
            int r9 = r1 << r0
            if (r8 >= r9) goto L6a
            byte[] r8 = org.bouncycastle.math.ec.LongArray.bitLengths
            r8 = r8[r7]
            int r9 = r8 + (-1)
            int r9 = r1 << r9
            r7 = r7 ^ r9
            int r8 = r0 - r8
            int r0 = r0 - r1
            int r0 = r1 << r0
            int r0 = r0 - r1
            int r7 = r7 << r8
            int r7 = r7 + r1
            int r0 = r0 >>> r1
            r0 = r6[r0]
            int r7 = r7 >>> r1
            r6 = r6[r7]
            org.bouncycastle.math.ec.ECPoint r0 = r0.add(r6)
            int r11 = r11 - r8
            goto L6e
        L6a:
            int r0 = r7 >>> 1
            r0 = r6[r0]
        L6e:
            org.bouncycastle.math.ec.ECPoint r11 = r0.timesPow2(r11)
        L72:
            if (r4 > 0) goto L75
            return r11
        L75:
            int r4 = r4 + (-1)
            r0 = r12[r4]
            int r6 = r0 >> 16
            r0 = r0 & r5
            int r7 = java.lang.Math.abs(r6)
            if (r6 >= 0) goto L84
            r6 = r2
            goto L85
        L84:
            r6 = r3
        L85:
            int r7 = r7 >>> r1
            r6 = r6[r7]
            org.bouncycastle.math.ec.ECPoint r11 = r11.twicePlus(r6)
            org.bouncycastle.math.ec.ECPoint r11 = r11.timesPow2(r0)
            goto L72
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.WNafL2RMultiplier.multiplyPositive(org.bouncycastle.math.ec.ECPoint, java.math.BigInteger):org.bouncycastle.math.ec.ECPoint");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected int getWindowSize(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = org.bouncycastle.math.ec.WNafUtil.getWindowSize(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.WNafL2RMultiplier.getWindowSize(int):int");
    }
}
