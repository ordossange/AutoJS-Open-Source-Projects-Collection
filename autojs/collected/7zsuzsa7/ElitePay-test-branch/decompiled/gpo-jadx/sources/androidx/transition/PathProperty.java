package androidx.transition;

import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

/* JADX INFO: loaded from: classes.dex */
class PathProperty<T> extends Property<T, Float> {
    private float mCurrentFraction;
    private final float mPathLength;
    private final PathMeasure mPathMeasure;
    private final PointF mPointF;
    private final float[] mPosition;
    private final Property<T, PointF> mProperty;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.util.Property
    public /* bridge */ /* synthetic */ java.lang.Float get(java.lang.Object r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Float r2 = r1.get(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.PathProperty.get(java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.util.Property
    public /* bridge */ /* synthetic */ void set(java.lang.Object r2, java.lang.Float r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Float r3 = (java.lang.Float) r3
            r1.set2(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.PathProperty.set(java.lang.Object, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    PathProperty(android.util.Property<T, android.graphics.PointF> r3, android.graphics.Path r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<java.lang.Float> r0 = java.lang.Float.class
            java.lang.String r1 = r3.getName()
            r2.<init>(r0, r1)
            r0 = 2
            float[] r0 = new float[r0]
            r2.mPosition = r0
            android.graphics.PointF r0 = new android.graphics.PointF
            r0.<init>()
            r2.mPointF = r0
            r2.mProperty = r3
            android.graphics.PathMeasure r3 = new android.graphics.PathMeasure
            r0 = 0
            r3.<init>(r4, r0)
            r2.mPathMeasure = r3
            float r3 = r3.getLength()
            r2.mPathLength = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.PathProperty.<init>(android.util.Property, android.graphics.Path):void");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.util.Property
    public java.lang.Float get(T r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r2 = r1.mCurrentFraction
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.PathProperty.get(java.lang.Object):java.lang.Float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: set, reason: avoid collision after fix types in other method */
    public void set2(T r4, java.lang.Float r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r5.floatValue()
            r3.mCurrentFraction = r0
            android.graphics.PathMeasure r0 = r3.mPathMeasure
            float r1 = r3.mPathLength
            float r5 = r5.floatValue()
            float r1 = r1 * r5
            float[] r5 = r3.mPosition
            r2 = 0
            r0.getPosTan(r1, r5, r2)
            android.graphics.PointF r5 = r3.mPointF
            float[] r0 = r3.mPosition
            r1 = 0
            r0 = r0[r1]
            r5.x = r0
            android.graphics.PointF r5 = r3.mPointF
            float[] r0 = r3.mPosition
            r1 = 1
            r0 = r0[r1]
            r5.y = r0
            android.util.Property<T, android.graphics.PointF> r5 = r3.mProperty
            android.graphics.PointF r0 = r3.mPointF
            r5.set(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.PathProperty.set2(java.lang.Object, java.lang.Float):void");
    }
}
