package org.bouncycastle.crypto.generators;

import java.security.SecureRandom;
import org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.math.ec.ECConstants;

/* JADX INFO: loaded from: classes2.dex */
public class ECKeyPairGenerator implements AsymmetricCipherKeyPairGenerator, ECConstants {
    ECDomainParameters params;
    SecureRandom random;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ECKeyPairGenerator() {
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
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.generators.ECKeyPairGenerator.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator
    public void init(org.bouncycastle.crypto.KeyGenerationParameters r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.crypto.params.ECKeyGenerationParameters r2 = (org.bouncycastle.crypto.params.ECKeyGenerationParameters) r2
            java.security.SecureRandom r0 = r2.getRandom()
            r1.random = r0
            org.bouncycastle.crypto.params.ECDomainParameters r2 = r2.getDomainParameters()
            r1.params = r2
            java.security.SecureRandom r2 = r1.random
            if (r2 != 0) goto L1e
            java.security.SecureRandom r2 = new java.security.SecureRandom
            r2.<init>()
            r1.random = r2
        L1e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.generators.ECKeyPairGenerator.init(org.bouncycastle.crypto.KeyGenerationParameters):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator
    public org.bouncycastle.crypto.AsymmetricCipherKeyPair generateKeyPair() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.crypto.params.ECDomainParameters r0 = r5.params
            java.math.BigInteger r0 = r0.getN()
            int r1 = r0.bitLength()
        Lf:
            java.math.BigInteger r2 = new java.math.BigInteger
            java.security.SecureRandom r3 = r5.random
            r2.<init>(r1, r3)
            java.math.BigInteger r3 = org.bouncycastle.crypto.generators.ECKeyPairGenerator.ZERO
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto Lf
            int r3 = r2.compareTo(r0)
            if (r3 >= 0) goto Lf
            org.bouncycastle.crypto.params.ECDomainParameters r0 = r5.params
            org.bouncycastle.math.ec.ECPoint r0 = r0.getG()
            org.bouncycastle.math.ec.ECPoint r0 = r0.multiply(r2)
            org.bouncycastle.crypto.AsymmetricCipherKeyPair r1 = new org.bouncycastle.crypto.AsymmetricCipherKeyPair
            org.bouncycastle.crypto.params.ECPublicKeyParameters r3 = new org.bouncycastle.crypto.params.ECPublicKeyParameters
            org.bouncycastle.crypto.params.ECDomainParameters r4 = r5.params
            r3.<init>(r0, r4)
            org.bouncycastle.crypto.params.ECPrivateKeyParameters r0 = new org.bouncycastle.crypto.params.ECPrivateKeyParameters
            org.bouncycastle.crypto.params.ECDomainParameters r4 = r5.params
            r0.<init>(r2, r4)
            r1.<init>(r3, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.generators.ECKeyPairGenerator.generateKeyPair():org.bouncycastle.crypto.AsymmetricCipherKeyPair");
    }
}
