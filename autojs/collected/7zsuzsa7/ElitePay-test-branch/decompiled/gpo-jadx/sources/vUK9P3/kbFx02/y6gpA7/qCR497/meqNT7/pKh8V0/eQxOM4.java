package vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class eQxOM4 extends Drawable {
    protected static final Region MAX_CLIP;
    protected static final Region REGION;
    private boolean mCacheDirty;
    private Bitmap mCachedBitmap;
    protected List<Integer> mColors;
    protected int mHeight;
    protected int mOrginHeight;
    protected List<Path> mOrginPaths;
    protected List<String> mOrginSvgs;
    protected int mOrginWidth;
    protected Paint mPaint;
    protected List<Path> mPaths;
    protected int mStartX;
    protected int mStartY;
    protected int mWidth;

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
            android.graphics.Region r0 = new android.graphics.Region
            r0.<init>()
            vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.eQxOM4.REGION = r0
            android.graphics.Region r0 = new android.graphics.Region
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = 2147483647(0x7fffffff, float:NaN)
            r0.<init>(r1, r1, r2, r2)
            vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.eQxOM4.MAX_CLIP = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.eQxOM4.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public eQxOM4() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>()
            r0 = 1
            r3.mWidth = r0
            r3.mHeight = r0
            r1 = 0
            r3.mStartX = r1
            r3.mStartY = r1
            android.graphics.Paint r1 = new android.graphics.Paint
            r1.<init>()
            r3.mPaint = r1
            r2 = -15614977(0xffffffffff11bbff, float:-1.937142E38)
            r1.setColor(r2)
            android.graphics.Paint r1 = r3.mPaint
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.FILL
            r1.setStyle(r2)
            android.graphics.Paint r1 = r3.mPaint
            r1.setAntiAlias(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.eQxOM4.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void x8QqE4(android.graphics.Canvas r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.mStartX
            int r0 = -r0
            float r0 = (float) r0
            int r1 = r3.mStartY
            int r1 = -r1
            float r1 = (float) r1
            r4.translate(r0, r1)
            java.util.List<android.graphics.Path> r0 = r3.mPaths
            if (r0 == 0) goto L48
            r0 = 0
        L15:
            java.util.List<android.graphics.Path> r1 = r3.mPaths
            int r1 = r1.size()
            if (r0 >= r1) goto L48
            java.util.List<java.lang.Integer> r1 = r3.mColors
            if (r1 == 0) goto L38
            int r1 = r1.size()
            if (r0 >= r1) goto L38
            android.graphics.Paint r1 = r3.mPaint
            java.util.List<java.lang.Integer> r2 = r3.mColors
            java.lang.Object r2 = r2.get(r0)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r1.setColor(r2)
        L38:
            java.util.List<android.graphics.Path> r1 = r3.mPaths
            java.lang.Object r1 = r1.get(r0)
            android.graphics.Path r1 = (android.graphics.Path) r1
            android.graphics.Paint r2 = r3.mPaint
            r4.drawPath(r1, r2)
            int r0 = r0 + 1
            goto L15
        L48:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.eQxOM4.x8QqE4(android.graphics.Canvas):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean canReuseBitmap(int r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Bitmap r0 = r1.mCachedBitmap
            int r0 = r0.getWidth()
            if (r2 != r0) goto L17
            android.graphics.Bitmap r2 = r1.mCachedBitmap
            int r2 = r2.getHeight()
            if (r3 != r2) goto L17
            r2 = 1
            return r2
        L17:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.eQxOM4.canReuseBitmap(int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean canReuseCache() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mCacheDirty
            if (r0 != 0) goto Lb
            r0 = 1
            return r0
        Lb:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.eQxOM4.canReuseCache():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void createCachedBitmapIfNeeded(int r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Bitmap r0 = r1.mCachedBitmap
            if (r0 == 0) goto Lf
            boolean r0 = r1.canReuseBitmap(r2, r3)
            if (r0 != 0) goto L1a
        Lf:
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r2 = android.graphics.Bitmap.createBitmap(r2, r3, r0)
            r1.mCachedBitmap = r2
            r2 = 1
            r1.mCacheDirty = r2
        L1a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.eQxOM4.createCachedBitmapIfNeeded(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.graphics.drawable.Drawable
    public void draw(android.graphics.Canvas r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Rect r0 = r5.getBounds()
            int r1 = r0.width()
            int r2 = r0.height()
            android.graphics.Paint r3 = r5.mPaint
            int r3 = r3.getAlpha()
            r4 = 255(0xff, float:3.57E-43)
            if (r3 != r4) goto L6e
            r6.save()
            int r1 = r0.left
            int r2 = r5.mStartX
            int r1 = r1 - r2
            float r1 = (float) r1
            int r0 = r0.top
            int r2 = r5.mStartY
            int r0 = r0 - r2
            float r0 = (float) r0
            r6.translate(r1, r0)
            java.util.List<android.graphics.Path> r0 = r5.mPaths
            if (r0 == 0) goto L6a
            r0 = 0
        L32:
            java.util.List<android.graphics.Path> r1 = r5.mPaths
            int r1 = r1.size()
            if (r0 >= r1) goto L65
            java.util.List<java.lang.Integer> r1 = r5.mColors
            if (r1 == 0) goto L55
            int r1 = r1.size()
            if (r0 >= r1) goto L55
            android.graphics.Paint r1 = r5.mPaint
            java.util.List<java.lang.Integer> r2 = r5.mColors
            java.lang.Object r2 = r2.get(r0)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r1.setColor(r2)
        L55:
            java.util.List<android.graphics.Path> r1 = r5.mPaths
            java.lang.Object r1 = r1.get(r0)
            android.graphics.Path r1 = (android.graphics.Path) r1
            android.graphics.Paint r2 = r5.mPaint
            r6.drawPath(r1, r2)
            int r0 = r0 + 1
            goto L32
        L65:
            android.graphics.Paint r0 = r5.mPaint
            r0.setAlpha(r4)
        L6a:
            r6.restore()
            goto L8a
        L6e:
            r5.createCachedBitmapIfNeeded(r1, r2)
            boolean r3 = r5.canReuseCache()
            if (r3 != 0) goto L7d
            r5.updateCachedBitmap(r1, r2)
            r5.updateCacheStates()
        L7d:
            android.graphics.Bitmap r1 = r5.mCachedBitmap
            int r2 = r0.left
            float r2 = (float) r2
            int r0 = r0.top
            float r0 = (float) r0
            android.graphics.Paint r3 = r5.mPaint
            r6.drawBitmap(r1, r2, r0, r3)
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.eQxOM4.draw(android.graphics.Canvas):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -3
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.eQxOM4.getOpacity():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.graphics.Paint getPaint() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Paint r0 = r1.mPaint
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.eQxOM4.getPaint():android.graphics.Paint");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int height() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Rect r0 = r1.getBounds()
            int r0 = r0.height()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.eQxOM4.height():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void onMeasure() {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.eQxOM4.onMeasure():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void parserColors(int... r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r4.mColors = r0
            int r0 = r5.length
            r1 = 0
        Le:
            if (r1 >= r0) goto L1e
            r2 = r5[r1]
            java.util.List<java.lang.Integer> r3 = r4.mColors
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3.add(r2)
            int r1 = r1 + 1
            goto Le
        L1e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.eQxOM4.parserColors(int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void parserPaths(java.lang.String... r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r4.mOrginHeight = r0
            r4.mOrginWidth = r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r4.mOrginSvgs = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r4.mOrginPaths = r1
            r4.mPaths = r1
            int r1 = r5.length
        L1b:
            if (r0 >= r1) goto L30
            r2 = r5[r0]
            java.util.List<java.lang.String> r3 = r4.mOrginSvgs
            r3.add(r2)
            java.util.List<android.graphics.Path> r3 = r4.mOrginPaths
            android.graphics.Path r2 = vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.jMFgF9.createPathFromPathData(r2)
            r3.add(r2)
            int r0 = r0 + 1
            goto L1b
        L30:
            r4.onMeasure()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.eQxOM4.parserPaths(java.lang.String[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Paint r0 = r1.mPaint
            r0.setAlpha(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.eQxOM4.setAlpha(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.graphics.drawable.Drawable
    public void setBounds(int r4, int r5, int r6, int r7) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6 - r4
            int r1 = r7 - r5
            java.util.List<android.graphics.Path> r2 = r3.mOrginPaths
            if (r2 == 0) goto L37
            int r2 = r2.size()
            if (r2 <= 0) goto L37
            int r2 = r3.mWidth
            if (r0 != r2) goto L1b
            int r2 = r3.mHeight
            if (r1 == r2) goto L37
        L1b:
            float r4 = (float) r0
            r5 = 1065353216(0x3f800000, float:1.0)
            float r4 = r4 * r5
            int r6 = r3.mOrginWidth
            float r6 = (float) r6
            float r4 = r4 / r6
            float r6 = (float) r1
            float r6 = r6 * r5
            int r5 = r3.mOrginHeight
            float r5 = (float) r5
            float r6 = r6 / r5
            java.util.List<android.graphics.Path> r5 = r3.mOrginPaths
            java.util.List<java.lang.String> r7 = r3.mOrginSvgs
            java.util.List r4 = vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.jMFgF9.lb6S03(r4, r6, r5, r7)
            r3.mPaths = r4
            r3.onMeasure()
            goto L3a
        L37:
            super.setBounds(r4, r5, r6, r7)
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.eQxOM4.setBounds(int, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.graphics.drawable.Drawable
    public void setBounds(android.graphics.Rect r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.left
            int r1 = r4.top
            int r2 = r4.right
            int r4 = r4.bottom
            r3.setBounds(r0, r1, r2, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.eQxOM4.setBounds(android.graphics.Rect):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(android.graphics.ColorFilter r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Paint r0 = r1.mPaint
            r0.setColorFilter(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.eQxOM4.setColorFilter(android.graphics.ColorFilter):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setGeometricHeight(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Rect r0 = r4.getBounds()
            r1 = 1065353216(0x3f800000, float:1.0)
            float r5 = (float) r5
            float r5 = r5 * r1
            int r1 = r0.height()
            float r1 = (float) r1
            float r5 = r5 / r1
            int r1 = r0.left
            float r1 = (float) r1
            float r1 = r1 * r5
            int r1 = (int) r1
            int r2 = r0.top
            float r2 = (float) r2
            float r2 = r2 * r5
            int r2 = (int) r2
            int r3 = r0.right
            float r3 = (float) r3
            float r3 = r3 * r5
            int r3 = (int) r3
            int r0 = r0.bottom
            float r0 = (float) r0
            float r0 = r0 * r5
            int r5 = (int) r0
            r4.setBounds(r1, r2, r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.eQxOM4.setGeometricHeight(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setGeometricWidth(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Rect r0 = r4.getBounds()
            r1 = 1065353216(0x3f800000, float:1.0)
            float r5 = (float) r5
            float r5 = r5 * r1
            int r1 = r0.width()
            float r1 = (float) r1
            float r5 = r5 / r1
            int r1 = r0.left
            float r1 = (float) r1
            float r1 = r1 * r5
            int r1 = (int) r1
            int r2 = r0.top
            float r2 = (float) r2
            float r2 = r2 * r5
            int r2 = (int) r2
            int r3 = r0.right
            float r3 = (float) r3
            float r3 = r3 * r5
            int r3 = (int) r3
            int r0 = r0.bottom
            float r0 = (float) r0
            float r0 = r0 * r5
            int r5 = (int) r0
            r4.setBounds(r1, r2, r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.eQxOM4.setGeometricWidth(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void updateCacheStates() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.mCacheDirty = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.eQxOM4.updateCacheStates():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void updateCachedBitmap(int r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Bitmap r2 = r1.mCachedBitmap
            r3 = 0
            r2.eraseColor(r3)
            android.graphics.Canvas r2 = new android.graphics.Canvas
            android.graphics.Bitmap r3 = r1.mCachedBitmap
            r2.<init>(r3)
            r1.x8QqE4(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.eQxOM4.updateCachedBitmap(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int width() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Rect r0 = r1.getBounds()
            int r0 = r0.width()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.meqNT7.pKh8V0.eQxOM4.width():int");
    }
}
