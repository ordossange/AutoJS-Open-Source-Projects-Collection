package androidx.recyclerview.widget;

import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DiffUtil {
    private static final Comparator<Snake> SNAKE_COMPARATOR;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private DiffUtil() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.<init>():void");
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
            androidx.recyclerview.widget.DiffUtil$1 r0 = new androidx.recyclerview.widget.DiffUtil$1
            r0.<init>()
            androidx.recyclerview.widget.DiffUtil.SNAKE_COMPARATOR = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.recyclerview.widget.DiffUtil.DiffResult calculateDiff(androidx.recyclerview.widget.DiffUtil.Callback r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            androidx.recyclerview.widget.DiffUtil$DiffResult r1 = calculateDiff(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.calculateDiff(androidx.recyclerview.widget.DiffUtil$Callback):androidx.recyclerview.widget.DiffUtil$DiffResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.recyclerview.widget.DiffUtil.DiffResult calculateDiff(androidx.recyclerview.widget.DiffUtil.Callback r15, boolean r16) {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.calculateDiff(androidx.recyclerview.widget.DiffUtil$Callback, boolean):androidx.recyclerview.widget.DiffUtil$DiffResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static androidx.recyclerview.widget.DiffUtil.Snake diffPartial(androidx.recyclerview.widget.DiffUtil.Callback r19, int r20, int r21, int r22, int r23, int[] r24, int[] r25, int r26) {
        /*
            Method dump skipped, instruction units count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.diffPartial(androidx.recyclerview.widget.DiffUtil$Callback, int, int, int, int, int[], int[], int):androidx.recyclerview.widget.DiffUtil$Snake");
    }

    public static abstract class Callback {
        public abstract boolean areContentsTheSame(int i, int i2);

        public abstract boolean areItemsTheSame(int i, int i2);

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.lang.Object getChangePayload(int r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.Callback.getChangePayload(int, int):java.lang.Object");
        }

        public abstract int getNewListSize();

        public abstract int getOldListSize();

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public Callback() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.Callback.<init>():void");
        }
    }

    public static abstract class ItemCallback<T> {
        public abstract boolean areContentsTheSame(T t, T t2);

        public abstract boolean areItemsTheSame(T t, T t2);

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.lang.Object getChangePayload(T r2, T r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.ItemCallback.getChangePayload(java.lang.Object, java.lang.Object):java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public ItemCallback() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.ItemCallback.<init>():void");
        }
    }

    static class Snake {
        boolean removal;
        boolean reverse;
        int size;
        int x;
        int y;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Snake() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.Snake.<init>():void");
        }
    }

    static class Range {
        int newListEnd;
        int newListStart;
        int oldListEnd;
        int oldListStart;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public Range() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.Range.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public Range(int r2, int r3, int r4, int r5) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.oldListStart = r2
                r1.oldListEnd = r3
                r1.newListStart = r4
                r1.newListEnd = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.Range.<init>(int, int, int, int):void");
        }
    }

    public static class DiffResult {
        private static final int FLAG_CHANGED = 2;
        private static final int FLAG_IGNORE = 16;
        private static final int FLAG_MASK = 31;
        private static final int FLAG_MOVED_CHANGED = 4;
        private static final int FLAG_MOVED_NOT_CHANGED = 8;
        private static final int FLAG_NOT_CHANGED = 1;
        private static final int FLAG_OFFSET = 5;
        public static final int NO_POSITION = -1;
        private final Callback mCallback;
        private final boolean mDetectMoves;
        private final int[] mNewItemStatuses;
        private final int mNewListSize;
        private final int[] mOldItemStatuses;
        private final int mOldListSize;
        private final List<Snake> mSnakes;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        DiffResult(androidx.recyclerview.widget.DiffUtil.Callback r2, java.util.List<androidx.recyclerview.widget.DiffUtil.Snake> r3, int[] r4, int[] r5, boolean r6) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.mSnakes = r3
                r1.mOldItemStatuses = r4
                r1.mNewItemStatuses = r5
                r3 = 0
                java.util.Arrays.fill(r4, r3)
                java.util.Arrays.fill(r5, r3)
                r1.mCallback = r2
                int r3 = r2.getOldListSize()
                r1.mOldListSize = r3
                int r2 = r2.getNewListSize()
                r1.mNewListSize = r2
                r1.mDetectMoves = r6
                r1.addRootSnake()
                r1.findMatchingItems()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.DiffResult.<init>(androidx.recyclerview.widget.DiffUtil$Callback, java.util.List, int[], int[], boolean):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void addRootSnake() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<androidx.recyclerview.widget.DiffUtil$Snake> r0 = r3.mSnakes
                boolean r0 = r0.isEmpty()
                r1 = 0
                if (r0 == 0) goto L10
                r0 = 0
                goto L18
            L10:
                java.util.List<androidx.recyclerview.widget.DiffUtil$Snake> r0 = r3.mSnakes
                java.lang.Object r0 = r0.get(r1)
                androidx.recyclerview.widget.DiffUtil$Snake r0 = (androidx.recyclerview.widget.DiffUtil.Snake) r0
            L18:
                if (r0 == 0) goto L22
                int r2 = r0.x
                if (r2 != 0) goto L22
                int r0 = r0.y
                if (r0 == 0) goto L36
            L22:
                androidx.recyclerview.widget.DiffUtil$Snake r0 = new androidx.recyclerview.widget.DiffUtil$Snake
                r0.<init>()
                r0.x = r1
                r0.y = r1
                r0.removal = r1
                r0.size = r1
                r0.reverse = r1
                java.util.List<androidx.recyclerview.widget.DiffUtil$Snake> r2 = r3.mSnakes
                r2.add(r1, r0)
            L36:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.DiffResult.addRootSnake():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void findMatchingItems() {
            /*
                r9 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r9.mOldListSize
                int r1 = r9.mNewListSize
                java.util.List<androidx.recyclerview.widget.DiffUtil$Snake> r2 = r9.mSnakes
                int r2 = r2.size()
                r3 = 1
                int r2 = r2 - r3
            L11:
                if (r2 < 0) goto L67
                java.util.List<androidx.recyclerview.widget.DiffUtil$Snake> r4 = r9.mSnakes
                java.lang.Object r4 = r4.get(r2)
                androidx.recyclerview.widget.DiffUtil$Snake r4 = (androidx.recyclerview.widget.DiffUtil.Snake) r4
                int r5 = r4.x
                int r6 = r4.size
                int r5 = r5 + r6
                int r6 = r4.y
                int r7 = r4.size
                int r6 = r6 + r7
                boolean r7 = r9.mDetectMoves
                if (r7 == 0) goto L39
            L29:
                if (r0 <= r5) goto L31
                r9.findAddition(r0, r1, r2)
                int r0 = r0 + (-1)
                goto L29
            L31:
                if (r1 <= r6) goto L39
                r9.findRemoval(r0, r1, r2)
                int r1 = r1 + (-1)
                goto L31
            L39:
                r0 = 0
            L3a:
                int r1 = r4.size
                if (r0 >= r1) goto L60
                int r1 = r4.x
                int r1 = r1 + r0
                int r5 = r4.y
                int r5 = r5 + r0
                androidx.recyclerview.widget.DiffUtil$Callback r6 = r9.mCallback
                boolean r6 = r6.areContentsTheSame(r1, r5)
                if (r6 == 0) goto L4e
                r6 = r3
                goto L4f
            L4e:
                r6 = 2
            L4f:
                int[] r7 = r9.mOldItemStatuses
                int r8 = r5 << 5
                r8 = r8 | r6
                r7[r1] = r8
                int[] r7 = r9.mNewItemStatuses
                int r1 = r1 << 5
                r1 = r1 | r6
                r7[r5] = r1
                int r0 = r0 + 1
                goto L3a
            L60:
                int r0 = r4.x
                int r1 = r4.y
                int r2 = r2 + (-1)
                goto L11
            L67:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.DiffResult.findMatchingItems():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void findAddition(int r3, int r4, int r5) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int[] r0 = r2.mOldItemStatuses
                int r1 = r3 + (-1)
                r0 = r0[r1]
                if (r0 == 0) goto Le
                return
            Le:
                r0 = 0
                r2.findMatchingItem(r3, r4, r5, r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.DiffResult.findAddition(int, int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void findRemoval(int r3, int r4, int r5) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int[] r0 = r2.mNewItemStatuses
                int r1 = r4 + (-1)
                r0 = r0[r1]
                if (r0 == 0) goto Le
                return
            Le:
                r0 = 1
                r2.findMatchingItem(r3, r4, r5, r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.DiffResult.findRemoval(int, int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int convertOldPositionToNew(int r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r4 < 0) goto L18
                int r0 = r3.mOldListSize
                if (r4 >= r0) goto L18
                int[] r0 = r3.mOldItemStatuses
                r4 = r0[r4]
                r0 = r4 & 31
                if (r0 != 0) goto L15
                r4 = -1
                return r4
            L15:
                int r4 = r4 >> 5
                return r4
            L18:
                java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Index out of bounds - passed position = "
                r1.<init>(r2)
                java.lang.StringBuilder r4 = r1.append(r4)
                java.lang.String r1 = ", old list size = "
                java.lang.StringBuilder r4 = r4.append(r1)
                int r1 = r3.mOldListSize
                java.lang.StringBuilder r4 = r4.append(r1)
                java.lang.String r4 = r4.toString()
                r0.<init>(r4)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.DiffResult.convertOldPositionToNew(int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int convertNewPositionToOld(int r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r4 < 0) goto L18
                int r0 = r3.mNewListSize
                if (r4 >= r0) goto L18
                int[] r0 = r3.mNewItemStatuses
                r4 = r0[r4]
                r0 = r4 & 31
                if (r0 != 0) goto L15
                r4 = -1
                return r4
            L15:
                int r4 = r4 >> 5
                return r4
            L18:
                java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Index out of bounds - passed position = "
                r1.<init>(r2)
                java.lang.StringBuilder r4 = r1.append(r4)
                java.lang.String r1 = ", new list size = "
                java.lang.StringBuilder r4 = r4.append(r1)
                int r1 = r3.mNewListSize
                java.lang.StringBuilder r4 = r4.append(r1)
                java.lang.String r4 = r4.toString()
                r0.<init>(r4)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.DiffResult.convertNewPositionToOld(int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private boolean findMatchingItem(int r9, int r10, int r11, boolean r12) {
            /*
                r8 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r12 == 0) goto Lc
                int r10 = r10 + (-1)
                r1 = r9
                r0 = r10
                goto Lf
            Lc:
                int r0 = r9 + (-1)
                r1 = r0
            Lf:
                if (r11 < 0) goto L81
                java.util.List<androidx.recyclerview.widget.DiffUtil$Snake> r2 = r8.mSnakes
                java.lang.Object r2 = r2.get(r11)
                androidx.recyclerview.widget.DiffUtil$Snake r2 = (androidx.recyclerview.widget.DiffUtil.Snake) r2
                int r3 = r2.x
                int r4 = r2.size
                int r3 = r3 + r4
                int r4 = r2.y
                int r5 = r2.size
                int r4 = r4 + r5
                r5 = 8
                r6 = 4
                r7 = 1
                if (r12 == 0) goto L51
                int r1 = r1 - r7
            L2a:
                if (r1 < r3) goto L7a
                androidx.recyclerview.widget.DiffUtil$Callback r10 = r8.mCallback
                boolean r10 = r10.areItemsTheSame(r1, r0)
                if (r10 == 0) goto L4e
                androidx.recyclerview.widget.DiffUtil$Callback r9 = r8.mCallback
                boolean r9 = r9.areContentsTheSame(r1, r0)
                if (r9 == 0) goto L3d
                goto L3e
            L3d:
                r5 = r6
            L3e:
                int[] r9 = r8.mNewItemStatuses
                int r10 = r1 << 5
                r10 = r10 | 16
                r9[r0] = r10
                int[] r9 = r8.mOldItemStatuses
                int r10 = r0 << 5
                r10 = r10 | r5
                r9[r1] = r10
                return r7
            L4e:
                int r1 = r1 + (-1)
                goto L2a
            L51:
                int r10 = r10 - r7
            L52:
                if (r10 < r4) goto L7a
                androidx.recyclerview.widget.DiffUtil$Callback r1 = r8.mCallback
                boolean r1 = r1.areItemsTheSame(r0, r10)
                if (r1 == 0) goto L77
                androidx.recyclerview.widget.DiffUtil$Callback r11 = r8.mCallback
                boolean r11 = r11.areContentsTheSame(r0, r10)
                if (r11 == 0) goto L65
                goto L66
            L65:
                r5 = r6
            L66:
                int[] r11 = r8.mOldItemStatuses
                int r9 = r9 - r7
                int r12 = r10 << 5
                r12 = r12 | 16
                r11[r9] = r12
                int[] r11 = r8.mNewItemStatuses
                int r9 = r9 << 5
                r9 = r9 | r5
                r11[r10] = r9
                return r7
            L77:
                int r10 = r10 + (-1)
                goto L52
            L7a:
                int r1 = r2.x
                int r10 = r2.y
                int r11 = r11 + (-1)
                goto Lf
            L81:
                r9 = 0
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.DiffResult.findMatchingItem(int, int, int, boolean):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void dispatchUpdatesTo(androidx.recyclerview.widget.RecyclerView.Adapter r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.recyclerview.widget.AdapterListUpdateCallback r0 = new androidx.recyclerview.widget.AdapterListUpdateCallback
                r0.<init>(r2)
                r1.dispatchUpdatesTo(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.DiffResult.dispatchUpdatesTo(androidx.recyclerview.widget.RecyclerView$Adapter):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void dispatchUpdatesTo(androidx.recyclerview.widget.ListUpdateCallback r15) {
            /*
                r14 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r15 instanceof androidx.recyclerview.widget.BatchingListUpdateCallback
                if (r0 == 0) goto Lc
                androidx.recyclerview.widget.BatchingListUpdateCallback r15 = (androidx.recyclerview.widget.BatchingListUpdateCallback) r15
                goto L12
            Lc:
                androidx.recyclerview.widget.BatchingListUpdateCallback r0 = new androidx.recyclerview.widget.BatchingListUpdateCallback
                r0.<init>(r15)
                r15 = r0
            L12:
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                int r1 = r14.mOldListSize
                int r2 = r14.mNewListSize
                java.util.List<androidx.recyclerview.widget.DiffUtil$Snake> r3 = r14.mSnakes
                int r3 = r3.size()
                r7 = 1
                int r3 = r3 - r7
                r8 = r2
                r9 = r3
            L25:
                if (r9 < 0) goto L7e
                java.util.List<androidx.recyclerview.widget.DiffUtil$Snake> r2 = r14.mSnakes
                java.lang.Object r2 = r2.get(r9)
                r10 = r2
                androidx.recyclerview.widget.DiffUtil$Snake r10 = (androidx.recyclerview.widget.DiffUtil.Snake) r10
                int r11 = r10.size
                int r2 = r10.x
                int r12 = r2 + r11
                int r2 = r10.y
                int r13 = r2 + r11
                if (r12 >= r1) goto L46
                int r5 = r1 - r12
                r1 = r14
                r2 = r0
                r3 = r15
                r4 = r12
                r6 = r12
                r1.dispatchRemovals(r2, r3, r4, r5, r6)
            L46:
                if (r13 >= r8) goto L52
                int r5 = r8 - r13
                r1 = r14
                r2 = r0
                r3 = r15
                r4 = r12
                r6 = r13
                r1.dispatchAdditions(r2, r3, r4, r5, r6)
            L52:
                int r11 = r11 + (-1)
            L54:
                if (r11 < 0) goto L77
                int[] r1 = r14.mOldItemStatuses
                int r2 = r10.x
                int r2 = r2 + r11
                r1 = r1[r2]
                r1 = r1 & 31
                r2 = 2
                if (r1 != r2) goto L74
                int r1 = r10.x
                int r1 = r1 + r11
                androidx.recyclerview.widget.DiffUtil$Callback r2 = r14.mCallback
                int r3 = r10.x
                int r3 = r3 + r11
                int r4 = r10.y
                int r4 = r4 + r11
                java.lang.Object r2 = r2.getChangePayload(r3, r4)
                r15.onChanged(r1, r7, r2)
            L74:
                int r11 = r11 + (-1)
                goto L54
            L77:
                int r1 = r10.x
                int r8 = r10.y
                int r9 = r9 + (-1)
                goto L25
            L7e:
                r15.dispatchLastEvent()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.DiffResult.dispatchUpdatesTo(androidx.recyclerview.widget.ListUpdateCallback):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static androidx.recyclerview.widget.DiffUtil.PostponedUpdate removePostponedUpdate(java.util.List<androidx.recyclerview.widget.DiffUtil.PostponedUpdate> r5, int r6, boolean r7) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r5.size()
                r1 = 1
                int r0 = r0 - r1
            Lb:
                if (r0 < 0) goto L3b
                java.lang.Object r2 = r5.get(r0)
                androidx.recyclerview.widget.DiffUtil$PostponedUpdate r2 = (androidx.recyclerview.widget.DiffUtil.PostponedUpdate) r2
                int r3 = r2.posInOwnerList
                if (r3 != r6) goto L38
                boolean r3 = r2.removal
                if (r3 != r7) goto L38
                r5.remove(r0)
            L1e:
                int r6 = r5.size()
                if (r0 >= r6) goto L37
                java.lang.Object r6 = r5.get(r0)
                androidx.recyclerview.widget.DiffUtil$PostponedUpdate r6 = (androidx.recyclerview.widget.DiffUtil.PostponedUpdate) r6
                int r3 = r6.currentPos
                if (r7 == 0) goto L30
                r4 = r1
                goto L31
            L30:
                r4 = -1
            L31:
                int r3 = r3 + r4
                r6.currentPos = r3
                int r0 = r0 + 1
                goto L1e
            L37:
                return r2
            L38:
                int r0 = r0 + (-1)
                goto Lb
            L3b:
                r5 = 0
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.DiffResult.removePostponedUpdate(java.util.List, int, boolean):androidx.recyclerview.widget.DiffUtil$PostponedUpdate");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void dispatchAdditions(java.util.List<androidx.recyclerview.widget.DiffUtil.PostponedUpdate> r7, androidx.recyclerview.widget.ListUpdateCallback r8, int r9, int r10, int r11) {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r6.mDetectMoves
                if (r0 != 0) goto Ld
                r8.onInserted(r9, r10)
                return
            Ld:
                r0 = 1
                int r10 = r10 - r0
            Lf:
                if (r10 < 0) goto L87
                int[] r1 = r6.mNewItemStatuses
                int r2 = r11 + r10
                r1 = r1[r2]
                r3 = r1 & 31
                if (r3 == 0) goto L6b
                r4 = 4
                if (r3 == r4) goto L54
                r5 = 8
                if (r3 == r5) goto L54
                r1 = 16
                if (r3 != r1) goto L30
                androidx.recyclerview.widget.DiffUtil$PostponedUpdate r1 = new androidx.recyclerview.widget.DiffUtil$PostponedUpdate
                r3 = 0
                r1.<init>(r2, r9, r3)
                r7.add(r1)
                goto L84
            L30:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                java.lang.String r9 = "unknown flag for pos "
                r8.<init>(r9)
                java.lang.StringBuilder r8 = r8.append(r2)
                java.lang.String r9 = " "
                java.lang.StringBuilder r8 = r8.append(r9)
                long r9 = (long) r3
                java.lang.String r9 = java.lang.Long.toBinaryString(r9)
                java.lang.StringBuilder r8 = r8.append(r9)
                java.lang.String r8 = r8.toString()
                r7.<init>(r8)
                throw r7
            L54:
                int r1 = r1 >> 5
                androidx.recyclerview.widget.DiffUtil$PostponedUpdate r5 = removePostponedUpdate(r7, r1, r0)
                int r5 = r5.currentPos
                r8.onMoved(r5, r9)
                if (r3 != r4) goto L84
                androidx.recyclerview.widget.DiffUtil$Callback r3 = r6.mCallback
                java.lang.Object r1 = r3.getChangePayload(r1, r2)
                r8.onChanged(r9, r0, r1)
                goto L84
            L6b:
                r8.onInserted(r9, r0)
                java.util.Iterator r1 = r7.iterator()
            L72:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L84
                java.lang.Object r2 = r1.next()
                androidx.recyclerview.widget.DiffUtil$PostponedUpdate r2 = (androidx.recyclerview.widget.DiffUtil.PostponedUpdate) r2
                int r3 = r2.currentPos
                int r3 = r3 + r0
                r2.currentPos = r3
                goto L72
            L84:
                int r10 = r10 + (-1)
                goto Lf
            L87:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.DiffResult.dispatchAdditions(java.util.List, androidx.recyclerview.widget.ListUpdateCallback, int, int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void dispatchRemovals(java.util.List<androidx.recyclerview.widget.DiffUtil.PostponedUpdate> r9, androidx.recyclerview.widget.ListUpdateCallback r10, int r11, int r12, int r13) {
            /*
                r8 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r8.mDetectMoves
                if (r0 != 0) goto Ld
                r10.onRemoved(r11, r12)
                return
            Ld:
                r0 = 1
                int r12 = r12 - r0
            Lf:
                if (r12 < 0) goto L92
                int[] r1 = r8.mOldItemStatuses
                int r2 = r13 + r12
                r1 = r1[r2]
                r3 = r1 & 31
                if (r3 == 0) goto L73
                r4 = 4
                if (r3 == r4) goto L55
                r5 = 8
                if (r3 == r5) goto L55
                r1 = 16
                if (r3 != r1) goto L31
                androidx.recyclerview.widget.DiffUtil$PostponedUpdate r1 = new androidx.recyclerview.widget.DiffUtil$PostponedUpdate
                int r3 = r11 + r12
                r1.<init>(r2, r3, r0)
                r9.add(r1)
                goto L8e
            L31:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.StringBuilder r10 = new java.lang.StringBuilder
                java.lang.String r11 = "unknown flag for pos "
                r10.<init>(r11)
                java.lang.StringBuilder r10 = r10.append(r2)
                java.lang.String r11 = " "
                java.lang.StringBuilder r10 = r10.append(r11)
                long r11 = (long) r3
                java.lang.String r11 = java.lang.Long.toBinaryString(r11)
                java.lang.StringBuilder r10 = r10.append(r11)
                java.lang.String r10 = r10.toString()
                r9.<init>(r10)
                throw r9
            L55:
                int r1 = r1 >> 5
                r5 = 0
                androidx.recyclerview.widget.DiffUtil$PostponedUpdate r5 = removePostponedUpdate(r9, r1, r5)
                int r6 = r11 + r12
                int r7 = r5.currentPos
                int r7 = r7 - r0
                r10.onMoved(r6, r7)
                if (r3 != r4) goto L8e
                int r3 = r5.currentPos
                int r3 = r3 - r0
                androidx.recyclerview.widget.DiffUtil$Callback r4 = r8.mCallback
                java.lang.Object r1 = r4.getChangePayload(r2, r1)
                r10.onChanged(r3, r0, r1)
                goto L8e
            L73:
                int r1 = r11 + r12
                r10.onRemoved(r1, r0)
                java.util.Iterator r1 = r9.iterator()
            L7c:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L8e
                java.lang.Object r2 = r1.next()
                androidx.recyclerview.widget.DiffUtil$PostponedUpdate r2 = (androidx.recyclerview.widget.DiffUtil.PostponedUpdate) r2
                int r3 = r2.currentPos
                int r3 = r3 - r0
                r2.currentPos = r3
                goto L7c
            L8e:
                int r12 = r12 + (-1)
                goto Lf
            L92:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.DiffResult.dispatchRemovals(java.util.List, androidx.recyclerview.widget.ListUpdateCallback, int, int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        java.util.List<androidx.recyclerview.widget.DiffUtil.Snake> getSnakes() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<androidx.recyclerview.widget.DiffUtil$Snake> r0 = r1.mSnakes
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.DiffResult.getSnakes():java.util.List");
        }
    }

    private static class PostponedUpdate {
        int currentPos;
        int posInOwnerList;
        boolean removal;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public PostponedUpdate(int r2, int r3, boolean r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.posInOwnerList = r2
                r1.currentPos = r3
                r1.removal = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.PostponedUpdate.<init>(int, int, boolean):void");
        }
    }
}
