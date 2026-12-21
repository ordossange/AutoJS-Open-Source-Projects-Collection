package org.bouncycastle.math.ec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractECMultiplier implements ECMultiplier {
    protected abstract ECPoint multiplyPositive(ECPoint eCPoint, BigInteger bigInteger);

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AbstractECMultiplier() {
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
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.AbstractECMultiplier.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.bouncycastle.math.ec.ECMultiplier
    public org.bouncycastle.math.ec.ECPoint multiply(org.bouncycastle.math.ec.ECPoint r3, java.math.BigInteger r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.signum()
            if (r0 == 0) goto L22
            boolean r1 = r3.isInfinity()
            if (r1 == 0) goto L12
            goto L22
        L12:
            java.math.BigInteger r4 = r4.abs()
            org.bouncycastle.math.ec.ECPoint r3 = r2.multiplyPositive(r3, r4)
            if (r0 <= 0) goto L1d
            goto L21
        L1d:
            org.bouncycastle.math.ec.ECPoint r3 = r3.negate()
        L21:
            return r3
        L22:
            org.bouncycastle.math.ec.ECCurve r3 = r3.getCurve()
            org.bouncycastle.math.ec.ECPoint r3 = r3.getInfinity()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.AbstractECMultiplier.multiply(org.bouncycastle.math.ec.ECPoint, java.math.BigInteger):org.bouncycastle.math.ec.ECPoint");
    }
}
