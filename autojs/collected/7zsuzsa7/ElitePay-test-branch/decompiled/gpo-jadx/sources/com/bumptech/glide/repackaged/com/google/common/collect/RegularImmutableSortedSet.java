package com.bumptech.glide.repackaged.com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
final class RegularImmutableSortedSet<E> extends ImmutableSortedSet<E> {
    private final transient ImmutableList<E> elements;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public /* bridge */ /* synthetic */ java.util.Iterator descendingIterator() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.google.common.collect.UnmodifiableIterator r0 = r1.descendingIterator()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet.descendingIterator():java.util.Iterator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSortedSet, com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSet, com.bumptech.glide.repackaged.com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public /* bridge */ /* synthetic */ java.util.Iterator iterator() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.google.common.collect.UnmodifiableIterator r0 = r1.iterator()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet.iterator():java.util.Iterator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    RegularImmutableSortedSet(com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList<E> r2, java.util.Comparator<? super E> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r3)
            r1.elements = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet.<init>(com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList, java.util.Comparator):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSortedSet, com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSet, com.bumptech.glide.repackaged.com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public com.bumptech.glide.repackaged.com.google.common.collect.UnmodifiableIterator<E> iterator() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList<E> r0 = r1.elements
            com.bumptech.glide.repackaged.com.google.common.collect.UnmodifiableIterator r0 = r0.iterator()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet.iterator():com.bumptech.glide.repackaged.com.google.common.collect.UnmodifiableIterator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public com.bumptech.glide.repackaged.com.google.common.collect.UnmodifiableIterator<E> descendingIterator() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList<E> r0 = r1.elements
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList r0 = r0.reverse()
            com.bumptech.glide.repackaged.com.google.common.collect.UnmodifiableIterator r0 = r0.iterator()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet.descendingIterator():com.bumptech.glide.repackaged.com.google.common.collect.UnmodifiableIterator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList<E> r0 = r1.elements
            int r0 = r0.size()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet.size():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.repackaged.com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(java.lang.Object r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r2 == 0) goto L10
            int r2 = r1.unsafeBinarySearch(r2)     // Catch: java.lang.ClassCastException -> L10
            if (r2 < 0) goto L10
            r0 = 1
        L10:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet.contains(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(java.util.Collection<?> r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r6 instanceof com.bumptech.glide.repackaged.com.google.common.collect.Multiset
            if (r0 == 0) goto Lf
            com.bumptech.glide.repackaged.com.google.common.collect.Multiset r6 = (com.bumptech.glide.repackaged.com.google.common.collect.Multiset) r6
            java.util.Set r6 = r6.elementSet()
        Lf:
            java.util.Comparator r0 = r5.comparator()
            boolean r0 = com.bumptech.glide.repackaged.com.google.common.collect.SortedIterables.hasSameComparator(r0, r6)
            if (r0 == 0) goto L57
            int r0 = r6.size()
            r1 = 1
            if (r0 > r1) goto L21
            goto L57
        L21:
            com.bumptech.glide.repackaged.com.google.common.collect.UnmodifiableIterator r0 = r5.iterator()
            com.bumptech.glide.repackaged.com.google.common.collect.PeekingIterator r0 = com.bumptech.glide.repackaged.com.google.common.collect.Iterators.peekingIterator(r0)
            java.util.Iterator r6 = r6.iterator()
            java.lang.Object r2 = r6.next()
        L31:
            r3 = 0
            boolean r4 = r0.hasNext()     // Catch: java.lang.Throwable -> L56
            if (r4 == 0) goto L56
            java.lang.Object r4 = r0.peek()     // Catch: java.lang.Throwable -> L56
            int r4 = r5.unsafeCompare(r4, r2)     // Catch: java.lang.Throwable -> L56
            if (r4 >= 0) goto L46
            r0.next()     // Catch: java.lang.Throwable -> L56
            goto L31
        L46:
            if (r4 != 0) goto L54
            boolean r2 = r6.hasNext()     // Catch: java.lang.Throwable -> L56
            if (r2 != 0) goto L4f
            return r1
        L4f:
            java.lang.Object r2 = r6.next()     // Catch: java.lang.Throwable -> L56
            goto L31
        L54:
            if (r4 <= 0) goto L31
        L56:
            return r3
        L57:
            boolean r6 = super.containsAll(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet.containsAll(java.util.Collection):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int unsafeBinarySearch(java.lang.Object r3) throws java.lang.ClassCastException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList<E> r0 = r2.elements
            java.util.Comparator r1 = r2.unsafeComparator()
            int r3 = java.util.Collections.binarySearch(r0, r3, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet.unsafeBinarySearch(java.lang.Object):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.repackaged.com.google.common.collect.ImmutableCollection
    boolean isPartialView() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList<E> r0 = r1.elements
            boolean r0 = r0.isPartialView()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet.isPartialView():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.repackaged.com.google.common.collect.ImmutableCollection
    int copyIntoArray(java.lang.Object[] r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList<E> r0 = r1.elements
            int r2 = r0.copyIntoArray(r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet.copyIntoArray(java.lang.Object[], int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r6 != r5) goto L9
            return r0
        L9:
            boolean r1 = r6 instanceof java.util.Set
            r2 = 0
            if (r1 != 0) goto Lf
            return r2
        Lf:
            java.util.Set r6 = (java.util.Set) r6
            int r1 = r5.size()
            int r3 = r6.size()
            if (r1 == r3) goto L1c
            return r2
        L1c:
            boolean r1 = r5.isEmpty()
            if (r1 == 0) goto L23
            return r0
        L23:
            java.util.Comparator<? super E> r1 = r5.comparator
            boolean r1 = com.bumptech.glide.repackaged.com.google.common.collect.SortedIterables.hasSameComparator(r1, r6)
            if (r1 == 0) goto L4c
            java.util.Iterator r6 = r6.iterator()
            com.bumptech.glide.repackaged.com.google.common.collect.UnmodifiableIterator r1 = r5.iterator()     // Catch: java.lang.Throwable -> L4b
        L33:
            boolean r3 = r1.hasNext()     // Catch: java.lang.Throwable -> L4b
            if (r3 == 0) goto L4a
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r4 = r6.next()     // Catch: java.lang.Throwable -> L4b
            if (r4 == 0) goto L49
            int r3 = r5.unsafeCompare(r3, r4)     // Catch: java.lang.Throwable -> L4b
            if (r3 == 0) goto L33
        L49:
            return r2
        L4a:
            return r0
        L4b:
            return r2
        L4c:
            boolean r6 = r5.containsAll(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet.equals(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSortedSet, java.util.SortedSet
    public E first() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L13
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList<E> r0 = r2.elements
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            return r0
        L13:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet.first():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSortedSet, java.util.SortedSet
    public E last() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L18
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList<E> r0 = r2.elements
            int r1 = r2.size()
            int r1 = r1 + (-1)
            java.lang.Object r0 = r0.get(r1)
            return r0
        L18:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet.last():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public E lower(E r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r2 = r1.headIndex(r2, r0)
            int r2 = r2 + (-1)
            r0 = -1
            if (r2 != r0) goto L11
            r2 = 0
            goto L17
        L11:
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList<E> r0 = r1.elements
            java.lang.Object r2 = r0.get(r2)
        L17:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet.lower(java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public E floor(E r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            int r2 = r1.headIndex(r2, r0)
            int r2 = r2 - r0
            r0 = -1
            if (r2 != r0) goto L10
            r2 = 0
            goto L16
        L10:
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList<E> r0 = r1.elements
            java.lang.Object r2 = r0.get(r2)
        L16:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet.floor(java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public E ceiling(E r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            int r2 = r1.tailIndex(r2, r0)
            int r0 = r1.size()
            if (r2 != r0) goto L12
            r2 = 0
            goto L18
        L12:
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList<E> r0 = r1.elements
            java.lang.Object r2 = r0.get(r2)
        L18:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet.ceiling(java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public E higher(E r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r2 = r1.tailIndex(r2, r0)
            int r0 = r1.size()
            if (r2 != r0) goto L12
            r2 = 0
            goto L18
        L12:
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList<E> r0 = r1.elements
            java.lang.Object r2 = r0.get(r2)
        L18:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet.higher(java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSortedSet
    com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSortedSet<E> headSetImpl(E r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r2 = r1.headIndex(r2, r3)
            com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet r2 = r1.getSubSet(r0, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet.headSetImpl(java.lang.Object, boolean):com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSortedSet");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int headIndex(E r4, boolean r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList<E> r0 = r3.elements
            java.lang.Object r4 = com.bumptech.glide.repackaged.com.google.common.base.Preconditions.checkNotNull(r4)
            java.util.Comparator r1 = r3.comparator()
            if (r5 == 0) goto L14
            com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$KeyPresentBehavior r5 = com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.KeyPresentBehavior.FIRST_AFTER
            goto L16
        L14:
            com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$KeyPresentBehavior r5 = com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.KeyPresentBehavior.FIRST_PRESENT
        L16:
            com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$KeyAbsentBehavior r2 = com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.KeyAbsentBehavior.NEXT_HIGHER
            int r4 = com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.binarySearch(r0, r4, r1, r5, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet.headIndex(java.lang.Object, boolean):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSortedSet
    com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSortedSet<E> subSetImpl(E r2, boolean r3, E r4, boolean r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSortedSet r2 = r1.tailSetImpl(r2, r3)
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSortedSet r2 = r2.headSetImpl(r4, r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet.subSetImpl(java.lang.Object, boolean, java.lang.Object, boolean):com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSortedSet");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSortedSet
    com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSortedSet<E> tailSetImpl(E r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.tailIndex(r2, r3)
            int r3 = r1.size()
            com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet r2 = r1.getSubSet(r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet.tailSetImpl(java.lang.Object, boolean):com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSortedSet");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int tailIndex(E r4, boolean r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList<E> r0 = r3.elements
            java.lang.Object r4 = com.bumptech.glide.repackaged.com.google.common.base.Preconditions.checkNotNull(r4)
            java.util.Comparator r1 = r3.comparator()
            if (r5 == 0) goto L14
            com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$KeyPresentBehavior r5 = com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.KeyPresentBehavior.FIRST_PRESENT
            goto L16
        L14:
            com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$KeyPresentBehavior r5 = com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.KeyPresentBehavior.FIRST_AFTER
        L16:
            com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$KeyAbsentBehavior r2 = com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.KeyAbsentBehavior.NEXT_HIGHER
            int r4 = com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.binarySearch(r0, r4, r1, r5, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet.tailIndex(java.lang.Object, boolean):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.util.Comparator<java.lang.Object> unsafeComparator() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Comparator<? super E> r0 = r1.comparator
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet.unsafeComparator():java.util.Comparator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet<E> getSubSet(int r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 != 0) goto Le
            int r0 = r2.size()
            if (r4 != r0) goto Le
            return r2
        Le:
            if (r3 >= r4) goto L1e
            com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet r0 = new com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList<E> r1 = r2.elements
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList r3 = r1.subList(r3, r4)
            java.util.Comparator<? super E> r4 = r2.comparator
            r0.<init>(r3, r4)
            return r0
        L1e:
            java.util.Comparator<? super E> r3 = r2.comparator
            com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet r3 = emptySet(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet.getSubSet(int, int):com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSortedSet
    int indexOf(java.lang.Object r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -1
            if (r6 != 0) goto L9
            return r0
        L9:
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList<E> r1 = r5.elements     // Catch: java.lang.ClassCastException -> L1a
            java.util.Comparator r2 = r5.unsafeComparator()     // Catch: java.lang.ClassCastException -> L1a
            com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$KeyPresentBehavior r3 = com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.KeyPresentBehavior.ANY_PRESENT     // Catch: java.lang.ClassCastException -> L1a
            com.bumptech.glide.repackaged.com.google.common.collect.SortedLists$KeyAbsentBehavior r4 = com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.KeyAbsentBehavior.INVERTED_INSERTION_INDEX     // Catch: java.lang.ClassCastException -> L1a
            int r6 = com.bumptech.glide.repackaged.com.google.common.collect.SortedLists.binarySearch(r1, r6, r2, r3, r4)     // Catch: java.lang.ClassCastException -> L1a
            if (r6 < 0) goto L1a
            r0 = r6
        L1a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet.indexOf(java.lang.Object):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.repackaged.com.google.common.collect.ImmutableCollection
    com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList<E> createAsList() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.size()
            r1 = 1
            if (r0 > r1) goto Lf
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList<E> r0 = r2.elements
            goto L16
        Lf:
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSortedAsList r0 = new com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSortedAsList
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList<E> r1 = r2.elements
            r0.<init>(r2, r1)
        L16:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet.createAsList():com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSortedSet
    com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSortedSet<E> createDescendingSet() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Comparator<? super E> r0 = r3.comparator
            com.bumptech.glide.repackaged.com.google.common.collect.Ordering r0 = com.bumptech.glide.repackaged.com.google.common.collect.Ordering.from(r0)
            com.bumptech.glide.repackaged.com.google.common.collect.Ordering r0 = r0.reverse()
            boolean r1 = r3.isEmpty()
            if (r1 == 0) goto L1a
            com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet r0 = emptySet(r0)
            goto L26
        L1a:
            com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet r1 = new com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList<E> r2 = r3.elements
            com.bumptech.glide.repackaged.com.google.common.collect.ImmutableList r2 = r2.reverse()
            r1.<init>(r2, r0)
            r0 = r1
        L26:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.RegularImmutableSortedSet.createDescendingSet():com.bumptech.glide.repackaged.com.google.common.collect.ImmutableSortedSet");
    }
}
