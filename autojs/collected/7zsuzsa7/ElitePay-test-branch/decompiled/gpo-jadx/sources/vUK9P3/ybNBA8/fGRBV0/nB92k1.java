package vUK9P3.ybNBA8.fGRBV0;

import android.os.Handler;
import vUK9P3.ybNBA8.mUdVZ1.y7Pqs7;

/* JADX INFO: loaded from: classes.dex */
public final class nB92k1 extends Handler {
    public static final int WHAT_INVALIDATE_LOOP_VIEW = 1000;
    public static final int WHAT_ITEM_SELECTED = 3000;
    public static final int WHAT_SMOOTH_SCROLL = 2000;
    private final y7Pqs7 wheelView;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public nB92k1(vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.wheelView = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.fGRBV0.nB92k1.<init>(vUK9P3.ybNBA8.mUdVZ1.y7Pqs7):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.os.Handler
    public final void handleMessage(android.os.Message r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2.what
            r0 = 1000(0x3e8, float:1.401E-42)
            if (r2 == r0) goto L22
            r0 = 2000(0x7d0, float:2.803E-42)
            if (r2 == r0) goto L1a
            r0 = 3000(0xbb8, float:4.204E-42)
            if (r2 == r0) goto L14
            goto L27
        L14:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r2 = r1.wheelView
            r2.onItemSelected()
            goto L27
        L1a:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r2 = r1.wheelView
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7$s9LJo7 r0 = vUK9P3.ybNBA8.mUdVZ1.y7Pqs7.s9LJo7.FLING
            r2.smoothScroll(r0)
            goto L27
        L22:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r2 = r1.wheelView
            r2.invalidate()
        L27:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.fGRBV0.nB92k1.handleMessage(android.os.Message):void");
    }
}
