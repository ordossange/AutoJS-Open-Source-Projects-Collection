package androidx.core.graphics;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public final class PathSegment {
    private final PointF mEnd;
    private final float mEndFraction;
    private final PointF mStart;
    private final float mStartFraction;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public PathSegment(android.graphics.PointF r2, float r3, android.graphics.PointF r4, float r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.lang.String r0 = "start == null"
            java.lang.Object r2 = androidx.core.util.Preconditions.checkNotNull(r2, r0)
            android.graphics.PointF r2 = (android.graphics.PointF) r2
            r1.mStart = r2
            r1.mStartFraction = r3
            java.lang.String r2 = "end == null"
            java.lang.Object r2 = androidx.core.util.Preconditions.checkNotNull(r4, r2)
            android.graphics.PointF r2 = (android.graphics.PointF) r2
            r1.mEnd = r2
            r1.mEndFraction = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.PathSegment.<init>(android.graphics.PointF, float, android.graphics.PointF, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.graphics.PointF getStart() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.PointF r0 = r1.mStart
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.PathSegment.getStart():android.graphics.PointF");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getStartFraction() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mStartFraction
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.PathSegment.getStartFraction():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.graphics.PointF getEnd() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.PointF r0 = r1.mEnd
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.PathSegment.getEnd():android.graphics.PointF");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getEndFraction() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mEndFraction
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.PathSegment.getEndFraction():float");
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
            if (r4 != r5) goto L9
            return r0
        L9:
            boolean r1 = r5 instanceof androidx.core.graphics.PathSegment
            r2 = 0
            if (r1 != 0) goto Lf
            return r2
        Lf:
            androidx.core.graphics.PathSegment r5 = (androidx.core.graphics.PathSegment) r5
            float r1 = r4.mStartFraction
            float r3 = r5.mStartFraction
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 != 0) goto L3a
            float r1 = r4.mEndFraction
            float r3 = r5.mEndFraction
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 != 0) goto L3a
            android.graphics.PointF r1 = r4.mStart
            android.graphics.PointF r3 = r5.mStart
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L3a
            android.graphics.PointF r1 = r4.mEnd
            android.graphics.PointF r5 = r5.mEnd
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L3a
            goto L3b
        L3a:
            r0 = r2
        L3b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.PathSegment.equals(java.lang.Object):boolean");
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
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.PointF r0 = r5.mStart
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            float r1 = r5.mStartFraction
            r2 = 0
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r4 = 0
            if (r3 == 0) goto L1a
            int r1 = java.lang.Float.floatToIntBits(r1)
            goto L1b
        L1a:
            r1 = r4
        L1b:
            int r0 = r0 + r1
            int r0 = r0 * 31
            android.graphics.PointF r1 = r5.mEnd
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r5.mEndFraction
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 == 0) goto L31
            int r4 = java.lang.Float.floatToIntBits(r1)
        L31:
            int r0 = r0 + r4
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.PathSegment.hashCode():int");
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
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PathSegment{start="
            r0.<init>(r1)
            android.graphics.PointF r1 = r2.mStart
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", startFraction="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.mStartFraction
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", end="
            java.lang.StringBuilder r0 = r0.append(r1)
            android.graphics.PointF r1 = r2.mEnd
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", endFraction="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.mEndFraction
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 125(0x7d, float:1.75E-43)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.PathSegment.toString():java.lang.String");
    }
}
