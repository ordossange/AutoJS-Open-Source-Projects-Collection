package vUK9P3.vj.teUXU7.daLbx7;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import java.util.List;
import ucu082.tv5zP4.jH2Jx5;

/* JADX INFO: loaded from: classes2.dex */
public class mndcG5 extends RelativeLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    private static final String SHOW_GUIDE_PREFIX = jH2Jx5.s7Rg00("DDLG");
    private final String TAG;
    private int backgroundColor;
    private Bitmap bitmap;
    private int[] center;
    private View customGuideView;
    private fc1t91 direction;
    private boolean first;
    private RelativeLayout guideViewLayout;
    private boolean isMeasured;
    private int[] location;
    private Paint mBackgroundPaint;
    private Paint mCirclePaint;
    private Context mContent;
    private List<View> mViews;
    private urx7J2 myShape;
    boolean needDraw;
    private int offsetX;
    private int offsetY;
    private boolean onClickExit;
    private fidg69 onclickListener;
    private PorterDuffXfermode porterDuffXfermode;
    private int radius;
    private View targetView;
    private Canvas temp;

    /* JADX INFO: renamed from: vUK9P3.vj.teUXU7.daLbx7.mndcG5$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$vj$gcashperaoutlet$widget$GuideView$Direction;
        static final /* synthetic */ int[] $SwitchMap$com$vj$gcashperaoutlet$widget$GuideView$MyShape;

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
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$urx7J2[] r0 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.urx7J2.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                vUK9P3.vj.teUXU7.daLbx7.mndcG5.AnonymousClass2.$SwitchMap$com$vj$gcashperaoutlet$widget$GuideView$MyShape = r0
                r1 = 1
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$urx7J2 r2 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.urx7J2.CIRCULAR     // Catch: java.lang.NoSuchFieldError -> L17
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L17
            L17:
                r0 = 2
                int[] r2 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.AnonymousClass2.$SwitchMap$com$vj$gcashperaoutlet$widget$GuideView$MyShape     // Catch: java.lang.NoSuchFieldError -> L22
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$urx7J2 r3 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.urx7J2.ELLIPSE     // Catch: java.lang.NoSuchFieldError -> L22
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2[r3] = r0     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                r2 = 3
                int[] r3 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.AnonymousClass2.$SwitchMap$com$vj$gcashperaoutlet$widget$GuideView$MyShape     // Catch: java.lang.NoSuchFieldError -> L2d
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$urx7J2 r4 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.urx7J2.RECTANGULAR     // Catch: java.lang.NoSuchFieldError -> L2d
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2d
                r3[r4] = r2     // Catch: java.lang.NoSuchFieldError -> L2d
            L2d:
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91[] r3 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                vUK9P3.vj.teUXU7.daLbx7.mndcG5.AnonymousClass2.$SwitchMap$com$vj$gcashperaoutlet$widget$GuideView$Direction = r3
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91 r4 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.TOP     // Catch: java.lang.NoSuchFieldError -> L3e
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r3[r4] = r1     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                int[] r1 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.AnonymousClass2.$SwitchMap$com$vj$gcashperaoutlet$widget$GuideView$Direction     // Catch: java.lang.NoSuchFieldError -> L48
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91 r3 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.LEFT     // Catch: java.lang.NoSuchFieldError -> L48
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L48
                r1[r3] = r0     // Catch: java.lang.NoSuchFieldError -> L48
            L48:
                int[] r0 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.AnonymousClass2.$SwitchMap$com$vj$gcashperaoutlet$widget$GuideView$Direction     // Catch: java.lang.NoSuchFieldError -> L52
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91 r1 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.BOTTOM     // Catch: java.lang.NoSuchFieldError -> L52
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L52
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L52
            L52:
                int[] r0 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.AnonymousClass2.$SwitchMap$com$vj$gcashperaoutlet$widget$GuideView$Direction     // Catch: java.lang.NoSuchFieldError -> L5d
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91 r1 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.RIGHT     // Catch: java.lang.NoSuchFieldError -> L5d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5d
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L5d
            L5d:
                int[] r0 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.AnonymousClass2.$SwitchMap$com$vj$gcashperaoutlet$widget$GuideView$Direction     // Catch: java.lang.NoSuchFieldError -> L68
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91 r1 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.LEFT_TOP     // Catch: java.lang.NoSuchFieldError -> L68
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L68
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L68
            L68:
                int[] r0 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.AnonymousClass2.$SwitchMap$com$vj$gcashperaoutlet$widget$GuideView$Direction     // Catch: java.lang.NoSuchFieldError -> L73
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91 r1 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.LEFT_BOTTOM     // Catch: java.lang.NoSuchFieldError -> L73
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L73
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L73
            L73:
                int[] r0 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.AnonymousClass2.$SwitchMap$com$vj$gcashperaoutlet$widget$GuideView$Direction     // Catch: java.lang.NoSuchFieldError -> L7e
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91 r1 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.RIGHT_TOP     // Catch: java.lang.NoSuchFieldError -> L7e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L7e
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L7e
            L7e:
                int[] r0 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.AnonymousClass2.$SwitchMap$com$vj$gcashperaoutlet$widget$GuideView$Direction     // Catch: java.lang.NoSuchFieldError -> L8a
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91 r1 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.RIGHT_BOTTOM     // Catch: java.lang.NoSuchFieldError -> L8a
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L8a
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L8a
            L8a:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.AnonymousClass2.<clinit>():void");
        }
    }

    public static class cEE2p5 {
        static mndcG5 guiderView;
        static cEE2p5 instance;
        Context mContext;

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
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$cEE2p5 r0 = new vUK9P3.vj.teUXU7.daLbx7.mndcG5$cEE2p5
                r0.<init>()
                vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.instance = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private cEE2p5() {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public cEE2p5(android.content.Context r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.mContext = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.<init>(android.content.Context):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5 newInstance(android.content.Context r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.vj.teUXU7.daLbx7.mndcG5 r0 = new vUK9P3.vj.teUXU7.daLbx7.mndcG5
                r0.<init>(r1)
                vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.guiderView = r0
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$cEE2p5 r1 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.instance
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.newInstance(android.content.Context):vUK9P3.vj.teUXU7.daLbx7.mndcG5$cEE2p5");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public vUK9P3.vj.teUXU7.daLbx7.mndcG5 build() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.vj.teUXU7.daLbx7.mndcG5 r0 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.guiderView
                vUK9P3.vj.teUXU7.daLbx7.mndcG5.access$100(r0)
                vUK9P3.vj.teUXU7.daLbx7.mndcG5 r0 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.guiderView
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.build():vUK9P3.vj.teUXU7.daLbx7.mndcG5");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5 setBgColor(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.vj.teUXU7.daLbx7.mndcG5 r0 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.guiderView
                r0.setBgColor(r2)
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$cEE2p5 r2 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.instance
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.setBgColor(int):vUK9P3.vj.teUXU7.daLbx7.mndcG5$cEE2p5");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5 setCenter(int r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.vj.teUXU7.daLbx7.mndcG5 r0 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.guiderView
                int[] r2 = new int[]{r2, r3}
                r0.setCenter(r2)
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$cEE2p5 r2 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.instance
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.setCenter(int, int):vUK9P3.vj.teUXU7.daLbx7.mndcG5$cEE2p5");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5 setCustomGuideView(android.view.View r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.vj.teUXU7.daLbx7.mndcG5 r0 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.guiderView
                r0.setCustomGuideView(r2)
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$cEE2p5 r2 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.instance
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.setCustomGuideView(android.view.View):vUK9P3.vj.teUXU7.daLbx7.mndcG5$cEE2p5");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5 setDirction(vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91 r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.vj.teUXU7.daLbx7.mndcG5 r0 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.guiderView
                r0.setDirection(r2)
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$cEE2p5 r2 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.instance
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.setDirction(vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91):vUK9P3.vj.teUXU7.daLbx7.mndcG5$cEE2p5");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5 setOffset(int r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.vj.teUXU7.daLbx7.mndcG5 r0 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.guiderView
                r0.setOffsetX(r2)
                vUK9P3.vj.teUXU7.daLbx7.mndcG5 r2 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.guiderView
                r2.setOffsetY(r3)
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$cEE2p5 r2 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.instance
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.setOffset(int, int):vUK9P3.vj.teUXU7.daLbx7.mndcG5$cEE2p5");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5 setOnclickExit(boolean r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.vj.teUXU7.daLbx7.mndcG5 r0 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.guiderView
                r0.setOnClickExit(r2)
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$cEE2p5 r2 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.instance
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.setOnclickExit(boolean):vUK9P3.vj.teUXU7.daLbx7.mndcG5$cEE2p5");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5 setOnclickListener(vUK9P3.vj.teUXU7.daLbx7.mndcG5.fidg69 r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.vj.teUXU7.daLbx7.mndcG5 r0 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.guiderView
                r0.setOnclickListener(r2)
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$cEE2p5 r2 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.instance
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.setOnclickListener(vUK9P3.vj.teUXU7.daLbx7.mndcG5$fidg69):vUK9P3.vj.teUXU7.daLbx7.mndcG5$cEE2p5");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5 setRadius(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.vj.teUXU7.daLbx7.mndcG5 r0 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.guiderView
                r0.setRadius(r2)
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$cEE2p5 r2 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.instance
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.setRadius(int):vUK9P3.vj.teUXU7.daLbx7.mndcG5$cEE2p5");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5 setShape(vUK9P3.vj.teUXU7.daLbx7.mndcG5.urx7J2 r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.vj.teUXU7.daLbx7.mndcG5 r0 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.guiderView
                r0.setShape(r2)
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$cEE2p5 r2 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.instance
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.setShape(vUK9P3.vj.teUXU7.daLbx7.mndcG5$urx7J2):vUK9P3.vj.teUXU7.daLbx7.mndcG5$cEE2p5");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5 setTargetView(android.view.View r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.vj.teUXU7.daLbx7.mndcG5 r0 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.guiderView
                r0.setTargetView(r2)
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$cEE2p5 r2 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.instance
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.setTargetView(android.view.View):vUK9P3.vj.teUXU7.daLbx7.mndcG5$cEE2p5");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5 showOnce() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.vj.teUXU7.daLbx7.mndcG5 r0 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.guiderView
                r0.showOnce()
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$cEE2p5 r0 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.instance
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.cEE2p5.showOnce():vUK9P3.vj.teUXU7.daLbx7.mndcG5$cEE2p5");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class fc1t91 {
        private static final /* synthetic */ fc1t91[] $VALUES;
        public static final fc1t91 BOTTOM;
        public static final fc1t91 LEFT;
        public static final fc1t91 LEFT_BOTTOM;
        public static final fc1t91 LEFT_TOP;
        public static final fc1t91 RIGHT;
        public static final fc1t91 RIGHT_BOTTOM;
        public static final fc1t91 RIGHT_TOP;
        public static final fc1t91 TOP;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static /* synthetic */ vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91[] $values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91 r0 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.LEFT
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91 r1 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.TOP
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91 r2 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.RIGHT
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91 r3 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.BOTTOM
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91 r4 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.LEFT_TOP
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91 r5 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.LEFT_BOTTOM
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91 r6 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.RIGHT_TOP
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91 r7 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.RIGHT_BOTTOM
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91[] r0 = new vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91[]{r0, r1, r2, r3, r4, r5, r6, r7}
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.$values():vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91[]");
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
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91 r0 = new vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91
                java.lang.String r1 = "DDLA"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 0
                r0.<init>(r1, r2)
                vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.LEFT = r0
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91 r0 = new vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91
                java.lang.String r1 = "DDL6"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 1
                r0.<init>(r1, r2)
                vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.TOP = r0
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91 r0 = new vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91
                java.lang.String r1 = "DDL5"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 2
                r0.<init>(r1, r2)
                vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.RIGHT = r0
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91 r0 = new vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91
                java.lang.String r1 = "DDL9"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 3
                r0.<init>(r1, r2)
                vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.BOTTOM = r0
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91 r0 = new vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91
                java.lang.String r1 = "DDLr"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 4
                r0.<init>(r1, r2)
                vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.LEFT_TOP = r0
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91 r0 = new vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91
                java.lang.String r1 = "DDLX"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 5
                r0.<init>(r1, r2)
                vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.LEFT_BOTTOM = r0
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91 r0 = new vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91
                java.lang.String r1 = "DDLH"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 6
                r0.<init>(r1, r2)
                vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.RIGHT_TOP = r0
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91 r0 = new vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91
                java.lang.String r1 = "DDLK"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 7
                r0.<init>(r1, r2)
                vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.RIGHT_BOTTOM = r0
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91[] r0 = $values()
                vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private fc1t91(java.lang.String r2, int r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91 valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91> r0 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91 r1 = (vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.valueOf(java.lang.String):vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91[] r0 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.$VALUES
                java.lang.Object r0 = r0.clone()
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91[] r0 = (vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91.values():vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91[]");
        }
    }

    public interface fidg69 {
        void onClickedGuideView();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class urx7J2 {
        private static final /* synthetic */ urx7J2[] $VALUES;
        public static final urx7J2 CIRCULAR;
        public static final urx7J2 ELLIPSE;
        public static final urx7J2 RECTANGULAR;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static /* synthetic */ vUK9P3.vj.teUXU7.daLbx7.mndcG5.urx7J2[] $values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$urx7J2 r0 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.urx7J2.CIRCULAR
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$urx7J2 r1 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.urx7J2.ELLIPSE
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$urx7J2 r2 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.urx7J2.RECTANGULAR
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$urx7J2[] r0 = new vUK9P3.vj.teUXU7.daLbx7.mndcG5.urx7J2[]{r0, r1, r2}
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.urx7J2.$values():vUK9P3.vj.teUXU7.daLbx7.mndcG5$urx7J2[]");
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
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$urx7J2 r0 = new vUK9P3.vj.teUXU7.daLbx7.mndcG5$urx7J2
                java.lang.String r1 = "DDLW"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 0
                r0.<init>(r1, r2)
                vUK9P3.vj.teUXU7.daLbx7.mndcG5.urx7J2.CIRCULAR = r0
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$urx7J2 r0 = new vUK9P3.vj.teUXU7.daLbx7.mndcG5$urx7J2
                java.lang.String r1 = "DDLU"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 1
                r0.<init>(r1, r2)
                vUK9P3.vj.teUXU7.daLbx7.mndcG5.urx7J2.ELLIPSE = r0
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$urx7J2 r0 = new vUK9P3.vj.teUXU7.daLbx7.mndcG5$urx7J2
                java.lang.String r1 = "DDLf"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 2
                r0.<init>(r1, r2)
                vUK9P3.vj.teUXU7.daLbx7.mndcG5.urx7J2.RECTANGULAR = r0
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$urx7J2[] r0 = $values()
                vUK9P3.vj.teUXU7.daLbx7.mndcG5.urx7J2.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.urx7J2.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private urx7J2(java.lang.String r2, int r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.urx7J2.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static vUK9P3.vj.teUXU7.daLbx7.mndcG5.urx7J2 valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<vUK9P3.vj.teUXU7.daLbx7.mndcG5$urx7J2> r0 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.urx7J2.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$urx7J2 r1 = (vUK9P3.vj.teUXU7.daLbx7.mndcG5.urx7J2) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.urx7J2.valueOf(java.lang.String):vUK9P3.vj.teUXU7.daLbx7.mndcG5$urx7J2");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static vUK9P3.vj.teUXU7.daLbx7.mndcG5.urx7J2[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$urx7J2[] r0 = vUK9P3.vj.teUXU7.daLbx7.mndcG5.urx7J2.$VALUES
                java.lang.Object r0 = r0.clone()
                vUK9P3.vj.teUXU7.daLbx7.mndcG5$urx7J2[] r0 = (vUK9P3.vj.teUXU7.daLbx7.mndcG5.urx7J2[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.urx7J2.values():vUK9P3.vj.teUXU7.daLbx7.mndcG5$urx7J2[]");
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
    public mndcG5(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            java.lang.Class r0 = r1.getClass()
            java.lang.String r0 = r0.getSimpleName()
            r1.TAG = r0
            r0 = 1
            r1.first = r0
            r1.needDraw = r0
            r1.mContent = r2
            r1.init()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void a1dUj2() {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.a1dUj2():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.vj.teUXU7.daLbx7.mndcG5.fidg69 access$000(vUK9P3.vj.teUXU7.daLbx7.mndcG5 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.daLbx7.mndcG5$fidg69 r1 = r1.onclickListener
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.access$000(vUK9P3.vj.teUXU7.daLbx7.mndcG5):vUK9P3.vj.teUXU7.daLbx7.mndcG5$fidg69");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$100(vUK9P3.vj.teUXU7.daLbx7.mndcG5 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.yXeFE7()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.access$100(vUK9P3.vj.teUXU7.daLbx7.mndcG5):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void drawBackground(android.graphics.Canvas r10) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.drawBackground(android.graphics.Canvas):void");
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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.init():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int[] lkE661() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2
            int[] r0 = new int[r0]
            r1 = 0
            r2 = -1
            r0[r1] = r2
            r3 = 1
            r0[r3] = r2
            boolean r2 = r4.isMeasured
            if (r2 == 0) goto L23
            android.view.View r2 = r4.targetView
            int r2 = r2.getWidth()
            r0[r1] = r2
            android.view.View r1 = r4.targetView
            int r1 = r1.getHeight()
            r0[r3] = r1
        L23:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.lkE661():int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int u13im6() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.isMeasured
            if (r0 == 0) goto L20
            int[] r0 = r4.lkE661()
            r1 = 0
            r1 = r0[r1]
            r2 = 1
            r0 = r0[r2]
            int r1 = r1 * r1
            int r0 = r0 * r0
            int r1 = r1 + r0
            double r0 = (double) r1
            double r0 = java.lang.Math.sqrt(r0)
            r2 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r0 = r0 / r2
            int r0 = (int) r0
            return r0
        L20:
            r0 = -1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.u13im6():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.String vZm1s0(android.view.View r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DDLh"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.<init>(r1)
            int r3 = r3.getId()
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r3 = r3.toString()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.vZm1s0(android.view.View):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void yXeFE7() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.onClickExit
            vUK9P3.vj.teUXU7.daLbx7.mndcG5$1 r1 = new vUK9P3.vj.teUXU7.daLbx7.mndcG5$1
            r1.<init>(r2, r0)
            r2.setOnClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.yXeFE7():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean yxk3A9() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r3.targetView
            if (r0 != 0) goto Lb
            r0 = 1
            return r0
        Lb:
            android.content.Context r0 = r3.mContent
            java.lang.String r1 = r3.TAG
            r2 = 0
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r1, r2)
            android.view.View r1 = r3.targetView
            java.lang.String r1 = r3.vZm1s0(r1)
            boolean r0 = r0.getBoolean(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.yxk3A9():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int[] getCenter() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r1.center
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.getCenter():int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int[] getLocation() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = r1.location
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.getLocation():int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getRadius() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.radius
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.getRadius():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.view.View getTargetView() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r1.targetView
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.getTargetView():android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void hide() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r2.TAG
            java.lang.String r1 = "DDLp"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            android.util.Log.v(r0, r1)
            android.view.View r0 = r2.customGuideView
            if (r0 == 0) goto L34
            android.view.View r0 = r2.targetView
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            r0.removeOnGlobalLayoutListener(r2)
            r2.removeAllViews()
            android.content.Context r0 = r2.mContent
            android.app.Activity r0 = (android.app.Activity) r0
            android.view.Window r0 = r0.getWindow()
            android.view.View r0 = r0.getDecorView()
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            r0.removeView(r2)
            r2.restoreState()
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.hide():void");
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
    protected void onDraw(android.graphics.Canvas r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onDraw(r3)
            java.lang.String r0 = r2.TAG
            java.lang.String r1 = "DDLy"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            android.util.Log.v(r0, r1)
            boolean r0 = r2.isMeasured
            if (r0 != 0) goto L18
            return
        L18:
            android.view.View r0 = r2.targetView
            if (r0 != 0) goto L1d
            return
        L1d:
            r2.drawBackground(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.onDraw(android.graphics.Canvas):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r6.isMeasured
            if (r0 == 0) goto La
            return
        La:
            android.view.View r0 = r6.targetView
            int r0 = r0.getHeight()
            r1 = 1
            if (r0 <= 0) goto L1d
            android.view.View r0 = r6.targetView
            int r0 = r0.getWidth()
            if (r0 <= 0) goto L1d
            r6.isMeasured = r1
        L1d:
            int[] r0 = r6.center
            if (r0 != 0) goto L4e
            r0 = 2
            int[] r2 = new int[r0]
            r6.location = r2
            android.view.View r3 = r6.targetView
            r3.getLocationInWindow(r2)
            int[] r2 = new int[r0]
            r6.center = r2
            int[] r3 = r6.location
            r4 = 0
            r3 = r3[r4]
            android.view.View r5 = r6.targetView
            int r5 = r5.getWidth()
            int r5 = r5 / r0
            int r3 = r3 + r5
            r2[r4] = r3
            int[] r2 = r6.center
            int[] r3 = r6.location
            r3 = r3[r1]
            android.view.View r4 = r6.targetView
            int r4 = r4.getHeight()
            int r4 = r4 / r0
            int r3 = r3 + r4
            r2[r1] = r3
        L4e:
            int r0 = r6.radius
            if (r0 != 0) goto L58
            int r0 = r6.u13im6()
            r6.radius = r0
        L58:
            r6.a1dUj2()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.onGlobalLayout():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void restoreState() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r2.TAG
            java.lang.String r1 = "DDLl"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            android.util.Log.v(r0, r1)
            r0 = 0
            r2.offsetY = r0
            r2.offsetX = r0
            r2.radius = r0
            r1 = 0
            r2.mCirclePaint = r1
            r2.mBackgroundPaint = r1
            r2.isMeasured = r0
            r2.center = r1
            r2.porterDuffXfermode = r1
            r2.bitmap = r1
            r0 = 1
            r2.needDraw = r0
            r2.temp = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.restoreState():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setBgColor(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.backgroundColor = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.setBgColor(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setCenter(int[] r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.center = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.setCenter(int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setCustomGuideView(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.customGuideView = r2
            boolean r2 = r1.first
            if (r2 != 0) goto Le
            r1.restoreState()
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.setCustomGuideView(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setDirection(vUK9P3.vj.teUXU7.daLbx7.mndcG5.fc1t91 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.direction = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.setDirection(vUK9P3.vj.teUXU7.daLbx7.mndcG5$fc1t91):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setLocation(int[] r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.location = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.setLocation(int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setOffsetX(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.offsetX = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.setOffsetX(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setOffsetY(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.offsetY = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.setOffsetY(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setOnClickExit(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.onClickExit = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.setOnClickExit(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setOnclickListener(vUK9P3.vj.teUXU7.daLbx7.mndcG5.fidg69 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.onclickListener = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.setOnclickListener(vUK9P3.vj.teUXU7.daLbx7.mndcG5$fidg69):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setRadius(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.radius = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.setRadius(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setShape(vUK9P3.vj.teUXU7.daLbx7.mndcG5.urx7J2 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.myShape = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.setShape(vUK9P3.vj.teUXU7.daLbx7.mndcG5$urx7J2):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTargetView(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.targetView = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.setTargetView(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void show() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r2.TAG
            java.lang.String r1 = "DDLq"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            android.util.Log.v(r0, r1)
            boolean r0 = r2.yxk3A9()
            if (r0 == 0) goto L17
            return
        L17:
            android.view.View r0 = r2.targetView
            if (r0 == 0) goto L22
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            r0.addOnGlobalLayoutListener(r2)
        L22:
            r0 = 2131034871(0x7f0502f7, float:1.7680272E38)
            r2.setBackgroundResource(r0)
            android.content.Context r0 = r2.mContent
            android.app.Activity r0 = (android.app.Activity) r0
            android.view.Window r0 = r0.getWindow()
            android.view.View r0 = r0.getDecorView()
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            r0.addView(r2)
            r0 = 0
            r2.first = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.show():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void showOnce() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r3.targetView
            if (r0 == 0) goto L24
            android.content.Context r0 = r3.mContent
            java.lang.String r1 = r3.TAG
            r2 = 0
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r1, r2)
            android.content.SharedPreferences$Editor r0 = r0.edit()
            android.view.View r1 = r3.targetView
            java.lang.String r1 = r3.vZm1s0(r1)
            r2 = 1
            android.content.SharedPreferences$Editor r0 = r0.putBoolean(r1, r2)
            r0.commit()
        L24:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.daLbx7.mndcG5.showOnce():void");
    }
}
