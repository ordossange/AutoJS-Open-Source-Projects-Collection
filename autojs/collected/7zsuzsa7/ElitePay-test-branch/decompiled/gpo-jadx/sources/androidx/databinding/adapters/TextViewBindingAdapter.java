package androidx.databinding.adapters;

import android.text.Editable;

/* JADX INFO: loaded from: classes.dex */
public class TextViewBindingAdapter {
    public static final int DECIMAL = 5;
    public static final int INTEGER = 1;
    public static final int SIGNED = 3;
    private static final String TAG = "TextViewBindingAdapters";

    public interface AfterTextChanged {
        void afterTextChanged(Editable editable);
    }

    public interface BeforeTextChanged {
        void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3);
    }

    public interface OnTextChanged {
        void onTextChanged(CharSequence charSequence, int i, int i2, int i3);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public TextViewBindingAdapter() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setText(android.widget.TextView r2, java.lang.CharSequence r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.CharSequence r0 = r2.getText()
            if (r3 == r0) goto L29
            if (r3 != 0) goto L14
            int r1 = r0.length()
            if (r1 != 0) goto L14
            goto L29
        L14:
            boolean r1 = r3 instanceof android.text.Spanned
            if (r1 == 0) goto L1f
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L26
            return
        L1f:
            boolean r0 = haveContentsChanged(r3, r0)
            if (r0 != 0) goto L26
            return
        L26:
            r2.setText(r3)
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.setText(android.widget.TextView, java.lang.CharSequence):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String getTextString(android.widget.TextView r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.CharSequence r1 = r1.getText()
            java.lang.String r1 = r1.toString()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.getTextString(android.widget.TextView):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setAutoText(android.widget.TextView r3, boolean r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.text.method.KeyListener r0 = r3.getKeyListener()
            android.text.method.TextKeyListener$Capitalize r1 = android.text.method.TextKeyListener.Capitalize.NONE
            if (r0 == 0) goto L12
            int r0 = r0.getInputType()
            goto L13
        L12:
            r0 = 0
        L13:
            r2 = r0 & 4096(0x1000, float:5.74E-42)
            if (r2 == 0) goto L1a
            android.text.method.TextKeyListener$Capitalize r1 = android.text.method.TextKeyListener.Capitalize.CHARACTERS
            goto L27
        L1a:
            r2 = r0 & 8192(0x2000, float:1.148E-41)
            if (r2 == 0) goto L21
            android.text.method.TextKeyListener$Capitalize r1 = android.text.method.TextKeyListener.Capitalize.WORDS
            goto L27
        L21:
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L27
            android.text.method.TextKeyListener$Capitalize r1 = android.text.method.TextKeyListener.Capitalize.SENTENCES
        L27:
            android.text.method.TextKeyListener r4 = android.text.method.TextKeyListener.getInstance(r4, r1)
            r3.setKeyListener(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.setAutoText(android.widget.TextView, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setCapitalize(android.widget.TextView r2, android.text.method.TextKeyListener.Capitalize r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.text.method.KeyListener r0 = r2.getKeyListener()
            int r0 = r0.getInputType()
            r1 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 & r1
            if (r0 == 0) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            android.text.method.TextKeyListener r3 = android.text.method.TextKeyListener.getInstance(r0, r3)
            r2.setKeyListener(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.setCapitalize(android.widget.TextView, android.text.method.TextKeyListener$Capitalize):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setBufferType(android.widget.TextView r1, android.widget.TextView.BufferType r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.CharSequence r0 = r1.getText()
            r1.setText(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.setBufferType(android.widget.TextView, android.widget.TextView$BufferType):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setDigits(android.widget.TextView r1, java.lang.CharSequence r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L13
            java.lang.String r2 = r2.toString()
            android.text.method.DigitsKeyListener r2 = android.text.method.DigitsKeyListener.getInstance(r2)
            r1.setKeyListener(r2)
            goto L1f
        L13:
            android.text.method.KeyListener r2 = r1.getKeyListener()
            boolean r2 = r2 instanceof android.text.method.DigitsKeyListener
            if (r2 == 0) goto L1f
            r2 = 0
            r1.setKeyListener(r2)
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.setDigits(android.widget.TextView, java.lang.CharSequence):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setNumeric(android.widget.TextView r3, int r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r4 & 3
            r1 = 1
            r2 = 0
            if (r0 == 0) goto Ld
            r0 = r1
            goto Le
        Ld:
            r0 = r2
        Le:
            r4 = r4 & 5
            if (r4 == 0) goto L13
            goto L14
        L13:
            r1 = r2
        L14:
            android.text.method.DigitsKeyListener r4 = android.text.method.DigitsKeyListener.getInstance(r0, r1)
            r3.setKeyListener(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.setNumeric(android.widget.TextView, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setPhoneNumber(android.widget.TextView r1, boolean r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto Lf
            android.text.method.DialerKeyListener r2 = android.text.method.DialerKeyListener.getInstance()
            r1.setKeyListener(r2)
            goto L1b
        Lf:
            android.text.method.KeyListener r2 = r1.getKeyListener()
            boolean r2 = r2 instanceof android.text.method.DialerKeyListener
            if (r2 == 0) goto L1b
            r2 = 0
            r1.setKeyListener(r2)
        L1b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.setPhoneNumber(android.widget.TextView, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void setIntrinsicBounds(android.graphics.drawable.Drawable r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L13
            int r0 = r3.getIntrinsicWidth()
            int r1 = r3.getIntrinsicHeight()
            r2 = 0
            r3.setBounds(r2, r2, r0, r1)
        L13:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.setIntrinsicBounds(android.graphics.drawable.Drawable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setDrawableBottom(android.widget.TextView r4, android.graphics.drawable.Drawable r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            setIntrinsicBounds(r5)
            android.graphics.drawable.Drawable[] r0 = r4.getCompoundDrawables()
            r1 = 0
            r1 = r0[r1]
            r2 = 1
            r2 = r0[r2]
            r3 = 2
            r0 = r0[r3]
            r4.setCompoundDrawables(r1, r2, r0, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.setDrawableBottom(android.widget.TextView, android.graphics.drawable.Drawable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setDrawableLeft(android.widget.TextView r4, android.graphics.drawable.Drawable r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            setIntrinsicBounds(r5)
            android.graphics.drawable.Drawable[] r0 = r4.getCompoundDrawables()
            r1 = 1
            r1 = r0[r1]
            r2 = 2
            r2 = r0[r2]
            r3 = 3
            r0 = r0[r3]
            r4.setCompoundDrawables(r5, r1, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.setDrawableLeft(android.widget.TextView, android.graphics.drawable.Drawable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setDrawableRight(android.widget.TextView r4, android.graphics.drawable.Drawable r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            setIntrinsicBounds(r5)
            android.graphics.drawable.Drawable[] r0 = r4.getCompoundDrawables()
            r1 = 0
            r1 = r0[r1]
            r2 = 1
            r2 = r0[r2]
            r3 = 3
            r0 = r0[r3]
            r4.setCompoundDrawables(r1, r2, r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.setDrawableRight(android.widget.TextView, android.graphics.drawable.Drawable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setDrawableTop(android.widget.TextView r4, android.graphics.drawable.Drawable r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            setIntrinsicBounds(r5)
            android.graphics.drawable.Drawable[] r0 = r4.getCompoundDrawables()
            r1 = 0
            r1 = r0[r1]
            r2 = 2
            r2 = r0[r2]
            r3 = 3
            r0 = r0[r3]
            r4.setCompoundDrawables(r1, r5, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.setDrawableTop(android.widget.TextView, android.graphics.drawable.Drawable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setDrawableStart(android.widget.TextView r4, android.graphics.drawable.Drawable r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            setIntrinsicBounds(r5)
            android.graphics.drawable.Drawable[] r0 = r4.getCompoundDrawablesRelative()
            r1 = 1
            r1 = r0[r1]
            r2 = 2
            r2 = r0[r2]
            r3 = 3
            r0 = r0[r3]
            r4.setCompoundDrawablesRelative(r5, r1, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.setDrawableStart(android.widget.TextView, android.graphics.drawable.Drawable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setDrawableEnd(android.widget.TextView r4, android.graphics.drawable.Drawable r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            setIntrinsicBounds(r5)
            android.graphics.drawable.Drawable[] r0 = r4.getCompoundDrawablesRelative()
            r1 = 0
            r1 = r0[r1]
            r2 = 1
            r2 = r0[r2]
            r3 = 3
            r0 = r0[r3]
            r4.setCompoundDrawablesRelative(r1, r2, r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.setDrawableEnd(android.widget.TextView, android.graphics.drawable.Drawable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setImeActionLabel(android.widget.TextView r1, java.lang.CharSequence r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.getImeActionId()
            r1.setImeActionLabel(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.setImeActionLabel(android.widget.TextView, java.lang.CharSequence):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setImeActionLabel(android.widget.TextView r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.CharSequence r0 = r1.getImeActionLabel()
            r1.setImeActionLabel(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.setImeActionLabel(android.widget.TextView, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setInputMethod(android.widget.TextView r3, java.lang.CharSequence r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Could not create input method: "
            java.lang.String r1 = "TextViewBindingAdapters"
            java.lang.String r2 = r4.toString()     // Catch: java.lang.IllegalAccessException -> L1b java.lang.InstantiationException -> L2d java.lang.ClassNotFoundException -> L3f
            java.lang.Class r2 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r2)     // Catch: java.lang.IllegalAccessException -> L1b java.lang.InstantiationException -> L2d java.lang.ClassNotFoundException -> L3f
            java.lang.Object r2 = r2.newInstance()     // Catch: java.lang.IllegalAccessException -> L1b java.lang.InstantiationException -> L2d java.lang.ClassNotFoundException -> L3f
            android.text.method.KeyListener r2 = (android.text.method.KeyListener) r2     // Catch: java.lang.IllegalAccessException -> L1b java.lang.InstantiationException -> L2d java.lang.ClassNotFoundException -> L3f
            r3.setKeyListener(r2)     // Catch: java.lang.IllegalAccessException -> L1b java.lang.InstantiationException -> L2d java.lang.ClassNotFoundException -> L3f
            goto L50
        L1b:
            r3 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r0)
            java.lang.StringBuilder r4 = r2.append(r4)
            java.lang.String r4 = r4.toString()
            android.util.Log.e(r1, r4, r3)
            goto L50
        L2d:
            r3 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r0)
            java.lang.StringBuilder r4 = r2.append(r4)
            java.lang.String r4 = r4.toString()
            android.util.Log.e(r1, r4, r3)
            goto L50
        L3f:
            r3 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r0)
            java.lang.StringBuilder r4 = r2.append(r4)
            java.lang.String r4 = r4.toString()
            android.util.Log.e(r1, r4, r3)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.setInputMethod(android.widget.TextView, java.lang.CharSequence):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setLineSpacingExtra(android.widget.TextView r1, float r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.getLineSpacingMultiplier()
            r1.setLineSpacing(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.setLineSpacingExtra(android.widget.TextView, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setLineSpacingMultiplier(android.widget.TextView r1, float r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.getLineSpacingExtra()
            r1.setLineSpacing(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.setLineSpacingMultiplier(android.widget.TextView, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setMaxLength(android.widget.TextView r5, int r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.text.InputFilter[] r0 = r5.getFilters()
            r1 = 0
            if (r0 != 0) goto L17
            r0 = 1
            android.text.InputFilter[] r0 = new android.text.InputFilter[r0]
            android.text.InputFilter$LengthFilter r2 = new android.text.InputFilter$LengthFilter
            r2.<init>(r6)
            r0[r1] = r2
            goto L45
        L17:
            r2 = r1
        L18:
            int r3 = r0.length
            if (r2 >= r3) goto L34
            r3 = r0[r2]
            boolean r4 = r3 instanceof android.text.InputFilter.LengthFilter
            if (r4 == 0) goto L31
            android.text.InputFilter$LengthFilter r3 = (android.text.InputFilter.LengthFilter) r3
            int r1 = r3.getMax()
            if (r1 == r6) goto L45
            android.text.InputFilter$LengthFilter r1 = new android.text.InputFilter$LengthFilter
            r1.<init>(r6)
            r0[r2] = r1
            goto L45
        L31:
            int r2 = r2 + 1
            goto L18
        L34:
            int r2 = r0.length
            int r3 = r2 + 1
            android.text.InputFilter[] r3 = new android.text.InputFilter[r3]
            int r4 = r0.length
            java.lang.System.arraycopy(r0, r1, r3, r1, r4)
            android.text.InputFilter$LengthFilter r0 = new android.text.InputFilter$LengthFilter
            r0.<init>(r6)
            r3[r2] = r0
            r0 = r3
        L45:
            r5.setFilters(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.setMaxLength(android.widget.TextView, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setPassword(android.widget.TextView r1, boolean r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto Lf
            android.text.method.PasswordTransformationMethod r2 = android.text.method.PasswordTransformationMethod.getInstance()
            r1.setTransformationMethod(r2)
            goto L1b
        Lf:
            android.text.method.TransformationMethod r2 = r1.getTransformationMethod()
            boolean r2 = r2 instanceof android.text.method.PasswordTransformationMethod
            if (r2 == 0) goto L1b
            r2 = 0
            r1.setTransformationMethod(r2)
        L1b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.setPassword(android.widget.TextView, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setShadowColor(android.widget.TextView r3, int r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r3.getShadowDx()
            float r1 = r3.getShadowDy()
            float r2 = r3.getShadowRadius()
            r3.setShadowLayer(r2, r0, r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.setShadowColor(android.widget.TextView, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setShadowDx(android.widget.TextView r3, float r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.getShadowColor()
            float r1 = r3.getShadowDy()
            float r2 = r3.getShadowRadius()
            r3.setShadowLayer(r2, r4, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.setShadowDx(android.widget.TextView, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setShadowDy(android.widget.TextView r3, float r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.getShadowColor()
            float r1 = r3.getShadowDx()
            float r2 = r3.getShadowRadius()
            r3.setShadowLayer(r2, r1, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.setShadowDy(android.widget.TextView, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setShadowRadius(android.widget.TextView r3, float r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.getShadowColor()
            float r1 = r3.getShadowDx()
            float r2 = r3.getShadowDy()
            r3.setShadowLayer(r4, r1, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.setShadowRadius(android.widget.TextView, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setTextSize(android.widget.TextView r1, float r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.setTextSize(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.setTextSize(android.widget.TextView, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean haveContentsChanged(java.lang.CharSequence r6, java.lang.CharSequence r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = 1
            if (r6 != 0) goto Lb
            r2 = r1
            goto Lc
        Lb:
            r2 = r0
        Lc:
            if (r7 != 0) goto L10
            r3 = r1
            goto L11
        L10:
            r3 = r0
        L11:
            if (r2 == r3) goto L14
            return r1
        L14:
            if (r6 != 0) goto L17
            return r0
        L17:
            int r2 = r6.length()
            int r3 = r7.length()
            if (r2 == r3) goto L22
            return r1
        L22:
            r3 = r0
        L23:
            if (r3 >= r2) goto L33
            char r4 = r6.charAt(r3)
            char r5 = r7.charAt(r3)
            if (r4 == r5) goto L30
            return r1
        L30:
            int r3 = r3 + 1
            goto L23
        L33:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.haveContentsChanged(java.lang.CharSequence, java.lang.CharSequence):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setTextWatcher(android.widget.TextView r1, androidx.databinding.adapters.TextViewBindingAdapter.BeforeTextChanged r2, androidx.databinding.adapters.TextViewBindingAdapter.OnTextChanged r3, androidx.databinding.adapters.TextViewBindingAdapter.AfterTextChanged r4, androidx.databinding.InverseBindingListener r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 != 0) goto Lf
            if (r4 != 0) goto Lf
            if (r3 != 0) goto Lf
            if (r5 != 0) goto Lf
            r2 = 0
            goto L15
        Lf:
            androidx.databinding.adapters.TextViewBindingAdapter$1 r0 = new androidx.databinding.adapters.TextViewBindingAdapter$1
            r0.<init>(r2, r3, r5, r4)
            r2 = r0
        L15:
            int r3 = androidx.databinding.library.baseAdapters.R.id.textWatcher
            java.lang.Object r3 = androidx.databinding.adapters.ListenerUtil.trackListener(r1, r2, r3)
            android.text.TextWatcher r3 = (android.text.TextWatcher) r3
            if (r3 == 0) goto L22
            r1.removeTextChangedListener(r3)
        L22:
            if (r2 == 0) goto L27
            r1.addTextChangedListener(r2)
        L27:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.TextViewBindingAdapter.setTextWatcher(android.widget.TextView, androidx.databinding.adapters.TextViewBindingAdapter$BeforeTextChanged, androidx.databinding.adapters.TextViewBindingAdapter$OnTextChanged, androidx.databinding.adapters.TextViewBindingAdapter$AfterTextChanged, androidx.databinding.InverseBindingListener):void");
    }
}
