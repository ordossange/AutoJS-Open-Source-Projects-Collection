package vUK9P3.pSurk4.fT7l43.mUdVZ1;

import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class gE1Ud1 extends View {
    private static final String TAG;
    private int barColor;
    private float barExtraLength;
    private boolean barGrowingFromFront;
    private final int barLength;
    private final int barMaxLength;
    private Paint barPaint;
    private double barSpinCycleTime;
    private int barWidth;
    private mVQcu4 callback;
    private RectF circleBounds;
    private int circleRadius;
    private boolean fillRadius;
    private boolean isSpinning;
    private long lastTimeAnimated;
    private boolean linearProgress;
    private float mProgress;
    private float mTargetProgress;
    private final long pauseGrowingTime;
    private long pausedTimeWithoutGrowing;
    private int rimColor;
    private Paint rimPaint;
    private int rimWidth;
    private boolean shouldAnimate;
    private float spinSpeed;
    private double timeStartGrowing;

    public interface mVQcu4 {
        void onProgressUpdate(float f);
    }

    static class oqXXK3 extends View.BaseSavedState {
        public static final Parcelable.Creator<oqXXK3> CREATOR;
        int barColor;
        int barWidth;
        int circleRadius;
        boolean fillRadius;
        boolean isSpinning;
        boolean linearProgress;
        float mProgress;
        float mTargetProgress;
        int rimColor;
        int rimWidth;
        float spinSpeed;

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
                vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1$oqXXK3$1 r0 = new vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1$oqXXK3$1
                r0.<init>()
                vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.oqXXK3.CREATOR = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.oqXXK3.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private oqXXK3(android.os.Parcel r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r3.<init>(r4)
                float r0 = r4.readFloat()
                r3.mProgress = r0
                float r0 = r4.readFloat()
                r3.mTargetProgress = r0
                byte r0 = r4.readByte()
                r1 = 1
                r2 = 0
                if (r0 == 0) goto L1e
                r0 = r1
                goto L1f
            L1e:
                r0 = r2
            L1f:
                r3.isSpinning = r0
                float r0 = r4.readFloat()
                r3.spinSpeed = r0
                int r0 = r4.readInt()
                r3.barWidth = r0
                int r0 = r4.readInt()
                r3.barColor = r0
                int r0 = r4.readInt()
                r3.rimWidth = r0
                int r0 = r4.readInt()
                r3.rimColor = r0
                int r0 = r4.readInt()
                r3.circleRadius = r0
                byte r0 = r4.readByte()
                if (r0 == 0) goto L4d
                r0 = r1
                goto L4e
            L4d:
                r0 = r2
            L4e:
                r3.linearProgress = r0
                byte r4 = r4.readByte()
                if (r4 == 0) goto L57
                goto L58
            L57:
                r1 = r2
            L58:
                r3.fillRadius = r1
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.oqXXK3.<init>(android.os.Parcel):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ oqXXK3(android.os.Parcel r2, vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.AnonymousClass1 r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.oqXXK3.<init>(android.os.Parcel, vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        oqXXK3(android.os.Parcelable r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.oqXXK3.<init>(android.os.Parcelable):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(android.os.Parcel r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                super.writeToParcel(r2, r3)
                float r3 = r1.mProgress
                r2.writeFloat(r3)
                float r3 = r1.mTargetProgress
                r2.writeFloat(r3)
                boolean r3 = r1.isSpinning
                byte r3 = (byte) r3
                r2.writeByte(r3)
                float r3 = r1.spinSpeed
                r2.writeFloat(r3)
                int r3 = r1.barWidth
                r2.writeInt(r3)
                int r3 = r1.barColor
                r2.writeInt(r3)
                int r3 = r1.rimWidth
                r2.writeInt(r3)
                int r3 = r1.rimColor
                r2.writeInt(r3)
                int r3 = r1.circleRadius
                r2.writeInt(r3)
                boolean r3 = r1.linearProgress
                byte r3 = (byte) r3
                r2.writeByte(r3)
                boolean r3 = r1.fillRadius
                byte r3 = (byte) r3
                r2.writeByte(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.oqXXK3.writeToParcel(android.os.Parcel, int):void");
        }
    }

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
            r1 = 0
            java.lang.String r0 = "DnZn"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.TAG = r0
            goto Le
        La:
            r0 = 1
            if (r0 == 0) goto La
            goto Le
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public gE1Ud1(android.content.Context r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.<init>(r5)
            r5 = 16
            r4.barLength = r5
            r5 = 270(0x10e, float:3.78E-43)
            r4.barMaxLength = r5
            r0 = 200(0xc8, double:9.9E-322)
            r4.pauseGrowingTime = r0
            r5 = 28
            r4.circleRadius = r5
            r5 = 4
            r4.barWidth = r5
            r4.rimWidth = r5
            r5 = 0
            r4.fillRadius = r5
            r0 = 0
            r4.timeStartGrowing = r0
            r0 = 4646800021772042240(0x407cc00000000000, double:460.0)
            r4.barSpinCycleTime = r0
            r0 = 0
            r4.barExtraLength = r0
            r1 = 1
            r4.barGrowingFromFront = r1
            r1 = 0
            r4.pausedTimeWithoutGrowing = r1
            r3 = -1442840576(0xffffffffaa000000, float:-1.1368684E-13)
            r4.barColor = r3
            r3 = 16777215(0xffffff, float:2.3509886E-38)
            r4.rimColor = r3
            android.graphics.Paint r3 = new android.graphics.Paint
            r3.<init>()
            r4.barPaint = r3
            android.graphics.Paint r3 = new android.graphics.Paint
            r3.<init>()
            r4.rimPaint = r3
            android.graphics.RectF r3 = new android.graphics.RectF
            r3.<init>()
            r4.circleBounds = r3
            r3 = 1130758144(0x43660000, float:230.0)
            r4.spinSpeed = r3
            r4.lastTimeAnimated = r1
            r4.mProgress = r0
            r4.mTargetProgress = r0
            r4.isSpinning = r5
            r4.tMcyw1()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public gE1Ud1(android.content.Context r6, android.util.AttributeSet r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5.<init>(r6, r7)
            r0 = 16
            r5.barLength = r0
            r0 = 270(0x10e, float:3.78E-43)
            r5.barMaxLength = r0
            r0 = 200(0xc8, double:9.9E-322)
            r5.pauseGrowingTime = r0
            r0 = 28
            r5.circleRadius = r0
            r0 = 4
            r5.barWidth = r0
            r5.rimWidth = r0
            r0 = 0
            r5.fillRadius = r0
            r1 = 0
            r5.timeStartGrowing = r1
            r1 = 4646800021772042240(0x407cc00000000000, double:460.0)
            r5.barSpinCycleTime = r1
            r1 = 0
            r5.barExtraLength = r1
            r2 = 1
            r5.barGrowingFromFront = r2
            r2 = 0
            r5.pausedTimeWithoutGrowing = r2
            r4 = -1442840576(0xffffffffaa000000, float:-1.1368684E-13)
            r5.barColor = r4
            r4 = 16777215(0xffffff, float:2.3509886E-38)
            r5.rimColor = r4
            android.graphics.Paint r4 = new android.graphics.Paint
            r4.<init>()
            r5.barPaint = r4
            android.graphics.Paint r4 = new android.graphics.Paint
            r4.<init>()
            r5.rimPaint = r4
            android.graphics.RectF r4 = new android.graphics.RectF
            r4.<init>()
            r5.circleBounds = r4
            r4 = 1130758144(0x43660000, float:230.0)
            r5.spinSpeed = r4
            r5.lastTimeAnimated = r2
            r5.mProgress = r1
            r5.mTargetProgress = r1
            r5.isSpinning = r0
            int[] r0 = vUK9P3.pSurk4.fT7l43.R.styleable.MNHudProgressWheel
            android.content.res.TypedArray r6 = r6.obtainStyledAttributes(r7, r0)
            r5.parseAttributes(r6)
            r5.tMcyw1()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void eP80T7() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Paint r0 = r3.barPaint
            int r1 = r3.barColor
            r0.setColor(r1)
            android.graphics.Paint r0 = r3.barPaint
            r1 = 1
            r0.setAntiAlias(r1)
            android.graphics.Paint r0 = r3.barPaint
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.STROKE
            r0.setStyle(r2)
            android.graphics.Paint r0 = r3.barPaint
            int r2 = r3.barWidth
            float r2 = (float) r2
            r0.setStrokeWidth(r2)
            android.graphics.Paint r0 = r3.rimPaint
            int r2 = r3.rimColor
            r0.setColor(r2)
            android.graphics.Paint r0 = r3.rimPaint
            r0.setAntiAlias(r1)
            android.graphics.Paint r0 = r3.rimPaint
            android.graphics.Paint$Style r1 = android.graphics.Paint.Style.STROKE
            r0.setStyle(r1)
            android.graphics.Paint r0 = r3.rimPaint
            int r1 = r3.rimWidth
            float r1 = (float) r1
            r0.setStrokeWidth(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.eP80T7():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void pUkbq6() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1$mVQcu4 r0 = r3.callback
            if (r0 == 0) goto L1c
            float r0 = r3.mProgress
            r1 = 1120403456(0x42c80000, float:100.0)
            float r0 = r0 * r1
            r2 = 1135869952(0x43b40000, float:360.0)
            float r0 = r0 / r2
            int r0 = java.lang.Math.round(r0)
            float r0 = (float) r0
            float r0 = r0 / r1
            vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1$mVQcu4 r1 = r3.callback
            r1.onProgressUpdate(r0)
        L1c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.pUkbq6():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void pUkbq6(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1$mVQcu4 r0 = r1.callback
            if (r0 == 0) goto Lc
            r0.onProgressUpdate(r2)
        Lc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.pUkbq6(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void parseAttributes(android.content.res.TypedArray r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r4.getContext()
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r1 = r4.barWidth
            float r1 = (float) r1
            r2 = 1
            float r1 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r1 = (int) r1
            r4.barWidth = r1
            int r1 = r4.rimWidth
            float r1 = (float) r1
            float r1 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r1 = (int) r1
            r4.rimWidth = r1
            int r1 = r4.circleRadius
            float r1 = (float) r1
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r0 = (int) r0
            r4.circleRadius = r0
            int r0 = vUK9P3.pSurk4.fT7l43.R.styleable.MNHudProgressWheel_mn_circleRadius
            int r1 = r4.circleRadius
            float r1 = (float) r1
            float r0 = r5.getDimension(r0, r1)
            int r0 = (int) r0
            r4.circleRadius = r0
            int r0 = vUK9P3.pSurk4.fT7l43.R.styleable.MNHudProgressWheel_mn_fillRadius
            r1 = 0
            boolean r0 = r5.getBoolean(r0, r1)
            r4.fillRadius = r0
            int r0 = vUK9P3.pSurk4.fT7l43.R.styleable.MNHudProgressWheel_mn_barWidth
            int r2 = r4.barWidth
            float r2 = (float) r2
            float r0 = r5.getDimension(r0, r2)
            int r0 = (int) r0
            r4.barWidth = r0
            int r0 = vUK9P3.pSurk4.fT7l43.R.styleable.MNHudProgressWheel_mn_rimWidth
            int r2 = r4.rimWidth
            float r2 = (float) r2
            float r0 = r5.getDimension(r0, r2)
            int r0 = (int) r0
            r4.rimWidth = r0
            int r0 = vUK9P3.pSurk4.fT7l43.R.styleable.MNHudProgressWheel_mn_spinSpeed
            float r2 = r4.spinSpeed
            r3 = 1135869952(0x43b40000, float:360.0)
            float r2 = r2 / r3
            float r0 = r5.getFloat(r0, r2)
            float r0 = r0 * r3
            r4.spinSpeed = r0
            int r0 = vUK9P3.pSurk4.fT7l43.R.styleable.MNHudProgressWheel_mn_barSpinCycleTime
            double r2 = r4.barSpinCycleTime
            int r2 = (int) r2
            int r0 = r5.getInt(r0, r2)
            double r2 = (double) r0
            r4.barSpinCycleTime = r2
            int r0 = vUK9P3.pSurk4.fT7l43.R.styleable.MNHudProgressWheel_mn_barColor
            int r2 = r4.barColor
            int r0 = r5.getColor(r0, r2)
            r4.barColor = r0
            int r0 = vUK9P3.pSurk4.fT7l43.R.styleable.MNHudProgressWheel_mn_rimColor
            int r2 = r4.rimColor
            int r0 = r5.getColor(r0, r2)
            r4.rimColor = r0
            int r0 = vUK9P3.pSurk4.fT7l43.R.styleable.MNHudProgressWheel_mn_linearProgress
            boolean r0 = r5.getBoolean(r0, r1)
            r4.linearProgress = r0
            int r0 = vUK9P3.pSurk4.fT7l43.R.styleable.MNHudProgressWheel_mn_progressIndeterminate
            boolean r0 = r5.getBoolean(r0, r1)
            if (r0 == 0) goto L9e
            r4.spin()
        L9e:
            r5.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.parseAttributes(android.content.res.TypedArray):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void qLXVV5(long r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r4.pausedTimeWithoutGrowing
            r2 = 200(0xc8, double:9.9E-322)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 < 0) goto L56
            double r0 = r4.timeStartGrowing
            double r5 = (double) r5
            double r0 = r0 + r5
            r4.timeStartGrowing = r0
            double r5 = r4.barSpinCycleTime
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 <= 0) goto L26
            double r0 = r0 - r5
            r4.timeStartGrowing = r0
            r0 = 0
            r4.pausedTimeWithoutGrowing = r0
            boolean r0 = r4.barGrowingFromFront
            r0 = r0 ^ 1
            r4.barGrowingFromFront = r0
        L26:
            double r0 = r4.timeStartGrowing
            double r0 = r0 / r5
            r5 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r0 = r0 + r5
            r5 = 4614256656552045848(0x400921fb54442d18, double:3.141592653589793)
            double r0 = r0 * r5
            double r5 = java.lang.Math.cos(r0)
            float r5 = (float) r5
            r6 = 1073741824(0x40000000, float:2.0)
            float r5 = r5 / r6
            r6 = 1056964608(0x3f000000, float:0.5)
            float r5 = r5 + r6
            boolean r6 = r4.barGrowingFromFront
            r0 = 1132331008(0x437e0000, float:254.0)
            if (r6 == 0) goto L47
            float r5 = r5 * r0
            r4.barExtraLength = r5
            goto L59
        L47:
            r6 = 1065353216(0x3f800000, float:1.0)
            float r6 = r6 - r5
            float r6 = r6 * r0
            float r5 = r4.mProgress
            float r0 = r4.barExtraLength
            float r0 = r0 - r6
            float r5 = r5 + r0
            r4.mProgress = r5
            r4.barExtraLength = r6
            goto L59
        L56:
            long r0 = r0 + r5
            r4.pausedTimeWithoutGrowing = r0
        L59:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.qLXVV5(long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void tMcyw1() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r3.getContext()
            android.content.ContentResolver r0 = r0.getContentResolver()
            java.lang.String r1 = "DnZD"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r2 = 1065353216(0x3f800000, float:1.0)
            float r0 = android.provider.Settings.Global.getFloat(r0, r1, r2)
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L20
            r0 = 1
            goto L21
        L20:
            r0 = 0
        L21:
            r3.shouldAnimate = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.tMcyw1():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void wGRf39(int r7, int r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.getPaddingTop()
            int r1 = r6.getPaddingBottom()
            int r2 = r6.getPaddingLeft()
            int r3 = r6.getPaddingRight()
            boolean r4 = r6.fillRadius
            if (r4 != 0) goto L4f
            int r7 = r7 - r2
            int r7 = r7 - r3
            int r3 = r8 - r1
            int r3 = r3 - r0
            int r3 = java.lang.Math.min(r7, r3)
            int r4 = r6.circleRadius
            int r4 = r4 * 2
            int r5 = r6.barWidth
            int r5 = r5 * 2
            int r4 = r4 - r5
            int r3 = java.lang.Math.min(r3, r4)
            int r7 = r7 - r3
            int r7 = r7 / 2
            int r7 = r7 + r2
            int r8 = r8 - r0
            int r8 = r8 - r1
            int r8 = r8 - r3
            int r8 = r8 / 2
            int r8 = r8 + r0
            android.graphics.RectF r0 = new android.graphics.RectF
            int r1 = r6.barWidth
            int r2 = r7 + r1
            float r2 = (float) r2
            int r4 = r8 + r1
            float r4 = (float) r4
            int r7 = r7 + r3
            int r7 = r7 - r1
            float r7 = (float) r7
            int r8 = r8 + r3
            int r8 = r8 - r1
            float r8 = (float) r8
            r0.<init>(r2, r4, r7, r8)
            r6.circleBounds = r0
            goto L62
        L4f:
            android.graphics.RectF r4 = new android.graphics.RectF
            int r5 = r6.barWidth
            int r2 = r2 + r5
            float r2 = (float) r2
            int r0 = r0 + r5
            float r0 = (float) r0
            int r7 = r7 - r3
            int r7 = r7 - r5
            float r7 = (float) r7
            int r8 = r8 - r1
            int r8 = r8 - r5
            float r8 = (float) r8
            r4.<init>(r2, r0, r7, r8)
            r6.circleBounds = r4
        L62:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.wGRf39(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getBarColor() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.barColor
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.getBarColor():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getBarWidth() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.barWidth
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.getBarWidth():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getCircleRadius() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.circleRadius
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.getCircleRadius():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getProgress() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.isSpinning
            if (r0 == 0) goto Lc
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            goto L11
        Lc:
            float r0 = r2.mProgress
            r1 = 1135869952(0x43b40000, float:360.0)
            float r0 = r0 / r1
        L11:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.getProgress():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getRimColor() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.rimColor
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.getRimColor():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getRimWidth() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.rimWidth
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.getRimWidth():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getSpinSpeed() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r2.spinSpeed
            r1 = 1135869952(0x43b40000, float:360.0)
            float r0 = r0 / r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.getSpinSpeed():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isSpinning() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isSpinning
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.isSpinning():boolean");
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
    protected void onDraw(android.graphics.Canvas r14) {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.onDraw(android.graphics.Canvas):void");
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
    protected void onMeasure(int r7, int r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onMeasure(r7, r8)
            int r0 = r6.circleRadius
            int r1 = r6.getPaddingLeft()
            int r0 = r0 + r1
            int r1 = r6.getPaddingRight()
            int r0 = r0 + r1
            int r1 = r6.circleRadius
            int r2 = r6.getPaddingTop()
            int r1 = r1 + r2
            int r2 = r6.getPaddingBottom()
            int r1 = r1 + r2
            int r2 = android.view.View.MeasureSpec.getMode(r7)
            int r7 = android.view.View.MeasureSpec.getSize(r7)
            int r3 = android.view.View.MeasureSpec.getMode(r8)
            int r8 = android.view.View.MeasureSpec.getSize(r8)
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = 1073741824(0x40000000, float:2.0)
            if (r2 != r5) goto L38
            r0 = r7
            goto L3e
        L38:
            if (r2 != r4) goto L3e
            int r0 = java.lang.Math.min(r0, r7)
        L3e:
            if (r3 == r5) goto L4a
            if (r2 != r5) goto L43
            goto L4a
        L43:
            if (r3 != r4) goto L4b
            int r1 = java.lang.Math.min(r1, r8)
            goto L4b
        L4a:
            r1 = r8
        L4b:
            r6.setMeasuredDimension(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.onMeasure(int, int):void");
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
    public void onRestoreInstanceState(android.os.Parcelable r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3 instanceof vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.oqXXK3
            if (r0 != 0) goto Ld
            super.onRestoreInstanceState(r3)
            return
        Ld:
            vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1$oqXXK3 r3 = (vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.oqXXK3) r3
            android.os.Parcelable r0 = r3.getSuperState()
            super.onRestoreInstanceState(r0)
            float r0 = r3.mProgress
            r2.mProgress = r0
            float r0 = r3.mTargetProgress
            r2.mTargetProgress = r0
            boolean r0 = r3.isSpinning
            r2.isSpinning = r0
            float r0 = r3.spinSpeed
            r2.spinSpeed = r0
            int r0 = r3.barWidth
            r2.barWidth = r0
            int r0 = r3.barColor
            r2.barColor = r0
            int r0 = r3.rimWidth
            r2.rimWidth = r0
            int r0 = r3.rimColor
            r2.rimColor = r0
            int r0 = r3.circleRadius
            r2.circleRadius = r0
            boolean r0 = r3.linearProgress
            r2.linearProgress = r0
            boolean r3 = r3.fillRadius
            r2.fillRadius = r3
            long r0 = android.os.SystemClock.uptimeMillis()
            r2.lastTimeAnimated = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.onRestoreInstanceState(android.os.Parcelable):void");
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
    public android.os.Parcelable onSaveInstanceState() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Parcelable r0 = super.onSaveInstanceState()
            vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1$oqXXK3 r1 = new vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1$oqXXK3
            r1.<init>(r0)
            float r0 = r2.mProgress
            r1.mProgress = r0
            float r0 = r2.mTargetProgress
            r1.mTargetProgress = r0
            boolean r0 = r2.isSpinning
            r1.isSpinning = r0
            float r0 = r2.spinSpeed
            r1.spinSpeed = r0
            int r0 = r2.barWidth
            r1.barWidth = r0
            int r0 = r2.barColor
            r1.barColor = r0
            int r0 = r2.rimWidth
            r1.rimWidth = r0
            int r0 = r2.rimColor
            r1.rimColor = r0
            int r0 = r2.circleRadius
            r1.circleRadius = r0
            boolean r0 = r2.linearProgress
            r1.linearProgress = r0
            boolean r0 = r2.fillRadius
            r1.fillRadius = r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.onSaveInstanceState():android.os.Parcelable");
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
    protected void onSizeChanged(int r2, int r3, int r4, int r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onSizeChanged(r2, r3, r4, r5)
            r1.wGRf39(r2, r3)
            r1.eP80T7()
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.onSizeChanged(int, int, int, int):void");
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
    protected void onVisibilityChanged(android.view.View r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onVisibilityChanged(r2, r3)
            if (r3 != 0) goto L10
            long r2 = android.os.SystemClock.uptimeMillis()
            r1.lastTimeAnimated = r2
        L10:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.onVisibilityChanged(android.view.View, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void resetCount() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.mProgress = r0
            r1.mTargetProgress = r0
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.resetCount():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setBarColor(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.barColor = r2
            r1.eP80T7()
            boolean r2 = r1.isSpinning
            if (r2 != 0) goto L11
            r1.invalidate()
        L11:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.setBarColor(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setBarWidth(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.barWidth = r2
            boolean r2 = r1.isSpinning
            if (r2 != 0) goto Le
            r1.invalidate()
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.setBarWidth(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setCallback(vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.mVQcu4 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.callback = r2
            boolean r2 = r1.isSpinning
            if (r2 != 0) goto Le
            r1.pUkbq6()
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.setCallback(vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1$mVQcu4):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setCircleRadius(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.circleRadius = r2
            boolean r2 = r1.isSpinning
            if (r2 != 0) goto Le
            r1.invalidate()
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.setCircleRadius(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setInstantProgress(float r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.isSpinning
            r1 = 0
            if (r0 == 0) goto Lf
            r3.mProgress = r1
            r0 = 0
            r3.isSpinning = r0
        Lf:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 <= 0) goto L17
            float r4 = r4 - r0
            goto L1c
        L17:
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 >= 0) goto L1c
            r4 = r1
        L1c:
            float r0 = r3.mTargetProgress
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 != 0) goto L23
            return
        L23:
            r0 = 1135869952(0x43b40000, float:360.0)
            float r4 = r4 * r0
            float r4 = java.lang.Math.min(r4, r0)
            r3.mTargetProgress = r4
            r3.mProgress = r4
            long r0 = android.os.SystemClock.uptimeMillis()
            r3.lastTimeAnimated = r0
            r3.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.setInstantProgress(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setLinearProgress(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.linearProgress = r2
            boolean r2 = r1.isSpinning
            if (r2 != 0) goto Le
            r1.invalidate()
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.setLinearProgress(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setProgress(float r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.isSpinning
            r1 = 0
            if (r0 == 0) goto L12
            r3.mProgress = r1
            r0 = 0
            r3.isSpinning = r0
            r3.pUkbq6()
        L12:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 <= 0) goto L1a
            float r4 = r4 - r0
            goto L1f
        L1a:
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 >= 0) goto L1f
            r4 = r1
        L1f:
            float r0 = r3.mTargetProgress
            int r1 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r1 != 0) goto L26
            return
        L26:
            float r1 = r3.mProgress
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L32
            long r0 = android.os.SystemClock.uptimeMillis()
            r3.lastTimeAnimated = r0
        L32:
            r0 = 1135869952(0x43b40000, float:360.0)
            float r4 = r4 * r0
            float r4 = java.lang.Math.min(r4, r0)
            r3.mTargetProgress = r4
            r3.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.setProgress(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setRimColor(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.rimColor = r2
            r1.eP80T7()
            boolean r2 = r1.isSpinning
            if (r2 != 0) goto L11
            r1.invalidate()
        L11:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.setRimColor(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setRimWidth(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.rimWidth = r2
            boolean r2 = r1.isSpinning
            if (r2 != 0) goto Le
            r1.invalidate()
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.setRimWidth(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setSpinSpeed(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1135869952(0x43b40000, float:360.0)
            float r2 = r2 * r0
            r1.spinSpeed = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.setSpinSpeed(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void spin() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = android.os.SystemClock.uptimeMillis()
            r2.lastTimeAnimated = r0
            r0 = 1
            r2.isSpinning = r0
            r2.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.spin():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void stopSpinning() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.isSpinning = r0
            r0 = 0
            r1.mProgress = r0
            r1.mTargetProgress = r0
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.pSurk4.fT7l43.mUdVZ1.gE1Ud1.stopSpinning():void");
    }
}
