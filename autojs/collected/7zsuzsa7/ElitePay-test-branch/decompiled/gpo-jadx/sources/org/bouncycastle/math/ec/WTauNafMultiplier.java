package org.bouncycastle.math.ec;

/* JADX INFO: loaded from: classes2.dex */
public class WTauNafMultiplier extends AbstractECMultiplier {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public WTauNafMultiplier() {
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
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.WTauNafMultiplier.<init>():void");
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
            boolean r0 = r11 instanceof org.bouncycastle.math.ec.ECPoint.F2m
            if (r0 == 0) goto L3e
            r2 = r11
            org.bouncycastle.math.ec.ECPoint$F2m r2 = (org.bouncycastle.math.ec.ECPoint.F2m) r2
            org.bouncycastle.math.ec.ECCurve r11 = r2.getCurve()
            org.bouncycastle.math.ec.ECCurve$F2m r11 = (org.bouncycastle.math.ec.ECCurve.F2m) r11
            int r4 = r11.getM()
            org.bouncycastle.math.ec.ECFieldElement r0 = r11.getA()
            java.math.BigInteger r0 = r0.toBigInteger()
            byte r0 = r0.byteValue()
            byte r9 = r11.getMu()
            java.math.BigInteger[] r6 = r11.getSi()
            r8 = 10
            r3 = r12
            r5 = r0
            r7 = r9
            org.bouncycastle.math.ec.ZTauElement r3 = org.bouncycastle.math.ec.Tnaf.partModReduction(r3, r4, r5, r6, r7, r8)
            org.bouncycastle.math.ec.PreCompInfo r4 = r11.getPreCompInfo(r2)
            r1 = r10
            r6 = r9
            org.bouncycastle.math.ec.ECPoint$F2m r11 = r1.multiplyWTnaf(r2, r3, r4, r5, r6)
            return r11
        L3e:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "Only ECPoint.F2m can be used in WTauNafMultiplier"
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.WTauNafMultiplier.multiplyPositive(org.bouncycastle.math.ec.ECPoint, java.math.BigInteger):org.bouncycastle.math.ec.ECPoint");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private org.bouncycastle.math.ec.ECPoint.F2m multiplyWTnaf(org.bouncycastle.math.ec.ECPoint.F2m r7, org.bouncycastle.math.ec.ZTauElement r8, org.bouncycastle.math.ec.PreCompInfo r9, byte r10, byte r11) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r10 != 0) goto La
            org.bouncycastle.math.ec.ZTauElement[] r10 = org.bouncycastle.math.ec.Tnaf.alpha0
            goto Lc
        La:
            org.bouncycastle.math.ec.ZTauElement[] r10 = org.bouncycastle.math.ec.Tnaf.alpha1
        Lc:
            r5 = r10
            r10 = 4
            java.math.BigInteger r4 = org.bouncycastle.math.ec.Tnaf.getTw(r11, r10)
            r0 = 16
            java.math.BigInteger r3 = java.math.BigInteger.valueOf(r0)
            r2 = 4
            r0 = r11
            r1 = r8
            byte[] r8 = org.bouncycastle.math.ec.Tnaf.tauAdicWNaf(r0, r1, r2, r3, r4, r5)
            org.bouncycastle.math.ec.ECPoint$F2m r7 = multiplyFromWTnaf(r7, r8, r9)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.WTauNafMultiplier.multiplyWTnaf(org.bouncycastle.math.ec.ECPoint$F2m, org.bouncycastle.math.ec.ZTauElement, org.bouncycastle.math.ec.PreCompInfo, byte, byte):org.bouncycastle.math.ec.ECPoint$F2m");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static org.bouncycastle.math.ec.ECPoint.F2m multiplyFromWTnaf(org.bouncycastle.math.ec.ECPoint.F2m r3, byte[] r4, org.bouncycastle.math.ec.PreCompInfo r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECCurve r0 = r3.getCurve()
            org.bouncycastle.math.ec.ECCurve$F2m r0 = (org.bouncycastle.math.ec.ECCurve.F2m) r0
            org.bouncycastle.math.ec.ECFieldElement r1 = r0.getA()
            java.math.BigInteger r1 = r1.toBigInteger()
            byte r1 = r1.byteValue()
            if (r5 == 0) goto L25
            boolean r2 = r5 instanceof org.bouncycastle.math.ec.WTauNafPreCompInfo
            if (r2 != 0) goto L1e
            goto L25
        L1e:
            org.bouncycastle.math.ec.WTauNafPreCompInfo r5 = (org.bouncycastle.math.ec.WTauNafPreCompInfo) r5
            org.bouncycastle.math.ec.ECPoint$F2m[] r5 = r5.getPreComp()
            goto L31
        L25:
            org.bouncycastle.math.ec.ECPoint$F2m[] r5 = org.bouncycastle.math.ec.Tnaf.getPreComp(r3, r1)
            org.bouncycastle.math.ec.WTauNafPreCompInfo r1 = new org.bouncycastle.math.ec.WTauNafPreCompInfo
            r1.<init>(r5)
            r0.setPreCompInfo(r3, r1)
        L31:
            org.bouncycastle.math.ec.ECCurve r3 = r3.getCurve()
            org.bouncycastle.math.ec.ECPoint r3 = r3.getInfinity()
            org.bouncycastle.math.ec.ECPoint$F2m r3 = (org.bouncycastle.math.ec.ECPoint.F2m) r3
            int r0 = r4.length
            int r0 = r0 + (-1)
        L3e:
            if (r0 >= 0) goto L41
            return r3
        L41:
            org.bouncycastle.math.ec.ECPoint$F2m r3 = org.bouncycastle.math.ec.Tnaf.tau(r3)
            r1 = r4[r0]
            if (r1 == 0) goto L59
            if (r1 <= 0) goto L52
            r1 = r5[r1]
            org.bouncycastle.math.ec.ECPoint$F2m r3 = r3.addSimple(r1)
            goto L59
        L52:
            int r1 = -r1
            r1 = r5[r1]
            org.bouncycastle.math.ec.ECPoint$F2m r3 = r3.subtractSimple(r1)
        L59:
            int r0 = r0 + (-1)
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.WTauNafMultiplier.multiplyFromWTnaf(org.bouncycastle.math.ec.ECPoint$F2m, byte[], org.bouncycastle.math.ec.PreCompInfo):org.bouncycastle.math.ec.ECPoint$F2m");
    }
}
