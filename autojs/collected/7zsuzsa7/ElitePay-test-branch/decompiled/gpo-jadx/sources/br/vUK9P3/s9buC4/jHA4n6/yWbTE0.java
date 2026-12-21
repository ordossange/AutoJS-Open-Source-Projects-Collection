package br.vUK9P3.s9buC4.jHA4n6;

import android.text.TextWatcher;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import ucu082.tv5zP4.jH2Jx5;

/* JADX INFO: compiled from: MaskedEditText.java */
/* JADX INFO: loaded from: classes.dex */
public class yWbTE0 extends AppCompatEditText implements TextWatcher {
    public static final String SPACE = jH2Jx5.s7Rg00("nnt");
    private String allowedChars;
    private char charRepresentation;
    private String deniedChars;
    private boolean editingAfter;
    private boolean editingBefore;
    private boolean editingOnChanged;
    private View.OnFocusChangeListener focusChangeListener;
    private boolean ignore;
    private boolean initialized;
    private boolean keepHint;
    private int lastValidMaskPosition;
    private String mask;
    private int[] maskToRaw;
    protected int maxRawLength;
    private kfG7f9 rawText;
    private int[] rawToMask;
    private int selection;
    private boolean selectionChanged;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ android.view.View.OnFocusChangeListener access$000(br.vUK9P3.s9buC4.jHA4n6.yWbTE0 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View$OnFocusChangeListener r1 = r1.focusChangeListener
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.access$000(br.vUK9P3.s9buC4.jHA4n6.yWbTE0):android.view.View$OnFocusChangeListener");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ boolean access$102(br.vUK9P3.s9buC4.jHA4n6.yWbTE0 r1, boolean r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.selectionChanged = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.access$102(br.vUK9P3.s9buC4.jHA4n6.yWbTE0, boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$200(br.vUK9P3.s9buC4.jHA4n6.yWbTE0 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1.qZCdl2()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.access$200(br.vUK9P3.s9buC4.jHA4n6.yWbTE0):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public yWbTE0(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            r1.init()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public yWbTE0(android.content.Context r2, android.util.AttributeSet r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            r1.init()
            int[] r0 = br.vUK9P3.s9buC4.jHA4n6.R.styleable.MaskedEditText
            android.content.res.TypedArray r2 = r2.obtainStyledAttributes(r3, r0)
            int r3 = br.vUK9P3.s9buC4.jHA4n6.R.styleable.MaskedEditText_mask
            java.lang.String r3 = r2.getString(r3)
            r1.mask = r3
            int r3 = br.vUK9P3.s9buC4.jHA4n6.R.styleable.MaskedEditText_allowed_chars
            java.lang.String r3 = r2.getString(r3)
            r1.allowedChars = r3
            int r3 = br.vUK9P3.s9buC4.jHA4n6.R.styleable.MaskedEditText_denied_chars
            java.lang.String r3 = r2.getString(r3)
            r1.deniedChars = r3
            int r3 = br.vUK9P3.s9buC4.jHA4n6.R.styleable.MaskedEditText_char_representation
            java.lang.String r3 = r2.getString(r3)
            r0 = 0
            if (r3 != 0) goto L37
            r3 = 35
            r1.charRepresentation = r3
            goto L3d
        L37:
            char r3 = r3.charAt(r0)
            r1.charRepresentation = r3
        L3d:
            int r3 = br.vUK9P3.s9buC4.jHA4n6.R.styleable.MaskedEditText_keep_hint
            boolean r3 = r2.getBoolean(r3, r0)
            r1.keepHint = r3
            r1.cleanUp()
            br.vUK9P3.s9buC4.jHA4n6.yWbTE0$1 r3 = new br.vUK9P3.s9buC4.jHA4n6.yWbTE0$1
            r3.<init>(r1)
            r1.setOnEditorActionListener(r3)
            r2.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.widget.TextView, android.view.View
    public android.os.Parcelable onSaveInstanceState() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Parcelable r0 = super.onSaveInstanceState()
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r2 = "nn9"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.putParcelable(r2, r0)
            java.lang.String r0 = "nnr"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r2 = r3.getRawText()
            r1.putString(r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.onSaveInstanceState():android.os.Parcelable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(android.os.Parcelable r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Bundle r3 = (android.os.Bundle) r3
            java.lang.String r0 = "nnE"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            android.os.Parcelable r0 = r3.getParcelable(r0)
            super.onRestoreInstanceState(r0)
            java.lang.String r0 = "nnA"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r3 = r3.getString(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "nn6"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "nn5"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            android.util.Log.d(r1, r0)
            r2.setText(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.onRestoreInstanceState(android.os.Parcelable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.widget.EditText, android.widget.TextView
    public void setText(java.lang.CharSequence r2, android.widget.TextView.BufferType r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.setText(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.setText(java.lang.CharSequence, android.widget.TextView$BufferType):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View
    public void setOnFocusChangeListener(android.view.View.OnFocusChangeListener r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.focusChangeListener = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.setOnFocusChangeListener(android.view.View$OnFocusChangeListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void cleanUp() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r3.initialized = r0
            r3.eqsyw7()
            br.vUK9P3.s9buC4.jHA4n6.kfG7f9 r1 = new br.vUK9P3.s9buC4.jHA4n6.kfG7f9
            r1.<init>()
            r3.rawText = r1
            int[] r1 = r3.rawToMask
            r1 = r1[r0]
            r3.selection = r1
            r1 = 1
            r3.editingBefore = r1
            r3.editingOnChanged = r1
            r3.editingAfter = r1
            boolean r2 = r3.ae1aS7()
            if (r2 == 0) goto L35
            br.vUK9P3.s9buC4.jHA4n6.kfG7f9 r2 = r3.rawText
            int r2 = r2.length()
            if (r2 != 0) goto L35
            java.lang.CharSequence r2 = r3.ihMk95()
            r3.setText(r2)
            goto L3c
        L35:
            java.lang.String r2 = r3.d8ESp4()
            r3.setText(r2)
        L3c:
            r3.editingBefore = r0
            r3.editingOnChanged = r0
            r3.editingAfter = r0
            int[] r0 = r3.maskToRaw
            java.lang.String r2 = r3.mask
            int r2 = r2.length()
            int r2 = r2 - r1
            int r2 = r3.oz3XH8(r2)
            r0 = r0[r2]
            int r0 = r0 + r1
            r3.maxRawLength = r0
            int r0 = r3.w0NAx6()
            r3.lastValidMaskPosition = r0
            r3.initialized = r1
            br.vUK9P3.s9buC4.jHA4n6.yWbTE0$2 r0 = new br.vUK9P3.s9buC4.jHA4n6.yWbTE0$2
            r0.<init>(r3)
            super.setOnFocusChangeListener(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.cleanUp():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int w0NAx6() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r3.maskToRaw
            int r0 = r0.length
            int r0 = r0 + (-1)
        La:
            if (r0 < 0) goto L17
            int[] r1 = r3.maskToRaw
            r1 = r1[r0]
            r2 = -1
            if (r1 == r2) goto L14
            return r0
        L14:
            int r0 = r0 + (-1)
            goto La
        L17:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "nn2"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.w0NAx6():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean ae1aS7() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.CharSequence r0 = r1.getHint()
            if (r0 == 0) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.ae1aS7():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public yWbTE0(android.content.Context r2, android.util.AttributeSet r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3, r4)
            r1.init()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setMask(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mask = r2
            r1.cleanUp()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.setMask(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String getMask() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r1.mask
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.getMask():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String getRawText() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            br.vUK9P3.s9buC4.jHA4n6.kfG7f9 r0 = r1.rawText
            java.lang.String r0 = r0.getText()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.getRawText():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setCharRepresentation(char r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.charRepresentation = r2
            r1.cleanUp()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.setCharRepresentation(char):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public char getCharRepresentation() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            char r0 = r1.charRepresentation
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.getCharRepresentation():char");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void eqsyw7() {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r7.mask
            int r0 = r0.length()
            int[] r0 = new int[r0]
            java.lang.String r1 = r7.mask
            int r1 = r1.length()
            int[] r1 = new int[r1]
            r7.maskToRaw = r1
            java.lang.String r1 = "nnT"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r2 = 0
            r3 = r2
            r4 = r3
        L20:
            java.lang.String r5 = r7.mask
            int r5 = r5.length()
            if (r3 >= r5) goto L52
            java.lang.String r5 = r7.mask
            char r5 = r5.charAt(r3)
            char r6 = r7.charRepresentation
            if (r5 != r6) goto L3c
            r0[r4] = r3
            int[] r5 = r7.maskToRaw
            int r6 = r4 + 1
            r5[r3] = r4
            r4 = r6
            goto L4f
        L3c:
            java.lang.String r5 = java.lang.Character.toString(r5)
            boolean r6 = r1.contains(r5)
            if (r6 != 0) goto L4a
            java.lang.String r1 = r1.concat(r5)
        L4a:
            int[] r5 = r7.maskToRaw
            r6 = -1
            r5[r3] = r6
        L4f:
            int r3 = r3 + 1
            goto L20
        L52:
            r3 = 32
            int r3 = r1.indexOf(r3)
            if (r3 >= 0) goto L71
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.StringBuilder r1 = r3.append(r1)
            java.lang.String r3 = "nnY"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r1 = r1.toString()
        L71:
            r1.toCharArray()
            int[] r1 = new int[r4]
            r7.rawToMask = r1
        L78:
            if (r2 >= r4) goto L83
            int[] r1 = r7.rawToMask
            r3 = r0[r2]
            r1[r2] = r3
            int r2 = r2 + 1
            goto L78
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.eqsyw7():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void init() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.addTextChangedListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.init():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.text.TextWatcher
    public void beforeTextChanged(java.lang.CharSequence r2, int r3, int r4, int r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r2 = r1.editingBefore
            if (r2 != 0) goto L34
            r2 = 1
            r1.editingBefore = r2
            int r0 = r1.lastValidMaskPosition
            if (r3 <= r0) goto L12
            r1.ignore = r2
        L12:
            if (r5 != 0) goto L19
            int r2 = r1.ecegQ8(r3)
            goto L1a
        L19:
            r2 = r3
        L1a:
            int r5 = r3 + r4
            br.vUK9P3.s9buC4.jHA4n6.qVuTc6 r2 = r1.eOzCI3(r2, r5)
            int r5 = r2.getStart()
            r0 = -1
            if (r5 == r0) goto L2c
            br.vUK9P3.s9buC4.jHA4n6.kfG7f9 r5 = r1.rawText
            r5.subtractFromString(r2)
        L2c:
            if (r4 <= 0) goto L34
            int r2 = r1.oz3XH8(r3)
            r1.selection = r2
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.beforeTextChanged(java.lang.CharSequence, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int ecegQ8(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 <= 0) goto L11
            int[] r0 = r2.maskToRaw
            r0 = r0[r3]
            r1 = -1
            if (r0 != r1) goto L11
            int r3 = r3 + (-1)
            goto L5
        L11:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.ecegQ8(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.widget.TextView, android.text.TextWatcher
    public void onTextChanged(java.lang.CharSequence r3, int r4, int r5, int r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r5 = r2.editingOnChanged
            if (r5 != 0) goto L4a
            boolean r5 = r2.editingBefore
            if (r5 == 0) goto L4a
            r5 = 1
            r2.editingOnChanged = r5
            boolean r0 = r2.ignore
            if (r0 == 0) goto L15
            return
        L15:
            if (r6 <= 0) goto L4a
            int[] r0 = r2.maskToRaw
            int r1 = r2.r7CnY6(r4)
            r0 = r0[r1]
            int r6 = r6 + r4
            java.lang.CharSequence r3 = r3.subSequence(r4, r6)
            java.lang.String r3 = r3.toString()
            br.vUK9P3.s9buC4.jHA4n6.kfG7f9 r4 = r2.rawText
            java.lang.String r3 = r2.clear(r3)
            int r6 = r2.maxRawLength
            int r3 = r4.addToString(r3, r0, r6)
            boolean r4 = r2.initialized
            if (r4 == 0) goto L4a
            int r0 = r0 + r3
            int[] r3 = r2.rawToMask
            int r4 = r3.length
            if (r0 >= r4) goto L41
            r3 = r3[r0]
            goto L44
        L41:
            int r3 = r2.lastValidMaskPosition
            int r3 = r3 + r5
        L44:
            int r3 = r2.r7CnY6(r3)
            r2.selection = r3
        L4a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.onTextChanged(java.lang.CharSequence, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.text.TextWatcher
    public void afterTextChanged(android.text.Editable r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r2 = r1.editingAfter
            if (r2 != 0) goto L45
            boolean r2 = r1.editingBefore
            if (r2 == 0) goto L45
            boolean r2 = r1.editingOnChanged
            if (r2 == 0) goto L45
            r2 = 1
            r1.editingAfter = r2
            boolean r2 = r1.ae1aS7()
            if (r2 == 0) goto L2e
            boolean r2 = r1.keepHint
            if (r2 != 0) goto L26
            br.vUK9P3.s9buC4.jHA4n6.kfG7f9 r2 = r1.rawText
            int r2 = r2.length()
            if (r2 != 0) goto L2e
        L26:
            java.lang.CharSequence r2 = r1.ihMk95()
            r1.setText(r2)
            goto L35
        L2e:
            java.lang.String r2 = r1.d8ESp4()
            r1.setText(r2)
        L35:
            r2 = 0
            r1.selectionChanged = r2
            int r0 = r1.selection
            r1.setSelection(r0)
            r1.editingBefore = r2
            r1.editingOnChanged = r2
            r1.editingAfter = r2
            r1.ignore = r2
        L45:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.afterTextChanged(android.text.Editable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isKeepHint() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.keepHint
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.isKeepHint():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setKeepHint(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.keepHint = r2
            java.lang.String r2 = r1.getRawText()
            r1.setText(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.setKeepHint(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.widget.TextView
    protected void onSelectionChanged(int r4, int r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.initialized
            if (r0 == 0) goto L67
            boolean r0 = r3.selectionChanged
            r1 = 1
            if (r0 != 0) goto L47
            int r4 = r3.pwXpu0(r4)
            int r5 = r3.pwXpu0(r5)
            android.text.Editable r0 = r3.getText()
            int r0 = r0.length()
            if (r4 <= r0) goto L28
            android.text.Editable r4 = r3.getText()
            int r4 = r4.length()
        L28:
            r0 = 0
            if (r4 >= 0) goto L2c
            r4 = r0
        L2c:
            android.text.Editable r2 = r3.getText()
            int r2 = r2.length()
            if (r5 <= r2) goto L3e
            android.text.Editable r5 = r3.getText()
            int r5 = r5.length()
        L3e:
            if (r5 >= 0) goto L41
            r5 = r0
        L41:
            r3.setSelection(r4, r5)
            r3.selectionChanged = r1
            goto L67
        L47:
            br.vUK9P3.s9buC4.jHA4n6.kfG7f9 r0 = r3.rawText
            int r0 = r0.length()
            int r0 = r0 - r1
            if (r4 <= r0) goto L67
            int r0 = r3.pwXpu0(r4)
            int r1 = r3.pwXpu0(r5)
            if (r0 < 0) goto L67
            android.text.Editable r2 = r3.getText()
            int r2 = r2.length()
            if (r1 >= r2) goto L67
            r3.setSelection(r0, r1)
        L67:
            super.onSelectionChanged(r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.onSelectionChanged(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int pwXpu0(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.qZCdl2()
            if (r2 <= r0) goto L10
            int r2 = r1.qZCdl2()
            return r2
        L10:
            int r2 = r1.r7CnY6(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.pwXpu0(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int r7CnY6(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.lastValidMaskPosition
            if (r4 >= r0) goto L13
            int[] r1 = r3.maskToRaw
            r1 = r1[r4]
            r2 = -1
            if (r1 != r2) goto L13
            int r4 = r4 + 1
            goto L5
        L13:
            if (r4 <= r0) goto L18
            int r0 = r0 + 1
            return r0
        L18:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.r7CnY6(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int oz3XH8(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 < 0) goto L17
            int[] r0 = r2.maskToRaw
            r0 = r0[r3]
            r1 = -1
            if (r0 != r1) goto L17
            int r3 = r3 + (-1)
            if (r3 >= 0) goto L5
            r3 = 0
            int r3 = r2.r7CnY6(r3)
        L17:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.oz3XH8(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int qZCdl2() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            br.vUK9P3.s9buC4.jHA4n6.kfG7f9 r0 = r2.rawText
            int r0 = r0.length()
            int r1 = r2.maxRawLength
            if (r0 != r1) goto L1e
            int[] r0 = r2.rawToMask
            br.vUK9P3.s9buC4.jHA4n6.kfG7f9 r1 = r2.rawText
            int r1 = r1.length()
            int r1 = r1 + (-1)
            r0 = r0[r1]
            int r0 = r0 + 1
            return r0
        L1e:
            int[] r0 = r2.rawToMask
            br.vUK9P3.s9buC4.jHA4n6.kfG7f9 r1 = r2.rawText
            int r1 = r1.length()
            r0 = r0[r1]
            int r0 = r2.r7CnY6(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.qZCdl2():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.String d8ESp4() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            br.vUK9P3.s9buC4.jHA4n6.kfG7f9 r0 = r5.rawText
            int r0 = r0.length()
            int[] r1 = r5.rawToMask
            int r2 = r1.length
            if (r0 >= r2) goto L19
            br.vUK9P3.s9buC4.jHA4n6.kfG7f9 r0 = r5.rawText
            int r0 = r0.length()
            r0 = r1[r0]
            goto L1f
        L19:
            java.lang.String r0 = r5.mask
            int r0 = r0.length()
        L1f:
            char[] r1 = new char[r0]
            r2 = 0
        L22:
            if (r2 >= r0) goto L3f
            int[] r3 = r5.maskToRaw
            r3 = r3[r2]
            r4 = -1
            if (r3 != r4) goto L34
            java.lang.String r3 = r5.mask
            char r3 = r3.charAt(r2)
            r1[r2] = r3
            goto L3c
        L34:
            br.vUK9P3.s9buC4.jHA4n6.kfG7f9 r4 = r5.rawText
            char r3 = r4.charAt(r3)
            r1[r2] = r3
        L3c:
            int r2 = r2 + 1
            goto L22
        L3f:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.d8ESp4():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.CharSequence ihMk95() {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.text.SpannableStringBuilder r0 = new android.text.SpannableStringBuilder
            r0.<init>()
            int[] r1 = r7.rawToMask
            r2 = 0
            r1 = r1[r2]
            r3 = r2
        L10:
            java.lang.String r4 = r7.mask
            int r4 = r4.length()
            if (r3 >= r4) goto L7a
            int[] r4 = r7.maskToRaw
            r4 = r4[r3]
            r5 = -1
            if (r4 == r5) goto L41
            br.vUK9P3.s9buC4.jHA4n6.kfG7f9 r5 = r7.rawText
            int r5 = r5.length()
            if (r4 >= r5) goto L31
            br.vUK9P3.s9buC4.jHA4n6.kfG7f9 r5 = r7.rawText
            char r4 = r5.charAt(r4)
            r0.append(r4)
            goto L4a
        L31:
            java.lang.CharSequence r4 = r7.getHint()
            int[] r5 = r7.maskToRaw
            r5 = r5[r3]
            char r4 = r4.charAt(r5)
            r0.append(r4)
            goto L4a
        L41:
            java.lang.String r4 = r7.mask
            char r4 = r4.charAt(r3)
            r0.append(r4)
        L4a:
            boolean r4 = r7.keepHint
            if (r4 == 0) goto L63
            br.vUK9P3.s9buC4.jHA4n6.kfG7f9 r4 = r7.rawText
            int r4 = r4.length()
            int[] r5 = r7.rawToMask
            int r6 = r5.length
            if (r4 >= r6) goto L63
            br.vUK9P3.s9buC4.jHA4n6.kfG7f9 r4 = r7.rawText
            int r4 = r4.length()
            r4 = r5[r4]
            if (r3 >= r4) goto L69
        L63:
            boolean r4 = r7.keepHint
            if (r4 != 0) goto L77
            if (r3 < r1) goto L77
        L69:
            android.text.style.ForegroundColorSpan r4 = new android.text.style.ForegroundColorSpan
            int r5 = r7.getCurrentHintTextColor()
            r4.<init>(r5)
            int r5 = r3 + 1
            r0.setSpan(r4, r3, r5, r2)
        L77:
            int r3 = r3 + 1
            goto L10
        L7a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.ihMk95():java.lang.CharSequence");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private br.vUK9P3.s9buC4.jHA4n6.qVuTc6 eOzCI3(int r5, int r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            br.vUK9P3.s9buC4.jHA4n6.qVuTc6 r0 = new br.vUK9P3.s9buC4.jHA4n6.qVuTc6
            r0.<init>()
            r1 = r5
        Lb:
            if (r1 > r6) goto L33
            java.lang.String r2 = r4.mask
            int r2 = r2.length()
            if (r1 >= r2) goto L33
            int[] r2 = r4.maskToRaw
            r2 = r2[r1]
            r3 = -1
            if (r2 == r3) goto L30
            int r2 = r0.getStart()
            if (r2 != r3) goto L29
            int[] r2 = r4.maskToRaw
            r2 = r2[r1]
            r0.setStart(r2)
        L29:
            int[] r2 = r4.maskToRaw
            r2 = r2[r1]
            r0.setEnd(r2)
        L30:
            int r1 = r1 + 1
            goto Lb
        L33:
            java.lang.String r1 = r4.mask
            int r1 = r1.length()
            if (r6 != r1) goto L44
            br.vUK9P3.s9buC4.jHA4n6.kfG7f9 r1 = r4.rawText
            int r1 = r1.length()
            r0.setEnd(r1)
        L44:
            int r1 = r0.getStart()
            int r2 = r0.getEnd()
            if (r1 != r2) goto L63
            if (r5 >= r6) goto L63
            int r5 = r0.getStart()
            int r5 = r5 + (-1)
            int r5 = r4.oz3XH8(r5)
            int r6 = r0.getStart()
            if (r5 >= r6) goto L63
            r0.setStart(r5)
        L63:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.eOzCI3(int, int):br.vUK9P3.s9buC4.jHA4n6.qVuTc6");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.String clear(java.lang.String r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r6.deniedChars
            r1 = 0
            if (r0 == 0) goto L25
            char[] r0 = r0.toCharArray()
            int r2 = r0.length
            r3 = r1
        L10:
            if (r3 >= r2) goto L25
            char r4 = r0[r3]
            java.lang.String r4 = java.lang.Character.toString(r4)
            java.lang.String r5 = "nnx"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            java.lang.String r7 = r7.replace(r4, r5)
            int r3 = r3 + 1
            goto L10
        L25:
            java.lang.String r0 = r6.allowedChars
            if (r0 == 0) goto L51
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r2 = r7.length()
            r0.<init>(r2)
            char[] r7 = r7.toCharArray()
            int r2 = r7.length
        L37:
            if (r1 >= r2) goto L4d
            char r3 = r7[r1]
            java.lang.String r4 = r6.allowedChars
            java.lang.String r5 = java.lang.String.valueOf(r3)
            boolean r4 = r4.contains(r5)
            if (r4 == 0) goto L4a
            r0.append(r3)
        L4a:
            int r1 = r1 + 1
            goto L37
        L4d:
            java.lang.String r7 = r0.toString()
        L51:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.yWbTE0.clear(java.lang.String):java.lang.String");
    }
}
