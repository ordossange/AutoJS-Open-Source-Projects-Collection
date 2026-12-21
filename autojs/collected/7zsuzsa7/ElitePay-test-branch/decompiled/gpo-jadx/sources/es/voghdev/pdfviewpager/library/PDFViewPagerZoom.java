package es.voghdev.pdfviewpager.library;

/* JADX INFO: loaded from: classes2.dex */
public class PDFViewPagerZoom extends PDFViewPager {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public PDFViewPagerZoom(android.content.Context r2, java.lang.String r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.PDFViewPagerZoom.<init>(android.content.Context, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public PDFViewPagerZoom(android.content.Context r2, android.util.AttributeSet r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.PDFViewPagerZoom.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // es.voghdev.pdfviewpager.library.PDFViewPager
    protected void initAdapter(android.content.Context r2, java.lang.String r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter$Builder r0 = new es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter$Builder
            r0.<init>(r2)
            es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter$Builder r2 = r0.setPdfPath(r3)
            int r3 = r1.getOffscreenPageLimit()
            es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter$Builder r2 = r2.setOffScreenSize(r3)
            es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter r2 = r2.create()
            r1.setAdapter(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.PDFViewPagerZoom.initAdapter(android.content.Context, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // es.voghdev.pdfviewpager.library.PDFViewPager
    protected void init(android.util.AttributeSet r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.isInEditMode()
            if (r0 == 0) goto L11
            int r5 = es.voghdev.pdfviewpager.library.R.drawable.flaticon_pdf_dummy
            r4.setBackgroundResource(r5)
            return
        L11:
            if (r5 == 0) goto L52
            android.content.Context r0 = r4.context
            int[] r1 = es.voghdev.pdfviewpager.library.R.styleable.PDFViewPager
            android.content.res.TypedArray r5 = r0.obtainStyledAttributes(r5, r1)
            int r0 = es.voghdev.pdfviewpager.library.R.styleable.PDFViewPager_assetFileName
            java.lang.String r0 = r5.getString(r0)
            int r1 = es.voghdev.pdfviewpager.library.R.styleable.PDFViewPager_scale
            r2 = 1065353216(0x3f800000, float:1.0)
            float r1 = r5.getFloat(r1, r2)
            if (r0 == 0) goto L4f
            int r2 = r0.length()
            if (r2 <= 0) goto L4f
            es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter$Builder r2 = new es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter$Builder
            android.content.Context r3 = r4.context
            r2.<init>(r3)
            es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter$Builder r0 = r2.setPdfPath(r0)
            es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter$Builder r0 = r0.setScale(r1)
            int r1 = r4.getOffscreenPageLimit()
            es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter$Builder r0 = r0.setOffScreenSize(r1)
            es.voghdev.pdfviewpager.library.adapter.PDFPagerAdapter r0 = r0.create()
            r4.setAdapter(r0)
        L4f:
            r5.recycle()
        L52:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.PDFViewPagerZoom.init(android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // es.voghdev.pdfviewpager.library.PDFViewPager, androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(android.view.MotionEvent r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r2 = super.onInterceptTouchEvent(r2)     // Catch: java.lang.IllegalArgumentException -> La
            return r2
        La:
            r2 = move-exception
            r2.printStackTrace()
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.PDFViewPagerZoom.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }
}
