package org.bouncycastle.math.ec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.ECPoint;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ECCurve {
    public static final int COORD_AFFINE = 0;
    public static final int COORD_HOMOGENEOUS = 1;
    public static final int COORD_JACOBIAN = 2;
    public static final int COORD_JACOBIAN_CHUDNOVSKY = 3;
    public static final int COORD_JACOBIAN_MODIFIED = 4;
    public static final int COORD_LAMBDA_AFFINE = 5;
    public static final int COORD_LAMBDA_PROJECTIVE = 6;
    public static final int COORD_SKEWED = 7;
    protected ECFieldElement a;
    protected ECFieldElement b;
    protected int coord;
    protected ECMultiplier multiplier;

    protected abstract ECCurve cloneCurve();

    protected abstract ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, boolean z);

    protected abstract ECPoint decompressPoint(int i, BigInteger bigInteger);

    public abstract ECFieldElement fromBigInteger(BigInteger bigInteger);

    public abstract int getFieldSize();

    public abstract ECPoint getInfinity();

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean supportsCoordinateSystem(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 != 0) goto L9
            r2 = 1
            return r2
        L9:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.supportsCoordinateSystem(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ECCurve() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 0
            r1.coord = r0
            r0 = 0
            r1.multiplier = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int[] getAllCoordinateSystems() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 8
            int[] r0 = new int[r0]
            r1 = 1
            r0[r1] = r1
            r1 = 2
            r0[r1] = r1
            r1 = 3
            r0[r1] = r1
            r1 = 4
            r0[r1] = r1
            r1 = 5
            r0[r1] = r1
            r1 = 6
            r0[r1] = r1
            r1 = 7
            r0[r1] = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.getAllCoordinateSystems():int[]");
    }

    public class Config {
        protected int coord;
        protected ECMultiplier multiplier;
        final /* synthetic */ ECCurve this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Config(org.bouncycastle.math.ec.ECCurve r2, int r3, org.bouncycastle.math.ec.ECMultiplier r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.this$0 = r2
                r1.<init>()
                r1.coord = r3
                r1.multiplier = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.Config.<init>(org.bouncycastle.math.ec.ECCurve, int, org.bouncycastle.math.ec.ECMultiplier):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public org.bouncycastle.math.ec.ECCurve.Config setCoordinateSystem(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.coord = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.Config.setCoordinateSystem(int):org.bouncycastle.math.ec.ECCurve$Config");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public org.bouncycastle.math.ec.ECCurve.Config setMultiplier(org.bouncycastle.math.ec.ECMultiplier r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.multiplier = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.Config.setMultiplier(org.bouncycastle.math.ec.ECMultiplier):org.bouncycastle.math.ec.ECCurve$Config");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public org.bouncycastle.math.ec.ECCurve create() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.bouncycastle.math.ec.ECCurve r0 = r2.this$0
                int r1 = r2.coord
                boolean r0 = r0.supportsCoordinateSystem(r1)
                if (r0 == 0) goto L2a
                org.bouncycastle.math.ec.ECCurve r0 = r2.this$0
                org.bouncycastle.math.ec.ECCurve r0 = r0.cloneCurve()
                org.bouncycastle.math.ec.ECCurve r1 = r2.this$0
                if (r0 == r1) goto L22
                int r1 = r2.coord
                r0.coord = r1
                org.bouncycastle.math.ec.ECMultiplier r1 = r2.multiplier
                r0.multiplier = r1
                return r0
            L22:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "implementation returned current curve"
                r0.<init>(r1)
                throw r0
            L2a:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "unsupported coordinate system"
                r0.<init>(r1)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.Config.create():org.bouncycastle.math.ec.ECCurve");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.ECCurve.Config configure() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECCurve$Config r0 = new org.bouncycastle.math.ec.ECCurve$Config
            int r1 = r3.coord
            org.bouncycastle.math.ec.ECMultiplier r2 = r3.multiplier
            r0.<init>(r3, r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.configure():org.bouncycastle.math.ec.ECCurve$Config");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.ECPoint createPoint(java.math.BigInteger r2, java.math.BigInteger r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            org.bouncycastle.math.ec.ECPoint r2 = r1.createPoint(r2, r3, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.createPoint(java.math.BigInteger, java.math.BigInteger):org.bouncycastle.math.ec.ECPoint");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.ECPoint createPoint(java.math.BigInteger r2, java.math.BigInteger r3, boolean r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECFieldElement r2 = r1.fromBigInteger(r2)
            org.bouncycastle.math.ec.ECFieldElement r3 = r1.fromBigInteger(r3)
            org.bouncycastle.math.ec.ECPoint r2 = r1.createRawPoint(r2, r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.createPoint(java.math.BigInteger, java.math.BigInteger, boolean):org.bouncycastle.math.ec.ECPoint");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected org.bouncycastle.math.ec.ECMultiplier createDefaultMultiplier() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.WNafL2RMultiplier r0 = new org.bouncycastle.math.ec.WNafL2RMultiplier
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.createDefaultMultiplier():org.bouncycastle.math.ec.ECMultiplier");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.PreCompInfo getPreCompInfo(org.bouncycastle.math.ec.ECPoint r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.checkPoint(r2)
            org.bouncycastle.math.ec.PreCompInfo r2 = r2.preCompInfo
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.getPreCompInfo(org.bouncycastle.math.ec.ECPoint):org.bouncycastle.math.ec.PreCompInfo");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setPreCompInfo(org.bouncycastle.math.ec.ECPoint r2, org.bouncycastle.math.ec.PreCompInfo r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.checkPoint(r2)
            r2.preCompInfo = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.setPreCompInfo(org.bouncycastle.math.ec.ECPoint, org.bouncycastle.math.ec.PreCompInfo):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.ECPoint importPoint(org.bouncycastle.math.ec.ECPoint r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECCurve r0 = r3.getCurve()
            if (r2 != r0) goto Lc
            return r3
        Lc:
            boolean r0 = r3.isInfinity()
            if (r0 == 0) goto L17
            org.bouncycastle.math.ec.ECPoint r3 = r2.getInfinity()
            return r3
        L17:
            org.bouncycastle.math.ec.ECPoint r3 = r3.normalize()
            org.bouncycastle.math.ec.ECFieldElement r0 = r3.getXCoord()
            java.math.BigInteger r0 = r0.toBigInteger()
            org.bouncycastle.math.ec.ECFieldElement r1 = r3.getYCoord()
            java.math.BigInteger r1 = r1.toBigInteger()
            boolean r3 = r3.withCompression
            org.bouncycastle.math.ec.ECPoint r3 = r2.createPoint(r0, r1, r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.importPoint(org.bouncycastle.math.ec.ECPoint):org.bouncycastle.math.ec.ECPoint");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void normalizeAll(org.bouncycastle.math.ec.ECPoint[] r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r7.checkPoints(r8)
            int r0 = r7.getCoordinateSystem()
            if (r0 != 0) goto Lf
            return
        Lf:
            int r0 = r8.length
            org.bouncycastle.math.ec.ECFieldElement[] r0 = new org.bouncycastle.math.ec.ECFieldElement[r0]
            int r1 = r8.length
            int[] r1 = new int[r1]
            r2 = 0
            r3 = r2
            r4 = r3
        L18:
            int r5 = r8.length
            if (r3 < r5) goto L33
            if (r4 != 0) goto L1e
            return
        L1e:
            org.bouncycastle.math.ec.ECAlgorithms.implMontgomeryTrick(r0, r2, r4)
        L21:
            if (r2 < r4) goto L24
            return
        L24:
            r3 = r1[r2]
            r5 = r8[r3]
            r6 = r0[r2]
            org.bouncycastle.math.ec.ECPoint r5 = r5.normalize(r6)
            r8[r3] = r5
            int r2 = r2 + 1
            goto L21
        L33:
            r5 = r8[r3]
            if (r5 == 0) goto L48
            boolean r6 = r5.isNormalized()
            if (r6 != 0) goto L48
            org.bouncycastle.math.ec.ECFieldElement r5 = r5.getZCoord(r2)
            r0[r4] = r5
            int r5 = r4 + 1
            r1[r4] = r3
            r4 = r5
        L48:
            int r3 = r3 + 1
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.normalizeAll(org.bouncycastle.math.ec.ECPoint[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.ECFieldElement getA() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECFieldElement r0 = r1.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.getA():org.bouncycastle.math.ec.ECFieldElement");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.ECFieldElement getB() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECFieldElement r0 = r1.b
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.getB():org.bouncycastle.math.ec.ECFieldElement");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getCoordinateSystem() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.coord
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.getCoordinateSystem():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.ECMultiplier getMultiplier() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECMultiplier r0 = r1.multiplier
            if (r0 != 0) goto Lf
            org.bouncycastle.math.ec.ECMultiplier r0 = r1.createDefaultMultiplier()
            r1.multiplier = r0
        Lf:
            org.bouncycastle.math.ec.ECMultiplier r0 = r1.multiplier
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.getMultiplier():org.bouncycastle.math.ec.ECMultiplier");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.ECPoint decodePoint(byte[] r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.getFieldSize()
            r1 = 7
            int r0 = r0 + r1
            int r0 = r0 / 8
            r2 = 0
            r3 = r7[r2]
            r4 = 1
            if (r3 == 0) goto L74
            r5 = 2
            if (r3 == r5) goto L5c
            r5 = 3
            if (r3 == r5) goto L5c
            r5 = 4
            if (r3 == r5) goto L3f
            r5 = 6
            if (r3 == r5) goto L3f
            if (r3 != r1) goto L22
            goto L3f
        L22:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Invalid point encoding 0x"
            r1.<init>(r3)
            r7 = r7[r2]
            r2 = 16
            java.lang.String r7 = java.lang.Integer.toString(r7, r2)
            java.lang.StringBuilder r7 = r1.append(r7)
            java.lang.String r7 = r7.toString()
            r0.<init>(r7)
            throw r0
        L3f:
            int r1 = r7.length
            int r2 = r0 * 2
            int r2 = r2 + r4
            if (r1 != r2) goto L54
            java.math.BigInteger r1 = org.bouncycastle.util.BigIntegers.fromUnsignedByteArray(r7, r4, r0)
            int r2 = r0 + 1
            java.math.BigInteger r7 = org.bouncycastle.util.BigIntegers.fromUnsignedByteArray(r7, r2, r0)
            org.bouncycastle.math.ec.ECPoint r7 = r6.createPoint(r1, r7)
            goto L7b
        L54:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Incorrect length for uncompressed/hybrid encoding"
            r7.<init>(r0)
            throw r7
        L5c:
            int r1 = r7.length
            int r2 = r0 + 1
            if (r1 != r2) goto L6c
            r1 = r3 & 1
            java.math.BigInteger r7 = org.bouncycastle.util.BigIntegers.fromUnsignedByteArray(r7, r4, r0)
            org.bouncycastle.math.ec.ECPoint r7 = r6.decompressPoint(r1, r7)
            goto L7b
        L6c:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Incorrect length for compressed encoding"
            r7.<init>(r0)
            throw r7
        L74:
            int r7 = r7.length
            if (r7 != r4) goto L7c
            org.bouncycastle.math.ec.ECPoint r7 = r6.getInfinity()
        L7b:
            return r7
        L7c:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Incorrect length for infinity encoding"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.decodePoint(byte[]):org.bouncycastle.math.ec.ECPoint");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void checkPoint(org.bouncycastle.math.ec.ECPoint r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto Le
            org.bouncycastle.math.ec.ECCurve r2 = r2.getCurve()
            if (r1 != r2) goto Le
            return
        Le:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "'point' must be non-null and on this curve"
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.checkPoint(org.bouncycastle.math.ec.ECPoint):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void checkPoints(org.bouncycastle.math.ec.ECPoint[] r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L22
            r0 = 0
        L8:
            int r1 = r3.length
            if (r0 < r1) goto Lc
            return
        Lc:
            r1 = r3[r0]
            if (r1 == 0) goto L1f
            org.bouncycastle.math.ec.ECCurve r1 = r1.getCurve()
            if (r2 != r1) goto L17
            goto L1f
        L17:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "'points' entries must be null or on this curve"
            r3.<init>(r0)
            throw r3
        L1f:
            int r0 = r0 + 1
            goto L8
        L22:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "'points' cannot be null"
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.checkPoints(org.bouncycastle.math.ec.ECPoint[]):void");
    }

    public static class Fp extends ECCurve {
        private static final int FP_DEFAULT_COORDS = 4;
        ECPoint.Fp infinity;
        BigInteger q;
        BigInteger r;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECCurve
        public boolean supportsCoordinateSystem(int r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1
                if (r3 == 0) goto L12
                if (r3 == r0) goto L12
                r1 = 2
                if (r3 == r1) goto L12
                r1 = 4
                if (r3 == r1) goto L12
                r3 = 0
                return r3
            L12:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.Fp.supportsCoordinateSystem(int):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public Fp(java.math.BigInteger r2, java.math.BigInteger r3, java.math.BigInteger r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.q = r2
                java.math.BigInteger r2 = org.bouncycastle.math.ec.ECFieldElement.Fp.calculateResidue(r2)
                r1.r = r2
                org.bouncycastle.math.ec.ECPoint$Fp r2 = new org.bouncycastle.math.ec.ECPoint$Fp
                r0 = 0
                r2.<init>(r1, r0, r0)
                r1.infinity = r2
                org.bouncycastle.math.ec.ECFieldElement r2 = r1.fromBigInteger(r3)
                r1.a = r2
                org.bouncycastle.math.ec.ECFieldElement r2 = r1.fromBigInteger(r4)
                r1.b = r2
                r2 = 4
                r1.coord = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.Fp.<init>(java.math.BigInteger, java.math.BigInteger, java.math.BigInteger):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        protected Fp(java.math.BigInteger r2, java.math.BigInteger r3, org.bouncycastle.math.ec.ECFieldElement r4, org.bouncycastle.math.ec.ECFieldElement r5) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.q = r2
                r1.r = r3
                org.bouncycastle.math.ec.ECPoint$Fp r2 = new org.bouncycastle.math.ec.ECPoint$Fp
                r3 = 0
                r2.<init>(r1, r3, r3)
                r1.infinity = r2
                r1.a = r4
                r1.b = r5
                r2 = 4
                r1.coord = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.Fp.<init>(java.math.BigInteger, java.math.BigInteger, org.bouncycastle.math.ec.ECFieldElement, org.bouncycastle.math.ec.ECFieldElement):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECCurve
        protected org.bouncycastle.math.ec.ECCurve cloneCurve() {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.bouncycastle.math.ec.ECCurve$Fp r0 = new org.bouncycastle.math.ec.ECCurve$Fp
                java.math.BigInteger r1 = r5.q
                java.math.BigInteger r2 = r5.r
                org.bouncycastle.math.ec.ECFieldElement r3 = r5.a
                org.bouncycastle.math.ec.ECFieldElement r4 = r5.b
                r0.<init>(r1, r2, r3, r4)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.Fp.cloneCurve():org.bouncycastle.math.ec.ECCurve");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.math.BigInteger getQ() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.math.BigInteger r0 = r1.q
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.Fp.getQ():java.math.BigInteger");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECCurve
        public int getFieldSize() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.math.BigInteger r0 = r1.q
                int r0 = r0.bitLength()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.Fp.getFieldSize():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECCurve
        public org.bouncycastle.math.ec.ECFieldElement fromBigInteger(java.math.BigInteger r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.bouncycastle.math.ec.ECFieldElement$Fp r0 = new org.bouncycastle.math.ec.ECFieldElement$Fp
                java.math.BigInteger r1 = r3.q
                java.math.BigInteger r2 = r3.r
                r0.<init>(r1, r2, r4)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.Fp.fromBigInteger(java.math.BigInteger):org.bouncycastle.math.ec.ECFieldElement");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECCurve
        protected org.bouncycastle.math.ec.ECPoint createRawPoint(org.bouncycastle.math.ec.ECFieldElement r2, org.bouncycastle.math.ec.ECFieldElement r3, boolean r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.bouncycastle.math.ec.ECPoint$Fp r0 = new org.bouncycastle.math.ec.ECPoint$Fp
                r0.<init>(r1, r2, r3, r4)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.Fp.createRawPoint(org.bouncycastle.math.ec.ECFieldElement, org.bouncycastle.math.ec.ECFieldElement, boolean):org.bouncycastle.math.ec.ECPoint");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECCurve
        public org.bouncycastle.math.ec.ECPoint importPoint(org.bouncycastle.math.ec.ECPoint r9) {
            /*
                r8 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.bouncycastle.math.ec.ECCurve r0 = r9.getCurve()
                if (r8 == r0) goto L59
                int r0 = r8.getCoordinateSystem()
                r1 = 2
                if (r0 != r1) goto L59
                boolean r0 = r9.isInfinity()
                if (r0 != 0) goto L59
                org.bouncycastle.math.ec.ECCurve r0 = r9.getCurve()
                int r0 = r0.getCoordinateSystem()
                if (r0 == r1) goto L29
                r1 = 3
                if (r0 == r1) goto L29
                r1 = 4
                if (r0 == r1) goto L29
                goto L59
            L29:
                org.bouncycastle.math.ec.ECPoint$Fp r0 = new org.bouncycastle.math.ec.ECPoint$Fp
                org.bouncycastle.math.ec.ECFieldElement r1 = r9.x
                java.math.BigInteger r1 = r1.toBigInteger()
                org.bouncycastle.math.ec.ECFieldElement r4 = r8.fromBigInteger(r1)
                org.bouncycastle.math.ec.ECFieldElement r1 = r9.y
                java.math.BigInteger r1 = r1.toBigInteger()
                org.bouncycastle.math.ec.ECFieldElement r5 = r8.fromBigInteger(r1)
                r1 = 1
                org.bouncycastle.math.ec.ECFieldElement[] r6 = new org.bouncycastle.math.ec.ECFieldElement[r1]
                org.bouncycastle.math.ec.ECFieldElement[] r1 = r9.zs
                r2 = 0
                r1 = r1[r2]
                java.math.BigInteger r1 = r1.toBigInteger()
                org.bouncycastle.math.ec.ECFieldElement r1 = r8.fromBigInteger(r1)
                r6[r2] = r1
                boolean r7 = r9.withCompression
                r2 = r0
                r3 = r8
                r2.<init>(r3, r4, r5, r6, r7)
                return r0
            L59:
                org.bouncycastle.math.ec.ECPoint r9 = super.importPoint(r9)
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.Fp.importPoint(org.bouncycastle.math.ec.ECPoint):org.bouncycastle.math.ec.ECPoint");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECCurve
        protected org.bouncycastle.math.ec.ECPoint decompressPoint(int r6, java.math.BigInteger r7) {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.bouncycastle.math.ec.ECFieldElement r7 = r5.fromBigInteger(r7)
                org.bouncycastle.math.ec.ECFieldElement r0 = r7.square()
                org.bouncycastle.math.ec.ECFieldElement r1 = r5.a
                org.bouncycastle.math.ec.ECFieldElement r0 = r0.add(r1)
                org.bouncycastle.math.ec.ECFieldElement r0 = r7.multiply(r0)
                org.bouncycastle.math.ec.ECFieldElement r1 = r5.b
                org.bouncycastle.math.ec.ECFieldElement r0 = r0.add(r1)
                org.bouncycastle.math.ec.ECFieldElement r0 = r0.sqrt()
                if (r0 == 0) goto L42
                java.math.BigInteger r1 = r0.toBigInteger()
                r2 = 0
                boolean r3 = r1.testBit(r2)
                r4 = 1
                if (r6 != r4) goto L30
                r2 = r4
            L30:
                if (r3 == r2) goto L3c
                java.math.BigInteger r6 = r5.q
                java.math.BigInteger r6 = r6.subtract(r1)
                org.bouncycastle.math.ec.ECFieldElement r0 = r5.fromBigInteger(r6)
            L3c:
                org.bouncycastle.math.ec.ECPoint$Fp r6 = new org.bouncycastle.math.ec.ECPoint$Fp
                r6.<init>(r5, r7, r0, r4)
                return r6
            L42:
                java.lang.RuntimeException r6 = new java.lang.RuntimeException
                java.lang.String r7 = "Invalid point compression"
                r6.<init>(r7)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.Fp.decompressPoint(int, java.math.BigInteger):org.bouncycastle.math.ec.ECPoint");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECCurve
        public org.bouncycastle.math.ec.ECPoint getInfinity() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.bouncycastle.math.ec.ECPoint$Fp r0 = r1.infinity
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.Fp.getInfinity():org.bouncycastle.math.ec.ECPoint");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean equals(java.lang.Object r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1
                if (r5 != r4) goto L9
                return r0
            L9:
                boolean r1 = r5 instanceof org.bouncycastle.math.ec.ECCurve.Fp
                r2 = 0
                if (r1 != 0) goto Lf
                return r2
            Lf:
                org.bouncycastle.math.ec.ECCurve$Fp r5 = (org.bouncycastle.math.ec.ECCurve.Fp) r5
                java.math.BigInteger r1 = r4.q
                java.math.BigInteger r3 = r5.q
                boolean r1 = r1.equals(r3)
                if (r1 == 0) goto L30
                org.bouncycastle.math.ec.ECFieldElement r1 = r4.a
                org.bouncycastle.math.ec.ECFieldElement r3 = r5.a
                boolean r1 = r1.equals(r3)
                if (r1 == 0) goto L30
                org.bouncycastle.math.ec.ECFieldElement r1 = r4.b
                org.bouncycastle.math.ec.ECFieldElement r5 = r5.b
                boolean r5 = r1.equals(r5)
                if (r5 == 0) goto L30
                return r0
            L30:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.Fp.equals(java.lang.Object):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int hashCode() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.bouncycastle.math.ec.ECFieldElement r0 = r2.a
                int r0 = r0.hashCode()
                org.bouncycastle.math.ec.ECFieldElement r1 = r2.b
                int r1 = r1.hashCode()
                r0 = r0 ^ r1
                java.math.BigInteger r1 = r2.q
                int r1 = r1.hashCode()
                r0 = r0 ^ r1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.Fp.hashCode():int");
        }
    }

    public static class F2m extends ECCurve {
        private static final int F2M_DEFAULT_COORDS = 0;
        private BigInteger h;
        private ECPoint.F2m infinity;
        private int k1;
        private int k2;
        private int k3;
        private int m;
        private byte mu;
        private BigInteger n;
        private BigInteger[] si;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECCurve
        public boolean supportsCoordinateSystem(int r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1
                if (r3 == 0) goto Lf
                if (r3 == r0) goto Lf
                r1 = 6
                if (r3 == r1) goto Lf
                r3 = 0
                return r3
            Lf:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.F2m.supportsCoordinateSystem(int):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public F2m(int r10, int r11, java.math.BigInteger r12, java.math.BigInteger r13) {
            /*
                r9 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r7 = 0
                r8 = 0
                r3 = 0
                r4 = 0
                r0 = r9
                r1 = r10
                r2 = r11
                r5 = r12
                r6 = r13
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.F2m.<init>(int, int, java.math.BigInteger, java.math.BigInteger):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public F2m(int r10, int r11, java.math.BigInteger r12, java.math.BigInteger r13, java.math.BigInteger r14, java.math.BigInteger r15) {
            /*
                r9 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r3 = 0
                r4 = 0
                r0 = r9
                r1 = r10
                r2 = r11
                r5 = r12
                r6 = r13
                r7 = r14
                r8 = r15
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.F2m.<init>(int, int, java.math.BigInteger, java.math.BigInteger, java.math.BigInteger, java.math.BigInteger):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public F2m(int r10, int r11, int r12, int r13, java.math.BigInteger r14, java.math.BigInteger r15) {
            /*
                r9 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r7 = 0
                r8 = 0
                r0 = r9
                r1 = r10
                r2 = r11
                r3 = r12
                r4 = r13
                r5 = r14
                r6 = r15
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.F2m.<init>(int, int, int, int, java.math.BigInteger, java.math.BigInteger):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public F2m(int r3, int r4, int r5, int r6, java.math.BigInteger r7, java.math.BigInteger r8, java.math.BigInteger r9, java.math.BigInteger r10) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.<init>()
                r0 = 0
                r2.mu = r0
                r1 = 0
                r2.si = r1
                r2.m = r3
                r2.k1 = r4
                r2.k2 = r5
                r2.k3 = r6
                r2.n = r9
                r2.h = r10
                if (r4 == 0) goto L53
                if (r5 != 0) goto L29
                if (r6 != 0) goto L21
                goto L2d
            L21:
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                java.lang.String r4 = "k3 must be 0 if k2 == 0"
                r3.<init>(r4)
                throw r3
            L29:
                if (r5 <= r4) goto L4b
                if (r6 <= r5) goto L43
            L2d:
                org.bouncycastle.math.ec.ECPoint$F2m r3 = new org.bouncycastle.math.ec.ECPoint$F2m
                r3.<init>(r2, r1, r1)
                r2.infinity = r3
                org.bouncycastle.math.ec.ECFieldElement r3 = r2.fromBigInteger(r7)
                r2.a = r3
                org.bouncycastle.math.ec.ECFieldElement r3 = r2.fromBigInteger(r8)
                r2.b = r3
                r2.coord = r0
                return
            L43:
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                java.lang.String r4 = "k3 must be > k2"
                r3.<init>(r4)
                throw r3
            L4b:
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                java.lang.String r4 = "k2 must be > k1"
                r3.<init>(r4)
                throw r3
            L53:
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                java.lang.String r4 = "k1 must be > 0"
                r3.<init>(r4)
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.F2m.<init>(int, int, int, int, java.math.BigInteger, java.math.BigInteger, java.math.BigInteger, java.math.BigInteger):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        protected F2m(int r3, int r4, int r5, int r6, org.bouncycastle.math.ec.ECFieldElement r7, org.bouncycastle.math.ec.ECFieldElement r8, java.math.BigInteger r9, java.math.BigInteger r10) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.<init>()
                r0 = 0
                r2.mu = r0
                r1 = 0
                r2.si = r1
                r2.m = r3
                r2.k1 = r4
                r2.k2 = r5
                r2.k3 = r6
                r2.n = r9
                r2.h = r10
                org.bouncycastle.math.ec.ECPoint$F2m r3 = new org.bouncycastle.math.ec.ECPoint$F2m
                r3.<init>(r2, r1, r1)
                r2.infinity = r3
                r2.a = r7
                r2.b = r8
                r2.coord = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.F2m.<init>(int, int, int, int, org.bouncycastle.math.ec.ECFieldElement, org.bouncycastle.math.ec.ECFieldElement, java.math.BigInteger, java.math.BigInteger):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECCurve
        protected org.bouncycastle.math.ec.ECCurve cloneCurve() {
            /*
                r10 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.bouncycastle.math.ec.ECCurve$F2m r9 = new org.bouncycastle.math.ec.ECCurve$F2m
                int r1 = r10.m
                int r2 = r10.k1
                int r3 = r10.k2
                int r4 = r10.k3
                org.bouncycastle.math.ec.ECFieldElement r5 = r10.a
                org.bouncycastle.math.ec.ECFieldElement r6 = r10.b
                java.math.BigInteger r7 = r10.n
                java.math.BigInteger r8 = r10.h
                r0 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.F2m.cloneCurve():org.bouncycastle.math.ec.ECCurve");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECCurve
        protected org.bouncycastle.math.ec.ECMultiplier createDefaultMultiplier() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.isKoblitz()
                if (r0 == 0) goto L11
                org.bouncycastle.math.ec.WTauNafMultiplier r0 = new org.bouncycastle.math.ec.WTauNafMultiplier
                r0.<init>()
                return r0
            L11:
                org.bouncycastle.math.ec.ECMultiplier r0 = super.createDefaultMultiplier()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.F2m.createDefaultMultiplier():org.bouncycastle.math.ec.ECMultiplier");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECCurve
        public int getFieldSize() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.m
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.F2m.getFieldSize():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECCurve
        public org.bouncycastle.math.ec.ECFieldElement fromBigInteger(java.math.BigInteger r8) {
            /*
                r7 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.bouncycastle.math.ec.ECFieldElement$F2m r6 = new org.bouncycastle.math.ec.ECFieldElement$F2m
                int r1 = r7.m
                int r2 = r7.k1
                int r3 = r7.k2
                int r4 = r7.k3
                r0 = r6
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.F2m.fromBigInteger(java.math.BigInteger):org.bouncycastle.math.ec.ECFieldElement");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECCurve
        public org.bouncycastle.math.ec.ECPoint createPoint(java.math.BigInteger r3, java.math.BigInteger r4, boolean r5) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.bouncycastle.math.ec.ECFieldElement r3 = r2.fromBigInteger(r3)
                org.bouncycastle.math.ec.ECFieldElement r4 = r2.fromBigInteger(r4)
                int r0 = r2.getCoordinateSystem()
                r1 = 5
                if (r0 == r1) goto L18
                r1 = 6
                if (r0 == r1) goto L18
                goto L26
            L18:
                boolean r0 = r3.isZero()
                if (r0 != 0) goto L26
                org.bouncycastle.math.ec.ECFieldElement r4 = r4.divide(r3)
                org.bouncycastle.math.ec.ECFieldElement r4 = r4.add(r3)
            L26:
                org.bouncycastle.math.ec.ECPoint r3 = r2.createRawPoint(r3, r4, r5)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.F2m.createPoint(java.math.BigInteger, java.math.BigInteger, boolean):org.bouncycastle.math.ec.ECPoint");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECCurve
        protected org.bouncycastle.math.ec.ECPoint createRawPoint(org.bouncycastle.math.ec.ECFieldElement r2, org.bouncycastle.math.ec.ECFieldElement r3, boolean r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.bouncycastle.math.ec.ECPoint$F2m r0 = new org.bouncycastle.math.ec.ECPoint$F2m
                r0.<init>(r1, r2, r3, r4)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.F2m.createRawPoint(org.bouncycastle.math.ec.ECFieldElement, org.bouncycastle.math.ec.ECFieldElement, boolean):org.bouncycastle.math.ec.ECPoint");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECCurve
        public org.bouncycastle.math.ec.ECPoint getInfinity() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.bouncycastle.math.ec.ECPoint$F2m r0 = r1.infinity
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.F2m.getInfinity():org.bouncycastle.math.ec.ECPoint");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean isKoblitz() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.math.BigInteger r0 = r2.n
                if (r0 == 0) goto L1f
                java.math.BigInteger r0 = r2.h
                if (r0 == 0) goto L1f
                org.bouncycastle.math.ec.ECFieldElement r0 = r2.a
                int r0 = r0.bitLength()
                r1 = 1
                if (r0 > r1) goto L1f
                org.bouncycastle.math.ec.ECFieldElement r0 = r2.b
                int r0 = r0.bitLength()
                if (r0 != r1) goto L1f
                return r1
            L1f:
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.F2m.isKoblitz():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        synchronized byte getMu() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                monitor-enter(r1)
                byte r0 = r1.mu     // Catch: java.lang.Throwable -> L14
                if (r0 != 0) goto L10
                byte r0 = org.bouncycastle.math.ec.Tnaf.getMu(r1)     // Catch: java.lang.Throwable -> L14
                r1.mu = r0     // Catch: java.lang.Throwable -> L14
            L10:
                byte r0 = r1.mu     // Catch: java.lang.Throwable -> L14
                monitor-exit(r1)
                return r0
            L14:
                r0 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L14
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.F2m.getMu():byte");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        synchronized java.math.BigInteger[] getSi() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                monitor-enter(r1)
                java.math.BigInteger[] r0 = r1.si     // Catch: java.lang.Throwable -> L14
                if (r0 != 0) goto L10
                java.math.BigInteger[] r0 = org.bouncycastle.math.ec.Tnaf.getSi(r1)     // Catch: java.lang.Throwable -> L14
                r1.si = r0     // Catch: java.lang.Throwable -> L14
            L10:
                java.math.BigInteger[] r0 = r1.si     // Catch: java.lang.Throwable -> L14
                monitor-exit(r1)
                return r0
            L14:
                r0 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L14
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.F2m.getSi():java.math.BigInteger[]");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECCurve
        protected org.bouncycastle.math.ec.ECPoint decompressPoint(int r6, java.math.BigInteger r7) {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.bouncycastle.math.ec.ECFieldElement r7 = r5.fromBigInteger(r7)
                boolean r0 = r7.isZero()
                r1 = 0
                r2 = 1
                if (r0 == 0) goto L22
                org.bouncycastle.math.ec.ECFieldElement r6 = r5.b
                org.bouncycastle.math.ec.ECFieldElement$F2m r6 = (org.bouncycastle.math.ec.ECFieldElement.F2m) r6
            L15:
                int r0 = r5.m
                int r0 = r0 - r2
                if (r1 < r0) goto L1b
                goto L64
            L1b:
                org.bouncycastle.math.ec.ECFieldElement r6 = r6.square()
                int r1 = r1 + 1
                goto L15
            L22:
                org.bouncycastle.math.ec.ECFieldElement r0 = r5.a
                org.bouncycastle.math.ec.ECFieldElement r0 = r7.add(r0)
                org.bouncycastle.math.ec.ECFieldElement r3 = r5.b
                org.bouncycastle.math.ec.ECFieldElement r4 = r7.square()
                org.bouncycastle.math.ec.ECFieldElement r4 = r4.invert()
                org.bouncycastle.math.ec.ECFieldElement r3 = r3.multiply(r4)
                org.bouncycastle.math.ec.ECFieldElement r0 = r0.add(r3)
                org.bouncycastle.math.ec.ECFieldElement r0 = r5.solveQuadraticEquation(r0)
                if (r0 == 0) goto L6a
                boolean r3 = r0.testBitZero()
                if (r6 != r2) goto L47
                r1 = r2
            L47:
                if (r3 == r1) goto L4d
                org.bouncycastle.math.ec.ECFieldElement r0 = r0.addOne()
            L4d:
                org.bouncycastle.math.ec.ECFieldElement r6 = r7.multiply(r0)
                int r0 = r5.getCoordinateSystem()
                r1 = 5
                if (r0 == r1) goto L5c
                r1 = 6
                if (r0 == r1) goto L5c
                goto L64
            L5c:
                org.bouncycastle.math.ec.ECFieldElement r6 = r6.divide(r7)
                org.bouncycastle.math.ec.ECFieldElement r6 = r6.add(r7)
            L64:
                org.bouncycastle.math.ec.ECPoint$F2m r0 = new org.bouncycastle.math.ec.ECPoint$F2m
                r0.<init>(r5, r7, r6, r2)
                return r0
            L6a:
                java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
                java.lang.String r7 = "Invalid point compression"
                r6.<init>(r7)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.F2m.decompressPoint(int, java.math.BigInteger):org.bouncycastle.math.ec.ECPoint");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private org.bouncycastle.math.ec.ECFieldElement solveQuadraticEquation(org.bouncycastle.math.ec.ECFieldElement r9) {
            /*
                r8 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r9.isZero()
                if (r0 == 0) goto Lc
                return r9
            Lc:
                java.math.BigInteger r0 = org.bouncycastle.math.ec.ECConstants.ZERO
                org.bouncycastle.math.ec.ECFieldElement r0 = r8.fromBigInteger(r0)
                java.util.Random r1 = new java.util.Random
                r1.<init>()
            L17:
                java.math.BigInteger r2 = new java.math.BigInteger
                int r3 = r8.m
                r2.<init>(r3, r1)
                org.bouncycastle.math.ec.ECFieldElement r2 = r8.fromBigInteger(r2)
                r3 = 1
                r5 = r9
                r6 = r0
                r4 = r3
            L26:
                int r7 = r8.m
                int r7 = r7 - r3
                if (r4 <= r7) goto L42
                boolean r2 = r5.isZero()
                if (r2 != 0) goto L33
                r9 = 0
                return r9
            L33:
                org.bouncycastle.math.ec.ECFieldElement r2 = r6.square()
                org.bouncycastle.math.ec.ECFieldElement r2 = r2.add(r6)
                boolean r2 = r2.isZero()
                if (r2 != 0) goto L17
                return r6
            L42:
                org.bouncycastle.math.ec.ECFieldElement r5 = r5.square()
                org.bouncycastle.math.ec.ECFieldElement r6 = r6.square()
                org.bouncycastle.math.ec.ECFieldElement r7 = r5.multiply(r2)
                org.bouncycastle.math.ec.ECFieldElement r6 = r6.add(r7)
                org.bouncycastle.math.ec.ECFieldElement r5 = r5.add(r9)
                int r4 = r4 + 1
                goto L26
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.F2m.solveQuadraticEquation(org.bouncycastle.math.ec.ECFieldElement):org.bouncycastle.math.ec.ECFieldElement");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean equals(java.lang.Object r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1
                if (r5 != r4) goto L9
                return r0
            L9:
                boolean r1 = r5 instanceof org.bouncycastle.math.ec.ECCurve.F2m
                r2 = 0
                if (r1 != 0) goto Lf
                return r2
            Lf:
                org.bouncycastle.math.ec.ECCurve$F2m r5 = (org.bouncycastle.math.ec.ECCurve.F2m) r5
                int r1 = r4.m
                int r3 = r5.m
                if (r1 != r3) goto L3e
                int r1 = r4.k1
                int r3 = r5.k1
                if (r1 != r3) goto L3e
                int r1 = r4.k2
                int r3 = r5.k2
                if (r1 != r3) goto L3e
                int r1 = r4.k3
                int r3 = r5.k3
                if (r1 != r3) goto L3e
                org.bouncycastle.math.ec.ECFieldElement r1 = r4.a
                org.bouncycastle.math.ec.ECFieldElement r3 = r5.a
                boolean r1 = r1.equals(r3)
                if (r1 == 0) goto L3e
                org.bouncycastle.math.ec.ECFieldElement r1 = r4.b
                org.bouncycastle.math.ec.ECFieldElement r5 = r5.b
                boolean r5 = r1.equals(r5)
                if (r5 == 0) goto L3e
                return r0
            L3e:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.F2m.equals(java.lang.Object):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int hashCode() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.bouncycastle.math.ec.ECFieldElement r0 = r2.a
                int r0 = r0.hashCode()
                org.bouncycastle.math.ec.ECFieldElement r1 = r2.b
                int r1 = r1.hashCode()
                r0 = r0 ^ r1
                int r1 = r2.m
                r0 = r0 ^ r1
                int r1 = r2.k1
                r0 = r0 ^ r1
                int r1 = r2.k2
                r0 = r0 ^ r1
                int r1 = r2.k3
                r0 = r0 ^ r1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.F2m.hashCode():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getM() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.m
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.F2m.getM():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean isTrinomial() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.k2
                if (r0 != 0) goto Lf
                int r0 = r1.k3
                if (r0 != 0) goto Lf
                r0 = 1
                return r0
            Lf:
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.F2m.isTrinomial():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getK1() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.k1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.F2m.getK1():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getK2() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.k2
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.F2m.getK2():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getK3() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.k3
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.F2m.getK3():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.math.BigInteger getN() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.math.BigInteger r0 = r1.n
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.F2m.getN():java.math.BigInteger");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.math.BigInteger getH() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.math.BigInteger r0 = r1.h
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECCurve.F2m.getH():java.math.BigInteger");
        }
    }
}
