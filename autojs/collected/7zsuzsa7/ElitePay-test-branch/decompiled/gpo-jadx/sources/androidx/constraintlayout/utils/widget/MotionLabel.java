package androidx.constraintlayout.utils.widget;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.constraintlayout.motion.widget.FloatLayout;

/* JADX INFO: loaded from: classes.dex */
public class MotionLabel extends View implements FloatLayout {
    private static final int MONOSPACE = 3;
    private static final int SANS = 1;
    private static final int SERIF = 2;
    static String TAG = "MotionLabel";
    private boolean mAutoSize;
    private int mAutoSizeTextType;
    float mBackgroundPanX;
    float mBackgroundPanY;
    private float mBaseTextSize;
    private float mDeltaLeft;
    private float mFloatHeight;
    private float mFloatWidth;
    private String mFontFamily;
    private int mGravity;
    private Layout mLayout;
    boolean mNotBuilt;
    Matrix mOutlinePositionMatrix;
    private int mPaddingBottom;
    private int mPaddingLeft;
    private int mPaddingRight;
    private int mPaddingTop;
    TextPaint mPaint;
    Path mPath;
    RectF mRect;
    float mRotate;
    private float mRound;
    private float mRoundPercent;
    private int mStyleIndex;
    Paint mTempPaint;
    Rect mTempRect;
    private String mText;
    private Drawable mTextBackground;
    private Bitmap mTextBackgroundBitmap;
    private Rect mTextBounds;
    private int mTextFillColor;
    private int mTextOutlineColor;
    private float mTextOutlineThickness;
    private float mTextPanX;
    private float mTextPanY;
    private BitmapShader mTextShader;
    private Matrix mTextShaderMatrix;
    private float mTextSize;
    private int mTextureEffect;
    private float mTextureHeight;
    private float mTextureWidth;
    private CharSequence mTransformed;
    private int mTypefaceIndex;
    private boolean mUseOutline;
    ViewOutlineProvider mViewOutlineProvider;
    float mZoom;
    Paint paintCache;
    float paintTextSize;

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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ float access$000(androidx.constraintlayout.utils.widget.MotionLabel r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r1 = r1.mRoundPercent
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.access$000(androidx.constraintlayout.utils.widget.MotionLabel):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ float access$100(androidx.constraintlayout.utils.widget.MotionLabel r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r1 = r1.mRound
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.access$100(androidx.constraintlayout.utils.widget.MotionLabel):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public MotionLabel(android.content.Context r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5.<init>(r6)
            android.text.TextPaint r0 = new android.text.TextPaint
            r0.<init>()
            r5.mPaint = r0
            android.graphics.Path r0 = new android.graphics.Path
            r0.<init>()
            r5.mPath = r0
            r0 = 65535(0xffff, float:9.1834E-41)
            r5.mTextFillColor = r0
            r5.mTextOutlineColor = r0
            r0 = 0
            r5.mUseOutline = r0
            r1 = 0
            r5.mRoundPercent = r1
            r2 = 2143289344(0x7fc00000, float:NaN)
            r5.mRound = r2
            r3 = 1111490560(0x42400000, float:48.0)
            r5.mTextSize = r3
            r5.mBaseTextSize = r2
            r5.mTextOutlineThickness = r1
            java.lang.String r3 = "Hello World"
            r5.mText = r3
            r3 = 1
            r5.mNotBuilt = r3
            android.graphics.Rect r4 = new android.graphics.Rect
            r4.<init>()
            r5.mTextBounds = r4
            r5.mPaddingLeft = r3
            r5.mPaddingRight = r3
            r5.mPaddingTop = r3
            r5.mPaddingBottom = r3
            r3 = 8388659(0x800033, float:1.1755015E-38)
            r5.mGravity = r3
            r5.mAutoSizeTextType = r0
            r5.mAutoSize = r0
            r5.mTextureHeight = r2
            r5.mTextureWidth = r2
            r5.mTextPanX = r1
            r5.mTextPanY = r1
            android.graphics.Paint r1 = new android.graphics.Paint
            r1.<init>()
            r5.paintCache = r1
            r5.mTextureEffect = r0
            r5.mBackgroundPanX = r2
            r5.mBackgroundPanY = r2
            r5.mZoom = r2
            r5.mRotate = r2
            r0 = 0
            r5.init(r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public MotionLabel(android.content.Context r6, android.util.AttributeSet r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5.<init>(r6, r7)
            android.text.TextPaint r0 = new android.text.TextPaint
            r0.<init>()
            r5.mPaint = r0
            android.graphics.Path r0 = new android.graphics.Path
            r0.<init>()
            r5.mPath = r0
            r0 = 65535(0xffff, float:9.1834E-41)
            r5.mTextFillColor = r0
            r5.mTextOutlineColor = r0
            r0 = 0
            r5.mUseOutline = r0
            r1 = 0
            r5.mRoundPercent = r1
            r2 = 2143289344(0x7fc00000, float:NaN)
            r5.mRound = r2
            r3 = 1111490560(0x42400000, float:48.0)
            r5.mTextSize = r3
            r5.mBaseTextSize = r2
            r5.mTextOutlineThickness = r1
            java.lang.String r3 = "Hello World"
            r5.mText = r3
            r3 = 1
            r5.mNotBuilt = r3
            android.graphics.Rect r4 = new android.graphics.Rect
            r4.<init>()
            r5.mTextBounds = r4
            r5.mPaddingLeft = r3
            r5.mPaddingRight = r3
            r5.mPaddingTop = r3
            r5.mPaddingBottom = r3
            r3 = 8388659(0x800033, float:1.1755015E-38)
            r5.mGravity = r3
            r5.mAutoSizeTextType = r0
            r5.mAutoSize = r0
            r5.mTextureHeight = r2
            r5.mTextureWidth = r2
            r5.mTextPanX = r1
            r5.mTextPanY = r1
            android.graphics.Paint r1 = new android.graphics.Paint
            r1.<init>()
            r5.paintCache = r1
            r5.mTextureEffect = r0
            r5.mBackgroundPanX = r2
            r5.mBackgroundPanY = r2
            r5.mZoom = r2
            r5.mRotate = r2
            r5.init(r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public MotionLabel(android.content.Context r5, android.util.AttributeSet r6, int r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.<init>(r5, r6, r7)
            android.text.TextPaint r7 = new android.text.TextPaint
            r7.<init>()
            r4.mPaint = r7
            android.graphics.Path r7 = new android.graphics.Path
            r7.<init>()
            r4.mPath = r7
            r7 = 65535(0xffff, float:9.1834E-41)
            r4.mTextFillColor = r7
            r4.mTextOutlineColor = r7
            r7 = 0
            r4.mUseOutline = r7
            r0 = 0
            r4.mRoundPercent = r0
            r1 = 2143289344(0x7fc00000, float:NaN)
            r4.mRound = r1
            r2 = 1111490560(0x42400000, float:48.0)
            r4.mTextSize = r2
            r4.mBaseTextSize = r1
            r4.mTextOutlineThickness = r0
            java.lang.String r2 = "Hello World"
            r4.mText = r2
            r2 = 1
            r4.mNotBuilt = r2
            android.graphics.Rect r3 = new android.graphics.Rect
            r3.<init>()
            r4.mTextBounds = r3
            r4.mPaddingLeft = r2
            r4.mPaddingRight = r2
            r4.mPaddingTop = r2
            r4.mPaddingBottom = r2
            r2 = 8388659(0x800033, float:1.1755015E-38)
            r4.mGravity = r2
            r4.mAutoSizeTextType = r7
            r4.mAutoSize = r7
            r4.mTextureHeight = r1
            r4.mTextureWidth = r1
            r4.mTextPanX = r0
            r4.mTextPanY = r0
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r4.paintCache = r0
            r4.mTextureEffect = r7
            r4.mBackgroundPanX = r1
            r4.mBackgroundPanY = r1
            r4.mZoom = r1
            r4.mRotate = r1
            r4.init(r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void init(android.content.Context r6, android.util.AttributeSet r7) {
        /*
            Method dump skipped, instruction units count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.init(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    android.graphics.Bitmap blur(android.graphics.Bitmap r6, int r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = java.lang.System.nanoTime()
            java.lang.Long.valueOf(r0)
            int r0 = r6.getWidth()
            int r1 = r6.getHeight()
            int r0 = r0 / 2
            int r1 = r1 / 2
            r2 = 1
            android.graphics.Bitmap r6 = android.graphics.Bitmap.createScaledBitmap(r6, r0, r1, r2)
            r3 = 0
        L1e:
            if (r3 >= r7) goto L32
            r4 = 32
            if (r0 < r4) goto L32
            if (r1 >= r4) goto L27
            goto L32
        L27:
            int r0 = r0 / 2
            int r1 = r1 / 2
            android.graphics.Bitmap r6 = android.graphics.Bitmap.createScaledBitmap(r6, r0, r1, r2)
            int r3 = r3 + 1
            goto L1e
        L32:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.blur(android.graphics.Bitmap, int):android.graphics.Bitmap");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setupTexture() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.drawable.Drawable r0 = r5.mTextBackground
            if (r0 == 0) goto L92
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            r5.mTextShaderMatrix = r0
            android.graphics.drawable.Drawable r0 = r5.mTextBackground
            int r0 = r0.getIntrinsicWidth()
            android.graphics.drawable.Drawable r1 = r5.mTextBackground
            int r1 = r1.getIntrinsicHeight()
            r2 = 128(0x80, float:1.8E-43)
            if (r0 > 0) goto L33
            int r0 = r5.getWidth()
            if (r0 != 0) goto L33
            float r0 = r5.mTextureWidth
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L30
            r0 = r2
            goto L33
        L30:
            float r0 = r5.mTextureWidth
            int r0 = (int) r0
        L33:
            if (r1 > 0) goto L48
            int r1 = r5.getHeight()
            if (r1 != 0) goto L48
            float r1 = r5.mTextureHeight
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L44
            goto L47
        L44:
            float r1 = r5.mTextureHeight
            int r2 = (int) r1
        L47:
            r1 = r2
        L48:
            int r2 = r5.mTextureEffect
            if (r2 == 0) goto L50
            int r0 = r0 / 2
            int r1 = r1 / 2
        L50:
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r0, r1, r2)
            r5.mTextBackgroundBitmap = r0
            android.graphics.Canvas r0 = new android.graphics.Canvas
            android.graphics.Bitmap r1 = r5.mTextBackgroundBitmap
            r0.<init>(r1)
            android.graphics.drawable.Drawable r1 = r5.mTextBackground
            int r2 = r0.getWidth()
            int r3 = r0.getHeight()
            r4 = 0
            r1.setBounds(r4, r4, r2, r3)
            android.graphics.drawable.Drawable r1 = r5.mTextBackground
            r2 = 1
            r1.setFilterBitmap(r2)
            android.graphics.drawable.Drawable r1 = r5.mTextBackground
            r1.draw(r0)
            int r0 = r5.mTextureEffect
            if (r0 == 0) goto L85
            android.graphics.Bitmap r0 = r5.mTextBackgroundBitmap
            r1 = 4
            android.graphics.Bitmap r0 = r5.blur(r0, r1)
            r5.mTextBackgroundBitmap = r0
        L85:
            android.graphics.BitmapShader r0 = new android.graphics.BitmapShader
            android.graphics.Bitmap r1 = r5.mTextBackgroundBitmap
            android.graphics.Shader$TileMode r2 = android.graphics.Shader.TileMode.REPEAT
            android.graphics.Shader$TileMode r3 = android.graphics.Shader.TileMode.REPEAT
            r0.<init>(r1, r2, r3)
            r5.mTextShader = r0
        L92:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.setupTexture():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void adjustTexture(float r2, float r3, float r4, float r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Matrix r0 = r1.mTextShaderMatrix
            if (r0 != 0) goto La
            return
        La:
            float r4 = r4 - r2
            r1.mFloatWidth = r4
            float r5 = r5 - r3
            r1.mFloatHeight = r5
            r1.updateShaderMatrix()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.adjustTexture(float, float, float, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setGravity(int r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 8388615(0x800007, float:1.1754953E-38)
            r1 = r8 & r0
            r2 = 8388611(0x800003, float:1.1754948E-38)
            if (r1 != 0) goto L10
            r8 = r8 | r2
        L10:
            r1 = r8 & 112(0x70, float:1.57E-43)
            if (r1 != 0) goto L16
            r8 = r8 | 48
        L16:
            int r1 = r7.mGravity
            if (r8 == r1) goto L1d
            r7.invalidate()
        L1d:
            r7.mGravity = r8
            r1 = r8 & 112(0x70, float:1.57E-43)
            r3 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            r6 = 48
            if (r1 == r6) goto L34
            r6 = 80
            if (r1 == r6) goto L31
            r7.mTextPanY = r3
            goto L36
        L31:
            r7.mTextPanY = r4
            goto L36
        L34:
            r7.mTextPanY = r5
        L36:
            r8 = r8 & r0
            r0 = 3
            if (r8 == r0) goto L4a
            r0 = 5
            if (r8 == r0) goto L47
            if (r8 == r2) goto L4a
            r0 = 8388613(0x800005, float:1.175495E-38)
            if (r8 == r0) goto L47
            r7.mTextPanX = r3
            goto L4c
        L47:
            r7.mTextPanX = r4
            goto L4c
        L4a:
            r7.mTextPanX = r5
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.setGravity(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private float getHorizontalOffset() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r6.mBaseTextSize
            boolean r0 = java.lang.Float.isNaN(r0)
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r0 == 0) goto L11
            r0 = r1
            goto L16
        L11:
            float r0 = r6.mTextSize
            float r2 = r6.mBaseTextSize
            float r0 = r0 / r2
        L16:
            android.text.TextPaint r2 = r6.mPaint
            java.lang.String r3 = r6.mText
            r4 = 0
            int r5 = r3.length()
            float r2 = r2.measureText(r3, r4, r5)
            float r0 = r0 * r2
            float r2 = r6.mFloatWidth
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 == 0) goto L32
            int r2 = r6.getMeasuredWidth()
            float r2 = (float) r2
            goto L34
        L32:
            float r2 = r6.mFloatWidth
        L34:
            int r3 = r6.getPaddingLeft()
            float r3 = (float) r3
            float r2 = r2 - r3
            int r3 = r6.getPaddingRight()
            float r3 = (float) r3
            float r2 = r2 - r3
            float r2 = r2 - r0
            float r0 = r6.mTextPanX
            float r0 = r0 + r1
            float r2 = r2 * r0
            r0 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.getHorizontalOffset():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private float getVerticalOffset() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r6.mBaseTextSize
            boolean r0 = java.lang.Float.isNaN(r0)
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r0 == 0) goto L11
            r0 = r1
            goto L16
        L11:
            float r0 = r6.mTextSize
            float r2 = r6.mBaseTextSize
            float r0 = r0 / r2
        L16:
            android.text.TextPaint r2 = r6.mPaint
            android.graphics.Paint$FontMetrics r2 = r2.getFontMetrics()
            float r3 = r6.mFloatHeight
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 == 0) goto L2a
            int r3 = r6.getMeasuredHeight()
            float r3 = (float) r3
            goto L2c
        L2a:
            float r3 = r6.mFloatHeight
        L2c:
            int r4 = r6.getPaddingTop()
            float r4 = (float) r4
            float r3 = r3 - r4
            int r4 = r6.getPaddingBottom()
            float r4 = (float) r4
            float r3 = r3 - r4
            float r4 = r2.descent
            float r5 = r2.ascent
            float r4 = r4 - r5
            float r4 = r4 * r0
            float r3 = r3 - r4
            float r4 = r6.mTextPanY
            float r1 = r1 - r4
            float r3 = r3 * r1
            r1 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r1
            float r1 = r2.ascent
            float r0 = r0 * r1
            float r3 = r3 - r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.getVerticalOffset():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setUpTheme(android.content.Context r3, android.util.AttributeSet r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.util.TypedValue r4 = new android.util.TypedValue
            r4.<init>()
            android.content.res.Resources$Theme r3 = r3.getTheme()
            int r0 = androidx.appcompat.R.attr.colorPrimary
            r1 = 1
            r3.resolveAttribute(r0, r4, r1)
            android.text.TextPaint r3 = r2.mPaint
            int r4 = r4.data
            r2.mTextFillColor = r4
            r3.setColor(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.setUpTheme(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setText(java.lang.CharSequence r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r2 = r2.toString()
            r1.mText = r2
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.setText(java.lang.CharSequence):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void setupPath() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.getPaddingLeft()
            r3.mPaddingLeft = r0
            int r0 = r3.getPaddingRight()
            r3.mPaddingRight = r0
            int r0 = r3.getPaddingTop()
            r3.mPaddingTop = r0
            int r0 = r3.getPaddingBottom()
            r3.mPaddingBottom = r0
            java.lang.String r0 = r3.mFontFamily
            int r1 = r3.mTypefaceIndex
            int r2 = r3.mStyleIndex
            r3.setTypefaceFromAttrs(r0, r1, r2)
            android.text.TextPaint r0 = r3.mPaint
            int r1 = r3.mTextFillColor
            r0.setColor(r1)
            android.text.TextPaint r0 = r3.mPaint
            float r1 = r3.mTextOutlineThickness
            r0.setStrokeWidth(r1)
            android.text.TextPaint r0 = r3.mPaint
            android.graphics.Paint$Style r1 = android.graphics.Paint.Style.FILL_AND_STROKE
            r0.setStyle(r1)
            android.text.TextPaint r0 = r3.mPaint
            r1 = 128(0x80, float:1.8E-43)
            r0.setFlags(r1)
            float r0 = r3.mTextSize
            r3.setTextSize(r0)
            android.text.TextPaint r0 = r3.mPaint
            r1 = 1
            r0.setAntiAlias(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.setupPath():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void buildShape(float r11) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r10.mUseOutline
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r0 != 0) goto L10
            int r0 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r0 != 0) goto L10
            return
        L10:
            android.graphics.Path r0 = r10.mPath
            r0.reset()
            java.lang.String r3 = r10.mText
            int r5 = r3.length()
            android.text.TextPaint r0 = r10.mPaint
            android.graphics.Rect r2 = r10.mTextBounds
            r9 = 0
            r0.getTextBounds(r3, r9, r5, r2)
            android.text.TextPaint r2 = r10.mPaint
            r7 = 0
            android.graphics.Path r8 = r10.mPath
            r4 = 0
            r6 = 0
            r2.getTextPath(r3, r4, r5, r6, r7, r8)
            int r0 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r0 == 0) goto L5e
            java.lang.String r0 = androidx.constraintlayout.utils.widget.MotionLabel.TAG
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = androidx.constraintlayout.motion.widget.Debug.getLoc()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = " scale "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r11)
            java.lang.String r1 = r1.toString()
            android.util.Log.v(r0, r1)
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            r0.postScale(r11, r11)
            android.graphics.Path r11 = r10.mPath
            r11.transform(r0)
        L5e:
            android.graphics.Rect r11 = r10.mTextBounds
            int r0 = r11.right
            int r0 = r0 + (-1)
            r11.right = r0
            android.graphics.Rect r11 = r10.mTextBounds
            int r0 = r11.left
            int r0 = r0 + 1
            r11.left = r0
            android.graphics.Rect r11 = r10.mTextBounds
            int r0 = r11.bottom
            int r0 = r0 + 1
            r11.bottom = r0
            android.graphics.Rect r11 = r10.mTextBounds
            int r0 = r11.top
            int r0 = r0 + (-1)
            r11.top = r0
            android.graphics.RectF r11 = new android.graphics.RectF
            r11.<init>()
            int r0 = r10.getHeight()
            float r0 = (float) r0
            r11.bottom = r0
            int r0 = r10.getWidth()
            float r0 = (float) r0
            r11.right = r0
            r10.mNotBuilt = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.buildShape(float):void");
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
    public void layout(int r9, int r10, int r11, int r12) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.layout(r9, r10, r11, r12)
            float r0 = r8.mBaseTextSize
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L13
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L18
        L13:
            float r1 = r8.mTextSize
            float r2 = r8.mBaseTextSize
            float r1 = r1 / r2
        L18:
            int r2 = r11 - r9
            float r2 = (float) r2
            r8.mFloatWidth = r2
            int r2 = r12 - r10
            float r2 = (float) r2
            r8.mFloatHeight = r2
            boolean r2 = r8.mAutoSize
            if (r2 == 0) goto Laa
            android.graphics.Rect r2 = r8.mTempRect
            if (r2 != 0) goto L47
            android.graphics.Paint r2 = new android.graphics.Paint
            r2.<init>()
            r8.mTempPaint = r2
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            r8.mTempRect = r2
            android.graphics.Paint r2 = r8.mTempPaint
            android.text.TextPaint r3 = r8.mPaint
            r2.set(r3)
            android.graphics.Paint r2 = r8.mTempPaint
            float r2 = r2.getTextSize()
            r8.paintTextSize = r2
        L47:
            android.graphics.Paint r2 = r8.mTempPaint
            java.lang.String r3 = r8.mText
            int r4 = r3.length()
            android.graphics.Rect r5 = r8.mTempRect
            r6 = 0
            r2.getTextBounds(r3, r6, r4, r5)
            android.graphics.Rect r2 = r8.mTempRect
            int r2 = r2.width()
            android.graphics.Rect r3 = r8.mTempRect
            int r3 = r3.height()
            float r3 = (float) r3
            r4 = 1067869798(0x3fa66666, float:1.3)
            float r3 = r3 * r4
            int r3 = (int) r3
            float r4 = r8.mFloatWidth
            int r5 = r8.mPaddingRight
            float r5 = (float) r5
            float r4 = r4 - r5
            int r5 = r8.mPaddingLeft
            float r5 = (float) r5
            float r4 = r4 - r5
            float r5 = r8.mFloatHeight
            int r6 = r8.mPaddingBottom
            float r6 = (float) r6
            float r5 = r5 - r6
            int r6 = r8.mPaddingTop
            float r6 = (float) r6
            float r5 = r5 - r6
            if (r0 == 0) goto L9b
            float r2 = (float) r2
            float r6 = r2 * r5
            float r3 = (float) r3
            float r7 = r3 * r4
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 <= 0) goto L91
            android.text.TextPaint r3 = r8.mPaint
            float r5 = r8.paintTextSize
            float r5 = r5 * r4
            float r5 = r5 / r2
            r3.setTextSize(r5)
            goto Laa
        L91:
            android.text.TextPaint r2 = r8.mPaint
            float r4 = r8.paintTextSize
            float r4 = r4 * r5
            float r4 = r4 / r3
            r2.setTextSize(r4)
            goto Laa
        L9b:
            float r1 = (float) r2
            float r2 = r1 * r5
            float r3 = (float) r3
            float r6 = r3 * r4
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 <= 0) goto La8
            float r4 = r4 / r1
            r1 = r4
            goto Laa
        La8:
            float r5 = r5 / r3
            r1 = r5
        Laa:
            boolean r2 = r8.mUseOutline
            if (r2 != 0) goto Lb0
            if (r0 != 0) goto Lba
        Lb0:
            float r9 = (float) r9
            float r10 = (float) r10
            float r11 = (float) r11
            float r12 = (float) r12
            r8.adjustTexture(r9, r10, r11, r12)
            r8.buildShape(r1)
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.layout(int, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.motion.widget.FloatLayout
    public void layout(float r9, float r10, float r11, float r12) {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.layout(float, float, float, float):void");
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
    protected void onDraw(android.graphics.Canvas r5) {
        /*
            Method dump skipped, instruction units count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.onDraw(android.graphics.Canvas):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextOutlineThickness(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mTextOutlineThickness = r2
            r0 = 1
            r1.mUseOutline = r0
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 == 0) goto L17
            r2 = 1065353216(0x3f800000, float:1.0)
            r1.mTextOutlineThickness = r2
            r2 = 0
            r1.mUseOutline = r2
        L17:
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.setTextOutlineThickness(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextFillColor(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mTextFillColor = r2
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.setTextFillColor(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextOutlineColor(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mTextOutlineColor = r2
            r2 = 1
            r1.mUseOutline = r2
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.setTextOutlineColor(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setTypefaceFromAttrs(java.lang.String r5, int r6, int r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r5 == 0) goto L11
            android.graphics.Typeface r5 = android.graphics.Typeface.create(r5, r7)
            if (r5 == 0) goto L12
            r4.setTypeface(r5)
            return
        L11:
            r5 = 0
        L12:
            r0 = 2
            r1 = 1
            if (r6 == r1) goto L22
            if (r6 == r0) goto L1f
            r2 = 3
            if (r6 == r2) goto L1c
            goto L24
        L1c:
            android.graphics.Typeface r5 = android.graphics.Typeface.MONOSPACE
            goto L24
        L1f:
            android.graphics.Typeface r5 = android.graphics.Typeface.SERIF
            goto L24
        L22:
            android.graphics.Typeface r5 = android.graphics.Typeface.SANS_SERIF
        L24:
            r6 = 0
            r2 = 0
            if (r7 <= 0) goto L56
            if (r5 != 0) goto L2f
            android.graphics.Typeface r5 = android.graphics.Typeface.defaultFromStyle(r7)
            goto L33
        L2f:
            android.graphics.Typeface r5 = android.graphics.Typeface.create(r5, r7)
        L33:
            r4.setTypeface(r5)
            if (r5 == 0) goto L3d
            int r5 = r5.getStyle()
            goto L3e
        L3d:
            r5 = r2
        L3e:
            int r5 = ~r5
            r5 = r5 & r7
            android.text.TextPaint r7 = r4.mPaint
            r3 = r5 & 1
            if (r3 == 0) goto L47
            goto L48
        L47:
            r1 = r2
        L48:
            r7.setFakeBoldText(r1)
            android.text.TextPaint r7 = r4.mPaint
            r5 = r5 & r0
            if (r5 == 0) goto L52
            r6 = -1098907648(0xffffffffbe800000, float:-0.25)
        L52:
            r7.setTextSkewX(r6)
            goto L63
        L56:
            android.text.TextPaint r7 = r4.mPaint
            r7.setFakeBoldText(r2)
            android.text.TextPaint r7 = r4.mPaint
            r7.setTextSkewX(r6)
            r4.setTypeface(r5)
        L63:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.setTypefaceFromAttrs(java.lang.String, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTypeface(android.graphics.Typeface r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.text.TextPaint r0 = r1.mPaint
            android.graphics.Typeface r0 = r0.getTypeface()
            if (r0 == r2) goto L1f
            android.text.TextPaint r0 = r1.mPaint
            r0.setTypeface(r2)
            android.text.Layout r2 = r1.mLayout
            if (r2 == 0) goto L1f
            r2 = 0
            r1.mLayout = r2
            r1.requestLayout()
            r1.invalidate()
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.setTypeface(android.graphics.Typeface):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.graphics.Typeface getTypeface() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.text.TextPaint r0 = r1.mPaint
            android.graphics.Typeface r0 = r0.getTypeface()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.getTypeface():android.graphics.Typeface");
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
    protected void onMeasure(int r9, int r10) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.view.View.MeasureSpec.getMode(r9)
            int r1 = android.view.View.MeasureSpec.getMode(r10)
            int r9 = android.view.View.MeasureSpec.getSize(r9)
            int r10 = android.view.View.MeasureSpec.getSize(r10)
            r2 = 0
            r8.mAutoSize = r2
            int r3 = r8.getPaddingLeft()
            r8.mPaddingLeft = r3
            int r3 = r8.getPaddingRight()
            r8.mPaddingRight = r3
            int r3 = r8.getPaddingTop()
            r8.mPaddingTop = r3
            int r3 = r8.getPaddingBottom()
            r8.mPaddingBottom = r3
            r3 = 1073741824(0x40000000, float:2.0)
            if (r0 != r3) goto L3f
            if (r1 == r3) goto L37
            goto L3f
        L37:
            int r0 = r8.mAutoSizeTextType
            if (r0 == 0) goto L7a
            r0 = 1
            r8.mAutoSize = r0
            goto L7a
        L3f:
            android.text.TextPaint r4 = r8.mPaint
            java.lang.String r5 = r8.mText
            int r6 = r5.length()
            android.graphics.Rect r7 = r8.mTextBounds
            r4.getTextBounds(r5, r2, r6, r7)
            r2 = 1065353048(0x3f7fff58, float:0.99999)
            if (r0 == r3) goto L5a
            android.graphics.Rect r9 = r8.mTextBounds
            int r9 = r9.width()
            float r9 = (float) r9
            float r9 = r9 + r2
            int r9 = (int) r9
        L5a:
            int r0 = r8.mPaddingLeft
            int r4 = r8.mPaddingRight
            int r0 = r0 + r4
            int r9 = r9 + r0
            if (r1 == r3) goto L7a
            android.text.TextPaint r0 = r8.mPaint
            r3 = 0
            int r0 = r0.getFontMetricsInt(r3)
            float r0 = (float) r0
            float r0 = r0 + r2
            int r0 = (int) r0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 != r2) goto L74
            int r0 = java.lang.Math.min(r10, r0)
        L74:
            int r10 = r8.mPaddingTop
            int r1 = r8.mPaddingBottom
            int r10 = r10 + r1
            int r10 = r10 + r0
        L7a:
            r8.setMeasuredDimension(r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.onMeasure(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setRoundPercent(float r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r5.mRoundPercent
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            r1 = 1
            r2 = 0
            if (r0 == 0) goto Lf
            r0 = r1
            goto L10
        Lf:
            r0 = r2
        L10:
            r5.mRoundPercent = r6
            r3 = 0
            int r6 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r6 == 0) goto L67
            android.graphics.Path r6 = r5.mPath
            if (r6 != 0) goto L22
            android.graphics.Path r6 = new android.graphics.Path
            r6.<init>()
            r5.mPath = r6
        L22:
            android.graphics.RectF r6 = r5.mRect
            if (r6 != 0) goto L2d
            android.graphics.RectF r6 = new android.graphics.RectF
            r6.<init>()
            r5.mRect = r6
        L2d:
            android.view.ViewOutlineProvider r6 = r5.mViewOutlineProvider
            if (r6 != 0) goto L3b
            androidx.constraintlayout.utils.widget.MotionLabel$1 r6 = new androidx.constraintlayout.utils.widget.MotionLabel$1
            r6.<init>(r5)
            r5.mViewOutlineProvider = r6
            r5.setOutlineProvider(r6)
        L3b:
            r5.setClipToOutline(r1)
            int r6 = r5.getWidth()
            int r1 = r5.getHeight()
            int r2 = java.lang.Math.min(r6, r1)
            float r2 = (float) r2
            float r4 = r5.mRoundPercent
            float r2 = r2 * r4
            r4 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r4
            android.graphics.RectF r4 = r5.mRect
            float r6 = (float) r6
            float r1 = (float) r1
            r4.set(r3, r3, r6, r1)
            android.graphics.Path r6 = r5.mPath
            r6.reset()
            android.graphics.Path r6 = r5.mPath
            android.graphics.RectF r1 = r5.mRect
            android.graphics.Path$Direction r3 = android.graphics.Path.Direction.CW
            r6.addRoundRect(r1, r2, r2, r3)
            goto L6a
        L67:
            r5.setClipToOutline(r2)
        L6a:
            if (r0 == 0) goto L6f
            r5.invalidateOutline()
        L6f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.setRoundPercent(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setRound(float r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = java.lang.Float.isNaN(r5)
            if (r0 == 0) goto L17
            r4.mRound = r5
            float r5 = r4.mRoundPercent
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r4.mRoundPercent = r0
            r4.setRoundPercent(r5)
            return
        L17:
            float r0 = r4.mRound
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L21
            r0 = r1
            goto L22
        L21:
            r0 = r2
        L22:
            r4.mRound = r5
            r3 = 0
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 == 0) goto L70
            android.graphics.Path r5 = r4.mPath
            if (r5 != 0) goto L34
            android.graphics.Path r5 = new android.graphics.Path
            r5.<init>()
            r4.mPath = r5
        L34:
            android.graphics.RectF r5 = r4.mRect
            if (r5 != 0) goto L3f
            android.graphics.RectF r5 = new android.graphics.RectF
            r5.<init>()
            r4.mRect = r5
        L3f:
            android.view.ViewOutlineProvider r5 = r4.mViewOutlineProvider
            if (r5 != 0) goto L4d
            androidx.constraintlayout.utils.widget.MotionLabel$2 r5 = new androidx.constraintlayout.utils.widget.MotionLabel$2
            r5.<init>(r4)
            r4.mViewOutlineProvider = r5
            r4.setOutlineProvider(r5)
        L4d:
            r4.setClipToOutline(r1)
            int r5 = r4.getWidth()
            int r1 = r4.getHeight()
            android.graphics.RectF r2 = r4.mRect
            float r5 = (float) r5
            float r1 = (float) r1
            r2.set(r3, r3, r5, r1)
            android.graphics.Path r5 = r4.mPath
            r5.reset()
            android.graphics.Path r5 = r4.mPath
            android.graphics.RectF r1 = r4.mRect
            float r2 = r4.mRound
            android.graphics.Path$Direction r3 = android.graphics.Path.Direction.CW
            r5.addRoundRect(r1, r2, r2, r3)
            goto L73
        L70:
            r4.setClipToOutline(r2)
        L73:
            if (r0 == 0) goto L78
            r4.invalidateOutline()
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.setRound(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getRoundPercent() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mRoundPercent
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.getRoundPercent():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getRound() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mRound
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.getRound():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextSize(float r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.mTextSize = r4
            java.lang.String r0 = androidx.constraintlayout.utils.widget.MotionLabel.TAG
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = androidx.constraintlayout.motion.widget.Debug.getLoc()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = "  "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r2 = " / "
            java.lang.StringBuilder r1 = r1.append(r2)
            float r2 = r3.mBaseTextSize
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            android.util.Log.v(r0, r1)
            android.text.TextPaint r0 = r3.mPaint
            float r1 = r3.mBaseTextSize
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L3e
            goto L40
        L3e:
            float r4 = r3.mBaseTextSize
        L40:
            r0.setTextSize(r4)
            float r4 = r3.mBaseTextSize
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 == 0) goto L4e
            r4 = 1065353216(0x3f800000, float:1.0)
            goto L53
        L4e:
            float r4 = r3.mTextSize
            float r0 = r3.mBaseTextSize
            float r4 = r4 / r0
        L53:
            r3.buildShape(r4)
            r3.requestLayout()
            r3.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.setTextSize(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getTextOutlineColor() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mTextOutlineColor
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.getTextOutlineColor():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getTextBackgroundPanX() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mBackgroundPanX
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.getTextBackgroundPanX():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getTextBackgroundPanY() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mBackgroundPanY
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.getTextBackgroundPanY():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getTextBackgroundZoom() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mZoom
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.getTextBackgroundZoom():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getTextBackgroundRotate() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mRotate
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.getTextBackgroundRotate():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextBackgroundPanX(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mBackgroundPanX = r2
            r1.updateShaderMatrix()
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.setTextBackgroundPanX(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextBackgroundPanY(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mBackgroundPanY = r2
            r1.updateShaderMatrix()
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.setTextBackgroundPanY(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextBackgroundZoom(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mZoom = r2
            r1.updateShaderMatrix()
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.setTextBackgroundZoom(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextBackgroundRotate(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mRotate = r2
            r1.updateShaderMatrix()
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.setTextBackgroundRotate(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void updateShaderMatrix() {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r11.mBackgroundPanX
            boolean r0 = java.lang.Float.isNaN(r0)
            r1 = 0
            if (r0 == 0) goto L10
            r0 = r1
            goto L12
        L10:
            float r0 = r11.mBackgroundPanX
        L12:
            float r2 = r11.mBackgroundPanY
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 == 0) goto L1c
            r2 = r1
            goto L1e
        L1c:
            float r2 = r11.mBackgroundPanY
        L1e:
            float r3 = r11.mZoom
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 == 0) goto L29
            r3 = 1065353216(0x3f800000, float:1.0)
            goto L2b
        L29:
            float r3 = r11.mZoom
        L2b:
            float r4 = r11.mRotate
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 == 0) goto L34
            goto L36
        L34:
            float r1 = r11.mRotate
        L36:
            android.graphics.Matrix r4 = r11.mTextShaderMatrix
            r4.reset()
            android.graphics.Bitmap r4 = r11.mTextBackgroundBitmap
            int r4 = r4.getWidth()
            float r4 = (float) r4
            android.graphics.Bitmap r5 = r11.mTextBackgroundBitmap
            int r5 = r5.getHeight()
            float r5 = (float) r5
            float r6 = r11.mTextureWidth
            boolean r6 = java.lang.Float.isNaN(r6)
            if (r6 == 0) goto L54
            float r6 = r11.mFloatWidth
            goto L56
        L54:
            float r6 = r11.mTextureWidth
        L56:
            float r7 = r11.mTextureHeight
            boolean r7 = java.lang.Float.isNaN(r7)
            if (r7 == 0) goto L61
            float r7 = r11.mFloatHeight
            goto L63
        L61:
            float r7 = r11.mTextureHeight
        L63:
            float r8 = r4 * r7
            float r9 = r5 * r6
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r8 >= 0) goto L6e
            float r8 = r6 / r4
            goto L70
        L6e:
            float r8 = r7 / r5
        L70:
            float r3 = r3 * r8
            android.graphics.Matrix r8 = r11.mTextShaderMatrix
            r8.postScale(r3, r3)
            float r4 = r4 * r3
            float r8 = r6 - r4
            float r3 = r3 * r5
            float r5 = r7 - r3
            float r9 = r11.mTextureHeight
            boolean r9 = java.lang.Float.isNaN(r9)
            r10 = 1073741824(0x40000000, float:2.0)
            if (r9 != 0) goto L89
            float r5 = r11.mTextureHeight
            float r5 = r5 / r10
        L89:
            float r9 = r11.mTextureWidth
            boolean r9 = java.lang.Float.isNaN(r9)
            if (r9 != 0) goto L94
            float r8 = r11.mTextureWidth
            float r8 = r8 / r10
        L94:
            float r0 = r0 * r8
            float r0 = r0 + r6
            float r0 = r0 - r4
            r4 = 1056964608(0x3f000000, float:0.5)
            float r0 = r0 * r4
            float r2 = r2 * r5
            float r2 = r2 + r7
            float r2 = r2 - r3
            float r2 = r2 * r4
            android.graphics.Matrix r3 = r11.mTextShaderMatrix
            r3.postTranslate(r0, r2)
            android.graphics.Matrix r0 = r11.mTextShaderMatrix
            float r6 = r6 / r10
            float r7 = r7 / r10
            r0.postRotate(r1, r6, r7)
            android.graphics.BitmapShader r0 = r11.mTextShader
            android.graphics.Matrix r1 = r11.mTextShaderMatrix
            r0.setLocalMatrix(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.updateShaderMatrix():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getTextPanX() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mTextPanX
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.getTextPanX():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextPanX(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mTextPanX = r2
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.setTextPanX(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getTextPanY() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mTextPanY
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.getTextPanY():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextPanY(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mTextPanY = r2
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.setTextPanY(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getTextureHeight() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mTextureHeight
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.getTextureHeight():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextureHeight(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mTextureHeight = r2
            r1.updateShaderMatrix()
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.setTextureHeight(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getTextureWidth() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mTextureWidth
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.getTextureWidth():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextureWidth(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mTextureWidth = r2
            r1.updateShaderMatrix()
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.setTextureWidth(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getScaleFromTextSize() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mBaseTextSize
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.getScaleFromTextSize():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setScaleFromTextSize(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mBaseTextSize = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionLabel.setScaleFromTextSize(float):void");
    }
}
