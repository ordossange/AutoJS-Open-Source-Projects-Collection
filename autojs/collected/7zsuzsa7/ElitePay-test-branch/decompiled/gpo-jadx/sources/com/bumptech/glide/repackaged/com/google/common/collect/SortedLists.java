package com.bumptech.glide.repackaged.com.google.common.collect;

import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class SortedLists {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static abstract class KeyPresentBehavior {
        private static final /* synthetic */ KeyPresentBehavior[] $VALUES;
        public static final KeyPresentBehavior ANY_PRESENT;
        public static final KeyPresentBehavior FIRST_AFTER;
        public static final KeyPresentBehavior FIRST_PRESENT;
        public static final KeyPresentBehavior LAST_BEFORE;
        public static final KeyPresentBehavior LAST_PRESENT;

        abstract <E> int resultIndex(Comparator<? super E> comparator, E e, List<? extends E> list, int i);

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private KeyPresentBehavior(java.lang.String r2, int r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.KeyPresentBehavior.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ KeyPresentBehavior(java.lang.String r2, int r3, com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.AnonymousClass1 r4) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.KeyPresentBehavior.<init>(java.lang.String, int, com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$1):void");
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
                com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$KeyPresentBehavior$1 r0 = new com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$KeyPresentBehavior$1
                java.lang.String r1 = "ANY_PRESENT"
                r2 = 0
                r0.<init>(r1, r2)
                com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.KeyPresentBehavior.ANY_PRESENT = r0
                com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$KeyPresentBehavior$2 r1 = new com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$KeyPresentBehavior$2
                java.lang.String r3 = "LAST_PRESENT"
                r4 = 1
                r1.<init>(r3, r4)
                com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.KeyPresentBehavior.LAST_PRESENT = r1
                com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$KeyPresentBehavior$3 r3 = new com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$KeyPresentBehavior$3
                java.lang.String r5 = "FIRST_PRESENT"
                r6 = 2
                r3.<init>(r5, r6)
                com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.KeyPresentBehavior.FIRST_PRESENT = r3
                com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$KeyPresentBehavior$4 r5 = new com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$KeyPresentBehavior$4
                java.lang.String r7 = "FIRST_AFTER"
                r8 = 3
                r5.<init>(r7, r8)
                com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.KeyPresentBehavior.FIRST_AFTER = r5
                com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$KeyPresentBehavior$5 r7 = new com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$KeyPresentBehavior$5
                java.lang.String r9 = "LAST_BEFORE"
                r10 = 4
                r7.<init>(r9, r10)
                com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.KeyPresentBehavior.LAST_BEFORE = r7
                r9 = 5
                com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$KeyPresentBehavior[] r9 = new com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.KeyPresentBehavior[r9]
                r9[r2] = r0
                r9[r4] = r1
                r9[r6] = r3
                r9[r8] = r5
                r9[r10] = r7
                com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.KeyPresentBehavior.$VALUES = r9
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.KeyPresentBehavior.<clinit>():void");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static abstract class KeyAbsentBehavior {
        private static final /* synthetic */ KeyAbsentBehavior[] $VALUES;
        public static final KeyAbsentBehavior INVERTED_INSERTION_INDEX;
        public static final KeyAbsentBehavior NEXT_HIGHER;
        public static final KeyAbsentBehavior NEXT_LOWER;

        abstract int resultIndex(int i);

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private KeyAbsentBehavior(java.lang.String r2, int r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.KeyAbsentBehavior.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ KeyAbsentBehavior(java.lang.String r2, int r3, com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.AnonymousClass1 r4) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.KeyAbsentBehavior.<init>(java.lang.String, int, com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$1):void");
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
                com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$KeyAbsentBehavior$1 r0 = new com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$KeyAbsentBehavior$1
                java.lang.String r1 = "NEXT_LOWER"
                r2 = 0
                r0.<init>(r1, r2)
                com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.KeyAbsentBehavior.NEXT_LOWER = r0
                com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$KeyAbsentBehavior$2 r1 = new com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$KeyAbsentBehavior$2
                java.lang.String r3 = "NEXT_HIGHER"
                r4 = 1
                r1.<init>(r3, r4)
                com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.KeyAbsentBehavior.NEXT_HIGHER = r1
                com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$KeyAbsentBehavior$3 r3 = new com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$KeyAbsentBehavior$3
                java.lang.String r5 = "INVERTED_INSERTION_INDEX"
                r6 = 2
                r3.<init>(r5, r6)
                com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.KeyAbsentBehavior.INVERTED_INSERTION_INDEX = r3
                r5 = 3
                com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$KeyAbsentBehavior[] r5 = new com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.KeyAbsentBehavior[r5]
                r5[r2] = r0
                r5[r4] = r1
                r5[r6] = r3
                com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.KeyAbsentBehavior.$VALUES = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.KeyAbsentBehavior.<clinit>():void");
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
    public static <E> int binarySearch(java.util.List<? extends E> r4, E r5, java.util.Comparator<? super E> r6, com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.KeyPresentBehavior r7, com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.KeyAbsentBehavior r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.google.common.base.Preconditions.checkNotNull(r6)
            com.bumptech.glide.repackaged.com.google.common.base.Preconditions.checkNotNull(r4)
            com.bumptech.glide.repackaged.com.google.common.base.Preconditions.checkNotNull(r7)
            com.bumptech.glide.repackaged.com.google.common.base.Preconditions.checkNotNull(r8)
            boolean r0 = r4 instanceof java.util.RandomAccess
            if (r0 != 0) goto L19
            java.util.ArrayList r4 = com.bumptech.glide.repackaged.com.google.common.collect.Lists.newArrayList(r4)
        L19:
            int r0 = r4.size()
            int r0 = r0 + (-1)
            r1 = 0
        L20:
            if (r1 > r0) goto L47
            int r2 = r1 + r0
            int r2 = r2 >>> 1
            java.lang.Object r3 = r4.get(r2)
            int r3 = r6.compare(r5, r3)
            if (r3 >= 0) goto L34
            int r2 = r2 + (-1)
            r0 = r2
            goto L20
        L34:
            if (r3 <= 0) goto L3a
            int r2 = r2 + 1
            r1 = r2
            goto L20
        L3a:
            int r0 = r0 + 1
            java.util.List r4 = r4.subList(r1, r0)
            int r2 = r2 - r1
            int r4 = r7.resultIndex(r6, r5, r4, r2)
            int r1 = r1 + r4
            return r1
        L47:
            int r4 = r8.resultIndex(r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.binarySearch(java.util.List, java.lang.Object, java.util.Comparator, com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$KeyPresentBehavior, com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$KeyAbsentBehavior):int");
    }
}
