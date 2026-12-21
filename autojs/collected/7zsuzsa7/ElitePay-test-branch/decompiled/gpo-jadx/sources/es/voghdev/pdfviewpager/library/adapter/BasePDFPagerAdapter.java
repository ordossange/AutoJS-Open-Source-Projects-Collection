package es.voghdev.pdfviewpager.library.adapter;

import android.content.Context;
import android.graphics.pdf.PdfRenderer;
import android.view.LayoutInflater;
import androidx.viewpager.widget.PagerAdapter;

/* JADX INFO: loaded from: classes2.dex */
public class BasePDFPagerAdapter extends PagerAdapter {
    protected static final int DEFAULT_OFFSCREENSIZE = 1;
    protected static final float DEFAULT_QUALITY = 2.0f;
    protected static final int FIRST_PAGE = 0;
    BitmapContainer bitmapContainer;
    Context context;
    LayoutInflater inflater;
    protected int offScreenSize;
    String pdfPath;
    protected float renderQuality;
    PdfRenderer renderer;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(android.view.ViewGroup r2, int r3, java.lang.Object r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.adapter.BasePDFPagerAdapter.destroyItem(android.view.ViewGroup, int, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public BasePDFPagerAdapter(android.content.Context r2, java.lang.String r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.pdfPath = r3
            r1.context = r2
            r2 = 1073741824(0x40000000, float:2.0)
            r1.renderQuality = r2
            r2 = 1
            r1.offScreenSize = r2
            r1.init()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.adapter.BasePDFPagerAdapter.<init>(android.content.Context, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public BasePDFPagerAdapter(android.content.Context r2, java.lang.String r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.pdfPath = r3
            r1.context = r2
            r2 = 1073741824(0x40000000, float:2.0)
            r1.renderQuality = r2
            r1.offScreenSize = r4
            r1.init()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.adapter.BasePDFPagerAdapter.<init>(android.content.Context, java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void init() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.pdf.PdfRenderer r0 = new android.graphics.pdf.PdfRenderer     // Catch: java.io.IOException -> L2e
            java.lang.String r1 = r2.pdfPath     // Catch: java.io.IOException -> L2e
            android.os.ParcelFileDescriptor r1 = r2.getSeekableFileDescriptor(r1)     // Catch: java.io.IOException -> L2e
            r0.<init>(r1)     // Catch: java.io.IOException -> L2e
            r2.renderer = r0     // Catch: java.io.IOException -> L2e
            android.content.Context r0 = r2.context     // Catch: java.io.IOException -> L2e
            java.lang.String r1 = "layout_inflater"
            java.lang.Object r0 = r0.getSystemService(r1)     // Catch: java.io.IOException -> L2e
            android.view.LayoutInflater r0 = (android.view.LayoutInflater) r0     // Catch: java.io.IOException -> L2e
            r2.inflater = r0     // Catch: java.io.IOException -> L2e
            android.graphics.pdf.PdfRenderer r0 = r2.renderer     // Catch: java.io.IOException -> L2e
            float r1 = r2.renderQuality     // Catch: java.io.IOException -> L2e
            es.voghdev.pdfviewpager.library.adapter.PdfRendererParams r0 = r2.extractPdfParamsFromFirstPage(r0, r1)     // Catch: java.io.IOException -> L2e
            es.voghdev.pdfviewpager.library.adapter.SimpleBitmapPool r1 = new es.voghdev.pdfviewpager.library.adapter.SimpleBitmapPool     // Catch: java.io.IOException -> L2e
            r1.<init>(r0)     // Catch: java.io.IOException -> L2e
            r2.bitmapContainer = r1     // Catch: java.io.IOException -> L2e
            goto L32
        L2e:
            r0 = move-exception
            r0.printStackTrace()
        L32:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.adapter.BasePDFPagerAdapter.init():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private es.voghdev.pdfviewpager.library.adapter.PdfRendererParams extractPdfParamsFromFirstPage(android.graphics.pdf.PdfRenderer r3, float r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            android.graphics.pdf.PdfRenderer$Page r3 = r2.getPDFPage(r3, r0)
            es.voghdev.pdfviewpager.library.adapter.PdfRendererParams r0 = new es.voghdev.pdfviewpager.library.adapter.PdfRendererParams
            r0.<init>()
            r0.setRenderQuality(r4)
            int r1 = r2.offScreenSize
            r0.setOffScreenSize(r1)
            int r1 = r3.getWidth()
            float r1 = (float) r1
            float r1 = r1 * r4
            int r1 = (int) r1
            r0.setWidth(r1)
            int r1 = r3.getHeight()
            float r1 = (float) r1
            float r1 = r1 * r4
            int r4 = (int) r1
            r0.setHeight(r4)
            r3.close()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.adapter.BasePDFPagerAdapter.extractPdfParamsFromFirstPage(android.graphics.pdf.PdfRenderer, float):es.voghdev.pdfviewpager.library.adapter.PdfRendererParams");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected android.os.ParcelFileDescriptor getSeekableFileDescriptor(java.lang.String r4) throws java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.File r0 = new java.io.File
            r0.<init>(r4)
            boolean r1 = r0.exists()
            r2 = 268435456(0x10000000, float:2.524355E-29)
            if (r1 == 0) goto L17
            android.os.ParcelFileDescriptor r4 = android.os.ParcelFileDescriptor.open(r0, r2)
            return r4
        L17:
            boolean r0 = r3.isAnAsset(r4)
            if (r0 == 0) goto L2d
            java.io.File r0 = new java.io.File
            android.content.Context r1 = r3.context
            java.io.File r1 = r1.getCacheDir()
            r0.<init>(r1, r4)
            android.os.ParcelFileDescriptor r4 = android.os.ParcelFileDescriptor.open(r0, r2)
            goto L4f
        L2d:
            java.lang.String r0 = "file://%s"
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r4 = java.lang.String.format(r0, r4)
            java.net.URI r4 = java.net.URI.create(r4)
            android.content.Context r0 = r3.context
            android.content.ContentResolver r0 = r0.getContentResolver()
            java.lang.String r4 = r4.toString()
            android.net.Uri r4 = android.net.Uri.parse(r4)
            java.lang.String r1 = "rw"
            android.os.ParcelFileDescriptor r4 = r0.openFileDescriptor(r4, r1)
        L4f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.adapter.BasePDFPagerAdapter.getSeekableFileDescriptor(java.lang.String):android.os.ParcelFileDescriptor");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isAnAsset(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "/"
            boolean r2 = r2.startsWith(r0)
            r2 = r2 ^ 1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.adapter.BasePDFPagerAdapter.isAnAsset(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.viewpager.widget.PagerAdapter
    public java.lang.Object instantiateItem(android.view.ViewGroup r7, int r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.LayoutInflater r0 = r6.inflater
            int r1 = es.voghdev.pdfviewpager.library.R.layout.view_pdf_page
            r2 = 0
            android.view.View r0 = r0.inflate(r1, r7, r2)
            int r1 = es.voghdev.pdfviewpager.library.R.id.imageView
            android.view.View r1 = r0.findViewById(r1)
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            android.graphics.pdf.PdfRenderer r3 = r6.renderer
            if (r3 == 0) goto L3d
            int r3 = r6.getCount()
            if (r3 >= r8) goto L21
            goto L3d
        L21:
            android.graphics.pdf.PdfRenderer r3 = r6.renderer
            android.graphics.pdf.PdfRenderer$Page r3 = r6.getPDFPage(r3, r8)
            es.voghdev.pdfviewpager.library.adapter.BitmapContainer r4 = r6.bitmapContainer
            android.graphics.Bitmap r8 = r4.get(r8)
            r4 = 1
            r5 = 0
            r3.render(r8, r5, r5, r4)
            r3.close()
            r1.setImageBitmap(r8)
            androidx.viewpager.widget.ViewPager r7 = (androidx.viewpager.widget.ViewPager) r7
            r7.addView(r0, r2)
        L3d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.adapter.BasePDFPagerAdapter.instantiateItem(android.view.ViewGroup, int):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected android.graphics.pdf.PdfRenderer.Page getPDFPage(android.graphics.pdf.PdfRenderer r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.pdf.PdfRenderer$Page r2 = r2.openPage(r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.adapter.BasePDFPagerAdapter.getPDFPage(android.graphics.pdf.PdfRenderer, int):android.graphics.pdf.PdfRenderer$Page");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void close() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.releaseAllBitmaps()
            android.graphics.pdf.PdfRenderer r0 = r1.renderer
            if (r0 == 0) goto Lf
            r0.close()
        Lf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.adapter.BasePDFPagerAdapter.close():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void releaseAllBitmaps() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            es.voghdev.pdfviewpager.library.adapter.BitmapContainer r0 = r1.bitmapContainer
            if (r0 == 0) goto Lc
            r0.clear()
        Lc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.adapter.BasePDFPagerAdapter.releaseAllBitmaps():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.pdf.PdfRenderer r0 = r1.renderer
            if (r0 == 0) goto Le
            int r0 = r0.getPageCount()
            goto Lf
        Le:
            r0 = 0
        Lf:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.adapter.BasePDFPagerAdapter.getCount():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(android.view.View r2, java.lang.Object r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r3 = (android.view.View) r3
            if (r2 != r3) goto Lb
            r2 = 1
            goto Lc
        Lb:
            r2 = 0
        Lc:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.adapter.BasePDFPagerAdapter.isViewFromObject(android.view.View, java.lang.Object):boolean");
    }
}
