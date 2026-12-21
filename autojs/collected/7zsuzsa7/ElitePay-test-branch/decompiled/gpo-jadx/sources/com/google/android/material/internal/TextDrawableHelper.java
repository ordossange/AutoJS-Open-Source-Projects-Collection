package com.google.android.material.internal;

import android.text.TextPaint;
import com.google.android.material.resources.TextAppearance;
import com.google.android.material.resources.TextAppearanceFontCallback;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class TextDrawableHelper {
    private WeakReference<TextDrawableDelegate> delegate;
    private final TextAppearanceFontCallback fontCallback;
    private TextAppearance textAppearance;
    private final TextPaint textPaint;
    private float textWidth;
    private boolean textWidthDirty;

    public interface TextDrawableDelegate {
        int[] getState();

        boolean onStateChange(int[] iArr);

        void onTextSizeChange();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ boolean access$002(com.google.android.material.internal.TextDrawableHelper r1, boolean r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.textWidthDirty = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.TextDrawableHelper.access$002(com.google.android.material.internal.TextDrawableHelper, boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.lang.ref.WeakReference access$100(com.google.android.material.internal.TextDrawableHelper r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.ref.WeakReference<com.google.android.material.internal.TextDrawableHelper$TextDrawableDelegate> r1 = r1.delegate
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.TextDrawableHelper.access$100(com.google.android.material.internal.TextDrawableHelper):java.lang.ref.WeakReference");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public TextDrawableHelper(com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            android.text.TextPaint r0 = new android.text.TextPaint
            r1 = 1
            r0.<init>(r1)
            r2.textPaint = r0
            com.google.android.material.internal.TextDrawableHelper$1 r0 = new com.google.android.material.internal.TextDrawableHelper$1
            r0.<init>(r2)
            r2.fontCallback = r0
            r2.textWidthDirty = r1
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r1 = 0
            r0.<init>(r1)
            r2.delegate = r0
            r2.setDelegate(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.TextDrawableHelper.<init>(com.google.android.material.internal.TextDrawableHelper$TextDrawableDelegate):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setDelegate(com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r2)
            r1.delegate = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.TextDrawableHelper.setDelegate(com.google.android.material.internal.TextDrawableHelper$TextDrawableDelegate):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.text.TextPaint getTextPaint() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.text.TextPaint r0 = r1.textPaint
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.TextDrawableHelper.getTextPaint():android.text.TextPaint");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextWidthDirty(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.textWidthDirty = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.TextDrawableHelper.setTextWidthDirty(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isTextWidthDirty() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.textWidthDirty
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.TextDrawableHelper.isTextWidthDirty():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getTextWidth(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.textWidthDirty
            if (r0 != 0) goto Lc
            float r2 = r1.textWidth
            return r2
        Lc:
            float r2 = r1.calculateTextWidth(r2)
            r1.textWidth = r2
            r0 = 0
            r1.textWidthDirty = r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.TextDrawableHelper.getTextWidth(java.lang.String):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private float calculateTextWidth(java.lang.CharSequence r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 != 0) goto L9
            r4 = 0
            return r4
        L9:
            android.text.TextPaint r0 = r3.textPaint
            r1 = 0
            int r2 = r4.length()
            float r4 = r0.measureText(r4, r1, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.TextDrawableHelper.calculateTextWidth(java.lang.CharSequence):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.android.material.resources.TextAppearance getTextAppearance() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.resources.TextAppearance r0 = r1.textAppearance
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.TextDrawableHelper.getTextAppearance():com.google.android.material.resources.TextAppearance");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextAppearance(com.google.android.material.resources.TextAppearance r3, android.content.Context r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.resources.TextAppearance r0 = r2.textAppearance
            if (r0 == r3) goto L44
            r2.textAppearance = r3
            if (r3 == 0) goto L30
            android.text.TextPaint r0 = r2.textPaint
            com.google.android.material.resources.TextAppearanceFontCallback r1 = r2.fontCallback
            r3.updateMeasureState(r4, r0, r1)
            java.lang.ref.WeakReference<com.google.android.material.internal.TextDrawableHelper$TextDrawableDelegate> r0 = r2.delegate
            java.lang.Object r0 = r0.get()
            com.google.android.material.internal.TextDrawableHelper$TextDrawableDelegate r0 = (com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate) r0
            if (r0 == 0) goto L26
            android.text.TextPaint r1 = r2.textPaint
            int[] r0 = r0.getState()
            r1.drawableState = r0
        L26:
            android.text.TextPaint r0 = r2.textPaint
            com.google.android.material.resources.TextAppearanceFontCallback r1 = r2.fontCallback
            r3.updateDrawState(r4, r0, r1)
            r3 = 1
            r2.textWidthDirty = r3
        L30:
            java.lang.ref.WeakReference<com.google.android.material.internal.TextDrawableHelper$TextDrawableDelegate> r3 = r2.delegate
            java.lang.Object r3 = r3.get()
            com.google.android.material.internal.TextDrawableHelper$TextDrawableDelegate r3 = (com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate) r3
            if (r3 == 0) goto L44
            r3.onTextSizeChange()
            int[] r4 = r3.getState()
            r3.onStateChange(r4)
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.TextDrawableHelper.setTextAppearance(com.google.android.material.resources.TextAppearance, android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void updateTextPaintDrawState(android.content.Context r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.material.resources.TextAppearance r0 = r3.textAppearance
            android.text.TextPaint r1 = r3.textPaint
            com.google.android.material.resources.TextAppearanceFontCallback r2 = r3.fontCallback
            r0.updateDrawState(r4, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.TextDrawableHelper.updateTextPaintDrawState(android.content.Context):void");
    }
}
