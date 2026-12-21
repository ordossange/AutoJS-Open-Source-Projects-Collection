package vUK9P3.rjO3K1.nSvS64.zxTxR2;

import java.io.Serializable;
import java.util.Comparator;
import java.util.List;
import vUK9P3.rjO3K1.oEnWf2;
import vUK9P3.rjO3K1.qHTYW2.fV5820;

/* JADX INFO: loaded from: classes2.dex */
public class j4Fzm7 {
    private static final int CENTER_QUORUM = 2;
    protected static final int MAX_MODULES = 57;
    protected static final int MIN_SKIP = 3;
    private final int[] crossCheckStateCount;
    private boolean hasSkipped;
    private final fV5820 image;
    private final List<tBnEV6> possibleCenters;
    private final oEnWf2 resultPointCallback;

    private static final class lmnvO1 implements Comparator<tBnEV6>, Serializable {
        private final float average;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private lmnvO1(float r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.average = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.zxTxR2.j4Fzm7.lmnvO1.<init>(float):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ lmnvO1(float r2, vUK9P3.rjO3K1.nSvS64.zxTxR2.j4Fzm7.lmnvO1 r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.zxTxR2.j4Fzm7.lmnvO1.<init>(float, vUK9P3.rjO3K1.nSvS64.zxTxR2.j4Fzm7$lmnvO1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6 r2, vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6 r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6 r2 = (vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6) r2
                vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6 r3 = (vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6) r3
                int r2 = r1.compare2(r2, r3)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.zxTxR2.j4Fzm7.lmnvO1.compare(java.lang.Object, java.lang.Object):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
        public int compare2(vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6 r2, vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6 r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                float r3 = r3.getEstimatedModuleSize()
                float r0 = r1.average
                float r3 = r3 - r0
                float r3 = java.lang.Math.abs(r3)
                float r2 = r2.getEstimatedModuleSize()
                float r0 = r1.average
                float r2 = r2 - r0
                float r2 = java.lang.Math.abs(r2)
                int r2 = java.lang.Float.compare(r3, r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.zxTxR2.j4Fzm7.lmnvO1.compare2(vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6, vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6):int");
        }
    }

    private static final class xlh4x1 implements Comparator<tBnEV6>, Serializable {
        private final float average;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private xlh4x1(float r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.average = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.zxTxR2.j4Fzm7.xlh4x1.<init>(float):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ xlh4x1(float r2, vUK9P3.rjO3K1.nSvS64.zxTxR2.j4Fzm7.xlh4x1 r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.zxTxR2.j4Fzm7.xlh4x1.<init>(float, vUK9P3.rjO3K1.nSvS64.zxTxR2.j4Fzm7$xlh4x1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6 r2, vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6 r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6 r2 = (vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6) r2
                vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6 r3 = (vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6) r3
                int r2 = r1.compare2(r2, r3)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.zxTxR2.j4Fzm7.xlh4x1.compare(java.lang.Object, java.lang.Object):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
        public int compare2(vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6 r3, vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6 r4) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r4.getCount()
                int r1 = r3.getCount()
                int r0 = java.lang.Integer.compare(r0, r1)
                if (r0 != 0) goto L2e
                float r3 = r3.getEstimatedModuleSize()
                float r0 = r2.average
                float r3 = r3 - r0
                float r3 = java.lang.Math.abs(r3)
                float r4 = r4.getEstimatedModuleSize()
                float r0 = r2.average
                float r4 = r4 - r0
                float r4 = java.lang.Math.abs(r4)
                int r3 = java.lang.Float.compare(r3, r4)
                return r3
            L2e:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.zxTxR2.j4Fzm7.xlh4x1.compare2(vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6, vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6):int");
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
    public j4Fzm7(vUK9P3.rjO3K1.qHTYW2.fV5820 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.<init>(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.zxTxR2.j4Fzm7.<init>(vUK9P3.rjO3K1.qHTYW2.fV5820):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public j4Fzm7(vUK9P3.rjO3K1.qHTYW2.fV5820 r2, vUK9P3.rjO3K1.oEnWf2 r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.image = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.possibleCenters = r2
            r2 = 5
            int[] r2 = new int[r2]
            r1.crossCheckStateCount = r2
            r1.resultPointCallback = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.zxTxR2.j4Fzm7.<init>(vUK9P3.rjO3K1.qHTYW2.fV5820, vUK9P3.rjO3K1.oEnWf2):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static float centerFromEnd(int[] r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 4
            r0 = r1[r0]
            int r2 = r2 - r0
            r0 = 3
            r0 = r1[r0]
            int r2 = r2 - r0
            float r2 = (float) r2
            r0 = 2
            r1 = r1[r0]
            float r1 = (float) r1
            r0 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r0
            float r2 = r2 - r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.zxTxR2.j4Fzm7.centerFromEnd(int[], int):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean crossCheckDiagonal(int r17, int r18, int r19, int r20) {
        /*
            Method dump skipped, instruction units count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.zxTxR2.j4Fzm7.crossCheckDiagonal(int, int, int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private float crossCheckHorizontal(int r11, int r12, int r13, int r14) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.zxTxR2.j4Fzm7.crossCheckHorizontal(int, int, int, int):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private float crossCheckVertical(int r11, int r12, int r13, int r14) {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.zxTxR2.j4Fzm7.crossCheckVertical(int, int, int, int):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int findRowSkip() {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6> r0 = r7.possibleCenters
            int r0 = r0.size()
            r1 = 0
            r2 = 1
            if (r0 > r2) goto L10
            return r1
        L10:
            java.util.List<vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6> r0 = r7.possibleCenters
            java.util.Iterator r0 = r0.iterator()
            r3 = 0
        L17:
            boolean r4 = r0.hasNext()
            if (r4 != 0) goto L1e
            return r1
        L1e:
            java.lang.Object r4 = r0.next()
            vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6 r4 = (vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6) r4
            int r5 = r4.getCount()
            r6 = 2
            if (r5 < r6) goto L17
            if (r3 != 0) goto L2f
            r3 = r4
            goto L17
        L2f:
            r7.hasSkipped = r2
            float r0 = r3.getX()
            float r1 = r4.getX()
            float r0 = r0 - r1
            float r0 = java.lang.Math.abs(r0)
            float r1 = r3.getY()
            float r2 = r4.getY()
            float r1 = r1 - r2
            float r1 = java.lang.Math.abs(r1)
            float r0 = r0 - r1
            int r0 = (int) r0
            int r0 = r0 / r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.zxTxR2.j4Fzm7.findRowSkip():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected static boolean foundPatternCross(int[] r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r0
            r2 = r1
        L8:
            r3 = 5
            if (r1 < r3) goto L61
            r1 = 7
            if (r2 >= r1) goto Lf
            return r0
        Lf:
            float r1 = (float) r2
            r2 = 1088421888(0x40e00000, float:7.0)
            float r1 = r1 / r2
            r2 = 1073741824(0x40000000, float:2.0)
            float r2 = r1 / r2
            r3 = r7[r0]
            float r3 = (float) r3
            float r3 = r1 - r3
            float r3 = java.lang.Math.abs(r3)
            int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r3 >= 0) goto L60
            r3 = 1
            r4 = r7[r3]
            float r4 = (float) r4
            float r4 = r1 - r4
            float r4 = java.lang.Math.abs(r4)
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 >= 0) goto L60
            r4 = 1077936128(0x40400000, float:3.0)
            float r5 = r1 * r4
            r6 = 2
            r6 = r7[r6]
            float r6 = (float) r6
            float r5 = r5 - r6
            float r5 = java.lang.Math.abs(r5)
            float r4 = r4 * r2
            int r4 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r4 >= 0) goto L60
            r4 = 3
            r4 = r7[r4]
            float r4 = (float) r4
            float r4 = r1 - r4
            float r4 = java.lang.Math.abs(r4)
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 >= 0) goto L60
            r4 = 4
            r7 = r7[r4]
            float r7 = (float) r7
            float r1 = r1 - r7
            float r7 = java.lang.Math.abs(r1)
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 >= 0) goto L60
            return r3
        L60:
            return r0
        L61:
            r3 = r7[r1]
            if (r3 != 0) goto L66
            return r0
        L66:
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.zxTxR2.j4Fzm7.foundPatternCross(int[]):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int[] getCrossCheckStateCount() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r3.crossCheckStateCount
            r1 = 0
            r0[r1] = r1
            r2 = 1
            r0[r2] = r1
            r2 = 2
            r0[r2] = r1
            r2 = 3
            r0[r2] = r1
            r2 = 4
            r0[r2] = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.zxTxR2.j4Fzm7.getCrossCheckStateCount():int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean haveMultiplyConfirmedCenters() {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6> r0 = r9.possibleCenters
            int r0 = r0.size()
            java.util.List<vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6> r1 = r9.possibleCenters
            java.util.Iterator r1 = r1.iterator()
            r2 = 0
            r3 = 0
            r4 = r2
            r5 = r3
        L15:
            boolean r6 = r1.hasNext()
            if (r6 != 0) goto L4a
            r1 = 3
            if (r4 >= r1) goto L1f
            return r2
        L1f:
            float r0 = (float) r0
            float r6 = r5 / r0
            java.util.List<vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6> r0 = r9.possibleCenters
            java.util.Iterator r7 = r0.iterator()
        L28:
            boolean r0 = r7.hasNext()
            if (r0 != 0) goto L39
            r0 = 1028443341(0x3d4ccccd, float:0.05)
            float r5 = r5 * r0
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 > 0) goto L38
            r0 = 1
            return r0
        L38:
            return r2
        L39:
            java.lang.Object r0 = r7.next()
            vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6 r0 = (vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6) r0
            float r0 = r0.getEstimatedModuleSize()
            float r0 = r0 - r6
            float r0 = java.lang.Math.abs(r0)
            float r3 = r3 + r0
            goto L28
        L4a:
            java.lang.Object r6 = r1.next()
            vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6 r6 = (vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6) r6
            int r7 = r6.getCount()
            r8 = 2
            if (r7 < r8) goto L15
            int r4 = r4 + 1
            float r6 = r6.getEstimatedModuleSize()
            float r5 = r5 + r6
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.zxTxR2.j4Fzm7.haveMultiplyConfirmedCenters():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6[] selectBestPatterns() throws vUK9P3.rjO3K1.a1Rqz6 {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.zxTxR2.j4Fzm7.selectBestPatterns():vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final vUK9P3.rjO3K1.nSvS64.zxTxR2.iv9Qd5 find(java.util.Map<vUK9P3.rjO3K1.hkbHZ8, ?> r15) throws vUK9P3.rjO3K1.a1Rqz6 {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.zxTxR2.j4Fzm7.find(java.util.Map):vUK9P3.rjO3K1.nSvS64.zxTxR2.iv9Qd5");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final vUK9P3.rjO3K1.qHTYW2.fV5820 getImage() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.qHTYW2.fV5820 r0 = r1.image
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.zxTxR2.j4Fzm7.getImage():vUK9P3.rjO3K1.qHTYW2.fV5820");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final java.util.List<vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6> getPossibleCenters() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6> r0 = r1.possibleCenters
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.zxTxR2.j4Fzm7.getPossibleCenters():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final boolean handlePossibleCenter(int[] r7, int r8, int r9, boolean r10) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r7[r0]
            r2 = 1
            r3 = r7[r2]
            int r1 = r1 + r3
            r3 = 2
            r4 = r7[r3]
            int r1 = r1 + r4
            r4 = 3
            r4 = r7[r4]
            int r1 = r1 + r4
            r4 = 4
            r4 = r7[r4]
            int r1 = r1 + r4
            float r9 = centerFromEnd(r7, r9)
            int r9 = (int) r9
            r4 = r7[r3]
            float r8 = r6.crossCheckVertical(r8, r9, r4, r1)
            boolean r4 = java.lang.Float.isNaN(r8)
            if (r4 != 0) goto L7a
            int r4 = (int) r8
            r5 = r7[r3]
            float r9 = r6.crossCheckHorizontal(r9, r4, r5, r1)
            boolean r5 = java.lang.Float.isNaN(r9)
            if (r5 != 0) goto L7a
            if (r10 == 0) goto L41
            int r10 = (int) r9
            r7 = r7[r3]
            boolean r7 = r6.crossCheckDiagonal(r4, r10, r7, r1)
            if (r7 == 0) goto L7a
        L41:
            float r7 = (float) r1
            r10 = 1088421888(0x40e00000, float:7.0)
            float r7 = r7 / r10
        L45:
            java.util.List<vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6> r10 = r6.possibleCenters
            int r10 = r10.size()
            if (r0 < r10) goto L5f
            vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6 r10 = new vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6
            r10.<init>(r9, r8, r7)
            java.util.List<vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6> r7 = r6.possibleCenters
            r7.add(r10)
            vUK9P3.rjO3K1.oEnWf2 r7 = r6.resultPointCallback
            if (r7 == 0) goto L76
            r7.foundPossibleResultPoint(r10)
            goto L76
        L5f:
            java.util.List<vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6> r10 = r6.possibleCenters
            java.lang.Object r10 = r10.get(r0)
            vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6 r10 = (vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6) r10
            boolean r1 = r10.aboutEquals(r7, r8, r9)
            if (r1 == 0) goto L77
            java.util.List<vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6> r1 = r6.possibleCenters
            vUK9P3.rjO3K1.nSvS64.zxTxR2.tBnEV6 r7 = r10.combineEstimate(r8, r9, r7)
            r1.set(r0, r7)
        L76:
            return r2
        L77:
            int r0 = r0 + 1
            goto L45
        L7a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.zxTxR2.j4Fzm7.handlePossibleCenter(int[], int, int, boolean):boolean");
    }
}
