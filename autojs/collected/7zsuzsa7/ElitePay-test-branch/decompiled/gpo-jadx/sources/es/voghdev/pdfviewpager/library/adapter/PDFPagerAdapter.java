package es.voghdev.pdfviewpager.library.adapter;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.lang.ref.WeakReference;
import uk.co.senab.photoview.PhotoViewAttacher;

/* JADX INFO: loaded from: classes2.dex */
public class PDFPagerAdapter extends BasePDFPagerAdapter implements PhotoViewAttacher.OnMatrixChangedListener {
    private static final float DEFAULT_SCALE = 1.0f;
    SparseArray<WeakReference<PhotoViewAttacher>> attachers;
    View.OnClickListener pageClickListener;
    PdfScale scale;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public PDFPagerAdapter(android.content.Context r2, java.lang.String r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            es.voghdev.pdfviewpager.library.adapter.PdfScale r2 = new es.voghdev.pdfviewpager.library.adapter.PdfScale
            r2.<init>()
            r1.scale = r2
            es.voghdev.pdfviewpager.library.util.EmptyClickListener r2 = new es.voghdev.pdfviewpager.library.util.EmptyClickListener
            r2.<init>()
            r1.pageClickListener = r2
            android.util.SparseArray r2 = new android.util.SparseArray
            r2.<init>()
            r1.attachers = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter.<init>(android.content.Context, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // es.voghdev.pdfviewpager.library.adapter.BasePDFPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public java.lang.Object instantiateItem(android.view.ViewGroup r10, int r11) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.LayoutInflater r0 = r9.inflater
            int r1 = es.voghdev.pdfviewpager.library.R.layout.view_pdf_page
            r2 = 0
            android.view.View r0 = r0.inflate(r1, r10, r2)
            int r1 = es.voghdev.pdfviewpager.library.R.id.imageView
            android.view.View r1 = r0.findViewById(r1)
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            android.graphics.pdf.PdfRenderer r3 = r9.renderer
            if (r3 == 0) goto L6f
            int r3 = r9.getCount()
            if (r3 >= r11) goto L21
            goto L6f
        L21:
            android.graphics.pdf.PdfRenderer r3 = r9.renderer
            android.graphics.pdf.PdfRenderer$Page r3 = r9.getPDFPage(r3, r11)
            es.voghdev.pdfviewpager.library.adapter.BitmapContainer r4 = r9.bitmapContainer
            android.graphics.Bitmap r4 = r4.get(r11)
            r5 = 0
            r6 = 1
            r3.render(r4, r5, r5, r6)
            r3.close()
            uk.co.senab.photoview.PhotoViewAttacher r3 = new uk.co.senab.photoview.PhotoViewAttacher
            r3.<init>(r1)
            es.voghdev.pdfviewpager.library.adapter.PdfScale r5 = r9.scale
            float r5 = r5.getScale()
            es.voghdev.pdfviewpager.library.adapter.PdfScale r7 = r9.scale
            float r7 = r7.getCenterX()
            es.voghdev.pdfviewpager.library.adapter.PdfScale r8 = r9.scale
            float r8 = r8.getCenterY()
            r3.setScale(r5, r7, r8, r6)
            r3.setOnMatrixChangeListener(r9)
            android.util.SparseArray<java.lang.ref.WeakReference<uk.co.senab.photoview.PhotoViewAttacher>> r5 = r9.attachers
            java.lang.ref.WeakReference r6 = new java.lang.ref.WeakReference
            r6.<init>(r3)
            r5.put(r11, r6)
            r1.setImageBitmap(r4)
            es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter$1 r11 = new es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter$1
            r11.<init>(r9)
            r3.setOnPhotoTapListener(r11)
            r3.update()
            androidx.viewpager.widget.ViewPager r10 = (androidx.viewpager.widget.ViewPager) r10
            r10.addView(r0, r2)
        L6f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter.instantiateItem(android.view.ViewGroup, int):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // es.voghdev.pdfviewpager.library.adapter.BasePDFPagerAdapter
    public void close() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.close()
            android.util.SparseArray<java.lang.ref.WeakReference<uk.co.senab.photoview.PhotoViewAttacher>> r0 = r1.attachers
            if (r0 == 0) goto L12
            r0.clear()
            r0 = 0
            r1.attachers = r0
        L12:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter.close():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // uk.co.senab.photoview.PhotoViewAttacher.OnMatrixChangedListener
    public void onMatrixChanged(android.graphics.RectF r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            es.voghdev.pdfviewpager.library.adapter.PdfScale r2 = r1.scale
            r2.getScale()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter.onMatrixChanged(android.graphics.RectF):void");
    }

    public static class Builder {
        float centerX;
        float centerY;
        Context context;
        int offScreenSize;
        View.OnClickListener pageClickListener;
        String pdfPath;
        float renderQuality;
        float scale;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public Builder(android.content.Context r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                java.lang.String r0 = ""
                r1.pdfPath = r0
                r0 = 1065353216(0x3f800000, float:1.0)
                r1.scale = r0
                r0 = 0
                r1.centerX = r0
                r1.centerY = r0
                r0 = 1
                r1.offScreenSize = r0
                r0 = 1073741824(0x40000000, float:2.0)
                r1.renderQuality = r0
                es.voghdev.pdfviewpager.library.util.EmptyClickListener r0 = new es.voghdev.pdfviewpager.library.util.EmptyClickListener
                r0.<init>()
                r1.pageClickListener = r0
                r1.context = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter.Builder.<init>(android.content.Context):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter.Builder setScale(float r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.scale = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter.Builder.setScale(float):es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter.Builder setScale(es.voghdev.pdfviewpager.library.adapter.PdfScale r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                float r0 = r2.getScale()
                r1.scale = r0
                float r0 = r2.getCenterX()
                r1.centerX = r0
                float r2 = r2.getCenterY()
                r1.centerY = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter.Builder.setScale(es.voghdev.pdfviewpager.library.adapter.PdfScale):es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter.Builder setCenterX(float r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.centerX = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter.Builder.setCenterX(float):es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter.Builder setCenterY(float r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.centerY = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter.Builder.setCenterY(float):es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter.Builder setRenderQuality(float r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.renderQuality = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter.Builder.setRenderQuality(float):es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter.Builder setOffScreenSize(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.offScreenSize = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter.Builder.setOffScreenSize(int):es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter.Builder setPdfPath(java.lang.String r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.pdfPath = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter.Builder.setPdfPath(java.lang.String):es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter.Builder setOnPageClickListener(android.view.View.OnClickListener r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r2 == 0) goto L9
                r1.pageClickListener = r2
            L9:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter.Builder.setOnPageClickListener(android.view.View$OnClickListener):es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter create() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter r0 = new es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter
                android.content.Context r1 = r3.context
                java.lang.String r2 = r3.pdfPath
                r0.<init>(r1, r2)
                es.voghdev.pdfviewpager.library.adapter.PdfScale r1 = r0.scale
                float r2 = r3.scale
                r1.setScale(r2)
                es.voghdev.pdfviewpager.library.adapter.PdfScale r1 = r0.scale
                float r2 = r3.centerX
                r1.setCenterX(r2)
                es.voghdev.pdfviewpager.library.adapter.PdfScale r1 = r0.scale
                float r2 = r3.centerY
                r1.setCenterY(r2)
                int r1 = r3.offScreenSize
                r0.offScreenSize = r1
                float r1 = r3.renderQuality
                r0.renderQuality = r1
                android.view.View$OnClickListener r1 = r3.pageClickListener
                r0.pageClickListener = r1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter.Builder.create():es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter");
        }
    }
}
