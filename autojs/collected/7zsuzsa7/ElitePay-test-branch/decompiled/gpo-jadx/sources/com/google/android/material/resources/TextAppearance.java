package com.google.android.material.resources;

import android.content.res.ColorStateList;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public class TextAppearance {
    private static final String TAG = "TextAppearance";
    private static final int TYPEFACE_MONOSPACE = 3;
    private static final int TYPEFACE_SANS = 1;
    private static final int TYPEFACE_SERIF = 2;
    private Typeface font;
    public final String fontFamily;
    private final int fontFamilyResourceId;
    private boolean fontResolved;
    public final boolean hasLetterSpacing;
    public final float letterSpacing;
    public final ColorStateList shadowColor;
    public final float shadowDx;
    public final float shadowDy;
    public final float shadowRadius;
    public final boolean textAllCaps;
    private ColorStateList textColor;
    public final ColorStateList textColorHint;
    public final ColorStateList textColorLink;
    private float textSize;
    public final int textStyle;
    public final int typeface;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ android.graphics.Typeface access$000(com.google.android.material.resources.TextAppearance r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Typeface r1 = r1.font
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.resources.TextAppearance.access$000(com.google.android.material.resources.TextAppearance):android.graphics.Typeface");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ android.graphics.Typeface access$002(com.google.android.material.resources.TextAppearance r1, android.graphics.Typeface r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.font = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.resources.TextAppearance.access$002(com.google.android.material.resources.TextAppearance, android.graphics.Typeface):android.graphics.Typeface");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ boolean access$102(com.google.android.material.resources.TextAppearance r1, boolean r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.fontResolved = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.resources.TextAppearance.access$102(com.google.android.material.resources.TextAppearance, boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public TextAppearance(android.content.Context r6, int r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5.<init>()
            r0 = 0
            r5.fontResolved = r0
            int[] r1 = com.google.android.material.R.styleable.TextAppearance
            android.content.res.TypedArray r1 = r6.obtainStyledAttributes(r7, r1)
            int r2 = com.google.android.material.R.styleable.TextAppearance_android_textSize
            r3 = 0
            float r2 = r1.getDimension(r2, r3)
            r5.setTextSize(r2)
            int r2 = com.google.android.material.R.styleable.TextAppearance_android_textColor
            android.content.res.ColorStateList r2 = com.google.android.material.resources.MaterialResources.getColorStateList(r6, r1, r2)
            r5.setTextColor(r2)
            int r2 = com.google.android.material.R.styleable.TextAppearance_android_textColorHint
            android.content.res.ColorStateList r2 = com.google.android.material.resources.MaterialResources.getColorStateList(r6, r1, r2)
            r5.textColorHint = r2
            int r2 = com.google.android.material.R.styleable.TextAppearance_android_textColorLink
            android.content.res.ColorStateList r2 = com.google.android.material.resources.MaterialResources.getColorStateList(r6, r1, r2)
            r5.textColorLink = r2
            int r2 = com.google.android.material.R.styleable.TextAppearance_android_textStyle
            int r2 = r1.getInt(r2, r0)
            r5.textStyle = r2
            int r2 = com.google.android.material.R.styleable.TextAppearance_android_typeface
            r4 = 1
            int r2 = r1.getInt(r2, r4)
            r5.typeface = r2
            int r2 = com.google.android.material.R.styleable.TextAppearance_fontFamily
            int r4 = com.google.android.material.R.styleable.TextAppearance_android_fontFamily
            int r2 = com.google.android.material.resources.MaterialResources.getIndexWithValue(r1, r2, r4)
            int r4 = r1.getResourceId(r2, r0)
            r5.fontFamilyResourceId = r4
            java.lang.String r2 = r1.getString(r2)
            r5.fontFamily = r2
            int r2 = com.google.android.material.R.styleable.TextAppearance_textAllCaps
            boolean r0 = r1.getBoolean(r2, r0)
            r5.textAllCaps = r0
            int r0 = com.google.android.material.R.styleable.TextAppearance_android_shadowColor
            android.content.res.ColorStateList r0 = com.google.android.material.resources.MaterialResources.getColorStateList(r6, r1, r0)
            r5.shadowColor = r0
            int r0 = com.google.android.material.R.styleable.TextAppearance_android_shadowDx
            float r0 = r1.getFloat(r0, r3)
            r5.shadowDx = r0
            int r0 = com.google.android.material.R.styleable.TextAppearance_android_shadowDy
            float r0 = r1.getFloat(r0, r3)
            r5.shadowDy = r0
            int r0 = com.google.android.material.R.styleable.TextAppearance_android_shadowRadius
            float r0 = r1.getFloat(r0, r3)
            r5.shadowRadius = r0
            r1.recycle()
            int[] r0 = com.google.android.material.R.styleable.MaterialTextAppearance
            android.content.res.TypedArray r6 = r6.obtainStyledAttributes(r7, r0)
            int r7 = com.google.android.material.R.styleable.MaterialTextAppearance_android_letterSpacing
            boolean r7 = r6.hasValue(r7)
            r5.hasLetterSpacing = r7
            int r7 = com.google.android.material.R.styleable.MaterialTextAppearance_android_letterSpacing
            float r7 = r6.getFloat(r7, r3)
            r5.letterSpacing = r7
            r6.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.resources.TextAppearance.<init>(android.content.Context, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.graphics.Typeface getFont(android.content.Context r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.fontResolved
            if (r0 == 0) goto Lc
            android.graphics.Typeface r3 = r2.font
            return r3
        Lc:
            boolean r0 = r3.isRestricted()
            if (r0 != 0) goto L3c
            int r0 = r2.fontFamilyResourceId     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L3c
            android.graphics.Typeface r3 = androidx.core.content.res.ResourcesCompat.getFont(r3, r0)     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L3c
            r2.font = r3     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L3c
            if (r3 == 0) goto L3c
            int r0 = r2.textStyle     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L3c
            android.graphics.Typeface r3 = android.graphics.Typeface.create(r3, r0)     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L3c
            r2.font = r3     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L3c
            goto L3c
        L25:
            r3 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Error loading font "
            r0.<init>(r1)
            java.lang.String r1 = r2.fontFamily
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "TextAppearance"
            android.util.Log.d(r1, r0, r3)
        L3c:
            r2.createFallbackFont()
            r3 = 1
            r2.fontResolved = r3
            android.graphics.Typeface r3 = r2.font
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.resources.TextAppearance.getFont(android.content.Context):android.graphics.Typeface");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void getFontAsync(android.content.Context r5, com.google.android.material.resources.TextAppearanceFontCallback r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.shouldLoadFontSynchronously(r5)
            if (r0 == 0) goto Lf
            r4.getFont(r5)
            goto L12
        Lf:
            r4.createFallbackFont()
        L12:
            int r0 = r4.fontFamilyResourceId
            r1 = 1
            if (r0 != 0) goto L19
            r4.fontResolved = r1
        L19:
            boolean r2 = r4.fontResolved
            if (r2 == 0) goto L23
            android.graphics.Typeface r5 = r4.font
            r6.onFontRetrieved(r5, r1)
            return
        L23:
            com.google.android.material.resources.TextAppearance$1 r2 = new com.google.android.material.resources.TextAppearance$1     // Catch: java.lang.Exception -> L2d android.content.res.Resources.NotFoundException -> L4b
            r2.<init>(r4, r6)     // Catch: java.lang.Exception -> L2d android.content.res.Resources.NotFoundException -> L4b
            r3 = 0
            androidx.core.content.res.ResourcesCompat.getFont(r5, r0, r2, r3)     // Catch: java.lang.Exception -> L2d android.content.res.Resources.NotFoundException -> L4b
            goto L50
        L2d:
            r5 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Error loading font "
            r0.<init>(r2)
            java.lang.String r2 = r4.fontFamily
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "TextAppearance"
            android.util.Log.d(r2, r0, r5)
            r4.fontResolved = r1
            r5 = -3
            r6.onFontRetrievalFailed(r5)
            goto L50
        L4b:
            r4.fontResolved = r1
            r6.onFontRetrievalFailed(r1)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.resources.TextAppearance.getFontAsync(android.content.Context, com.google.android.material.resources.TextAppearanceFontCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void getFontAsync(android.content.Context r2, android.text.TextPaint r3, com.google.android.material.resources.TextAppearanceFontCallback r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Typeface r0 = r1.getFallbackFont()
            r1.updateTextPaintMeasureState(r2, r3, r0)
            com.google.android.material.resources.TextAppearance$2 r0 = new com.google.android.material.resources.TextAppearance$2
            r0.<init>(r1, r2, r3, r4)
            r1.getFontAsync(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.resources.TextAppearance.getFontAsync(android.content.Context, android.text.TextPaint, com.google.android.material.resources.TextAppearanceFontCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.graphics.Typeface getFallbackFont() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.createFallbackFont()
            android.graphics.Typeface r0 = r1.font
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.resources.TextAppearance.getFallbackFont():android.graphics.Typeface");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void createFallbackFont() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Typeface r0 = r2.font
            if (r0 != 0) goto L15
            java.lang.String r0 = r2.fontFamily
            if (r0 == 0) goto L15
            int r1 = r2.textStyle
            android.graphics.Typeface r0 = android.graphics.Typeface.create(r0, r1)
            r2.font = r0
        L15:
            android.graphics.Typeface r0 = r2.font
            if (r0 != 0) goto L41
            int r0 = r2.typeface
            r1 = 1
            if (r0 == r1) goto L33
            r1 = 2
            if (r0 == r1) goto L2e
            r1 = 3
            if (r0 == r1) goto L29
            android.graphics.Typeface r0 = android.graphics.Typeface.DEFAULT
            r2.font = r0
            goto L37
        L29:
            android.graphics.Typeface r0 = android.graphics.Typeface.MONOSPACE
            r2.font = r0
            goto L37
        L2e:
            android.graphics.Typeface r0 = android.graphics.Typeface.SERIF
            r2.font = r0
            goto L37
        L33:
            android.graphics.Typeface r0 = android.graphics.Typeface.SANS_SERIF
            r2.font = r0
        L37:
            android.graphics.Typeface r0 = r2.font
            int r1 = r2.textStyle
            android.graphics.Typeface r0 = android.graphics.Typeface.create(r0, r1)
            r2.font = r0
        L41:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.resources.TextAppearance.createFallbackFont():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void updateDrawState(android.content.Context r5, android.text.TextPaint r6, com.google.android.material.resources.TextAppearanceFontCallback r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.updateMeasureState(r5, r6, r7)
            android.content.res.ColorStateList r5 = r4.textColor
            if (r5 == 0) goto L19
            int[] r7 = r6.drawableState
            android.content.res.ColorStateList r0 = r4.textColor
            int r0 = r0.getDefaultColor()
            int r5 = r5.getColorForState(r7, r0)
            goto L1b
        L19:
            r5 = -16777216(0xffffffffff000000, float:-1.7014118E38)
        L1b:
            r6.setColor(r5)
            float r5 = r4.shadowRadius
            float r7 = r4.shadowDx
            float r0 = r4.shadowDy
            android.content.res.ColorStateList r1 = r4.shadowColor
            if (r1 == 0) goto L35
            int[] r2 = r6.drawableState
            android.content.res.ColorStateList r3 = r4.shadowColor
            int r3 = r3.getDefaultColor()
            int r1 = r1.getColorForState(r2, r3)
            goto L36
        L35:
            r1 = 0
        L36:
            r6.setShadowLayer(r5, r7, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.resources.TextAppearance.updateDrawState(android.content.Context, android.text.TextPaint, com.google.android.material.resources.TextAppearanceFontCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void updateMeasureState(android.content.Context r2, android.text.TextPaint r3, com.google.android.material.resources.TextAppearanceFontCallback r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.shouldLoadFontSynchronously(r2)
            if (r0 == 0) goto L13
            android.graphics.Typeface r4 = r1.getFont(r2)
            r1.updateTextPaintMeasureState(r2, r3, r4)
            goto L16
        L13:
            r1.getFontAsync(r2, r3, r4)
        L16:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.resources.TextAppearance.updateMeasureState(android.content.Context, android.text.TextPaint, com.google.android.material.resources.TextAppearanceFontCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void updateTextPaintMeasureState(android.content.Context r2, android.text.TextPaint r3, android.graphics.Typeface r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Typeface r2 = com.google.android.material.resources.TypefaceUtils.maybeCopyWithFontWeightAdjustment(r2, r4)
            if (r2 == 0) goto Lc
            r4 = r2
        Lc:
            r3.setTypeface(r4)
            int r2 = r1.textStyle
            int r4 = r4.getStyle()
            int r4 = ~r4
            r2 = r2 & r4
            r4 = r2 & 1
            if (r4 == 0) goto L1d
            r4 = 1
            goto L1e
        L1d:
            r4 = 0
        L1e:
            r3.setFakeBoldText(r4)
            r2 = r2 & 2
            if (r2 == 0) goto L28
            r2 = -1098907648(0xffffffffbe800000, float:-0.25)
            goto L29
        L28:
            r2 = 0
        L29:
            r3.setTextSkewX(r2)
            float r2 = r1.textSize
            r3.setTextSize(r2)
            boolean r2 = r1.hasLetterSpacing
            if (r2 == 0) goto L3a
            float r2 = r1.letterSpacing
            r3.setLetterSpacing(r2)
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.resources.TextAppearance.updateTextPaintMeasureState(android.content.Context, android.text.TextPaint, android.graphics.Typeface):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.content.res.ColorStateList getTextColor() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.res.ColorStateList r0 = r1.textColor
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.resources.TextAppearance.getTextColor():android.content.res.ColorStateList");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextColor(android.content.res.ColorStateList r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.textColor = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.resources.TextAppearance.setTextColor(android.content.res.ColorStateList):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getTextSize() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.textSize
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.resources.TextAppearance.getTextSize():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextSize(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.textSize = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.resources.TextAppearance.setTextSize(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean shouldLoadFontSynchronously(android.content.Context r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = com.google.android.material.resources.TextAppearanceConfig.shouldLoadFontSynchronously()
            r1 = 1
            if (r0 == 0) goto Ld
            return r1
        Ld:
            int r0 = r2.fontFamilyResourceId
            if (r0 == 0) goto L16
            android.graphics.Typeface r3 = androidx.core.content.res.ResourcesCompat.getCachedFont(r3, r0)
            goto L17
        L16:
            r3 = 0
        L17:
            if (r3 == 0) goto L1a
            goto L1b
        L1a:
            r1 = 0
        L1b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.resources.TextAppearance.shouldLoadFontSynchronously(android.content.Context):boolean");
    }
}
