package org.bouncycastle.math.ec;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ECPoint {
    protected static ECFieldElement[] EMPTY_ZS;
    protected ECCurve curve;
    protected PreCompInfo preCompInfo;
    protected boolean withCompression;
    protected ECFieldElement x;
    protected ECFieldElement y;
    protected ECFieldElement[] zs;

    public abstract ECPoint add(ECPoint eCPoint);

    protected abstract boolean getCompressionYTilde();

    public abstract ECPoint negate();

    public abstract ECPoint subtract(ECPoint eCPoint);

    public abstract ECPoint twice();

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
            org.bouncycastle.math.ec.ECFieldElement[] r0 = new org.bouncycastle.math.ec.ECFieldElement[r0]
            org.bouncycastle.math.ec.ECPoint.EMPTY_ZS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected static org.bouncycastle.math.ec.ECFieldElement[] getInitialZCoords(org.bouncycastle.math.ec.ECCurve r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r6 != 0) goto La
            r1 = r0
            goto Le
        La:
            int r1 = r6.getCoordinateSystem()
        Le:
            if (r1 == 0) goto L4a
            r2 = 5
            if (r1 == r2) goto L4a
            java.math.BigInteger r2 = org.bouncycastle.math.ec.ECConstants.ONE
            org.bouncycastle.math.ec.ECFieldElement r2 = r6.fromBigInteger(r2)
            r3 = 1
            if (r1 == r3) goto L45
            r4 = 2
            if (r1 == r4) goto L45
            r5 = 3
            if (r1 == r5) goto L3c
            r5 = 4
            if (r1 == r5) goto L31
            r6 = 6
            if (r1 != r6) goto L29
            goto L45
        L29:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "unknown coordinate system"
            r6.<init>(r0)
            throw r6
        L31:
            org.bouncycastle.math.ec.ECFieldElement[] r1 = new org.bouncycastle.math.ec.ECFieldElement[r4]
            r1[r0] = r2
            org.bouncycastle.math.ec.ECFieldElement r6 = r6.getA()
            r1[r3] = r6
            return r1
        L3c:
            org.bouncycastle.math.ec.ECFieldElement[] r6 = new org.bouncycastle.math.ec.ECFieldElement[r5]
            r6[r0] = r2
            r6[r3] = r2
            r6[r4] = r2
            return r6
        L45:
            org.bouncycastle.math.ec.ECFieldElement[] r6 = new org.bouncycastle.math.ec.ECFieldElement[r3]
            r6[r0] = r2
            return r6
        L4a:
            org.bouncycastle.math.ec.ECFieldElement[] r6 = org.bouncycastle.math.ec.ECPoint.EMPTY_ZS
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.getInitialZCoords(org.bouncycastle.math.ec.ECCurve):org.bouncycastle.math.ec.ECFieldElement[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected ECPoint(org.bouncycastle.math.ec.ECCurve r2, org.bouncycastle.math.ec.ECFieldElement r3, org.bouncycastle.math.ec.ECFieldElement r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECFieldElement[] r0 = getInitialZCoords(r2)
            r1.<init>(r2, r3, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.<init>(org.bouncycastle.math.ec.ECCurve, org.bouncycastle.math.ec.ECFieldElement, org.bouncycastle.math.ec.ECFieldElement):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected ECPoint(org.bouncycastle.math.ec.ECCurve r2, org.bouncycastle.math.ec.ECFieldElement r3, org.bouncycastle.math.ec.ECFieldElement r4, org.bouncycastle.math.ec.ECFieldElement[] r5) {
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
            r1.preCompInfo = r0
            r1.curve = r2
            r1.x = r3
            r1.y = r4
            r1.zs = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.<init>(org.bouncycastle.math.ec.ECCurve, org.bouncycastle.math.ec.ECFieldElement, org.bouncycastle.math.ec.ECFieldElement, org.bouncycastle.math.ec.ECFieldElement[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.ECCurve getCurve() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECCurve r0 = r1.curve
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.getCurve():org.bouncycastle.math.ec.ECCurve");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected int getCurveCoordinateSystem() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECCurve r0 = r1.curve
            if (r0 != 0) goto Lb
            r0 = 0
            goto Lf
        Lb:
            int r0 = r0.getCoordinateSystem()
        Lf:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.getCurveCoordinateSystem():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.ECFieldElement getX() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECPoint r0 = r1.normalize()
            org.bouncycastle.math.ec.ECFieldElement r0 = r0.getXCoord()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.getX():org.bouncycastle.math.ec.ECFieldElement");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.ECFieldElement getY() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECPoint r0 = r1.normalize()
            org.bouncycastle.math.ec.ECFieldElement r0 = r0.getYCoord()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.getY():org.bouncycastle.math.ec.ECFieldElement");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.ECFieldElement getAffineXCoord() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.checkNormalized()
            org.bouncycastle.math.ec.ECFieldElement r0 = r1.getXCoord()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.getAffineXCoord():org.bouncycastle.math.ec.ECFieldElement");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.ECFieldElement getAffineYCoord() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.checkNormalized()
            org.bouncycastle.math.ec.ECFieldElement r0 = r1.getYCoord()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.getAffineYCoord():org.bouncycastle.math.ec.ECFieldElement");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.ECFieldElement getXCoord() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECFieldElement r0 = r1.x
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.getXCoord():org.bouncycastle.math.ec.ECFieldElement");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.ECFieldElement getYCoord() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECFieldElement r0 = r1.y
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.getYCoord():org.bouncycastle.math.ec.ECFieldElement");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.ECFieldElement getZCoord(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 < 0) goto L10
            org.bouncycastle.math.ec.ECFieldElement[] r0 = r2.zs
            int r1 = r0.length
            if (r3 < r1) goto Ld
            goto L10
        Ld:
            r3 = r0[r3]
            goto L11
        L10:
            r3 = 0
        L11:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.getZCoord(int):org.bouncycastle.math.ec.ECFieldElement");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.ECFieldElement[] getZCoords() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECFieldElement[] r0 = r4.zs
            int r1 = r0.length
            if (r1 != 0) goto Lb
            return r0
        Lb:
            org.bouncycastle.math.ec.ECFieldElement[] r2 = new org.bouncycastle.math.ec.ECFieldElement[r1]
            r3 = 0
            java.lang.System.arraycopy(r0, r3, r2, r3, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.getZCoords():org.bouncycastle.math.ec.ECFieldElement[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected org.bouncycastle.math.ec.ECFieldElement getRawXCoord() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECFieldElement r0 = r1.x
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.getRawXCoord():org.bouncycastle.math.ec.ECFieldElement");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected org.bouncycastle.math.ec.ECFieldElement getRawYCoord() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECFieldElement r0 = r1.y
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.getRawYCoord():org.bouncycastle.math.ec.ECFieldElement");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void checkNormalized() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.isNormalized()
            if (r0 == 0) goto Lc
            return
        Lc:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "point not in normal form"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.checkNormalized():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isNormalized() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.getCurveCoordinateSystem()
            r1 = 1
            if (r0 == 0) goto L21
            r2 = 5
            if (r0 == r2) goto L21
            boolean r0 = r3.isInfinity()
            if (r0 != 0) goto L21
            org.bouncycastle.math.ec.ECFieldElement[] r0 = r3.zs
            r2 = 0
            r0 = r0[r2]
            int r0 = r0.bitLength()
            if (r0 == r1) goto L21
            return r2
        L21:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.isNormalized():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.ECPoint normalize() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.isInfinity()
            if (r0 == 0) goto Lc
            return r3
        Lc:
            int r0 = r3.getCurveCoordinateSystem()
            if (r0 == 0) goto L2b
            r1 = 5
            if (r0 == r1) goto L2b
            r0 = 0
            org.bouncycastle.math.ec.ECFieldElement r0 = r3.getZCoord(r0)
            int r1 = r0.bitLength()
            r2 = 1
            if (r1 != r2) goto L22
            return r3
        L22:
            org.bouncycastle.math.ec.ECFieldElement r0 = r0.invert()
            org.bouncycastle.math.ec.ECPoint r0 = r3.normalize(r0)
            return r0
        L2b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.normalize():org.bouncycastle.math.ec.ECPoint");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    org.bouncycastle.math.ec.ECPoint normalize(org.bouncycastle.math.ec.ECFieldElement r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.getCurveCoordinateSystem()
            r1 = 1
            if (r0 == r1) goto L2e
            r1 = 2
            if (r0 == r1) goto L21
            r1 = 3
            if (r0 == r1) goto L21
            r1 = 4
            if (r0 == r1) goto L21
            r1 = 6
            if (r0 != r1) goto L19
            goto L2e
        L19:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "not a projective coordinate system"
            r3.<init>(r0)
            throw r3
        L21:
            org.bouncycastle.math.ec.ECFieldElement r0 = r3.square()
            org.bouncycastle.math.ec.ECFieldElement r3 = r0.multiply(r3)
            org.bouncycastle.math.ec.ECPoint r3 = r2.createScaledPoint(r0, r3)
            return r3
        L2e:
            org.bouncycastle.math.ec.ECPoint r3 = r2.createScaledPoint(r3, r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.normalize(org.bouncycastle.math.ec.ECFieldElement):org.bouncycastle.math.ec.ECPoint");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected org.bouncycastle.math.ec.ECPoint createScaledPoint(org.bouncycastle.math.ec.ECFieldElement r3, org.bouncycastle.math.ec.ECFieldElement r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECCurve r0 = r2.getCurve()
            org.bouncycastle.math.ec.ECFieldElement r1 = r2.getRawXCoord()
            org.bouncycastle.math.ec.ECFieldElement r3 = r1.multiply(r3)
            org.bouncycastle.math.ec.ECFieldElement r1 = r2.getRawYCoord()
            org.bouncycastle.math.ec.ECFieldElement r4 = r1.multiply(r4)
            boolean r1 = r2.withCompression
            org.bouncycastle.math.ec.ECPoint r3 = r0.createRawPoint(r3, r4, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.createScaledPoint(org.bouncycastle.math.ec.ECFieldElement, org.bouncycastle.math.ec.ECFieldElement):org.bouncycastle.math.ec.ECPoint");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isInfinity() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECFieldElement r0 = r3.x
            if (r0 == 0) goto L1c
            org.bouncycastle.math.ec.ECFieldElement r0 = r3.y
            if (r0 == 0) goto L1c
            org.bouncycastle.math.ec.ECFieldElement[] r0 = r3.zs
            int r1 = r0.length
            r2 = 0
            if (r1 <= 0) goto L1b
            r0 = r0[r2]
            boolean r0 = r0.isZero()
            if (r0 != 0) goto L1c
        L1b:
            return r2
        L1c:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.isInfinity():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isCompressed() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.withCompression
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.isCompressed():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean equals(org.bouncycastle.math.ec.ECPoint r9) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r9 != 0) goto L9
            return r0
        L9:
            org.bouncycastle.math.ec.ECCurve r1 = r8.getCurve()
            org.bouncycastle.math.ec.ECCurve r2 = r9.getCurve()
            r3 = 1
            if (r1 != 0) goto L16
            r4 = r3
            goto L17
        L16:
            r4 = r0
        L17:
            if (r2 != 0) goto L1b
            r5 = r3
            goto L1c
        L1b:
            r5 = r0
        L1c:
            boolean r6 = r8.isInfinity()
            boolean r7 = r9.isInfinity()
            if (r6 != 0) goto L72
            if (r7 == 0) goto L29
            goto L72
        L29:
            if (r4 == 0) goto L30
            if (r5 != 0) goto L2e
            goto L30
        L2e:
            r1 = r8
            goto L54
        L30:
            if (r4 == 0) goto L37
            org.bouncycastle.math.ec.ECPoint r9 = r9.normalize()
            goto L2e
        L37:
            if (r5 == 0) goto L3e
            org.bouncycastle.math.ec.ECPoint r1 = r8.normalize()
            goto L54
        L3e:
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L45
            return r0
        L45:
            org.bouncycastle.math.ec.ECPoint r9 = r1.importPoint(r9)
            org.bouncycastle.math.ec.ECPoint[] r9 = new org.bouncycastle.math.ec.ECPoint[]{r8, r9}
            r1.normalizeAll(r9)
            r1 = r9[r0]
            r9 = r9[r3]
        L54:
            org.bouncycastle.math.ec.ECFieldElement r2 = r1.getXCoord()
            org.bouncycastle.math.ec.ECFieldElement r4 = r9.getXCoord()
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L71
            org.bouncycastle.math.ec.ECFieldElement r1 = r1.getYCoord()
            org.bouncycastle.math.ec.ECFieldElement r9 = r9.getYCoord()
            boolean r9 = r1.equals(r9)
            if (r9 == 0) goto L71
            return r3
        L71:
            return r0
        L72:
            if (r6 == 0) goto L81
            if (r7 == 0) goto L81
            if (r4 != 0) goto L80
            if (r5 != 0) goto L80
            boolean r9 = r1.equals(r2)
            if (r9 == 0) goto L81
        L80:
            return r3
        L81:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.equals(org.bouncycastle.math.ec.ECPoint):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean equals(java.lang.Object r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 != r1) goto L9
            r2 = 1
            return r2
        L9:
            boolean r0 = r2 instanceof org.bouncycastle.math.ec.ECPoint
            if (r0 != 0) goto Lf
            r2 = 0
            return r2
        Lf:
            org.bouncycastle.math.ec.ECPoint r2 = (org.bouncycastle.math.ec.ECPoint) r2
            boolean r2 = r1.equals(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.equals(java.lang.Object):boolean");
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
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECCurve r0 = r3.getCurve()
            if (r0 != 0) goto Ld
            r0 = 0
            goto L12
        Ld:
            int r0 = r0.hashCode()
            int r0 = ~r0
        L12:
            boolean r1 = r3.isInfinity()
            if (r1 != 0) goto L32
            org.bouncycastle.math.ec.ECPoint r1 = r3.normalize()
            org.bouncycastle.math.ec.ECFieldElement r2 = r1.getXCoord()
            int r2 = r2.hashCode()
            int r2 = r2 * 17
            r0 = r0 ^ r2
            org.bouncycastle.math.ec.ECFieldElement r1 = r1.getYCoord()
            int r1 = r1.hashCode()
            int r1 = r1 * 257
            r0 = r0 ^ r1
        L32:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.hashCode():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String toString() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.isInfinity()
            if (r0 == 0) goto Le
            java.lang.String r0 = "INF"
            return r0
        Le:
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            java.lang.String r1 = "("
            r0.<init>(r1)
            org.bouncycastle.math.ec.ECFieldElement r1 = r4.getRawXCoord()
            r0.append(r1)
            r1 = 44
            r0.append(r1)
            org.bouncycastle.math.ec.ECFieldElement r2 = r4.getRawYCoord()
            r0.append(r2)
            r2 = 0
        L29:
            org.bouncycastle.math.ec.ECFieldElement[] r3 = r4.zs
            int r3 = r3.length
            if (r2 < r3) goto L38
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        L38:
            r0.append(r1)
            org.bouncycastle.math.ec.ECFieldElement[] r3 = r4.zs
            r3 = r3[r2]
            r0.append(r3)
            int r2 = r2 + 1
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.toString():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public byte[] getEncoded() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.withCompression
            byte[] r0 = r1.getEncoded(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.getEncoded():byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public byte[] getEncoded(boolean r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5.isInfinity()
            r1 = 1
            if (r0 == 0) goto Lf
            byte[] r6 = new byte[r1]
            return r6
        Lf:
            org.bouncycastle.math.ec.ECPoint r0 = r5.normalize()
            org.bouncycastle.math.ec.ECFieldElement r2 = r0.getXCoord()
            byte[] r2 = r2.getEncoded()
            r3 = 0
            if (r6 == 0) goto L33
            int r6 = r2.length
            int r6 = r6 + r1
            byte[] r6 = new byte[r6]
            boolean r0 = r0.getCompressionYTilde()
            if (r0 == 0) goto L2a
            r0 = 3
            goto L2b
        L2a:
            r0 = 2
        L2b:
            byte r0 = (byte) r0
            r6[r3] = r0
            int r0 = r2.length
            java.lang.System.arraycopy(r2, r3, r6, r1, r0)
            return r6
        L33:
            org.bouncycastle.math.ec.ECFieldElement r6 = r0.getYCoord()
            byte[] r6 = r6.getEncoded()
            int r0 = r2.length
            int r4 = r6.length
            int r0 = r0 + r4
            int r0 = r0 + r1
            byte[] r0 = new byte[r0]
            r4 = 4
            r0[r3] = r4
            int r4 = r2.length
            java.lang.System.arraycopy(r2, r3, r0, r1, r4)
            int r2 = r2.length
            int r2 = r2 + r1
            int r1 = r6.length
            java.lang.System.arraycopy(r6, r3, r0, r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.getEncoded(boolean):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.ECPoint timesPow2(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 < 0) goto L12
            r0 = r1
        L8:
            int r2 = r2 + (-1)
            if (r2 >= 0) goto Ld
            return r0
        Ld:
            org.bouncycastle.math.ec.ECPoint r0 = r0.twice()
            goto L8
        L12:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "'e' cannot be negative"
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.timesPow2(int):org.bouncycastle.math.ec.ECPoint");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.ECPoint twicePlus(org.bouncycastle.math.ec.ECPoint r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECPoint r0 = r1.twice()
            org.bouncycastle.math.ec.ECPoint r2 = r0.add(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.twicePlus(org.bouncycastle.math.ec.ECPoint):org.bouncycastle.math.ec.ECPoint");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.ECPoint threeTimes() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECPoint r0 = r1.twicePlus(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.threeTimes():org.bouncycastle.math.ec.ECPoint");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.bouncycastle.math.ec.ECPoint multiply(java.math.BigInteger r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.bouncycastle.math.ec.ECCurve r0 = r1.getCurve()
            org.bouncycastle.math.ec.ECMultiplier r0 = r0.getMultiplier()
            org.bouncycastle.math.ec.ECPoint r2 = r0.multiply(r1, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.multiply(java.math.BigInteger):org.bouncycastle.math.ec.ECPoint");
    }

    public static class Fp extends ECPoint {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public Fp(org.bouncycastle.math.ec.ECCurve r2, org.bouncycastle.math.ec.ECFieldElement r3, org.bouncycastle.math.ec.ECFieldElement r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r1.<init>(r2, r3, r4, r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.Fp.<init>(org.bouncycastle.math.ec.ECCurve, org.bouncycastle.math.ec.ECFieldElement, org.bouncycastle.math.ec.ECFieldElement):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public Fp(org.bouncycastle.math.ec.ECCurve r2, org.bouncycastle.math.ec.ECFieldElement r3, org.bouncycastle.math.ec.ECFieldElement r4, boolean r5) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3, r4)
                if (r3 == 0) goto Lc
                if (r4 == 0) goto L11
            Lc:
                if (r3 != 0) goto L19
                if (r4 != 0) goto L11
                goto L19
            L11:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "Exactly one of the field elements is null"
                r2.<init>(r3)
                throw r2
            L19:
                r1.withCompression = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.Fp.<init>(org.bouncycastle.math.ec.ECCurve, org.bouncycastle.math.ec.ECFieldElement, org.bouncycastle.math.ec.ECFieldElement, boolean):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Fp(org.bouncycastle.math.ec.ECCurve r2, org.bouncycastle.math.ec.ECFieldElement r3, org.bouncycastle.math.ec.ECFieldElement r4, org.bouncycastle.math.ec.ECFieldElement[] r5, boolean r6) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3, r4, r5)
                r1.withCompression = r6
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.Fp.<init>(org.bouncycastle.math.ec.ECCurve, org.bouncycastle.math.ec.ECFieldElement, org.bouncycastle.math.ec.ECFieldElement, org.bouncycastle.math.ec.ECFieldElement[], boolean):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECPoint
        protected boolean getCompressionYTilde() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.bouncycastle.math.ec.ECFieldElement r0 = r1.getAffineYCoord()
                boolean r0 = r0.testBitZero()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.Fp.getCompressionYTilde():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECPoint
        public org.bouncycastle.math.ec.ECFieldElement getZCoord(int r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1
                if (r3 != r0) goto L14
                r0 = 4
                int r1 = r2.getCurveCoordinateSystem()
                if (r0 != r1) goto L14
                org.bouncycastle.math.ec.ECFieldElement r3 = r2.getJacobianModifiedW()
                return r3
            L14:
                org.bouncycastle.math.ec.ECFieldElement r3 = super.getZCoord(r3)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.Fp.getZCoord(int):org.bouncycastle.math.ec.ECFieldElement");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECPoint
        public org.bouncycastle.math.ec.ECPoint add(org.bouncycastle.math.ec.ECPoint r17) {
            /*
                Method dump skipped, instruction units count: 594
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.Fp.add(org.bouncycastle.math.ec.ECPoint):org.bouncycastle.math.ec.ECPoint");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECPoint
        public org.bouncycastle.math.ec.ECPoint twice() {
            /*
                Method dump skipped, instruction units count: 464
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.Fp.twice():org.bouncycastle.math.ec.ECPoint");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECPoint
        public org.bouncycastle.math.ec.ECPoint twicePlus(org.bouncycastle.math.ec.ECPoint r9) {
            /*
                Method dump skipped, instruction units count: 210
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.Fp.twicePlus(org.bouncycastle.math.ec.ECPoint):org.bouncycastle.math.ec.ECPoint");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECPoint
        public org.bouncycastle.math.ec.ECPoint threeTimes() {
            /*
                r8 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r8.isInfinity()
                if (r0 != 0) goto Lb4
                org.bouncycastle.math.ec.ECFieldElement r0 = r8.y
                boolean r0 = r0.isZero()
                if (r0 == 0) goto L15
                goto Lb4
            L15:
                org.bouncycastle.math.ec.ECCurve r0 = r8.getCurve()
                int r1 = r0.getCoordinateSystem()
                if (r1 == 0) goto L35
                r0 = 4
                if (r1 == r0) goto L2b
                org.bouncycastle.math.ec.ECPoint r0 = r8.twice()
                org.bouncycastle.math.ec.ECPoint r0 = r0.add(r8)
                return r0
            L2b:
                r0 = 0
                org.bouncycastle.math.ec.ECPoint$Fp r0 = r8.twiceJacobianModified(r0)
                org.bouncycastle.math.ec.ECPoint r0 = r0.add(r8)
                return r0
            L35:
                org.bouncycastle.math.ec.ECFieldElement r1 = r8.x
                org.bouncycastle.math.ec.ECFieldElement r2 = r8.y
                org.bouncycastle.math.ec.ECFieldElement r3 = r8.two(r2)
                org.bouncycastle.math.ec.ECFieldElement r4 = r3.square()
                org.bouncycastle.math.ec.ECFieldElement r5 = r1.square()
                org.bouncycastle.math.ec.ECFieldElement r5 = r8.three(r5)
                org.bouncycastle.math.ec.ECCurve r6 = r8.getCurve()
                org.bouncycastle.math.ec.ECFieldElement r6 = r6.getA()
                org.bouncycastle.math.ec.ECFieldElement r5 = r5.add(r6)
                org.bouncycastle.math.ec.ECFieldElement r6 = r5.square()
                org.bouncycastle.math.ec.ECFieldElement r7 = r8.three(r1)
                org.bouncycastle.math.ec.ECFieldElement r7 = r7.multiply(r4)
                org.bouncycastle.math.ec.ECFieldElement r6 = r7.subtract(r6)
                boolean r7 = r6.isZero()
                if (r7 == 0) goto L74
                org.bouncycastle.math.ec.ECCurve r0 = r8.getCurve()
                org.bouncycastle.math.ec.ECPoint r0 = r0.getInfinity()
                return r0
            L74:
                org.bouncycastle.math.ec.ECFieldElement r3 = r6.multiply(r3)
                org.bouncycastle.math.ec.ECFieldElement r3 = r3.invert()
                org.bouncycastle.math.ec.ECFieldElement r6 = r6.multiply(r3)
                org.bouncycastle.math.ec.ECFieldElement r5 = r6.multiply(r5)
                org.bouncycastle.math.ec.ECFieldElement r4 = r4.square()
                org.bouncycastle.math.ec.ECFieldElement r3 = r4.multiply(r3)
                org.bouncycastle.math.ec.ECFieldElement r3 = r3.subtract(r5)
                org.bouncycastle.math.ec.ECFieldElement r4 = r3.subtract(r5)
                org.bouncycastle.math.ec.ECFieldElement r5 = r5.add(r3)
                org.bouncycastle.math.ec.ECFieldElement r4 = r4.multiply(r5)
                org.bouncycastle.math.ec.ECFieldElement r4 = r4.add(r1)
                org.bouncycastle.math.ec.ECFieldElement r1 = r1.subtract(r4)
                org.bouncycastle.math.ec.ECFieldElement r1 = r1.multiply(r3)
                org.bouncycastle.math.ec.ECFieldElement r1 = r1.subtract(r2)
                org.bouncycastle.math.ec.ECPoint$Fp r2 = new org.bouncycastle.math.ec.ECPoint$Fp
                boolean r3 = r8.withCompression
                r2.<init>(r0, r4, r1, r3)
                return r2
            Lb4:
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.Fp.threeTimes():org.bouncycastle.math.ec.ECPoint");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        protected org.bouncycastle.math.ec.ECFieldElement two(org.bouncycastle.math.ec.ECFieldElement r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.bouncycastle.math.ec.ECFieldElement r2 = r2.add(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.Fp.two(org.bouncycastle.math.ec.ECFieldElement):org.bouncycastle.math.ec.ECFieldElement");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        protected org.bouncycastle.math.ec.ECFieldElement three(org.bouncycastle.math.ec.ECFieldElement r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.bouncycastle.math.ec.ECFieldElement r0 = r1.two(r2)
                org.bouncycastle.math.ec.ECFieldElement r2 = r0.add(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.Fp.three(org.bouncycastle.math.ec.ECFieldElement):org.bouncycastle.math.ec.ECFieldElement");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        protected org.bouncycastle.math.ec.ECFieldElement four(org.bouncycastle.math.ec.ECFieldElement r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.bouncycastle.math.ec.ECFieldElement r2 = r1.two(r2)
                org.bouncycastle.math.ec.ECFieldElement r2 = r1.two(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.Fp.four(org.bouncycastle.math.ec.ECFieldElement):org.bouncycastle.math.ec.ECFieldElement");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        protected org.bouncycastle.math.ec.ECFieldElement eight(org.bouncycastle.math.ec.ECFieldElement r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.bouncycastle.math.ec.ECFieldElement r2 = r1.two(r2)
                org.bouncycastle.math.ec.ECFieldElement r2 = r1.four(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.Fp.eight(org.bouncycastle.math.ec.ECFieldElement):org.bouncycastle.math.ec.ECFieldElement");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        protected org.bouncycastle.math.ec.ECFieldElement doubleProductFromSquares(org.bouncycastle.math.ec.ECFieldElement r2, org.bouncycastle.math.ec.ECFieldElement r3, org.bouncycastle.math.ec.ECFieldElement r4, org.bouncycastle.math.ec.ECFieldElement r5) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.bouncycastle.math.ec.ECFieldElement r2 = r2.add(r3)
                org.bouncycastle.math.ec.ECFieldElement r2 = r2.square()
                org.bouncycastle.math.ec.ECFieldElement r2 = r2.subtract(r4)
                org.bouncycastle.math.ec.ECFieldElement r2 = r2.subtract(r5)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.Fp.doubleProductFromSquares(org.bouncycastle.math.ec.ECFieldElement, org.bouncycastle.math.ec.ECFieldElement, org.bouncycastle.math.ec.ECFieldElement, org.bouncycastle.math.ec.ECFieldElement):org.bouncycastle.math.ec.ECFieldElement");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECPoint
        public org.bouncycastle.math.ec.ECPoint subtract(org.bouncycastle.math.ec.ECPoint r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r2.isInfinity()
                if (r0 == 0) goto Lc
                return r1
            Lc:
                org.bouncycastle.math.ec.ECPoint r2 = r2.negate()
                org.bouncycastle.math.ec.ECPoint r2 = r1.add(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.Fp.subtract(org.bouncycastle.math.ec.ECPoint):org.bouncycastle.math.ec.ECPoint");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECPoint
        public org.bouncycastle.math.ec.ECPoint negate() {
            /*
                r7 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r7.isInfinity()
                if (r0 == 0) goto Lc
                return r7
            Lc:
                org.bouncycastle.math.ec.ECCurve r2 = r7.getCurve()
                int r0 = r2.getCoordinateSystem()
                if (r0 == 0) goto L29
                org.bouncycastle.math.ec.ECPoint$Fp r0 = new org.bouncycastle.math.ec.ECPoint$Fp
                org.bouncycastle.math.ec.ECFieldElement r3 = r7.x
                org.bouncycastle.math.ec.ECFieldElement r1 = r7.y
                org.bouncycastle.math.ec.ECFieldElement r4 = r1.negate()
                org.bouncycastle.math.ec.ECFieldElement[] r5 = r7.zs
                boolean r6 = r7.withCompression
                r1 = r0
                r1.<init>(r2, r3, r4, r5, r6)
                return r0
            L29:
                org.bouncycastle.math.ec.ECPoint$Fp r0 = new org.bouncycastle.math.ec.ECPoint$Fp
                org.bouncycastle.math.ec.ECFieldElement r1 = r7.x
                org.bouncycastle.math.ec.ECFieldElement r3 = r7.y
                org.bouncycastle.math.ec.ECFieldElement r3 = r3.negate()
                boolean r4 = r7.withCompression
                r0.<init>(r2, r1, r3, r4)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.Fp.negate():org.bouncycastle.math.ec.ECPoint");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        protected org.bouncycastle.math.ec.ECFieldElement calculateJacobianModifiedW(org.bouncycastle.math.ec.ECFieldElement r4, org.bouncycastle.math.ec.ECFieldElement r5) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r5 != 0) goto Lb
                org.bouncycastle.math.ec.ECFieldElement r5 = r4.square()
            Lb:
                org.bouncycastle.math.ec.ECFieldElement r4 = r5.square()
                org.bouncycastle.math.ec.ECCurve r5 = r3.getCurve()
                org.bouncycastle.math.ec.ECFieldElement r5 = r5.getA()
                org.bouncycastle.math.ec.ECFieldElement r0 = r5.negate()
                int r1 = r0.bitLength()
                int r2 = r5.bitLength()
                if (r1 >= r2) goto L2e
                org.bouncycastle.math.ec.ECFieldElement r4 = r4.multiply(r0)
                org.bouncycastle.math.ec.ECFieldElement r4 = r4.negate()
                goto L32
            L2e:
                org.bouncycastle.math.ec.ECFieldElement r4 = r4.multiply(r5)
            L32:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.Fp.calculateJacobianModifiedW(org.bouncycastle.math.ec.ECFieldElement, org.bouncycastle.math.ec.ECFieldElement):org.bouncycastle.math.ec.ECFieldElement");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        protected org.bouncycastle.math.ec.ECFieldElement getJacobianModifiedW() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.bouncycastle.math.ec.ECFieldElement[] r0 = r4.zs
                r1 = 1
                r0 = r0[r1]
                if (r0 != 0) goto L1b
                org.bouncycastle.math.ec.ECFieldElement[] r0 = r4.zs
                org.bouncycastle.math.ec.ECFieldElement[] r2 = r4.zs
                r3 = 0
                r2 = r2[r3]
                r3 = 0
                org.bouncycastle.math.ec.ECFieldElement r2 = r4.calculateJacobianModifiedW(r2, r3)
                r0[r1] = r2
                r0 = r2
            L1b:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.Fp.getJacobianModifiedW():org.bouncycastle.math.ec.ECFieldElement");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        protected org.bouncycastle.math.ec.ECPoint.Fp twiceJacobianModified(boolean r17) {
            /*
                r16 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = r16
                org.bouncycastle.math.ec.ECFieldElement r1 = r0.x
                org.bouncycastle.math.ec.ECFieldElement r2 = r0.y
                org.bouncycastle.math.ec.ECFieldElement[] r3 = r0.zs
                r4 = 0
                r3 = r3[r4]
                org.bouncycastle.math.ec.ECFieldElement r5 = r16.getJacobianModifiedW()
                org.bouncycastle.math.ec.ECFieldElement r6 = r1.square()
                org.bouncycastle.math.ec.ECFieldElement r7 = r0.three(r6)
                org.bouncycastle.math.ec.ECFieldElement r7 = r7.add(r5)
                org.bouncycastle.math.ec.ECFieldElement r8 = r2.square()
                org.bouncycastle.math.ec.ECFieldElement r9 = r8.square()
                org.bouncycastle.math.ec.ECFieldElement r1 = r0.doubleProductFromSquares(r1, r8, r6, r9)
                org.bouncycastle.math.ec.ECFieldElement r1 = r0.two(r1)
                org.bouncycastle.math.ec.ECFieldElement r6 = r7.square()
                org.bouncycastle.math.ec.ECFieldElement r8 = r0.two(r1)
                org.bouncycastle.math.ec.ECFieldElement r12 = r6.subtract(r8)
                org.bouncycastle.math.ec.ECFieldElement r6 = r0.eight(r9)
                org.bouncycastle.math.ec.ECFieldElement r1 = r1.subtract(r12)
                org.bouncycastle.math.ec.ECFieldElement r1 = r7.multiply(r1)
                org.bouncycastle.math.ec.ECFieldElement r13 = r1.subtract(r6)
                if (r17 == 0) goto L57
                org.bouncycastle.math.ec.ECFieldElement r1 = r6.multiply(r5)
                org.bouncycastle.math.ec.ECFieldElement r1 = r0.two(r1)
                goto L58
            L57:
                r1 = 0
            L58:
                int r5 = r3.bitLength()
                r6 = 1
                if (r5 != r6) goto L60
                goto L64
            L60:
                org.bouncycastle.math.ec.ECFieldElement r2 = r2.multiply(r3)
            L64:
                org.bouncycastle.math.ec.ECFieldElement r2 = r0.two(r2)
                org.bouncycastle.math.ec.ECPoint$Fp r3 = new org.bouncycastle.math.ec.ECPoint$Fp
                org.bouncycastle.math.ec.ECCurve r11 = r16.getCurve()
                r5 = 2
                org.bouncycastle.math.ec.ECFieldElement[] r14 = new org.bouncycastle.math.ec.ECFieldElement[r5]
                r14[r4] = r2
                r14[r6] = r1
                boolean r15 = r0.withCompression
                r10 = r3
                r10.<init>(r11, r12, r13, r14, r15)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.Fp.twiceJacobianModified(boolean):org.bouncycastle.math.ec.ECPoint$Fp");
        }
    }

    public static class F2m extends ECPoint {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public F2m(org.bouncycastle.math.ec.ECCurve r2, org.bouncycastle.math.ec.ECFieldElement r3, org.bouncycastle.math.ec.ECFieldElement r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r1.<init>(r2, r3, r4, r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.F2m.<init>(org.bouncycastle.math.ec.ECCurve, org.bouncycastle.math.ec.ECFieldElement, org.bouncycastle.math.ec.ECFieldElement):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public F2m(org.bouncycastle.math.ec.ECCurve r2, org.bouncycastle.math.ec.ECFieldElement r3, org.bouncycastle.math.ec.ECFieldElement r4, boolean r5) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3, r4)
                if (r3 == 0) goto Lc
                if (r4 == 0) goto L11
            Lc:
                if (r3 != 0) goto L19
                if (r4 != 0) goto L11
                goto L19
            L11:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "Exactly one of the field elements is null"
                r2.<init>(r3)
                throw r2
            L19:
                if (r3 == 0) goto L2f
                org.bouncycastle.math.ec.ECFieldElement r3 = r1.x
                org.bouncycastle.math.ec.ECFieldElement r4 = r1.y
                org.bouncycastle.math.ec.ECFieldElement.F2m.checkFieldElements(r3, r4)
                if (r2 == 0) goto L2f
                org.bouncycastle.math.ec.ECFieldElement r2 = r1.x
                org.bouncycastle.math.ec.ECCurve r3 = r1.curve
                org.bouncycastle.math.ec.ECFieldElement r3 = r3.getA()
                org.bouncycastle.math.ec.ECFieldElement.F2m.checkFieldElements(r2, r3)
            L2f:
                r1.withCompression = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.F2m.<init>(org.bouncycastle.math.ec.ECCurve, org.bouncycastle.math.ec.ECFieldElement, org.bouncycastle.math.ec.ECFieldElement, boolean):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        F2m(org.bouncycastle.math.ec.ECCurve r2, org.bouncycastle.math.ec.ECFieldElement r3, org.bouncycastle.math.ec.ECFieldElement r4, org.bouncycastle.math.ec.ECFieldElement[] r5, boolean r6) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3, r4, r5)
                r1.withCompression = r6
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.F2m.<init>(org.bouncycastle.math.ec.ECCurve, org.bouncycastle.math.ec.ECFieldElement, org.bouncycastle.math.ec.ECFieldElement, org.bouncycastle.math.ec.ECFieldElement[], boolean):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECPoint
        public org.bouncycastle.math.ec.ECFieldElement getYCoord() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r4.getCurveCoordinateSystem()
                r1 = 5
                r2 = 6
                if (r0 == r1) goto L12
                if (r0 == r2) goto L12
                org.bouncycastle.math.ec.ECFieldElement r0 = r4.y
                return r0
            L12:
                boolean r1 = r4.isInfinity()
                if (r1 != 0) goto L40
                org.bouncycastle.math.ec.ECFieldElement r1 = r4.x
                boolean r1 = r1.isZero()
                if (r1 == 0) goto L21
                goto L40
            L21:
                org.bouncycastle.math.ec.ECFieldElement r1 = r4.x
                org.bouncycastle.math.ec.ECFieldElement r3 = r4.y
                org.bouncycastle.math.ec.ECFieldElement r3 = r3.subtract(r1)
                org.bouncycastle.math.ec.ECFieldElement r1 = r3.multiply(r1)
                if (r2 != r0) goto L3f
                org.bouncycastle.math.ec.ECFieldElement[] r0 = r4.zs
                r2 = 0
                r0 = r0[r2]
                int r2 = r0.bitLength()
                r3 = 1
                if (r2 == r3) goto L3f
                org.bouncycastle.math.ec.ECFieldElement r1 = r1.divide(r0)
            L3f:
                return r1
            L40:
                org.bouncycastle.math.ec.ECFieldElement r0 = r4.y
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.F2m.getYCoord():org.bouncycastle.math.ec.ECFieldElement");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECPoint
        protected boolean getCompressionYTilde() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.bouncycastle.math.ec.ECFieldElement r0 = r4.getRawXCoord()
                boolean r1 = r0.isZero()
                if (r1 == 0) goto L11
                r0 = 0
                return r0
            L11:
                org.bouncycastle.math.ec.ECFieldElement r1 = r4.getRawYCoord()
                int r2 = r4.getCurveCoordinateSystem()
                r3 = 5
                if (r2 == r3) goto L28
                r3 = 6
                if (r2 == r3) goto L28
                org.bouncycastle.math.ec.ECFieldElement r0 = r1.divide(r0)
                boolean r0 = r0.testBitZero()
                return r0
            L28:
                org.bouncycastle.math.ec.ECFieldElement r0 = r1.subtract(r0)
                boolean r0 = r0.testBitZero()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.F2m.getCompressionYTilde():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static void checkPoints(org.bouncycastle.math.ec.ECPoint r1, org.bouncycastle.math.ec.ECPoint r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.bouncycastle.math.ec.ECCurve r1 = r1.curve
                org.bouncycastle.math.ec.ECCurve r2 = r2.curve
                if (r1 != r2) goto Lc
                return
            Lc:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "Only points on the same curve can be added or subtracted"
                r1.<init>(r2)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.F2m.checkPoints(org.bouncycastle.math.ec.ECPoint, org.bouncycastle.math.ec.ECPoint):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECPoint
        public org.bouncycastle.math.ec.ECPoint add(org.bouncycastle.math.ec.ECPoint r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                checkPoints(r1, r2)
                org.bouncycastle.math.ec.ECPoint$F2m r2 = (org.bouncycastle.math.ec.ECPoint.F2m) r2
                org.bouncycastle.math.ec.ECPoint$F2m r2 = r1.addSimple(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.F2m.add(org.bouncycastle.math.ec.ECPoint):org.bouncycastle.math.ec.ECPoint");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public org.bouncycastle.math.ec.ECPoint.F2m addSimple(org.bouncycastle.math.ec.ECPoint.F2m r19) {
            /*
                Method dump skipped, instruction units count: 577
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.F2m.addSimple(org.bouncycastle.math.ec.ECPoint$F2m):org.bouncycastle.math.ec.ECPoint$F2m");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECPoint
        public org.bouncycastle.math.ec.ECPoint subtract(org.bouncycastle.math.ec.ECPoint r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                checkPoints(r1, r2)
                org.bouncycastle.math.ec.ECPoint$F2m r2 = (org.bouncycastle.math.ec.ECPoint.F2m) r2
                org.bouncycastle.math.ec.ECPoint$F2m r2 = r1.subtractSimple(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.F2m.subtract(org.bouncycastle.math.ec.ECPoint):org.bouncycastle.math.ec.ECPoint");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public org.bouncycastle.math.ec.ECPoint.F2m subtractSimple(org.bouncycastle.math.ec.ECPoint.F2m r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r2.isInfinity()
                if (r0 == 0) goto Lc
                return r1
            Lc:
                org.bouncycastle.math.ec.ECPoint r2 = r2.negate()
                org.bouncycastle.math.ec.ECPoint$F2m r2 = (org.bouncycastle.math.ec.ECPoint.F2m) r2
                org.bouncycastle.math.ec.ECPoint$F2m r2 = r1.addSimple(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.F2m.subtractSimple(org.bouncycastle.math.ec.ECPoint$F2m):org.bouncycastle.math.ec.ECPoint$F2m");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public org.bouncycastle.math.ec.ECPoint.F2m tau() {
            /*
                r10 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r10.isInfinity()
                if (r0 == 0) goto Lc
                return r10
            Lc:
                org.bouncycastle.math.ec.ECCurve r2 = r10.getCurve()
                int r0 = r2.getCoordinateSystem()
                org.bouncycastle.math.ec.ECFieldElement r1 = r10.x
                if (r0 == 0) goto L4e
                r3 = 1
                if (r0 == r3) goto L2a
                r4 = 5
                if (r0 == r4) goto L4e
                r4 = 6
                if (r0 != r4) goto L22
                goto L2a
            L22:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "unsupported coordinate system"
                r0.<init>(r1)
                throw r0
            L2a:
                org.bouncycastle.math.ec.ECFieldElement r0 = r10.y
                org.bouncycastle.math.ec.ECFieldElement[] r4 = r10.zs
                r5 = 0
                r4 = r4[r5]
                org.bouncycastle.math.ec.ECPoint$F2m r7 = new org.bouncycastle.math.ec.ECPoint$F2m
                org.bouncycastle.math.ec.ECFieldElement r6 = r1.square()
                org.bouncycastle.math.ec.ECFieldElement r0 = r0.square()
                org.bouncycastle.math.ec.ECFieldElement[] r8 = new org.bouncycastle.math.ec.ECFieldElement[r3]
                org.bouncycastle.math.ec.ECFieldElement r1 = r4.square()
                r8[r5] = r1
                boolean r9 = r10.withCompression
                r1 = r7
                r3 = r6
                r4 = r0
                r5 = r8
                r6 = r9
                r1.<init>(r2, r3, r4, r5, r6)
                return r7
            L4e:
                org.bouncycastle.math.ec.ECFieldElement r0 = r10.y
                org.bouncycastle.math.ec.ECPoint$F2m r3 = new org.bouncycastle.math.ec.ECPoint$F2m
                org.bouncycastle.math.ec.ECFieldElement r1 = r1.square()
                org.bouncycastle.math.ec.ECFieldElement r0 = r0.square()
                boolean r4 = r10.withCompression
                r3.<init>(r2, r1, r0, r4)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.F2m.tau():org.bouncycastle.math.ec.ECPoint$F2m");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECPoint
        public org.bouncycastle.math.ec.ECPoint twice() {
            /*
                Method dump skipped, instruction units count: 400
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.F2m.twice():org.bouncycastle.math.ec.ECPoint");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECPoint
        public org.bouncycastle.math.ec.ECPoint twicePlus(org.bouncycastle.math.ec.ECPoint r10) {
            /*
                Method dump skipped, instruction units count: 218
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.F2m.twicePlus(org.bouncycastle.math.ec.ECPoint):org.bouncycastle.math.ec.ECPoint");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        protected void checkCurveEquation() {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r5.isInfinity()
                if (r0 == 0) goto Lc
                return
            Lc:
                int r0 = r5.getCurveCoordinateSystem()
                r1 = 5
                if (r0 == r1) goto L1d
                r1 = 6
                if (r0 == r1) goto L17
                return
            L17:
                org.bouncycastle.math.ec.ECFieldElement[] r0 = r5.zs
                r1 = 0
                r0 = r0[r1]
                goto L25
            L1d:
                org.bouncycastle.math.ec.ECCurve r0 = r5.curve
                java.math.BigInteger r1 = org.bouncycastle.math.ec.ECConstants.ONE
                org.bouncycastle.math.ec.ECFieldElement r0 = r0.fromBigInteger(r1)
            L25:
                boolean r1 = r0.isZero()
                if (r1 != 0) goto La1
                org.bouncycastle.math.ec.ECFieldElement r1 = r5.x
                boolean r2 = r1.isZero()
                if (r2 == 0) goto L50
                org.bouncycastle.math.ec.ECFieldElement r1 = r5.y
                org.bouncycastle.math.ec.ECFieldElement r1 = r1.square()
                org.bouncycastle.math.ec.ECCurve r2 = r5.curve
                org.bouncycastle.math.ec.ECFieldElement r2 = r2.getB()
                org.bouncycastle.math.ec.ECFieldElement r0 = r2.multiply(r0)
                boolean r0 = r1.equals(r0)
                if (r0 == 0) goto L4a
                return
            L4a:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                r0.<init>()
                throw r0
            L50:
                org.bouncycastle.math.ec.ECFieldElement r2 = r5.y
                org.bouncycastle.math.ec.ECFieldElement r1 = r1.square()
                org.bouncycastle.math.ec.ECFieldElement r3 = r0.square()
                org.bouncycastle.math.ec.ECFieldElement r4 = r2.square()
                org.bouncycastle.math.ec.ECFieldElement r0 = r2.multiply(r0)
                org.bouncycastle.math.ec.ECFieldElement r0 = r4.add(r0)
                org.bouncycastle.math.ec.ECCurve r2 = r5.getCurve()
                org.bouncycastle.math.ec.ECFieldElement r2 = r2.getA()
                org.bouncycastle.math.ec.ECFieldElement r2 = r2.multiply(r3)
                org.bouncycastle.math.ec.ECFieldElement r0 = r0.add(r2)
                org.bouncycastle.math.ec.ECFieldElement r0 = r0.multiply(r1)
                org.bouncycastle.math.ec.ECFieldElement r2 = r3.square()
                org.bouncycastle.math.ec.ECCurve r3 = r5.getCurve()
                org.bouncycastle.math.ec.ECFieldElement r3 = r3.getB()
                org.bouncycastle.math.ec.ECFieldElement r2 = r2.multiply(r3)
                org.bouncycastle.math.ec.ECFieldElement r1 = r1.square()
                org.bouncycastle.math.ec.ECFieldElement r1 = r2.add(r1)
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L99
                return
            L99:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "F2m Lambda-Projective invariant broken"
                r0.<init>(r1)
                throw r0
            La1:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                r0.<init>()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.F2m.checkCurveEquation():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.bouncycastle.math.ec.ECPoint
        public org.bouncycastle.math.ec.ECPoint negate() {
            /*
                r9 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r9.isInfinity()
                if (r0 == 0) goto Lc
                return r9
            Lc:
                org.bouncycastle.math.ec.ECFieldElement r3 = r9.x
                boolean r0 = r3.isZero()
                if (r0 == 0) goto L15
                return r9
            L15:
                int r0 = r9.getCurveCoordinateSystem()
                if (r0 == 0) goto L77
                r1 = 1
                r2 = 0
                if (r0 == r1) goto L5a
                r4 = 5
                if (r0 == r4) goto L4a
                r4 = 6
                if (r0 != r4) goto L42
                org.bouncycastle.math.ec.ECFieldElement r0 = r9.y
                org.bouncycastle.math.ec.ECFieldElement[] r4 = r9.zs
                r4 = r4[r2]
                org.bouncycastle.math.ec.ECPoint$F2m r7 = new org.bouncycastle.math.ec.ECPoint$F2m
                org.bouncycastle.math.ec.ECCurve r5 = r9.curve
                org.bouncycastle.math.ec.ECFieldElement r0 = r0.add(r4)
                org.bouncycastle.math.ec.ECFieldElement[] r6 = new org.bouncycastle.math.ec.ECFieldElement[r1]
                r6[r2] = r4
                boolean r8 = r9.withCompression
                r1 = r7
                r2 = r5
                r4 = r0
                r5 = r6
                r6 = r8
                r1.<init>(r2, r3, r4, r5, r6)
                return r7
            L42:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "unsupported coordinate system"
                r0.<init>(r1)
                throw r0
            L4a:
                org.bouncycastle.math.ec.ECFieldElement r0 = r9.y
                org.bouncycastle.math.ec.ECPoint$F2m r1 = new org.bouncycastle.math.ec.ECPoint$F2m
                org.bouncycastle.math.ec.ECCurve r2 = r9.curve
                org.bouncycastle.math.ec.ECFieldElement r0 = r0.addOne()
                boolean r4 = r9.withCompression
                r1.<init>(r2, r3, r0, r4)
                return r1
            L5a:
                org.bouncycastle.math.ec.ECFieldElement r0 = r9.y
                org.bouncycastle.math.ec.ECFieldElement[] r4 = r9.zs
                r4 = r4[r2]
                org.bouncycastle.math.ec.ECPoint$F2m r7 = new org.bouncycastle.math.ec.ECPoint$F2m
                org.bouncycastle.math.ec.ECCurve r5 = r9.curve
                org.bouncycastle.math.ec.ECFieldElement r0 = r0.add(r3)
                org.bouncycastle.math.ec.ECFieldElement[] r6 = new org.bouncycastle.math.ec.ECFieldElement[r1]
                r6[r2] = r4
                boolean r8 = r9.withCompression
                r1 = r7
                r2 = r5
                r4 = r0
                r5 = r6
                r6 = r8
                r1.<init>(r2, r3, r4, r5, r6)
                return r7
            L77:
                org.bouncycastle.math.ec.ECFieldElement r0 = r9.y
                org.bouncycastle.math.ec.ECPoint$F2m r1 = new org.bouncycastle.math.ec.ECPoint$F2m
                org.bouncycastle.math.ec.ECCurve r2 = r9.curve
                org.bouncycastle.math.ec.ECFieldElement r0 = r0.add(r3)
                boolean r4 = r9.withCompression
                r1.<init>(r2, r3, r0, r4)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.ECPoint.F2m.negate():org.bouncycastle.math.ec.ECPoint");
        }
    }
}
