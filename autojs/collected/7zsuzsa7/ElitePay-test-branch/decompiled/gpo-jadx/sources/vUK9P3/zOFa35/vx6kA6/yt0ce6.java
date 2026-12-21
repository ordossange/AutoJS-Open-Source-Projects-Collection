package vUK9P3.zOFa35.vx6kA6;

import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes2.dex */
public class yt0ce6 implements ViewPager.PageTransformer {
    public static final int DEFAULT = -1;
    public static final int DEPTH = 2;
    public static final int FLOW = 0;
    private static final float MIN_ALPHA_SLIDE = 0.35f;
    private static final float MIN_ALPHA_ZOOM = 0.5f;
    private static final float MIN_SCALE_DEPTH = 0.75f;
    private static final float MIN_SCALE_ZOOM = 0.85f;
    private static final float SCALE_FACTOR_SLIDE = 0.85f;
    public static final int SLIDE_OVER = 1;
    public static final int ZOOM = 3;
    private final int mTransformType;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    yt0ce6(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.mTransformType = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.zOFa35.vx6kA6.yt0ce6.<init>(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.viewpager.widget.ViewPager.PageTransformer
    public void transformPage(android.view.View r9, float r10) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r8.mTransformType
            if (r0 == 0) goto Lb1
            r1 = 1
            r2 = 1041865112(0x3e199998, float:0.14999998)
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            r4 = 1062836634(0x3f59999a, float:0.85)
            r5 = 0
            r6 = 1065353216(0x3f800000, float:1.0)
            if (r0 == r1) goto L77
            r1 = 2
            if (r0 == r1) goto L56
            r1 = 3
            if (r0 == r1) goto L1e
            return
        L1e:
            int r0 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r0 < 0) goto La3
            int r0 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r0 > 0) goto La3
            float r0 = java.lang.Math.abs(r10)
            float r0 = r6 - r0
            float r0 = java.lang.Math.max(r4, r0)
            float r1 = r0 - r4
            float r1 = r1 / r2
            r2 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 * r2
            float r1 = r1 + r2
            int r2 = r9.getHeight()
            float r2 = (float) r2
            float r6 = r6 - r0
            float r2 = r2 * r6
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
            int r4 = r9.getWidth()
            float r4 = (float) r4
            float r4 = r4 * r6
            float r4 = r4 / r3
            int r10 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r10 >= 0) goto L50
            float r2 = r2 / r3
            float r4 = r4 - r2
            r5 = r4
            goto L54
        L50:
            float r10 = -r4
            float r2 = r2 / r3
            float r10 = r10 + r2
            r5 = r10
        L54:
            r6 = r1
            goto La4
        L56:
            int r0 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r0 <= 0) goto La3
            int r0 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r0 >= 0) goto La3
            float r0 = r6 - r10
            float r1 = java.lang.Math.abs(r10)
            float r6 = r6 - r1
            r1 = 1048576000(0x3e800000, float:0.25)
            float r6 = r6 * r1
            r1 = 1061158912(0x3f400000, float:0.75)
            float r6 = r6 + r1
            int r1 = r9.getWidth()
            float r1 = (float) r1
            float r10 = -r10
            float r5 = r1 * r10
            r7 = r6
            r6 = r0
            r0 = r7
            goto La4
        L77:
            int r0 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r0 >= 0) goto La3
            int r0 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r0 <= 0) goto La3
            float r0 = java.lang.Math.abs(r10)
            float r0 = r0 - r6
            float r0 = java.lang.Math.abs(r0)
            float r0 = r0 * r2
            float r0 = r0 + r4
            float r1 = java.lang.Math.abs(r10)
            float r6 = r6 - r1
            r1 = 1051931443(0x3eb33333, float:0.35)
            float r6 = java.lang.Math.max(r1, r6)
            int r1 = r9.getWidth()
            int r1 = -r1
            float r1 = (float) r1
            float r10 = r10 * r1
            int r1 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r1 <= 0) goto La4
            r5 = r10
            goto La4
        La3:
            r0 = r6
        La4:
            r9.setAlpha(r6)
            r9.setTranslationX(r5)
            r9.setScaleX(r0)
            r9.setScaleY(r0)
            return
        Lb1:
            r0 = -1041235968(0xffffffffc1f00000, float:-30.0)
            float r10 = r10 * r0
            r9.setRotationY(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.zOFa35.vx6kA6.yt0ce6.transformPage(android.view.View, float):void");
    }
}
