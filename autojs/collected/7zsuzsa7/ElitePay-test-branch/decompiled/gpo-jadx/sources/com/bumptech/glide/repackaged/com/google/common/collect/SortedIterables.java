package com.bumptech.glide.repackaged.com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
final class SortedIterables {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean hasSameComparator(java.util.Comparator<?> r1, java.lang.Iterable<?> r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.google.common.base.Preconditions.checkNotNull(r1)
            com.bumptech.glide.repackaged.com.google.common.base.Preconditions.checkNotNull(r2)
            boolean r0 = r2 instanceof java.util.SortedSet
            if (r0 == 0) goto L16
            java.util.SortedSet r2 = (java.util.SortedSet) r2
            java.util.Comparator r2 = comparator(r2)
            goto L20
        L16:
            boolean r0 = r2 instanceof com.bumptech.glide.repackaged.com.google.common.collect.SortedIterable
            if (r0 == 0) goto L25
            com.bumptech.glide.repackaged.com.google.common.collect.SortedIterable r2 = (com.bumptech.glide.repackaged.com.google.common.collect.SortedIterable) r2
            java.util.Comparator r2 = r2.comparator()
        L20:
            boolean r1 = r1.equals(r2)
            return r1
        L25:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.SortedIterables.hasSameComparator(java.util.Comparator, java.lang.Iterable):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <E> java.util.Comparator<? super E> comparator(java.util.SortedSet<E> r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Comparator r1 = r1.comparator()
            if (r1 != 0) goto Lf
            com.bumptech.glide.repackaged.com.google.common.collect.Ordering r1 = com.bumptech.glide.repackaged.com.google.common.collect.Ordering.natural()
        Lf:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.SortedIterables.comparator(java.util.SortedSet):java.util.Comparator");
    }
}
