package vUK9P3.igXxg0.pqvuU0.sm;

import java.math.BigInteger;
import org.bouncycastle.crypto.generators.ECKeyPairGenerator;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECPoint;

/* JADX INFO: loaded from: classes2.dex */
public class dKsDv4 {
    public static String[] ecc_param;
    public final BigInteger ecc_a;
    public final BigInteger ecc_b;
    public final ECDomainParameters ecc_bc_spec;
    public final ECCurve ecc_curve;
    public final BigInteger ecc_gx;
    public final ECFieldElement ecc_gx_fieldelement;
    public final BigInteger ecc_gy;
    public final ECFieldElement ecc_gy_fieldelement;
    public final ECKeyPairGenerator ecc_key_pair_generator;
    public final BigInteger ecc_n;
    public final BigInteger ecc_p;
    public final ECPoint ecc_point_g;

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
            r0 = 6
            java.lang.String[] r0 = new java.lang.String[r0]
            r1 = 0
            java.lang.String r2 = "Dnau"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0[r1] = r2
            r1 = 1
            java.lang.String r2 = "Dnac"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0[r1] = r2
            r1 = 2
            java.lang.String r2 = "DnaO"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0[r1] = r2
            r1 = 3
            java.lang.String r2 = "Dnao"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0[r1] = r2
            r1 = 4
            java.lang.String r2 = "Dnai"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0[r1] = r2
            r1 = 5
            java.lang.String r2 = "DnaC"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0[r1] = r2
            vUK9P3.igXxg0.pqvuU0.sm.dKsDv4.ecc_param = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.dKsDv4.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public dKsDv4() {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r9.<init>()
            java.math.BigInteger r0 = new java.math.BigInteger
            java.lang.String[] r1 = vUK9P3.igXxg0.pqvuU0.sm.dKsDv4.ecc_param
            r2 = 0
            r1 = r1[r2]
            r2 = 16
            r0.<init>(r1, r2)
            r9.ecc_p = r0
            java.math.BigInteger r1 = new java.math.BigInteger
            java.lang.String[] r3 = vUK9P3.igXxg0.pqvuU0.sm.dKsDv4.ecc_param
            r4 = 1
            r3 = r3[r4]
            r1.<init>(r3, r2)
            r9.ecc_a = r1
            java.math.BigInteger r3 = new java.math.BigInteger
            java.lang.String[] r4 = vUK9P3.igXxg0.pqvuU0.sm.dKsDv4.ecc_param
            r5 = 2
            r4 = r4[r5]
            r3.<init>(r4, r2)
            r9.ecc_b = r3
            java.math.BigInteger r4 = new java.math.BigInteger
            java.lang.String[] r5 = vUK9P3.igXxg0.pqvuU0.sm.dKsDv4.ecc_param
            r6 = 3
            r5 = r5[r6]
            r4.<init>(r5, r2)
            r9.ecc_n = r4
            java.math.BigInteger r5 = new java.math.BigInteger
            java.lang.String[] r6 = vUK9P3.igXxg0.pqvuU0.sm.dKsDv4.ecc_param
            r7 = 4
            r6 = r6[r7]
            r5.<init>(r6, r2)
            r9.ecc_gx = r5
            java.math.BigInteger r6 = new java.math.BigInteger
            java.lang.String[] r7 = vUK9P3.igXxg0.pqvuU0.sm.dKsDv4.ecc_param
            r8 = 5
            r7 = r7[r8]
            r6.<init>(r7, r2)
            r9.ecc_gy = r6
            org.bouncycastle.math.ec.ECFieldElement$Fp r2 = new org.bouncycastle.math.ec.ECFieldElement$Fp
            r2.<init>(r0, r5)
            r9.ecc_gx_fieldelement = r2
            org.bouncycastle.math.ec.ECFieldElement$Fp r5 = new org.bouncycastle.math.ec.ECFieldElement$Fp
            r5.<init>(r0, r6)
            r9.ecc_gy_fieldelement = r5
            org.bouncycastle.math.ec.ECCurve$Fp r6 = new org.bouncycastle.math.ec.ECCurve$Fp
            r6.<init>(r0, r1, r3)
            r9.ecc_curve = r6
            org.bouncycastle.math.ec.ECPoint$Fp r0 = new org.bouncycastle.math.ec.ECPoint$Fp
            r0.<init>(r6, r2, r5)
            r9.ecc_point_g = r0
            org.bouncycastle.crypto.params.ECDomainParameters r1 = new org.bouncycastle.crypto.params.ECDomainParameters
            r1.<init>(r6, r0, r4)
            r9.ecc_bc_spec = r1
            org.bouncycastle.crypto.params.ECKeyGenerationParameters r0 = new org.bouncycastle.crypto.params.ECKeyGenerationParameters
            java.security.SecureRandom r2 = new java.security.SecureRandom
            r2.<init>()
            r0.<init>(r1, r2)
            org.bouncycastle.crypto.generators.ECKeyPairGenerator r1 = new org.bouncycastle.crypto.generators.ECKeyPairGenerator
            r1.<init>()
            r9.ecc_key_pair_generator = r1
            r1.init(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.dKsDv4.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static vUK9P3.igXxg0.pqvuU0.sm.dKsDv4 yBbra7() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.igXxg0.pqvuU0.sm.dKsDv4 r0 = new vUK9P3.igXxg0.pqvuU0.sm.dKsDv4
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.dKsDv4.yBbra7():vUK9P3.igXxg0.pqvuU0.sm.dKsDv4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public byte[] sm2GetZ(byte[] r4, org.bouncycastle.math.ec.ECPoint r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.igXxg0.pqvuU0.sm.yvXD22 r0 = new vUK9P3.igXxg0.pqvuU0.sm.yvXD22
            r0.<init>()
            int r1 = r4.length
            int r1 = r1 * 8
            int r2 = r1 >> 8
            r2 = r2 & 255(0xff, float:3.57E-43)
            byte r2 = (byte) r2
            r0.update(r2)
            r1 = r1 & 255(0xff, float:3.57E-43)
            byte r1 = (byte) r1
            r0.update(r1)
            int r1 = r4.length
            r2 = 0
            r0.update(r4, r2, r1)
            java.math.BigInteger r4 = r3.ecc_a
            byte[] r4 = vUK9P3.igXxg0.pqvuU0.sm.c20ZT1.z8tYl5(r4)
            int r1 = r4.length
            r0.update(r4, r2, r1)
            java.math.BigInteger r4 = r3.ecc_b
            byte[] r4 = vUK9P3.igXxg0.pqvuU0.sm.c20ZT1.z8tYl5(r4)
            int r1 = r4.length
            r0.update(r4, r2, r1)
            java.math.BigInteger r4 = r3.ecc_gx
            byte[] r4 = vUK9P3.igXxg0.pqvuU0.sm.c20ZT1.z8tYl5(r4)
            int r1 = r4.length
            r0.update(r4, r2, r1)
            java.math.BigInteger r4 = r3.ecc_gy
            byte[] r4 = vUK9P3.igXxg0.pqvuU0.sm.c20ZT1.z8tYl5(r4)
            int r1 = r4.length
            r0.update(r4, r2, r1)
            org.bouncycastle.math.ec.ECFieldElement r4 = r5.getX()
            java.math.BigInteger r4 = r4.toBigInteger()
            byte[] r4 = vUK9P3.igXxg0.pqvuU0.sm.c20ZT1.z8tYl5(r4)
            int r1 = r4.length
            r0.update(r4, r2, r1)
            org.bouncycastle.math.ec.ECFieldElement r4 = r5.getY()
            java.math.BigInteger r4 = r4.toBigInteger()
            byte[] r4 = vUK9P3.igXxg0.pqvuU0.sm.c20ZT1.z8tYl5(r4)
            int r5 = r4.length
            r0.update(r4, r2, r5)
            int r4 = r0.getDigestSize()
            byte[] r4 = new byte[r4]
            r0.doFinal(r4, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.dKsDv4.sm2GetZ(byte[], org.bouncycastle.math.ec.ECPoint):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void sm2Sign(byte[] r4, java.math.BigInteger r5, org.bouncycastle.math.ec.ECPoint r6, vUK9P3.igXxg0.pqvuU0.sm.vmh0n8 r7) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.math.BigInteger r6 = new java.math.BigInteger
            r0 = 1
            r6.<init>(r0, r4)
        Lb:
            org.bouncycastle.crypto.generators.ECKeyPairGenerator r4 = r3.ecc_key_pair_generator
            org.bouncycastle.crypto.AsymmetricCipherKeyPair r4 = r4.generateKeyPair()
            org.bouncycastle.crypto.params.AsymmetricKeyParameter r0 = r4.getPrivate()
            org.bouncycastle.crypto.params.ECPrivateKeyParameters r0 = (org.bouncycastle.crypto.params.ECPrivateKeyParameters) r0
            org.bouncycastle.crypto.params.AsymmetricKeyParameter r4 = r4.getPublic()
            org.bouncycastle.crypto.params.ECPublicKeyParameters r4 = (org.bouncycastle.crypto.params.ECPublicKeyParameters) r4
            java.math.BigInteger r0 = r0.getD()
            org.bouncycastle.math.ec.ECPoint r4 = r4.getQ()
            org.bouncycastle.math.ec.ECFieldElement r4 = r4.getX()
            java.math.BigInteger r4 = r4.toBigInteger()
            java.math.BigInteger r4 = r6.add(r4)
            java.math.BigInteger r1 = r3.ecc_n
            java.math.BigInteger r4 = r4.mod(r1)
            java.math.BigInteger r1 = java.math.BigInteger.ZERO
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto Lb
            java.math.BigInteger r1 = r4.add(r0)
            java.math.BigInteger r2 = r3.ecc_n
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lb
            java.math.BigInteger r1 = java.math.BigInteger.ONE
            java.math.BigInteger r1 = r5.add(r1)
            java.math.BigInteger r2 = r3.ecc_n
            java.math.BigInteger r1 = r1.modInverse(r2)
            java.math.BigInteger r2 = r4.multiply(r5)
            java.math.BigInteger r0 = r0.subtract(r2)
            java.math.BigInteger r2 = r3.ecc_n
            java.math.BigInteger r0 = r0.mod(r2)
            java.math.BigInteger r0 = r1.multiply(r0)
            java.math.BigInteger r1 = r3.ecc_n
            java.math.BigInteger r0 = r0.mod(r1)
            java.math.BigInteger r1 = java.math.BigInteger.ZERO
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto Lb
            r7.r = r4
            r7.s = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.dKsDv4.sm2Sign(byte[], java.math.BigInteger, org.bouncycastle.math.ec.ECPoint, vUK9P3.igXxg0.pqvuU0.sm.vmh0n8):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void sm2Verify(byte[] r3, org.bouncycastle.math.ec.ECPoint r4, java.math.BigInteger r5, java.math.BigInteger r6, vUK9P3.igXxg0.pqvuU0.sm.vmh0n8 r7) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r7.R = r0
            java.math.BigInteger r0 = new java.math.BigInteger
            r1 = 1
            r0.<init>(r1, r3)
            java.math.BigInteger r3 = r5.add(r6)
            java.math.BigInteger r5 = r2.ecc_n
            java.math.BigInteger r3 = r3.mod(r5)
            java.math.BigInteger r5 = java.math.BigInteger.ZERO
            boolean r5 = r3.equals(r5)
            if (r5 == 0) goto L21
            return
        L21:
            org.bouncycastle.math.ec.ECPoint r5 = r2.ecc_point_g
            java.math.BigInteger r6 = r7.s
            org.bouncycastle.math.ec.ECPoint r5 = r5.multiply(r6)
            org.bouncycastle.math.ec.ECPoint r3 = r4.multiply(r3)
            org.bouncycastle.math.ec.ECPoint r3 = r5.add(r3)
            org.bouncycastle.math.ec.ECFieldElement r3 = r3.getX()
            java.math.BigInteger r3 = r3.toBigInteger()
            java.math.BigInteger r3 = r0.add(r3)
            java.math.BigInteger r4 = r2.ecc_n
            java.math.BigInteger r3 = r3.mod(r4)
            r7.R = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.dKsDv4.sm2Verify(byte[], org.bouncycastle.math.ec.ECPoint, java.math.BigInteger, java.math.BigInteger, vUK9P3.igXxg0.pqvuU0.sm.vmh0n8):void");
    }
}
