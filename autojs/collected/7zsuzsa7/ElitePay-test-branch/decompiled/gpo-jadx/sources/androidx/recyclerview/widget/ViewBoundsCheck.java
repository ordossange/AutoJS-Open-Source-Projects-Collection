package androidx.recyclerview.widget;

import android.view.View;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
class ViewBoundsCheck {
    static final int CVE_PVE_POS = 12;
    static final int CVE_PVS_POS = 8;
    static final int CVS_PVE_POS = 4;
    static final int CVS_PVS_POS = 0;
    static final int EQ = 2;
    static final int FLAG_CVE_EQ_PVE = 8192;
    static final int FLAG_CVE_EQ_PVS = 512;
    static final int FLAG_CVE_GT_PVE = 4096;
    static final int FLAG_CVE_GT_PVS = 256;
    static final int FLAG_CVE_LT_PVE = 16384;
    static final int FLAG_CVE_LT_PVS = 1024;
    static final int FLAG_CVS_EQ_PVE = 32;
    static final int FLAG_CVS_EQ_PVS = 2;
    static final int FLAG_CVS_GT_PVE = 16;
    static final int FLAG_CVS_GT_PVS = 1;
    static final int FLAG_CVS_LT_PVE = 64;
    static final int FLAG_CVS_LT_PVS = 4;
    static final int GT = 1;
    static final int LT = 4;
    static final int MASK = 7;
    BoundFlags mBoundFlags;
    final Callback mCallback;

    interface Callback {
        View getChildAt(int i);

        int getChildEnd(View view);

        int getChildStart(View view);

        int getParentEnd();

        int getParentStart();
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ViewBounds {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    ViewBoundsCheck(androidx.recyclerview.widget.ViewBoundsCheck.Callback r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.mCallback = r2
            androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags r2 = new androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags
            r2.<init>()
            r1.mBoundFlags = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ViewBoundsCheck.<init>(androidx.recyclerview.widget.ViewBoundsCheck$Callback):void");
    }

    static class BoundFlags {
        int mBoundFlags;
        int mChildEnd;
        int mChildStart;
        int mRvEnd;
        int mRvStart;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        int compare(int r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r2 <= r3) goto L9
                r2 = 1
                return r2
            L9:
                if (r2 != r3) goto Ld
                r2 = 2
                return r2
            Ld:
                r2 = 4
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ViewBoundsCheck.BoundFlags.compare(int, int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        BoundFlags() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r0 = 0
                r1.mBoundFlags = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ViewBoundsCheck.BoundFlags.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void setBounds(int r2, int r3, int r4, int r5) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.mRvStart = r2
                r1.mRvEnd = r3
                r1.mChildStart = r4
                r1.mChildEnd = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ViewBoundsCheck.BoundFlags.setBounds(int, int, int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void addFlags(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.mBoundFlags
                r2 = r2 | r0
                r1.mBoundFlags = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ViewBoundsCheck.BoundFlags.addFlags(int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void resetFlags() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r1.mBoundFlags = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ViewBoundsCheck.BoundFlags.resetFlags():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        boolean boundsMatch() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r4.mBoundFlags
                r1 = r0 & 7
                r2 = 0
                if (r1 == 0) goto L18
                int r1 = r4.mChildStart
                int r3 = r4.mRvStart
                int r1 = r4.compare(r1, r3)
                r0 = r0 & r1
                if (r0 != 0) goto L18
                return r2
            L18:
                int r0 = r4.mBoundFlags
                r1 = r0 & 112(0x70, float:1.57E-43)
                if (r1 == 0) goto L2c
                int r1 = r4.mChildStart
                int r3 = r4.mRvEnd
                int r1 = r4.compare(r1, r3)
                int r1 = r1 << 4
                r0 = r0 & r1
                if (r0 != 0) goto L2c
                return r2
            L2c:
                int r0 = r4.mBoundFlags
                r1 = r0 & 1792(0x700, float:2.511E-42)
                if (r1 == 0) goto L40
                int r1 = r4.mChildEnd
                int r3 = r4.mRvStart
                int r1 = r4.compare(r1, r3)
                int r1 = r1 << 8
                r0 = r0 & r1
                if (r0 != 0) goto L40
                return r2
            L40:
                int r0 = r4.mBoundFlags
                r1 = r0 & 28672(0x7000, float:4.0178E-41)
                if (r1 == 0) goto L54
                int r1 = r4.mChildEnd
                int r3 = r4.mRvEnd
                int r1 = r4.compare(r1, r3)
                int r1 = r1 << 12
                r0 = r0 & r1
                if (r0 != 0) goto L54
                return r2
            L54:
                r0 = 1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ViewBoundsCheck.BoundFlags.boundsMatch():boolean");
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
    android.view.View findOneViewWithinBoundFlags(int r9, int r10, int r11, int r12) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.ViewBoundsCheck$Callback r0 = r8.mCallback
            int r0 = r0.getParentStart()
            androidx.recyclerview.widget.ViewBoundsCheck$Callback r1 = r8.mCallback
            int r1 = r1.getParentEnd()
            if (r10 <= r9) goto L15
            r2 = 1
            goto L16
        L15:
            r2 = -1
        L16:
            r3 = 0
        L17:
            if (r9 == r10) goto L5c
            androidx.recyclerview.widget.ViewBoundsCheck$Callback r4 = r8.mCallback
            android.view.View r4 = r4.getChildAt(r9)
            androidx.recyclerview.widget.ViewBoundsCheck$Callback r5 = r8.mCallback
            int r5 = r5.getChildStart(r4)
            androidx.recyclerview.widget.ViewBoundsCheck$Callback r6 = r8.mCallback
            int r6 = r6.getChildEnd(r4)
            androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags r7 = r8.mBoundFlags
            r7.setBounds(r0, r1, r5, r6)
            if (r11 == 0) goto L45
            androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags r5 = r8.mBoundFlags
            r5.resetFlags()
            androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags r5 = r8.mBoundFlags
            r5.addFlags(r11)
            androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags r5 = r8.mBoundFlags
            boolean r5 = r5.boundsMatch()
            if (r5 == 0) goto L45
            return r4
        L45:
            if (r12 == 0) goto L5a
            androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags r5 = r8.mBoundFlags
            r5.resetFlags()
            androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags r5 = r8.mBoundFlags
            r5.addFlags(r12)
            androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags r5 = r8.mBoundFlags
            boolean r5 = r5.boundsMatch()
            if (r5 == 0) goto L5a
            r3 = r4
        L5a:
            int r9 = r9 + r2
            goto L17
        L5c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ViewBoundsCheck.findOneViewWithinBoundFlags(int, int, int, int):android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean isViewWithinBoundFlags(android.view.View r6, int r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags r0 = r5.mBoundFlags
            androidx.recyclerview.widget.ViewBoundsCheck$Callback r1 = r5.mCallback
            int r1 = r1.getParentStart()
            androidx.recyclerview.widget.ViewBoundsCheck$Callback r2 = r5.mCallback
            int r2 = r2.getParentEnd()
            androidx.recyclerview.widget.ViewBoundsCheck$Callback r3 = r5.mCallback
            int r3 = r3.getChildStart(r6)
            androidx.recyclerview.widget.ViewBoundsCheck$Callback r4 = r5.mCallback
            int r6 = r4.getChildEnd(r6)
            r0.setBounds(r1, r2, r3, r6)
            if (r7 == 0) goto L35
            androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags r6 = r5.mBoundFlags
            r6.resetFlags()
            androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags r6 = r5.mBoundFlags
            r6.addFlags(r7)
            androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags r6 = r5.mBoundFlags
            boolean r6 = r6.boundsMatch()
            return r6
        L35:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ViewBoundsCheck.isViewWithinBoundFlags(android.view.View, int):boolean");
    }
}
