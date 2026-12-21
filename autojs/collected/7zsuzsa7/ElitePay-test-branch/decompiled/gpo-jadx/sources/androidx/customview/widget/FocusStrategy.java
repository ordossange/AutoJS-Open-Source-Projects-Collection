package androidx.customview.widget;

import android.graphics.Rect;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
class FocusStrategy {

    public interface BoundsAdapter<T> {
        void obtainBounds(T t, Rect rect);
    }

    public interface CollectionAdapter<T, V> {
        V get(T t, int i);

        int size(T t);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int getWeightedDistanceFor(int r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1 * 13
            int r0 = r0 * r1
            int r2 = r2 * r2
            int r0 = r0 + r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.FocusStrategy.getWeightedDistanceFor(int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <L, T> T findNextFocusInRelativeDirection(L r4, androidx.customview.widget.FocusStrategy.CollectionAdapter<L, T> r5, androidx.customview.widget.FocusStrategy.BoundsAdapter<T> r6, T r7, int r8, boolean r9, boolean r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.size(r4)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            r2 = 0
        Lf:
            if (r2 >= r0) goto L1b
            java.lang.Object r3 = r5.get(r4, r2)
            r1.add(r3)
            int r2 = r2 + 1
            goto Lf
        L1b:
            androidx.customview.widget.FocusStrategy$SequentialComparator r4 = new androidx.customview.widget.FocusStrategy$SequentialComparator
            r4.<init>(r9, r6)
            java.util.Collections.sort(r1, r4)
            r4 = 1
            if (r8 == r4) goto L36
            r4 = 2
            if (r8 != r4) goto L2e
            java.lang.Object r4 = getNextFocusable(r7, r1, r10)
            return r4
        L2e:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}."
            r4.<init>(r5)
            throw r4
        L36:
            java.lang.Object r4 = getPreviousFocusable(r7, r1, r10)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.FocusStrategy.findNextFocusInRelativeDirection(java.lang.Object, androidx.customview.widget.FocusStrategy$CollectionAdapter, androidx.customview.widget.FocusStrategy$BoundsAdapter, java.lang.Object, int, boolean, boolean):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static <T> T getNextFocusable(T r1, java.util.ArrayList<T> r2, boolean r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.size()
            if (r1 != 0) goto Ld
            r1 = -1
            goto L11
        Ld:
            int r1 = r2.lastIndexOf(r1)
        L11:
            int r1 = r1 + 1
            if (r1 >= r0) goto L1a
            java.lang.Object r1 = r2.get(r1)
            return r1
        L1a:
            if (r3 == 0) goto L24
            if (r0 <= 0) goto L24
            r1 = 0
            java.lang.Object r1 = r2.get(r1)
            return r1
        L24:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.FocusStrategy.getNextFocusable(java.lang.Object, java.util.ArrayList, boolean):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static <T> T getPreviousFocusable(T r1, java.util.ArrayList<T> r2, boolean r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.size()
            if (r1 != 0) goto Ld
            r1 = r0
            goto L11
        Ld:
            int r1 = r2.indexOf(r1)
        L11:
            int r1 = r1 + (-1)
            if (r1 < 0) goto L1a
            java.lang.Object r1 = r2.get(r1)
            return r1
        L1a:
            if (r3 == 0) goto L25
            if (r0 <= 0) goto L25
            int r0 = r0 + (-1)
            java.lang.Object r1 = r2.get(r0)
            return r1
        L25:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.FocusStrategy.getPreviousFocusable(java.lang.Object, java.util.ArrayList, boolean):java.lang.Object");
    }

    private static class SequentialComparator<T> implements Comparator<T> {
        private final BoundsAdapter<T> mAdapter;
        private final boolean mIsLayoutRtl;
        private final Rect mTemp1;
        private final Rect mTemp2;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        SequentialComparator(boolean r2, androidx.customview.widget.FocusStrategy.BoundsAdapter<T> r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                android.graphics.Rect r0 = new android.graphics.Rect
                r0.<init>()
                r1.mTemp1 = r0
                android.graphics.Rect r0 = new android.graphics.Rect
                r0.<init>()
                r1.mTemp2 = r0
                r1.mIsLayoutRtl = r2
                r1.mAdapter = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.FocusStrategy.SequentialComparator.<init>(boolean, androidx.customview.widget.FocusStrategy$BoundsAdapter):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.util.Comparator
        public int compare(T r5, T r6) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.graphics.Rect r0 = r4.mTemp1
                android.graphics.Rect r1 = r4.mTemp2
                androidx.customview.widget.FocusStrategy$BoundsAdapter<T> r2 = r4.mAdapter
                r2.obtainBounds(r5, r0)
                androidx.customview.widget.FocusStrategy$BoundsAdapter<T> r5 = r4.mAdapter
                r5.obtainBounds(r6, r1)
                int r5 = r0.top
                int r6 = r1.top
                r2 = -1
                if (r5 >= r6) goto L1b
                return r2
            L1b:
                int r5 = r0.top
                int r6 = r1.top
                r3 = 1
                if (r5 <= r6) goto L23
                return r3
            L23:
                int r5 = r0.left
                int r6 = r1.left
                if (r5 >= r6) goto L2f
                boolean r5 = r4.mIsLayoutRtl
                if (r5 == 0) goto L2e
                r2 = r3
            L2e:
                return r2
            L2f:
                int r5 = r0.left
                int r6 = r1.left
                if (r5 <= r6) goto L3c
                boolean r5 = r4.mIsLayoutRtl
                if (r5 == 0) goto L3a
                goto L3b
            L3a:
                r2 = r3
            L3b:
                return r2
            L3c:
                int r5 = r0.bottom
                int r6 = r1.bottom
                if (r5 >= r6) goto L43
                return r2
            L43:
                int r5 = r0.bottom
                int r6 = r1.bottom
                if (r5 <= r6) goto L4a
                return r3
            L4a:
                int r5 = r0.right
                int r6 = r1.right
                if (r5 >= r6) goto L56
                boolean r5 = r4.mIsLayoutRtl
                if (r5 == 0) goto L55
                r2 = r3
            L55:
                return r2
            L56:
                int r5 = r0.right
                int r6 = r1.right
                if (r5 <= r6) goto L63
                boolean r5 = r4.mIsLayoutRtl
                if (r5 == 0) goto L61
                goto L62
            L61:
                r2 = r3
            L62:
                return r2
            L63:
                r5 = 0
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.FocusStrategy.SequentialComparator.compare(java.lang.Object, java.lang.Object):int");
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
    public static <L, T> T findNextFocusInAbsoluteDirection(L r7, androidx.customview.widget.FocusStrategy.CollectionAdapter<L, T> r8, androidx.customview.widget.FocusStrategy.BoundsAdapter<T> r9, T r10, android.graphics.Rect r11, int r12) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>(r11)
            r1 = 17
            r2 = 0
            if (r12 == r1) goto L43
            r1 = 33
            if (r12 == r1) goto L39
            r1 = 66
            if (r12 == r1) goto L2e
            r1 = 130(0x82, float:1.82E-43)
            if (r12 != r1) goto L26
            int r1 = r11.height()
            int r1 = r1 + 1
            int r1 = -r1
            r0.offset(r2, r1)
            goto L4c
        L26:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            r7.<init>(r8)
            throw r7
        L2e:
            int r1 = r11.width()
            int r1 = r1 + 1
            int r1 = -r1
            r0.offset(r1, r2)
            goto L4c
        L39:
            int r1 = r11.height()
            int r1 = r1 + 1
            r0.offset(r2, r1)
            goto L4c
        L43:
            int r1 = r11.width()
            int r1 = r1 + 1
            r0.offset(r1, r2)
        L4c:
            int r1 = r8.size(r7)
            android.graphics.Rect r3 = new android.graphics.Rect
            r3.<init>()
            r4 = 0
        L56:
            if (r2 >= r1) goto L6f
            java.lang.Object r5 = r8.get(r7, r2)
            if (r5 != r10) goto L5f
            goto L6c
        L5f:
            r9.obtainBounds(r5, r3)
            boolean r6 = isBetterCandidate(r12, r11, r3, r0)
            if (r6 == 0) goto L6c
            r0.set(r3)
            r4 = r5
        L6c:
            int r2 = r2 + 1
            goto L56
        L6f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.FocusStrategy.findNextFocusInAbsoluteDirection(java.lang.Object, androidx.customview.widget.FocusStrategy$CollectionAdapter, androidx.customview.widget.FocusStrategy$BoundsAdapter, java.lang.Object, android.graphics.Rect, int):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isBetterCandidate(int r3, android.graphics.Rect r4, android.graphics.Rect r5, android.graphics.Rect r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = isCandidate(r4, r5, r3)
            r1 = 0
            if (r0 != 0) goto Ld
            return r1
        Ld:
            boolean r0 = isCandidate(r4, r6, r3)
            r2 = 1
            if (r0 != 0) goto L15
            return r2
        L15:
            boolean r0 = beamBeats(r3, r4, r5, r6)
            if (r0 == 0) goto L1c
            return r2
        L1c:
            boolean r0 = beamBeats(r3, r4, r6, r5)
            if (r0 == 0) goto L23
            return r1
        L23:
            int r0 = majorAxisDistance(r3, r4, r5)
            int r5 = minorAxisDistance(r3, r4, r5)
            int r5 = getWeightedDistanceFor(r0, r5)
            int r0 = majorAxisDistance(r3, r4, r6)
            int r3 = minorAxisDistance(r3, r4, r6)
            int r3 = getWeightedDistanceFor(r0, r3)
            if (r5 >= r3) goto L3e
            r1 = r2
        L3e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.FocusStrategy.isBetterCandidate(int, android.graphics.Rect, android.graphics.Rect, android.graphics.Rect):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean beamBeats(int r3, android.graphics.Rect r4, android.graphics.Rect r5, android.graphics.Rect r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = beamsOverlap(r3, r4, r5)
            boolean r1 = beamsOverlap(r3, r4, r6)
            r2 = 0
            if (r1 != 0) goto L31
            if (r0 != 0) goto L13
            goto L31
        L13:
            boolean r0 = isToDirectionOf(r3, r4, r6)
            r1 = 1
            if (r0 != 0) goto L1b
            return r1
        L1b:
            r0 = 17
            if (r3 == r0) goto L30
            r0 = 66
            if (r3 != r0) goto L24
            goto L30
        L24:
            int r5 = majorAxisDistance(r3, r4, r5)
            int r3 = majorAxisDistanceToFarEdge(r3, r4, r6)
            if (r5 >= r3) goto L2f
            r2 = r1
        L2f:
            return r2
        L30:
            return r1
        L31:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.FocusStrategy.beamBeats(int, android.graphics.Rect, android.graphics.Rect, android.graphics.Rect):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isCandidate(android.graphics.Rect r3, android.graphics.Rect r4, int r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 17
            r1 = 1
            r2 = 0
            if (r5 == r0) goto L5e
            r0 = 33
            if (r5 == r0) goto L49
            r0 = 66
            if (r5 == r0) goto L34
            r0 = 130(0x82, float:1.82E-43)
            if (r5 != r0) goto L2c
            int r5 = r3.top
            int r0 = r4.top
            if (r5 < r0) goto L23
            int r5 = r3.bottom
            int r0 = r4.top
            if (r5 > r0) goto L2a
        L23:
            int r3 = r3.bottom
            int r4 = r4.bottom
            if (r3 >= r4) goto L2a
            goto L2b
        L2a:
            r1 = r2
        L2b:
            return r1
        L2c:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            r3.<init>(r4)
            throw r3
        L34:
            int r5 = r3.left
            int r0 = r4.left
            if (r5 < r0) goto L40
            int r5 = r3.right
            int r0 = r4.left
            if (r5 > r0) goto L47
        L40:
            int r3 = r3.right
            int r4 = r4.right
            if (r3 >= r4) goto L47
            goto L48
        L47:
            r1 = r2
        L48:
            return r1
        L49:
            int r5 = r3.bottom
            int r0 = r4.bottom
            if (r5 > r0) goto L55
            int r5 = r3.top
            int r0 = r4.bottom
            if (r5 < r0) goto L5c
        L55:
            int r3 = r3.top
            int r4 = r4.top
            if (r3 <= r4) goto L5c
            goto L5d
        L5c:
            r1 = r2
        L5d:
            return r1
        L5e:
            int r5 = r3.right
            int r0 = r4.right
            if (r5 > r0) goto L6a
            int r5 = r3.left
            int r0 = r4.right
            if (r5 < r0) goto L71
        L6a:
            int r3 = r3.left
            int r4 = r4.left
            if (r3 <= r4) goto L71
            goto L72
        L71:
            r1 = r2
        L72:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.FocusStrategy.isCandidate(android.graphics.Rect, android.graphics.Rect, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean beamsOverlap(int r3, android.graphics.Rect r4, android.graphics.Rect r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 17
            r1 = 1
            r2 = 0
            if (r3 == r0) goto L2f
            r0 = 33
            if (r3 == r0) goto L20
            r0 = 66
            if (r3 == r0) goto L2f
            r0 = 130(0x82, float:1.82E-43)
            if (r3 != r0) goto L18
            goto L20
        L18:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            r3.<init>(r4)
            throw r3
        L20:
            int r3 = r5.right
            int r0 = r4.left
            if (r3 < r0) goto L2d
            int r3 = r5.left
            int r4 = r4.right
            if (r3 > r4) goto L2d
            goto L2e
        L2d:
            r1 = r2
        L2e:
            return r1
        L2f:
            int r3 = r5.bottom
            int r0 = r4.top
            if (r3 < r0) goto L3c
            int r3 = r5.top
            int r4 = r4.bottom
            if (r3 > r4) goto L3c
            goto L3d
        L3c:
            r1 = r2
        L3d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.FocusStrategy.beamsOverlap(int, android.graphics.Rect, android.graphics.Rect):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isToDirectionOf(int r3, android.graphics.Rect r4, android.graphics.Rect r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 17
            r1 = 1
            r2 = 0
            if (r3 == r0) goto L3a
            r0 = 33
            if (r3 == r0) goto L31
            r0 = 66
            if (r3 == r0) goto L28
            r0 = 130(0x82, float:1.82E-43)
            if (r3 != r0) goto L20
            int r3 = r4.bottom
            int r4 = r5.top
            if (r3 > r4) goto L1e
            goto L1f
        L1e:
            r1 = r2
        L1f:
            return r1
        L20:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            r3.<init>(r4)
            throw r3
        L28:
            int r3 = r4.right
            int r4 = r5.left
            if (r3 > r4) goto L2f
            goto L30
        L2f:
            r1 = r2
        L30:
            return r1
        L31:
            int r3 = r4.top
            int r4 = r5.bottom
            if (r3 < r4) goto L38
            goto L39
        L38:
            r1 = r2
        L39:
            return r1
        L3a:
            int r3 = r4.left
            int r4 = r5.right
            if (r3 < r4) goto L41
            goto L42
        L41:
            r1 = r2
        L42:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.FocusStrategy.isToDirectionOf(int, android.graphics.Rect, android.graphics.Rect):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int majorAxisDistance(int r1, android.graphics.Rect r2, android.graphics.Rect r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r1 = majorAxisDistanceRaw(r1, r2, r3)
            int r1 = java.lang.Math.max(r0, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.FocusStrategy.majorAxisDistance(int, android.graphics.Rect, android.graphics.Rect):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int majorAxisDistanceRaw(int r1, android.graphics.Rect r2, android.graphics.Rect r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 17
            if (r1 == r0) goto L2d
            r0 = 33
            if (r1 == r0) goto L28
            r0 = 66
            if (r1 == r0) goto L23
            r0 = 130(0x82, float:1.82E-43)
            if (r1 != r0) goto L1b
            int r1 = r3.top
            int r2 = r2.bottom
        L19:
            int r1 = r1 - r2
            return r1
        L1b:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            r1.<init>(r2)
            throw r1
        L23:
            int r1 = r3.left
            int r2 = r2.right
            goto L19
        L28:
            int r1 = r2.top
            int r2 = r3.bottom
            goto L19
        L2d:
            int r1 = r2.left
            int r2 = r3.right
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.FocusStrategy.majorAxisDistanceRaw(int, android.graphics.Rect, android.graphics.Rect):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int majorAxisDistanceToFarEdge(int r1, android.graphics.Rect r2, android.graphics.Rect r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            int r1 = majorAxisDistanceToFarEdgeRaw(r1, r2, r3)
            int r1 = java.lang.Math.max(r0, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.FocusStrategy.majorAxisDistanceToFarEdge(int, android.graphics.Rect, android.graphics.Rect):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int majorAxisDistanceToFarEdgeRaw(int r1, android.graphics.Rect r2, android.graphics.Rect r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 17
            if (r1 == r0) goto L2d
            r0 = 33
            if (r1 == r0) goto L28
            r0 = 66
            if (r1 == r0) goto L23
            r0 = 130(0x82, float:1.82E-43)
            if (r1 != r0) goto L1b
            int r1 = r3.bottom
            int r2 = r2.bottom
        L19:
            int r1 = r1 - r2
            return r1
        L1b:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            r1.<init>(r2)
            throw r1
        L23:
            int r1 = r3.right
            int r2 = r2.right
            goto L19
        L28:
            int r1 = r2.top
            int r2 = r3.top
            goto L19
        L2d:
            int r1 = r2.left
            int r2 = r3.left
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.FocusStrategy.majorAxisDistanceToFarEdgeRaw(int, android.graphics.Rect, android.graphics.Rect):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int minorAxisDistance(int r1, android.graphics.Rect r2, android.graphics.Rect r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 17
            if (r1 == r0) goto L36
            r0 = 33
            if (r1 == r0) goto L1e
            r0 = 66
            if (r1 == r0) goto L36
            r0 = 130(0x82, float:1.82E-43)
            if (r1 != r0) goto L16
            goto L1e
        L16:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            r1.<init>(r2)
            throw r1
        L1e:
            int r1 = r2.left
            int r2 = r2.width()
            int r2 = r2 / 2
            int r1 = r1 + r2
            int r2 = r3.left
            int r3 = r3.width()
            int r3 = r3 / 2
            int r2 = r2 + r3
            int r1 = r1 - r2
            int r1 = java.lang.Math.abs(r1)
            return r1
        L36:
            int r1 = r2.top
            int r2 = r2.height()
            int r2 = r2 / 2
            int r1 = r1 + r2
            int r2 = r3.top
            int r3 = r3.height()
            int r3 = r3 / 2
            int r2 = r2 + r3
            int r1 = r1 - r2
            int r1 = java.lang.Math.abs(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.FocusStrategy.minorAxisDistance(int, android.graphics.Rect, android.graphics.Rect):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private FocusStrategy() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.FocusStrategy.<init>():void");
    }
}
