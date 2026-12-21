package com.google.android.material.shape;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public class ShapeAppearancePathProvider {
    private final Path boundsPath;
    private final Path cornerPath;
    private final ShapePath[] cornerPaths;
    private final Matrix[] cornerTransforms;
    private boolean edgeIntersectionCheckEnabled;
    private final Path edgePath;
    private final Matrix[] edgeTransforms;
    private final Path overlappedEdgePath;
    private final PointF pointF;
    private final float[] scratch;
    private final float[] scratch2;
    private final ShapePath shapePath;

    public interface PathListener {
        void onCornerPathCreated(ShapePath shapePath, Matrix matrix, int i);

        void onEdgePathCreated(ShapePath shapePath, Matrix matrix, int i);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private float angleOfEdge(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2 + 1
            int r2 = r2 * 90
            float r2 = (float) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.ShapeAppearancePathProvider.angleOfEdge(int):float");
    }

    private static class Lazy {
        static final ShapeAppearancePathProvider INSTANCE;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Lazy() {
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
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.ShapeAppearancePathProvider.Lazy.<init>():void");
        }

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
                com.google.android.material.shape.ShapeAppearancePathProvider r0 = new com.google.android.material.shape.ShapeAppearancePathProvider
                r0.<init>()
                com.google.android.material.shape.ShapeAppearancePathProvider.Lazy.INSTANCE = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.ShapeAppearancePathProvider.Lazy.<clinit>():void");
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
    public ShapeAppearancePathProvider() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.<init>()
            r0 = 4
            com.google.android.material.shape.ShapePath[] r1 = new com.google.android.material.shape.ShapePath[r0]
            r4.cornerPaths = r1
            android.graphics.Matrix[] r1 = new android.graphics.Matrix[r0]
            r4.cornerTransforms = r1
            android.graphics.Matrix[] r1 = new android.graphics.Matrix[r0]
            r4.edgeTransforms = r1
            android.graphics.PointF r1 = new android.graphics.PointF
            r1.<init>()
            r4.pointF = r1
            android.graphics.Path r1 = new android.graphics.Path
            r1.<init>()
            r4.overlappedEdgePath = r1
            android.graphics.Path r1 = new android.graphics.Path
            r1.<init>()
            r4.boundsPath = r1
            com.google.android.material.shape.ShapePath r1 = new com.google.android.material.shape.ShapePath
            r1.<init>()
            r4.shapePath = r1
            r1 = 2
            float[] r2 = new float[r1]
            r4.scratch = r2
            float[] r1 = new float[r1]
            r4.scratch2 = r1
            android.graphics.Path r1 = new android.graphics.Path
            r1.<init>()
            r4.edgePath = r1
            android.graphics.Path r1 = new android.graphics.Path
            r1.<init>()
            r4.cornerPath = r1
            r1 = 1
            r4.edgeIntersectionCheckEnabled = r1
            r1 = 0
        L4c:
            if (r1 >= r0) goto L6c
            com.google.android.material.shape.ShapePath[] r2 = r4.cornerPaths
            com.google.android.material.shape.ShapePath r3 = new com.google.android.material.shape.ShapePath
            r3.<init>()
            r2[r1] = r3
            android.graphics.Matrix[] r2 = r4.cornerTransforms
            android.graphics.Matrix r3 = new android.graphics.Matrix
            r3.<init>()
            r2[r1] = r3
            android.graphics.Matrix[] r2 = r4.edgeTransforms
            android.graphics.Matrix r3 = new android.graphics.Matrix
            r3.<init>()
            r2[r1] = r3
            int r1 = r1 + 1
            goto L4c
        L6c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.ShapeAppearancePathProvider.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.android.material.shape.ShapeAppearancePathProvider getInstance() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.shape.ShapeAppearancePathProvider r0 = com.google.android.material.shape.ShapeAppearancePathProvider.Lazy.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.ShapeAppearancePathProvider.getInstance():com.google.android.material.shape.ShapeAppearancePathProvider");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void calculatePath(com.google.android.material.shape.ShapeAppearanceModel r7, float r8, android.graphics.RectF r9, android.graphics.Path r10) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r5 = r10
            r0.calculatePath(r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.ShapeAppearancePathProvider.calculatePath(com.google.android.material.shape.ShapeAppearanceModel, float, android.graphics.RectF, android.graphics.Path):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void calculatePath(com.google.android.material.shape.ShapeAppearanceModel r9, float r10, android.graphics.RectF r11, com.google.android.material.shape.ShapeAppearancePathProvider.PathListener r12, android.graphics.Path r13) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r13.rewind()
            android.graphics.Path r0 = r8.overlappedEdgePath
            r0.rewind()
            android.graphics.Path r0 = r8.boundsPath
            r0.rewind()
            android.graphics.Path r0 = r8.boundsPath
            android.graphics.Path$Direction r1 = android.graphics.Path.Direction.CW
            r0.addRect(r11, r1)
            com.google.android.material.shape.ShapeAppearancePathProvider$ShapeAppearancePathSpec r0 = new com.google.android.material.shape.ShapeAppearancePathProvider$ShapeAppearancePathSpec
            r2 = r0
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            r2.<init>(r3, r4, r5, r6, r7)
            r9 = 0
            r10 = r9
        L26:
            r11 = 4
            if (r10 >= r11) goto L32
            r8.setCornerPathAndTransform(r0, r10)
            r8.setEdgePathAndTransform(r10)
            int r10 = r10 + 1
            goto L26
        L32:
            if (r9 >= r11) goto L3d
            r8.appendCornerPath(r0, r9)
            r8.appendEdgePath(r0, r9)
            int r9 = r9 + 1
            goto L32
        L3d:
            r13.close()
            android.graphics.Path r9 = r8.overlappedEdgePath
            r9.close()
            android.graphics.Path r9 = r8.overlappedEdgePath
            boolean r9 = r9.isEmpty()
            if (r9 != 0) goto L54
            android.graphics.Path r9 = r8.overlappedEdgePath
            android.graphics.Path$Op r10 = android.graphics.Path.Op.UNION
            r13.op(r9, r10)
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.ShapeAppearancePathProvider.calculatePath(com.google.android.material.shape.ShapeAppearanceModel, float, android.graphics.RectF, com.google.android.material.shape.ShapeAppearancePathProvider$PathListener, android.graphics.Path):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setCornerPathAndTransform(com.google.android.material.shape.ShapeAppearancePathProvider.ShapeAppearancePathSpec r8, int r9) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.shape.ShapeAppearanceModel r0 = r8.shapeAppearanceModel
            com.google.android.material.shape.CornerSize r6 = r7.getCornerSizeForIndex(r9, r0)
            com.google.android.material.shape.ShapeAppearanceModel r0 = r8.shapeAppearanceModel
            com.google.android.material.shape.CornerTreatment r1 = r7.getCornerTreatmentForIndex(r9, r0)
            com.google.android.material.shape.ShapePath[] r0 = r7.cornerPaths
            r2 = r0[r9]
            float r4 = r8.interpolation
            android.graphics.RectF r5 = r8.bounds
            r3 = 1119092736(0x42b40000, float:90.0)
            r1.getCornerPath(r2, r3, r4, r5, r6)
            float r0 = r7.angleOfEdge(r9)
            android.graphics.Matrix[] r1 = r7.cornerTransforms
            r1 = r1[r9]
            r1.reset()
            android.graphics.RectF r8 = r8.bounds
            android.graphics.PointF r1 = r7.pointF
            r7.getCoordinatesOfCorner(r9, r8, r1)
            android.graphics.Matrix[] r8 = r7.cornerTransforms
            r8 = r8[r9]
            android.graphics.PointF r1 = r7.pointF
            float r1 = r1.x
            android.graphics.PointF r2 = r7.pointF
            float r2 = r2.y
            r8.setTranslate(r1, r2)
            android.graphics.Matrix[] r8 = r7.cornerTransforms
            r8 = r8[r9]
            r8.preRotate(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.ShapeAppearancePathProvider.setCornerPathAndTransform(com.google.android.material.shape.ShapeAppearancePathProvider$ShapeAppearancePathSpec, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setEdgePathAndTransform(int r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float[] r0 = r5.scratch
            com.google.android.material.shape.ShapePath[] r1 = r5.cornerPaths
            r1 = r1[r6]
            float r1 = r1.getEndX()
            r2 = 0
            r0[r2] = r1
            float[] r0 = r5.scratch
            com.google.android.material.shape.ShapePath[] r1 = r5.cornerPaths
            r1 = r1[r6]
            float r1 = r1.getEndY()
            r3 = 1
            r0[r3] = r1
            android.graphics.Matrix[] r0 = r5.cornerTransforms
            r0 = r0[r6]
            float[] r1 = r5.scratch
            r0.mapPoints(r1)
            float r0 = r5.angleOfEdge(r6)
            android.graphics.Matrix[] r1 = r5.edgeTransforms
            r1 = r1[r6]
            r1.reset()
            android.graphics.Matrix[] r1 = r5.edgeTransforms
            r1 = r1[r6]
            float[] r4 = r5.scratch
            r2 = r4[r2]
            r3 = r4[r3]
            r1.setTranslate(r2, r3)
            android.graphics.Matrix[] r1 = r5.edgeTransforms
            r6 = r1[r6]
            r6.preRotate(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.ShapeAppearancePathProvider.setEdgePathAndTransform(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void appendCornerPath(com.google.android.material.shape.ShapeAppearancePathProvider.ShapeAppearancePathSpec r5, int r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float[] r0 = r4.scratch
            com.google.android.material.shape.ShapePath[] r1 = r4.cornerPaths
            r1 = r1[r6]
            float r1 = r1.getStartX()
            r2 = 0
            r0[r2] = r1
            float[] r0 = r4.scratch
            com.google.android.material.shape.ShapePath[] r1 = r4.cornerPaths
            r1 = r1[r6]
            float r1 = r1.getStartY()
            r3 = 1
            r0[r3] = r1
            android.graphics.Matrix[] r0 = r4.cornerTransforms
            r0 = r0[r6]
            float[] r1 = r4.scratch
            r0.mapPoints(r1)
            if (r6 != 0) goto L36
            android.graphics.Path r0 = r5.path
            float[] r1 = r4.scratch
            r2 = r1[r2]
            r1 = r1[r3]
            r0.moveTo(r2, r1)
            goto L41
        L36:
            android.graphics.Path r0 = r5.path
            float[] r1 = r4.scratch
            r2 = r1[r2]
            r1 = r1[r3]
            r0.lineTo(r2, r1)
        L41:
            com.google.android.material.shape.ShapePath[] r0 = r4.cornerPaths
            r0 = r0[r6]
            android.graphics.Matrix[] r1 = r4.cornerTransforms
            r1 = r1[r6]
            android.graphics.Path r2 = r5.path
            r0.applyToPath(r1, r2)
            com.google.android.material.shape.ShapeAppearancePathProvider$PathListener r0 = r5.pathListener
            if (r0 == 0) goto L5f
            com.google.android.material.shape.ShapeAppearancePathProvider$PathListener r5 = r5.pathListener
            com.google.android.material.shape.ShapePath[] r0 = r4.cornerPaths
            r0 = r0[r6]
            android.graphics.Matrix[] r1 = r4.cornerTransforms
            r1 = r1[r6]
            r5.onCornerPathCreated(r0, r1, r6)
        L5f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.ShapeAppearancePathProvider.appendCornerPath(com.google.android.material.shape.ShapeAppearancePathProvider$ShapeAppearancePathSpec, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void appendEdgePath(com.google.android.material.shape.ShapeAppearancePathProvider.ShapeAppearancePathSpec r9, int r10) {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.ShapeAppearancePathProvider.appendEdgePath(com.google.android.material.shape.ShapeAppearancePathProvider$ShapeAppearancePathSpec, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean pathOverlapsCorner(android.graphics.Path r4, int r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Path r0 = r3.cornerPath
            r0.reset()
            com.google.android.material.shape.ShapePath[] r0 = r3.cornerPaths
            r0 = r0[r5]
            android.graphics.Matrix[] r1 = r3.cornerTransforms
            r5 = r1[r5]
            android.graphics.Path r1 = r3.cornerPath
            r0.applyToPath(r5, r1)
            android.graphics.RectF r5 = new android.graphics.RectF
            r5.<init>()
            r0 = 1
            r4.computeBounds(r5, r0)
            android.graphics.Path r1 = r3.cornerPath
            r1.computeBounds(r5, r0)
            android.graphics.Path r1 = r3.cornerPath
            android.graphics.Path$Op r2 = android.graphics.Path.Op.INTERSECT
            r4.op(r1, r2)
            r4.computeBounds(r5, r0)
            boolean r4 = r5.isEmpty()
            if (r4 == 0) goto L49
            float r4 = r5.width()
            r1 = 1065353216(0x3f800000, float:1.0)
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 <= 0) goto L48
            float r4 = r5.height()
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 <= 0) goto L48
            goto L49
        L48:
            r0 = 0
        L49:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.ShapeAppearancePathProvider.pathOverlapsCorner(android.graphics.Path, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private float getEdgeCenterForIndex(android.graphics.RectF r5, int r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float[] r0 = r4.scratch
            com.google.android.material.shape.ShapePath[] r1 = r4.cornerPaths
            r1 = r1[r6]
            float r1 = r1.endX
            r2 = 0
            r0[r2] = r1
            float[] r0 = r4.scratch
            com.google.android.material.shape.ShapePath[] r1 = r4.cornerPaths
            r1 = r1[r6]
            float r1 = r1.endY
            r3 = 1
            r0[r3] = r1
            android.graphics.Matrix[] r0 = r4.cornerTransforms
            r0 = r0[r6]
            float[] r1 = r4.scratch
            r0.mapPoints(r1)
            if (r6 == r3) goto L37
            r0 = 3
            if (r6 == r0) goto L37
            float r5 = r5.centerY()
            float[] r6 = r4.scratch
            r6 = r6[r3]
            float r5 = r5 - r6
            float r5 = java.lang.Math.abs(r5)
            return r5
        L37:
            float r5 = r5.centerX()
            float[] r6 = r4.scratch
            r6 = r6[r2]
            float r5 = r5 - r6
            float r5 = java.lang.Math.abs(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.ShapeAppearancePathProvider.getEdgeCenterForIndex(android.graphics.RectF, int):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.android.material.shape.CornerTreatment getCornerTreatmentForIndex(int r2, com.google.android.material.shape.ShapeAppearanceModel r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r2 == r0) goto L1d
            r0 = 2
            if (r2 == r0) goto L18
            r0 = 3
            if (r2 == r0) goto L13
            com.google.android.material.shape.CornerTreatment r2 = r3.getTopRightCorner()
            return r2
        L13:
            com.google.android.material.shape.CornerTreatment r2 = r3.getTopLeftCorner()
            return r2
        L18:
            com.google.android.material.shape.CornerTreatment r2 = r3.getBottomLeftCorner()
            return r2
        L1d:
            com.google.android.material.shape.CornerTreatment r2 = r3.getBottomRightCorner()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.ShapeAppearancePathProvider.getCornerTreatmentForIndex(int, com.google.android.material.shape.ShapeAppearanceModel):com.google.android.material.shape.CornerTreatment");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.android.material.shape.CornerSize getCornerSizeForIndex(int r2, com.google.android.material.shape.ShapeAppearanceModel r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r2 == r0) goto L1d
            r0 = 2
            if (r2 == r0) goto L18
            r0 = 3
            if (r2 == r0) goto L13
            com.google.android.material.shape.CornerSize r2 = r3.getTopRightCornerSize()
            return r2
        L13:
            com.google.android.material.shape.CornerSize r2 = r3.getTopLeftCornerSize()
            return r2
        L18:
            com.google.android.material.shape.CornerSize r2 = r3.getBottomLeftCornerSize()
            return r2
        L1d:
            com.google.android.material.shape.CornerSize r2 = r3.getBottomRightCornerSize()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.ShapeAppearancePathProvider.getCornerSizeForIndex(int, com.google.android.material.shape.ShapeAppearanceModel):com.google.android.material.shape.CornerSize");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.android.material.shape.EdgeTreatment getEdgeTreatmentForIndex(int r2, com.google.android.material.shape.ShapeAppearanceModel r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r2 == r0) goto L1d
            r0 = 2
            if (r2 == r0) goto L18
            r0 = 3
            if (r2 == r0) goto L13
            com.google.android.material.shape.EdgeTreatment r2 = r3.getRightEdge()
            return r2
        L13:
            com.google.android.material.shape.EdgeTreatment r2 = r3.getTopEdge()
            return r2
        L18:
            com.google.android.material.shape.EdgeTreatment r2 = r3.getLeftEdge()
            return r2
        L1d:
            com.google.android.material.shape.EdgeTreatment r2 = r3.getBottomEdge()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.ShapeAppearancePathProvider.getEdgeTreatmentForIndex(int, com.google.android.material.shape.ShapeAppearanceModel):com.google.android.material.shape.EdgeTreatment");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void getCoordinatesOfCorner(int r2, android.graphics.RectF r3, android.graphics.PointF r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r2 == r0) goto L26
            r0 = 2
            if (r2 == r0) goto L1e
            r0 = 3
            if (r2 == r0) goto L16
            float r2 = r3.right
            float r3 = r3.top
            r4.set(r2, r3)
            goto L2d
        L16:
            float r2 = r3.left
            float r3 = r3.top
            r4.set(r2, r3)
            goto L2d
        L1e:
            float r2 = r3.left
            float r3 = r3.bottom
            r4.set(r2, r3)
            goto L2d
        L26:
            float r2 = r3.right
            float r3 = r3.bottom
            r4.set(r2, r3)
        L2d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.ShapeAppearancePathProvider.getCoordinatesOfCorner(int, android.graphics.RectF, android.graphics.PointF):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void setEdgeIntersectionCheckEnable(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.edgeIntersectionCheckEnabled = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.ShapeAppearancePathProvider.setEdgeIntersectionCheckEnable(boolean):void");
    }

    static final class ShapeAppearancePathSpec {
        public final RectF bounds;
        public final float interpolation;
        public final Path path;
        public final PathListener pathListener;
        public final ShapeAppearanceModel shapeAppearanceModel;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        ShapeAppearancePathSpec(com.google.android.material.shape.ShapeAppearanceModel r2, float r3, android.graphics.RectF r4, com.google.android.material.shape.ShapeAppearancePathProvider.PathListener r5, android.graphics.Path r6) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.pathListener = r5
                r1.shapeAppearanceModel = r2
                r1.interpolation = r3
                r1.bounds = r4
                r1.path = r6
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.ShapeAppearancePathProvider.ShapeAppearancePathSpec.<init>(com.google.android.material.shape.ShapeAppearanceModel, float, android.graphics.RectF, com.google.android.material.shape.ShapeAppearancePathProvider$PathListener, android.graphics.Path):void");
        }
    }
}
