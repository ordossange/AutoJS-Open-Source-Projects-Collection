package vUK9P3.igXxg0.pqvuU0.sm;

import org.bouncycastle.math.ec.ECPoint;

/* JADX INFO: loaded from: classes2.dex */
public class vieZy0 {
    private int ct;
    private byte[] key;
    private byte keyOff;
    private ECPoint p2;
    private yvXD22 sm3c3;
    private yvXD22 sm3keybase;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vieZy0() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 1
            r1.ct = r0
            r0 = 32
            byte[] r0 = new byte[r0]
            r1.key = r0
            r0 = 0
            r1.keyOff = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.vieZy0.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void jHP0g9() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.igXxg0.pqvuU0.sm.yvXD22 r0 = new vUK9P3.igXxg0.pqvuU0.sm.yvXD22
            r0.<init>()
            r4.sm3keybase = r0
            vUK9P3.igXxg0.pqvuU0.sm.yvXD22 r0 = new vUK9P3.igXxg0.pqvuU0.sm.yvXD22
            r0.<init>()
            r4.sm3c3 = r0
            org.bouncycastle.math.ec.ECPoint r0 = r4.p2
            org.bouncycastle.math.ec.ECFieldElement r0 = r0.getX()
            java.math.BigInteger r0 = r0.toBigInteger()
            byte[] r0 = vUK9P3.igXxg0.pqvuU0.sm.c20ZT1.z8tYl5(r0)
            vUK9P3.igXxg0.pqvuU0.sm.yvXD22 r1 = r4.sm3keybase
            int r2 = r0.length
            r3 = 0
            r1.update(r0, r3, r2)
            vUK9P3.igXxg0.pqvuU0.sm.yvXD22 r1 = r4.sm3c3
            int r2 = r0.length
            r1.update(r0, r3, r2)
            org.bouncycastle.math.ec.ECPoint r0 = r4.p2
            org.bouncycastle.math.ec.ECFieldElement r0 = r0.getY()
            java.math.BigInteger r0 = r0.toBigInteger()
            byte[] r0 = vUK9P3.igXxg0.pqvuU0.sm.c20ZT1.z8tYl5(r0)
            vUK9P3.igXxg0.pqvuU0.sm.yvXD22 r1 = r4.sm3keybase
            int r2 = r0.length
            r1.update(r0, r3, r2)
            r0 = 1
            r4.ct = r0
            r4.yUHUT0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.vieZy0.jHP0g9():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void yUHUT0() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.igXxg0.pqvuU0.sm.yvXD22 r0 = new vUK9P3.igXxg0.pqvuU0.sm.yvXD22
            vUK9P3.igXxg0.pqvuU0.sm.yvXD22 r1 = r3.sm3keybase
            r0.<init>(r1)
            int r1 = r3.ct
            int r1 = r1 >> 24
            r1 = r1 & 255(0xff, float:3.57E-43)
            byte r1 = (byte) r1
            r0.update(r1)
            int r1 = r3.ct
            int r1 = r1 >> 16
            r1 = r1 & 255(0xff, float:3.57E-43)
            byte r1 = (byte) r1
            r0.update(r1)
            int r1 = r3.ct
            int r1 = r1 >> 8
            r1 = r1 & 255(0xff, float:3.57E-43)
            byte r1 = (byte) r1
            r0.update(r1)
            int r1 = r3.ct
            r1 = r1 & 255(0xff, float:3.57E-43)
            byte r1 = (byte) r1
            r0.update(r1)
            byte[] r1 = r3.key
            r2 = 0
            r0.doFinal(r1, r2)
            r3.keyOff = r2
            int r0 = r3.ct
            int r0 = r0 + 1
            r3.ct = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.vieZy0.yUHUT0():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void Decrypt(byte[] r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r0
        L7:
            int r2 = r7.length
            if (r1 < r2) goto L11
            vUK9P3.igXxg0.pqvuU0.sm.yvXD22 r1 = r6.sm3c3
            int r2 = r7.length
            r1.update(r7, r0, r2)
            return
        L11:
            byte r2 = r6.keyOff
            byte[] r3 = r6.key
            int r3 = r3.length
            if (r2 != r3) goto L1b
            r6.yUHUT0()
        L1b:
            r2 = r7[r1]
            byte[] r3 = r6.key
            byte r4 = r6.keyOff
            int r5 = r4 + 1
            byte r5 = (byte) r5
            r6.keyOff = r5
            r3 = r3[r4]
            r2 = r2 ^ r3
            byte r2 = (byte) r2
            r7[r1] = r2
            int r1 = r1 + 1
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.vieZy0.Decrypt(byte[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void Dofinal(byte[] r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECPoint r0 = r4.p2
            org.bouncycastle.math.ec.ECFieldElement r0 = r0.getY()
            java.math.BigInteger r0 = r0.toBigInteger()
            byte[] r0 = vUK9P3.igXxg0.pqvuU0.sm.c20ZT1.z8tYl5(r0)
            vUK9P3.igXxg0.pqvuU0.sm.yvXD22 r1 = r4.sm3c3
            int r2 = r0.length
            r3 = 0
            r1.update(r0, r3, r2)
            vUK9P3.igXxg0.pqvuU0.sm.yvXD22 r0 = r4.sm3c3
            r0.doFinal(r5, r3)
            r4.jHP0g9()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.vieZy0.Dofinal(byte[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void Encrypt(byte[] r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.igXxg0.pqvuU0.sm.yvXD22 r0 = r5.sm3c3
            int r1 = r6.length
            r2 = 0
            r0.update(r6, r2, r1)
        Lc:
            int r0 = r6.length
            if (r2 < r0) goto L10
            return
        L10:
            byte r0 = r5.keyOff
            byte[] r1 = r5.key
            int r1 = r1.length
            if (r0 != r1) goto L1a
            r5.yUHUT0()
        L1a:
            r0 = r6[r2]
            byte[] r1 = r5.key
            byte r3 = r5.keyOff
            int r4 = r3 + 1
            byte r4 = (byte) r4
            r5.keyOff = r4
            r1 = r1[r3]
            r0 = r0 ^ r1
            byte r0 = (byte) r0
            r6[r2] = r0
            int r2 = r2 + 1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.vieZy0.Encrypt(byte[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void Init_dec(java.math.BigInteger r2, org.bouncycastle.math.ec.ECPoint r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECPoint r2 = r3.multiply(r2)
            r1.p2 = r2
            r1.jHP0g9()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.vieZy0.Init_dec(java.math.BigInteger, org.bouncycastle.math.ec.ECPoint):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.ECPoint Init_enc(vUK9P3.igXxg0.pqvuU0.sm.dKsDv4 r2, org.bouncycastle.math.ec.ECPoint r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.crypto.generators.ECKeyPairGenerator r2 = r2.ecc_key_pair_generator
            org.bouncycastle.crypto.AsymmetricCipherKeyPair r2 = r2.generateKeyPair()
            org.bouncycastle.crypto.params.AsymmetricKeyParameter r0 = r2.getPrivate()
            org.bouncycastle.crypto.params.ECPrivateKeyParameters r0 = (org.bouncycastle.crypto.params.ECPrivateKeyParameters) r0
            org.bouncycastle.crypto.params.AsymmetricKeyParameter r2 = r2.getPublic()
            org.bouncycastle.crypto.params.ECPublicKeyParameters r2 = (org.bouncycastle.crypto.params.ECPublicKeyParameters) r2
            java.math.BigInteger r0 = r0.getD()
            org.bouncycastle.math.ec.ECPoint r2 = r2.getQ()
            org.bouncycastle.math.ec.ECPoint r3 = r3.multiply(r0)
            r1.p2 = r3
            r1.jHP0g9()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.vieZy0.Init_enc(vUK9P3.igXxg0.pqvuU0.sm.dKsDv4, org.bouncycastle.math.ec.ECPoint):org.bouncycastle.math.ec.ECPoint");
    }
}
