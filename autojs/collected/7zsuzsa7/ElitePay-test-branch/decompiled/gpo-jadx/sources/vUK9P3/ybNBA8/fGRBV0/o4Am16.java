package vUK9P3.ybNBA8.fGRBV0;

import java.util.TimerTask;
import vUK9P3.ybNBA8.mUdVZ1.y7Pqs7;

/* JADX INFO: loaded from: classes.dex */
public final class o4Am16 extends TimerTask {
    private int offset;
    private int realOffset;
    private int realTotalOffset;
    private final y7Pqs7 wheelView;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public o4Am16(vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r2, int r3) {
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
            r1.offset = r3
            r2 = 2147483647(0x7fffffff, float:NaN)
            r1.realTotalOffset = r2
            r2 = 0
            r1.realOffset = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.fGRBV0.o4Am16.<init>(vUK9P3.ybNBA8.mUdVZ1.y7Pqs7, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.realTotalOffset
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 != r1) goto L10
            int r0 = r5.offset
            r5.realTotalOffset = r0
        L10:
            int r0 = r5.realTotalOffset
            float r1 = (float) r0
            r2 = 1036831949(0x3dcccccd, float:0.1)
            float r1 = r1 * r2
            int r1 = (int) r1
            r5.realOffset = r1
            r2 = 1
            if (r1 != 0) goto L25
            if (r0 >= 0) goto L23
            r1 = -1
            r5.realOffset = r1
            goto L25
        L23:
            r5.realOffset = r2
        L25:
            int r0 = java.lang.Math.abs(r0)
            r1 = 3000(0xbb8, float:4.204E-42)
            if (r0 > r2) goto L3c
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r5.wheelView
            r0.cancelFuture()
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r5.wheelView
            android.os.Handler r0 = r0.getHandler()
            r0.sendEmptyMessage(r1)
            goto Lb2
        L3c:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r5.wheelView
            float r3 = r0.getTotalScrollY()
            int r4 = r5.realOffset
            float r4 = (float) r4
            float r3 = r3 + r4
            r0.setTotalScrollY(r3)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r5.wheelView
            boolean r0 = r0.isLoop()
            if (r0 != 0) goto La0
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r5.wheelView
            float r0 = r0.getItemHeight()
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r3 = r5.wheelView
            int r3 = r3.getInitPosition()
            int r3 = -r3
            float r3 = (float) r3
            float r3 = r3 * r0
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r4 = r5.wheelView
            int r4 = r4.getItemsCount()
            int r4 = r4 - r2
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r2 = r5.wheelView
            int r2 = r2.getInitPosition()
            int r4 = r4 - r2
            float r2 = (float) r4
            float r2 = r2 * r0
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r5.wheelView
            float r0 = r0.getTotalScrollY()
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L84
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r5.wheelView
            float r0 = r0.getTotalScrollY()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto La0
        L84:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r5.wheelView
            float r2 = r0.getTotalScrollY()
            int r3 = r5.realOffset
            float r3 = (float) r3
            float r2 = r2 - r3
            r0.setTotalScrollY(r2)
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r5.wheelView
            r0.cancelFuture()
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r5.wheelView
            android.os.Handler r0 = r0.getHandler()
            r0.sendEmptyMessage(r1)
            return
        La0:
            vUK9P3.ybNBA8.mUdVZ1.y7Pqs7 r0 = r5.wheelView
            android.os.Handler r0 = r0.getHandler()
            r1 = 1000(0x3e8, float:1.401E-42)
            r0.sendEmptyMessage(r1)
            int r0 = r5.realTotalOffset
            int r1 = r5.realOffset
            int r0 = r0 - r1
            r5.realTotalOffset = r0
        Lb2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.ybNBA8.fGRBV0.o4Am16.run():void");
    }
}
